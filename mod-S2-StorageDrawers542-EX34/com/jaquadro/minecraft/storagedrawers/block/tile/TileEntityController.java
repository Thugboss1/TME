// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.block.tile;

import java.util.function.Predicate;
import com.jaquadro.minecraft.storagedrawers.capabilities.DrawerItemRepository;
import net.minecraft.util.math.Vec3i;
import com.jaquadro.minecraft.storagedrawers.api.storage.EmptyDrawerAttributes;
import javax.annotation.Nullable;
import com.jaquadro.minecraft.storagedrawers.api.storage.Drawers;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.nbt.NBTTagCompound;
import com.jaquadro.minecraft.storagedrawers.block.BlockSlave;
import com.jaquadro.minecraft.storagedrawers.api.storage.INetworked;
import java.util.Collections;
import java.util.Collection;
import java.util.EnumSet;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawerAttributesModifiable;
import java.util.Iterator;
import com.jaquadro.minecraft.storagedrawers.security.SecurityManager;
import com.jaquadro.minecraft.storagedrawers.api.storage.attribute.IProtectable;
import com.jaquadro.minecraft.storagedrawers.api.security.ISecurityProvider;
import com.mojang.authlib.GameProfile;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import com.jaquadro.minecraft.storagedrawers.core.ModBlocks;
import com.jaquadro.minecraft.storagedrawers.StorageDrawers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawer;
import com.jaquadro.minecraft.storagedrawers.api.storage.attribute.LockAttribute;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import com.jaquadro.minecraft.storagedrawers.capabilities.DrawerItemHandler;
import com.jaquadro.minecraft.storagedrawers.api.capabilities.IItemRepository;
import net.minecraftforge.items.IItemHandler;
import java.util.UUID;
import com.jaquadro.minecraft.storagedrawers.util.ItemMetaCollectionRegistry;
import java.util.List;
import java.util.Map;
import java.util.Comparator;
import java.util.Set;
import net.minecraft.util.math.BlockPos;
import java.util.Queue;
import net.minecraftforge.common.capabilities.CapabilityInject;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawerAttributes;
import net.minecraftforge.common.capabilities.Capability;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawerGroup;
import net.minecraft.tileentity.TileEntity;

public class TileEntityController extends TileEntity implements IDrawerGroup
{
    @CapabilityInject(IDrawerAttributes.class)
    public static Capability<IDrawerAttributes> DRAWER_ATTRIBUTES_CAPABILITY;
    private static final IDrawerAttributes EMPTY_ATTRIBUTES;
    private static final int PRI_LOCKED = 0;
    private static final int PRI_LOCKED_VOID = 1;
    private static final int PRI_NORMAL = 2;
    private static final int PRI_VOID = 3;
    private static final int PRI_EMPTY = 4;
    private static final int PRI_LOCKED_EMPTY = 5;
    private static final int PRI_DISABLED = 6;
    private Queue<BlockPos> searchQueue;
    private Set<BlockPos> searchDiscovered;
    private Comparator<SlotRecord> slotRecordComparator;
    private Map<BlockPos, StorageRecord> storage;
    protected List<SlotRecord> drawerSlotList;
    private ItemMetaCollectionRegistry<SlotRecord> drawerPrimaryLookup;
    protected int[] drawerSlots;
    private int range;
    private long lastUpdateTime;
    private long lastClickTime;
    private UUID lastClickUUID;
    @CapabilityInject(IItemHandler.class)
    static Capability<IItemHandler> ITEM_HANDLER_CAPABILITY;
    @CapabilityInject(IItemRepository.class)
    static Capability<IItemRepository> ITEM_REPOSITORY_CAPABILITY;
    @CapabilityInject(IDrawerGroup.class)
    static Capability<IDrawerGroup> DRAWER_GROUP_CAPABILITY;
    private DrawerItemHandler itemHandler;
    private ItemRepository itemRepository;
    
    private IDrawerAttributes getAttributes(final Object obj) {
        IDrawerAttributes attrs = null;
        if (obj instanceof ICapabilityProvider) {
            attrs = (IDrawerAttributes)((ICapabilityProvider)obj).getCapability((Capability)TileEntityController.DRAWER_ATTRIBUTES_CAPABILITY, (EnumFacing)null);
        }
        if (attrs == null) {
            attrs = TileEntityController.EMPTY_ATTRIBUTES;
        }
        return attrs;
    }
    
    private int getSlotPriority(final SlotRecord record) {
        final IDrawerGroup group = this.getGroupForSlotRecord(record);
        if (group == null) {
            return 6;
        }
        final int drawerSlot = record.slot;
        final IDrawer drawer = group.getDrawer(drawerSlot);
        if (!drawer.isEnabled()) {
            return 6;
        }
        final IDrawerAttributes attrs = this.getAttributes(group);
        if (drawer.isEmpty()) {
            if (attrs.isItemLocked(LockAttribute.LOCK_EMPTY)) {
                return 5;
            }
            return 4;
        }
        else if (attrs.isVoid()) {
            if (attrs.isItemLocked(LockAttribute.LOCK_POPULATED)) {
                return 1;
            }
            return 3;
        }
        else {
            if (attrs.isItemLocked(LockAttribute.LOCK_POPULATED)) {
                return 0;
            }
            return 2;
        }
    }
    
    public TileEntityController() {
        this.searchQueue = new LinkedList<BlockPos>();
        this.searchDiscovered = new HashSet<BlockPos>();
        this.slotRecordComparator = ((o1, o2) -> o1.priority - o2.priority);
        this.storage = new HashMap<BlockPos, StorageRecord>();
        this.drawerSlotList = new ArrayList<SlotRecord>();
        this.drawerPrimaryLookup = new ItemMetaCollectionRegistry<SlotRecord>();
        this.drawerSlots = new int[0];
        this.itemHandler = new DrawerItemHandler(this);
        this.itemRepository = new ItemRepository(this);
        this.range = StorageDrawers.config.getControllerRange();
    }
    
    public void printDebugInfo() {
        StorageDrawers.log.info("Controller at " + this.field_174879_c.toString());
        StorageDrawers.log.info("  Range: " + this.range + " blocks");
        StorageDrawers.log.info("  Stored records: " + this.storage.size() + ", slot list: " + this.drawerSlots.length);
        StorageDrawers.log.info("  Ticks since last update: " + (this.func_145831_w().func_82737_E() - this.lastUpdateTime));
    }
    
    public void func_145829_t() {
        super.func_145829_t();
        if (!this.func_145831_w().func_184145_b(this.func_174877_v(), (Block)ModBlocks.controller)) {
            this.func_145831_w().func_180497_b(this.func_174877_v(), (Block)ModBlocks.controller, 1, 0);
        }
    }
    
    public boolean shouldRefresh(final World world, final BlockPos pos, final IBlockState oldState, final IBlockState newSate) {
        return oldState.func_177230_c() != newSate.func_177230_c();
    }
    
    public int interactPutItemsIntoInventory(final EntityPlayer player) {
        final boolean dumpInventory = this.func_145831_w().func_82737_E() - this.lastClickTime < 10L && player.getPersistentID().equals(this.lastClickUUID);
        int count = 0;
        if (!dumpInventory) {
            final ItemStack currentStack = player.field_71071_by.func_70448_g();
            if (!currentStack.func_190926_b()) {
                count = this.insertItems(currentStack, player.func_146103_bH());
                if (currentStack.func_190916_E() == 0) {
                    player.field_71071_by.func_70299_a(player.field_71071_by.field_70461_c, ItemStack.field_190927_a);
                }
            }
        }
        else {
            for (int i = 0, n = player.field_71071_by.func_70302_i_(); i < n; ++i) {
                final ItemStack subStack = player.field_71071_by.func_70301_a(i);
                if (!subStack.func_190926_b()) {
                    count += this.insertItems(subStack, player.func_146103_bH());
                    if (subStack.func_190916_E() == 0) {
                        player.field_71071_by.func_70299_a(i, ItemStack.field_190927_a);
                    }
                }
            }
            if (count > 0) {
                StorageDrawers.proxy.updatePlayerInventory(player);
            }
        }
        this.lastClickTime = this.func_145831_w().func_82737_E();
        this.lastClickUUID = player.getPersistentID();
        return count;
    }
    
    protected int insertItems(@Nonnull final ItemStack stack, final GameProfile profile) {
        final int remainder = new ProtectedItemRepository(this, profile).insertItem(stack, false).func_190916_E();
        final int added = stack.func_190916_E() - remainder;
        stack.func_190920_e(remainder);
        return added;
    }
    
    public void toggleProtection(final GameProfile profile, ISecurityProvider provider) {
        IProtectable template = null;
        UUID state = null;
        for (final StorageRecord record : this.storage.values()) {
            if (record.storage == null) {
                continue;
            }
            if (!(record.storage instanceof IProtectable)) {
                continue;
            }
            final IProtectable protectable = (IProtectable)record.storage;
            if (!SecurityManager.hasOwnership(profile, protectable)) {
                continue;
            }
            if (template == null) {
                template = protectable;
                if (template.getOwner() == null) {
                    state = profile.getId();
                }
                else {
                    state = null;
                    provider = null;
                }
            }
            protectable.setOwner(state);
            protectable.setSecurityProvider(provider);
        }
    }
    
    public void toggleShroud(final GameProfile profile) {
        Boolean template = null;
        boolean state = false;
        for (final StorageRecord record : this.storage.values()) {
            if (record.storage == null) {
                continue;
            }
            if (record.storage instanceof IProtectable && !SecurityManager.hasAccess(profile, (IProtectable)record.storage)) {
                continue;
            }
            final IDrawerAttributes attrs = this.getAttributes(record.storage);
            if (!(attrs instanceof IDrawerAttributesModifiable)) {
                continue;
            }
            final IDrawerAttributesModifiable mattrs = (IDrawerAttributesModifiable)attrs;
            if (template == null) {
                template = mattrs.isConcealed();
                state = !template;
            }
            mattrs.setIsConcealed(state);
        }
    }
    
    public void toggleQuantified(final GameProfile profile) {
        Boolean template = null;
        boolean state = false;
        for (final StorageRecord record : this.storage.values()) {
            if (record.storage == null) {
                continue;
            }
            if (record.storage instanceof IProtectable && !SecurityManager.hasAccess(profile, (IProtectable)record.storage)) {
                continue;
            }
            final IDrawerAttributes attrs = this.getAttributes(record.storage);
            if (!(attrs instanceof IDrawerAttributesModifiable)) {
                continue;
            }
            final IDrawerAttributesModifiable mattrs = (IDrawerAttributesModifiable)attrs;
            if (template == null) {
                template = mattrs.isShowingQuantity();
                state = !template;
            }
            mattrs.setIsShowingQuantity(state);
        }
    }
    
    public void toggleLock(final EnumSet<LockAttribute> attributes, final LockAttribute key, final GameProfile profile) {
        Boolean template = null;
        boolean state = false;
        for (final StorageRecord record : this.storage.values()) {
            if (record.storage == null) {
                continue;
            }
            if (record.storage instanceof IProtectable && !SecurityManager.hasAccess(profile, (IProtectable)record.storage)) {
                continue;
            }
            final IDrawerAttributes attrs = this.getAttributes(record.storage);
            if (!(attrs instanceof IDrawerAttributesModifiable)) {
                continue;
            }
            final IDrawerAttributesModifiable mattrs = (IDrawerAttributesModifiable)attrs;
            if (template == null) {
                template = mattrs.isItemLocked(key);
                state = !template;
            }
            for (final LockAttribute attr : attributes) {
                mattrs.setItemLocked(attr, state);
            }
        }
    }
    
    protected void resetCache() {
        this.storage.clear();
        this.drawerSlotList.clear();
    }
    
    public boolean isValidSlave(final BlockPos coord) {
        final StorageRecord record = this.storage.get(coord);
        return record != null && record.mark && record.storage == null;
    }
    
    public void updateCache() {
        this.lastUpdateTime = this.func_145831_w().func_82737_E();
        final int preCount = this.drawerSlots.length;
        this.resetCache();
        this.populateNodes(this.func_174877_v());
        this.flattenLists();
        this.drawerSlots = this.sortSlotRecords(this.drawerSlotList);
        this.rebuildPrimaryLookup(this.drawerPrimaryLookup, this.drawerSlotList);
        if (preCount != this.drawerSlots.length && (preCount == 0 || this.drawerSlots.length == 0) && !this.func_145831_w().field_72995_K) {
            this.func_70296_d();
        }
    }
    
    private void indexSlotRecords(final List<SlotRecord> records) {
        for (int i = 0, n = records.size(); i < n; ++i) {
            final SlotRecord record = records.get(i);
            if (record != null) {
                record.index = i;
                record.priority = this.getSlotPriority(record);
            }
        }
    }
    
    private int[] sortSlotRecords(final List<SlotRecord> records) {
        this.indexSlotRecords(records);
        final List<SlotRecord> copied = new ArrayList<SlotRecord>(records);
        Collections.sort(copied, this.slotRecordComparator);
        final int[] slotMap = new int[copied.size()];
        for (int i = 0; i < slotMap.length; ++i) {
            slotMap[i] = copied.get(i).index;
        }
        return slotMap;
    }
    
    private void rebuildPrimaryLookup(final ItemMetaCollectionRegistry<SlotRecord> lookup, final List<SlotRecord> records) {
        lookup.clear();
        for (final SlotRecord record : records) {
            final IDrawerGroup group = this.getGroupForSlotRecord(record);
            if (group == null) {
                continue;
            }
            final int drawerSlot = record.slot;
            final IDrawer drawer = group.getDrawer(drawerSlot);
            if (!drawer.isEnabled()) {
                continue;
            }
            if (drawer.isEmpty()) {
                continue;
            }
            final ItemStack item = drawer.getStoredItemPrototype();
            lookup.register(item.func_77973_b(), item.func_77960_j(), record);
        }
    }
    
    private boolean containsNullEntries(final List<SlotRecord> list) {
        int nullCount = 0;
        for (final SlotRecord aList : list) {
            if (aList == null) {
                ++nullCount;
            }
        }
        return nullCount > 0;
    }
    
    private void flattenLists() {
        if (this.containsNullEntries(this.drawerSlotList)) {
            final List<SlotRecord> newDrawerSlotList = new ArrayList<SlotRecord>();
            for (final SlotRecord record : this.drawerSlotList) {
                if (record != null) {
                    newDrawerSlotList.add(record);
                }
            }
            this.drawerSlotList = newDrawerSlotList;
        }
    }
    
    private void clearRecordInfo(final BlockPos coord, final StorageRecord record) {
        record.clear();
        for (int i = 0; i < this.drawerSlotList.size(); ++i) {
            final SlotRecord slotRecord = this.drawerSlotList.get(i);
            if (slotRecord != null && coord.equals((Object)slotRecord.coord)) {
                this.drawerSlotList.set(i, null);
            }
        }
    }
    
    private void updateRecordInfo(final BlockPos coord, final StorageRecord record, final TileEntity te) {
        if (te == null) {
            if (record.storage != null) {
                this.clearRecordInfo(coord, record);
            }
            return;
        }
        if (te instanceof TileEntityController) {
            if (record.storage == null && record.invStorageSize > 0) {
                return;
            }
            if (record.storage != null) {
                this.clearRecordInfo(coord, record);
            }
            record.storage = null;
        }
        else if (te instanceof TileEntitySlave) {
            if (record.storage == null && record.invStorageSize == 0 && ((TileEntitySlave)te).getController() == this) {
                return;
            }
            if (record.storage != null) {
                this.clearRecordInfo(coord, record);
            }
            record.storage = null;
            ((TileEntitySlave)te).bindController(this.func_174877_v());
        }
        else if (te instanceof TileEntityDrawers) {
            final IDrawerGroup group = ((TileEntityDrawers)te).getGroup();
            if (record.storage == group) {
                return;
            }
            if (record.storage != null) {
                this.clearRecordInfo(coord, record);
            }
            record.storage = group;
            record.drawerStorageSize = group.getDrawerCount();
            for (int i = 0, n = record.drawerStorageSize; i < n; ++i) {
                this.drawerSlotList.add(new SlotRecord(group, coord, i));
            }
        }
        else {
            final IDrawerGroup group = (IDrawerGroup)te.getCapability((Capability)TileEntityController.DRAWER_GROUP_CAPABILITY, (EnumFacing)null);
            if (record.storage == group) {
                return;
            }
            if (record.storage != null) {
                this.clearRecordInfo(coord, record);
            }
            if (group == null) {
                return;
            }
            record.storage = group;
            record.drawerStorageSize = group.getDrawerCount();
            for (int i = 0, n = record.drawerStorageSize; i < n; ++i) {
                this.drawerSlotList.add(new SlotRecord(group, coord, i));
            }
        }
    }
    
    private void populateNodes(final BlockPos root) {
        this.searchQueue.clear();
        this.searchQueue.add(root);
        this.searchDiscovered.clear();
        this.searchDiscovered.add(root);
        while (!this.searchQueue.isEmpty()) {
            final BlockPos coord = this.searchQueue.remove();
            final int depth = Math.max(Math.max(Math.abs(coord.func_177958_n() - root.func_177958_n()), Math.abs(coord.func_177956_o() - root.func_177956_o())), Math.abs(coord.func_177952_p() - root.func_177952_p()));
            if (depth > this.range) {
                continue;
            }
            if (!this.func_145831_w().func_175668_a(coord, false)) {
                continue;
            }
            final Block block = this.func_145831_w().func_180495_p(coord).func_177230_c();
            if (!(block instanceof INetworked)) {
                continue;
            }
            StorageRecord record = this.storage.get(coord);
            if (record == null) {
                record = new StorageRecord();
                this.storage.put(coord, record);
            }
            if (block instanceof BlockSlave) {
                ((BlockSlave)block).getTileEntitySafe(this.func_145831_w(), coord);
            }
            this.updateRecordInfo(coord, record, this.func_145831_w().func_175625_s(coord));
            record.mark = true;
            record.distance = depth;
            final BlockPos[] array;
            final BlockPos[] neighbors = array = new BlockPos[] { coord.func_177976_e(), coord.func_177974_f(), coord.func_177968_d(), coord.func_177978_c(), coord.func_177984_a(), coord.func_177977_b() };
            for (final BlockPos n : array) {
                if (!this.searchDiscovered.contains(n)) {
                    this.searchQueue.add(n);
                    this.searchDiscovered.add(n);
                }
            }
        }
    }
    
    protected IDrawerGroup getGroupForDrawerSlot(final int drawerSlot) {
        if (drawerSlot < 0 || drawerSlot >= this.drawerSlotList.size()) {
            return null;
        }
        final SlotRecord record = this.drawerSlotList.get(drawerSlot);
        if (record == null) {
            return null;
        }
        return this.getGroupForSlotRecord(record);
    }
    
    protected IDrawerGroup getGroupForSlotRecord(final SlotRecord record) {
        final IDrawerGroup group = record.group;
        if (group == null) {
            return null;
        }
        if (group instanceof TileEntity) {
            final TileEntity tile = (TileEntity)group;
            if (tile.func_145837_r() || !tile.func_174877_v().equals((Object)record.coord)) {
                return record.group = null;
            }
        }
        return group;
    }
    
    private int getLocalDrawerSlot(final int drawerSlot) {
        if (drawerSlot >= this.drawerSlotList.size()) {
            return 0;
        }
        final SlotRecord record = this.drawerSlotList.get(drawerSlot);
        if (record == null) {
            return 0;
        }
        return record.slot;
    }
    
    public void func_145839_a(final NBTTagCompound tag) {
        super.func_145839_a(tag);
        if (this.func_145831_w() != null && !this.func_145831_w().field_72995_K) {
            this.updateCache();
        }
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound tag) {
        super.func_189515_b(tag);
        return tag;
    }
    
    public NBTTagCompound func_189517_E_() {
        final NBTTagCompound tag = new NBTTagCompound();
        this.func_189515_b(tag);
        return tag;
    }
    
    public SPacketUpdateTileEntity func_189518_D_() {
        return new SPacketUpdateTileEntity(this.func_174877_v(), this.func_145832_p(), this.func_189517_E_());
    }
    
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        this.func_145839_a(pkt.func_148857_g());
        if (this.func_145831_w().field_72995_K) {
            final IBlockState state = this.func_145831_w().func_180495_p(this.func_174877_v());
            this.func_145831_w().func_184138_a(this.func_174877_v(), state, state, 3);
        }
    }
    
    public int getDrawerCount() {
        return this.drawerSlotList.size();
    }
    
    @Nonnull
    public IDrawer getDrawer(final int slot) {
        final IDrawerGroup group = this.getGroupForDrawerSlot(slot);
        if (group == null) {
            return Drawers.DISABLED;
        }
        return group.getDrawer(this.getLocalDrawerSlot(slot));
    }
    
    @Nonnull
    public int[] getAccessibleDrawerSlots() {
        return this.drawerSlots;
    }
    
    public IItemRepository getItemRepository() {
        return this.itemRepository;
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == TileEntityController.ITEM_HANDLER_CAPABILITY || capability == TileEntityController.ITEM_REPOSITORY_CAPABILITY || capability == TileEntityController.DRAWER_GROUP_CAPABILITY || super.hasCapability((Capability)capability, facing);
    }
    
    public <T> T getCapability(@Nonnull final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == TileEntityController.ITEM_HANDLER_CAPABILITY) {
            return (T)this.itemHandler;
        }
        if (capability == TileEntityController.ITEM_REPOSITORY_CAPABILITY) {
            return (T)this.itemRepository;
        }
        if (capability == TileEntityController.DRAWER_GROUP_CAPABILITY) {
            return (T)this;
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    static {
        TileEntityController.DRAWER_ATTRIBUTES_CAPABILITY = null;
        EMPTY_ATTRIBUTES = new EmptyDrawerAttributes();
        TileEntityController.ITEM_HANDLER_CAPABILITY = null;
        TileEntityController.ITEM_REPOSITORY_CAPABILITY = null;
        TileEntityController.DRAWER_GROUP_CAPABILITY = null;
    }
    
    private static class StorageRecord
    {
        public IDrawerGroup storage;
        public boolean mark;
        public int invStorageSize;
        public int drawerStorageSize;
        public int distance;
        
        private StorageRecord() {
            this.distance = Integer.MAX_VALUE;
        }
        
        public void clear() {
            this.storage = null;
            this.mark = false;
            this.invStorageSize = 0;
            this.drawerStorageSize = 0;
            this.distance = Integer.MAX_VALUE;
        }
    }
    
    protected static class SlotRecord implements Comparable<SlotRecord>
    {
        public BlockPos coord;
        public IDrawerGroup group;
        public int slot;
        public int index;
        public int priority;
        
        public SlotRecord(final IDrawerGroup group, final BlockPos coord, final int slot) {
            this.group = group;
            this.coord = coord;
            this.slot = slot;
        }
        
        @Override
        public int compareTo(final SlotRecord other) {
            int diff = this.priority - other.priority;
            if (diff != 0) {
                return diff;
            }
            diff = this.coord.compareTo((Vec3i)other.coord);
            if (diff == 0) {
                return this.index - other.index;
            }
            return diff;
        }
    }
    
    private class ItemRepository extends DrawerItemRepository
    {
        public ItemRepository(final IDrawerGroup group) {
            super(group);
        }
        
        @Nonnull
        @Override
        public ItemStack insertItem(@Nonnull final ItemStack stack, final boolean simulate, final Predicate<ItemStack> predicate) {
            final Collection<SlotRecord> primaryRecords = TileEntityController.this.drawerPrimaryLookup.getEntries(stack.func_77973_b(), stack.func_77960_j());
            final Set<Integer> checkedSlots = simulate ? new HashSet<Integer>() : null;
            int amount = stack.func_190916_E();
            if (primaryRecords != null) {
                for (final SlotRecord record : primaryRecords) {
                    final IDrawerGroup candidateGroup = TileEntityController.this.getGroupForSlotRecord(record);
                    if (candidateGroup == null) {
                        continue;
                    }
                    final IDrawer drawer = candidateGroup.getDrawer(record.slot);
                    if (drawer.isEmpty()) {
                        continue;
                    }
                    if (!this.testPredicateInsert(drawer, stack, predicate)) {
                        continue;
                    }
                    if (!this.hasAccess(candidateGroup, drawer)) {
                        continue;
                    }
                    amount = (simulate ? Math.max(amount - drawer.getAcceptingRemainingCapacity(), 0) : drawer.adjustStoredItemCount(amount));
                    if (amount == 0) {
                        return ItemStack.field_190927_a;
                    }
                    if (!simulate) {
                        continue;
                    }
                    checkedSlots.add(record.index);
                }
            }
            for (final int slot : TileEntityController.this.drawerSlots) {
                IDrawer drawer2 = TileEntityController.this.getDrawer(slot);
                if (drawer2.isEnabled()) {
                    if (this.testPredicateInsert(drawer2, stack, predicate)) {
                        if (this.hasAccess(TileEntityController.this.getGroupForDrawerSlot(slot), drawer2)) {
                            if (!simulate || !checkedSlots.contains(slot)) {
                                final boolean empty = drawer2.isEmpty();
                                if (empty && !simulate) {
                                    drawer2 = drawer2.setStoredItem(stack);
                                }
                                amount = (simulate ? Math.max(amount - (empty ? drawer2.getAcceptingMaxCapacity(stack) : drawer2.getAcceptingRemainingCapacity()), 0) : drawer2.adjustStoredItemCount(amount));
                                if (amount == 0) {
                                    return ItemStack.field_190927_a;
                                }
                            }
                        }
                    }
                }
            }
            return this.stackResult(stack, amount);
        }
        
        @Nonnull
        @Override
        public ItemStack extractItem(@Nonnull final ItemStack stack, final int amount, final boolean simulate, final Predicate<ItemStack> predicate) {
            final Collection<SlotRecord> primaryRecords = TileEntityController.this.drawerPrimaryLookup.getEntries(stack.func_77973_b(), stack.func_77960_j());
            final Set<Integer> checkedSlots = simulate ? new HashSet<Integer>() : null;
            int remaining = amount;
            if (primaryRecords != null) {
                for (final SlotRecord record : primaryRecords) {
                    final IDrawerGroup candidateGroup = TileEntityController.this.getGroupForSlotRecord(record);
                    if (candidateGroup == null) {
                        continue;
                    }
                    final IDrawer drawer = candidateGroup.getDrawer(record.slot);
                    if (!drawer.isEnabled()) {
                        continue;
                    }
                    if (!this.testPredicateExtract(drawer, stack, predicate)) {
                        continue;
                    }
                    if (!this.hasAccess(candidateGroup, drawer)) {
                        continue;
                    }
                    remaining = (simulate ? Math.max(remaining - drawer.getStoredItemCount(), 0) : drawer.adjustStoredItemCount(-remaining));
                    if (remaining == 0) {
                        return this.stackResult(stack, amount);
                    }
                    if (!simulate) {
                        continue;
                    }
                    checkedSlots.add(record.index);
                }
            }
            for (final int slot : TileEntityController.this.drawerSlots) {
                final IDrawer drawer2 = TileEntityController.this.getDrawer(slot);
                if (drawer2.isEnabled()) {
                    if (this.testPredicateExtract(drawer2, stack, predicate)) {
                        if (!simulate || !checkedSlots.contains(slot)) {
                            remaining = (simulate ? Math.max(remaining - drawer2.getStoredItemCount(), 0) : drawer2.adjustStoredItemCount(-remaining));
                            if (remaining == 0) {
                                return this.stackResult(stack, amount);
                            }
                        }
                    }
                }
            }
            return (amount == remaining) ? ItemStack.field_190927_a : this.stackResult(stack, amount - remaining);
        }
        
        protected boolean hasAccess(final IDrawerGroup group, final IDrawer drawer) {
            return true;
        }
    }
    
    private class ProtectedItemRepository extends ItemRepository
    {
        private GameProfile profile;
        
        public ProtectedItemRepository(final IDrawerGroup group, final GameProfile profile) {
            super(group);
            this.profile = profile;
        }
        
        @Override
        protected boolean hasAccess(final IDrawerGroup group, final IDrawer drawer) {
            return !drawer.isEmpty() && (!(group instanceof IProtectable) || SecurityManager.hasAccess(this.profile, (IProtectable)group));
        }
    }
}
