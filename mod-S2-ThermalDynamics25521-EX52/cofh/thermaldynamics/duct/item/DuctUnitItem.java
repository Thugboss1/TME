// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.item;

import cofh.thermaldynamics.multiblock.MultiBlockGridWithRoutes;
import net.minecraftforge.items.wrapper.EmptyHandler;
import cofh.thermaldynamics.duct.attachments.filter.IFilterAttachment;
import cofh.thermaldynamics.duct.attachments.filter.IFilterItems;
import cofh.thermaldynamics.multiblock.MultiBlockGrid;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import gnu.trove.iterator.TObjectIntIterator;
import net.minecraft.crash.CrashReport;
import net.minecraft.util.ReportedException;
import cofh.core.util.CrashHelper;
import java.util.ArrayList;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import cofh.thermaldynamics.util.TickHandlerClient;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTBase;
import com.google.common.collect.Iterables;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Collection;
import cofh.core.network.PacketTileInfo;
import cofh.core.network.PacketBase;
import cofh.core.network.PacketHandler;
import cofh.thermaldynamics.multiblock.RouteCache;
import cofh.thermaldynamics.duct.ConnectionType;
import cofh.thermaldynamics.duct.attachments.IStuffable;
import cofh.thermaldynamics.duct.DuctItem;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import javax.annotation.Nullable;
import cofh.thermaldynamics.duct.Attachment;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import cofh.thermaldynamics.duct.tiles.DuctToken;
import java.util.Iterator;
import cofh.thermaldynamics.multiblock.Route;
import cofh.thermaldynamics.duct.attachments.servo.ServoItem;
import cofh.thermaldynamics.duct.tiles.IDuctHolder;
import net.minecraft.tileentity.TileEntity;
import cofh.core.util.helpers.InventoryHelper;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import java.util.LinkedList;
import cofh.thermaldynamics.duct.Duct;
import cofh.thermaldynamics.duct.tiles.TileGrid;
import java.util.List;
import cofh.thermaldynamics.multiblock.IGridTileRoute;
import cofh.thermaldynamics.duct.tiles.DuctUnit;

public class DuctUnitItem extends DuctUnit<DuctUnitItem, GridItem, Cache> implements IGridTileRoute<DuctUnitItem, GridItem>
{
    public static final byte MAX_TICKS_EXISTED_BEFORE_FIND_ALT = 2;
    public static final byte MAX_TICKS_EXISTED_BEFORE_STUFF = 6;
    public static final byte MAX_TICKS_EXISTED_BEFORE_DUMP = 10;
    public static final int MAX_CENTER_LINE = 10;
    static int[] _DUCT_LEN;
    static int[] _DUCT_HALF_LEN;
    static float[] _DUCT_TICK_LEN;
    static float[][][] _SIDE_MODS;
    static int INSERT_SIZE;
    static boolean searching;
    public byte internalSideCounter;
    public List<TravelingItem> myItems;
    public List<TravelingItem> itemsToRemove;
    public List<TravelingItem> itemsToAdd;
    public byte pathWeightType;
    public byte ticksExisted;
    public boolean hasChanged;
    public int centerLine;
    public int[] centerLineSub;
    
    public DuctUnitItem(final TileGrid parent, final Duct duct) {
        super(parent, duct);
        this.myItems = new LinkedList<TravelingItem>();
        this.itemsToRemove = new LinkedList<TravelingItem>();
        this.itemsToAdd = new LinkedList<TravelingItem>();
        this.pathWeightType = 0;
        this.ticksExisted = 0;
        this.hasChanged = false;
        this.centerLine = 0;
        this.centerLineSub = new int[6];
    }
    
    public static int getNumItems(final IItemHandler inv, final int side, final ItemStack insertingItem, final int cap) {
        int storedNo = 0;
        for (int slot = 0; slot < inv.getSlots(); ++slot) {
            final ItemStack stackInSlot = inv.getStackInSlot(slot);
            if (ItemHelper.itemsIdentical(stackInSlot, insertingItem)) {
                storedNo += stackInSlot.func_190916_E();
                if (storedNo >= cap) {
                    return storedNo;
                }
            }
        }
        return storedNo;
    }
    
    public static ItemStack insertItemStackIntoInventory(final IItemHandler inventory, final ItemStack stack, final int side, final int cap) {
        if (cap < 0 || cap == Integer.MAX_VALUE) {
            return InventoryHelper.insertStackIntoInventory(inventory, stack, false);
        }
        final int toInsert = cap - getNumItems(inventory, side, stack, cap);
        if (toInsert <= 0) {
            return stack;
        }
        if (stack.func_190916_E() < toInsert) {
            return InventoryHelper.insertStackIntoInventory(inventory, stack, false);
        }
        final ItemStack remaining = InventoryHelper.insertStackIntoInventory(inventory, stack.func_77979_a(toInsert), false);
        if (!remaining.func_190926_b()) {
            stack.func_190917_f(remaining.func_190916_E());
        }
        return stack;
    }
    
    public static ItemStack simulateInsertItemStackIntoInventory(final IItemHandler inventory, final ItemStack stack, final int side, final int cap) {
        if (cap < 0 || cap == Integer.MAX_VALUE) {
            return InventoryHelper.insertStackIntoInventory(inventory, stack, true);
        }
        final int toInsert = cap - getNumItems(inventory, side, stack, cap);
        if (toInsert <= 0) {
            return stack;
        }
        if (stack.func_190916_E() <= toInsert) {
            return InventoryHelper.insertStackIntoInventory(inventory, stack, true);
        }
        final ItemStack remaining = InventoryHelper.insertStackIntoInventory(inventory, stack.func_77979_a(toInsert), true);
        if (!remaining.func_190926_b()) {
            stack.func_190917_f(remaining.func_190916_E());
        }
        return stack;
    }
    
    @Override
    protected Cache[] createTileCache() {
        return new Cache[6];
    }
    
    @Override
    protected DuctUnitItem[] createDuctCache() {
        return new DuctUnitItem[6];
    }
    
    @Override
    public boolean isOutput(final int side) {
        final Cache cache = ((Cache[])this.tileCache)[side];
        return cache != null;
    }
    
    @Override
    public boolean isInputTile(final TileEntity tile, final byte side) {
        return !(tile instanceof IDuctHolder) && this.parent.getAttachment(side) instanceof ServoItem;
    }
    
    public Route getRoute(final IGridTileRoute itemDuct) {
        for (final Route outputRoute : this.getCache().outputRoutes) {
            if (outputRoute.endPoint == itemDuct || (outputRoute.endPoint.x() == itemDuct.x() && outputRoute.endPoint.y() == itemDuct.y() && outputRoute.endPoint.z() == itemDuct.z())) {
                return outputRoute;
            }
        }
        return null;
    }
    
    @Nonnull
    @Override
    public DuctToken<DuctUnitItem, GridItem, Cache> getToken() {
        return DuctToken.ITEMS;
    }
    
    @Override
    public GridItem createGrid() {
        return new GridItem(this.parent.func_145831_w());
    }
    
    @Override
    public boolean canConnectToOtherDuct(final DuctUnit<DuctUnitItem, GridItem, Cache> adjDuct, final byte side, final byte oppositeSide) {
        return true;
    }
    
    @Nullable
    @Override
    public Cache cacheTile(@Nonnull final TileEntity tile, final byte side) {
        final Attachment attachment = this.parent.getAttachment(side);
        if (attachment != null && !attachment.allowDuctConnection()) {
            return null;
        }
        if (InventoryHelper.hasItemHandlerCap(tile, EnumFacing.field_82609_l[side ^ 0x1])) {
            return new Cache(tile, attachment);
        }
        return null;
    }
    
    @Override
    public boolean tickPass(final int pass) {
        if (!super.tickPass(pass)) {
            return false;
        }
        if (this.parent.attachmentData != null) {
            for (final Attachment attachment : this.parent.attachmentData.attachments) {
                if (attachment != null && attachment.tickUnit() == DuctToken.ITEMS) {
                    attachment.tick(pass);
                }
            }
        }
        if (pass == 0) {
            if (this.ticksExisted < 10) {
                ++this.ticksExisted;
            }
            this.tickItems();
        }
        return true;
    }
    
    @Override
    public int getWeight() {
        if (this.pathWeightType == 1) {
            return 1000;
        }
        if (this.pathWeightType == 2) {
            return -1000;
        }
        return this.getDuctType().pathWeight;
    }
    
    @Override
    public TextureAtlasSprite getBaseIcon() {
        if (this.pathWeightType == 1) {
            return ((DuctItem)this.getDuctType()).iconBaseTextureDense;
        }
        if (this.pathWeightType == 2) {
            return ((DuctItem)this.getDuctType()).iconBaseTextureVacuum;
        }
        return super.getBaseIcon();
    }
    
    @Override
    public boolean isOutput() {
        return this.isNode();
    }
    
    @Override
    public boolean canStuffItem() {
        final TileGrid.AttachmentData attachmentData = this.parent.attachmentData;
        if (attachmentData != null) {
            for (final Attachment attachment : attachmentData.attachments) {
                if (attachment instanceof IStuffable && ((IStuffable)attachment).canStuff()) {
                    return true;
                }
            }
        }
        return false;
    }
    
    @Override
    public int getMaxRange() {
        return Integer.MAX_VALUE;
    }
    
    @Override
    public ConnectionType getConnectionType(final byte side) {
        return this.parent.getConnectionType(side);
    }
    
    @Override
    public DuctUnitItem getCachedTile(final byte side) {
        return ((DuctUnitItem[])this.ductCache)[side];
    }
    
    @Override
    public boolean shouldRenderInPass(final int pass) {
        return pass == 0 && (!this.myItems.isEmpty() || !this.itemsToAdd.isEmpty() || this.centerLine > 0);
    }
    
    public RouteCache<DuctUnitItem, GridItem> getCache() {
        return this.getCache(true);
    }
    
    public RouteCache<DuctUnitItem, GridItem> getCache(final boolean urgent) {
        if (this.grid == null) {
            throw new IllegalStateException();
        }
        return urgent ? ((GridItem)this.grid).getRoutesFromOutput(this) : ((MultiBlockGridWithRoutes<DuctUnitItem, G>)this.grid).getRoutesFromOutputNonUrgent(this);
    }
    
    public void pulseLineDo(final int dir) {
        if (!this.isOpaque()) {
            final PacketTileInfo myPayload = this.newPacketTileInfo();
            myPayload.addByte((byte)5);
            myPayload.addByte(dir);
            PacketHandler.sendToAllAround((PacketBase)myPayload, (TileEntity)this.parent);
        }
    }
    
    public boolean isOpaque() {
        return false;
    }
    
    public void pulseLine(final byte dir) {
        this.pulseLineDo(1 << dir);
    }
    
    public void pulseLine(final byte dir1, final byte dir2) {
        this.pulseLineDo(1 << dir1 | 1 << dir2);
    }
    
    public void pulseLine() {
        this.pulseLineDo(63);
    }
    
    public int getDuctLength() {
        return DuctUnitItem._DUCT_LEN[this.getDuctType().type];
    }
    
    public int getPipeHalfLength() {
        return DuctUnitItem._DUCT_HALF_LEN[this.getDuctType().type];
    }
    
    public void stuffItem(final TravelingItem travelingItem) {
        final Attachment attachment = this.parent.getAttachment(travelingItem.direction);
        if (attachment instanceof IStuffable) {
            this.signalRepoll();
            ((IStuffable)attachment).stuffItem(travelingItem.stack);
        }
    }
    
    public boolean acceptingItems() {
        return true;
    }
    
    public void insertNewItem(final TravelingItem travelingItem) {
        ((GridItem)this.grid).poll(travelingItem);
        this.transferItem(travelingItem);
    }
    
    public void transferItem(final TravelingItem travelingItem) {
        this.itemsToAdd.add(travelingItem);
    }
    
    public void tickItems() {
        if (this.itemsToAdd.size() > 0) {
            this.myItems.addAll(this.itemsToAdd);
            this.itemsToAdd.clear();
            this.hasChanged = true;
        }
        if (this.myItems.size() > 0) {
            for (final TravelingItem item : this.myItems) {
                item.tickForward(this);
                if (((GridItem)this.grid).repoll) {
                    ((GridItem)this.grid).poll(item);
                }
            }
            if (this.itemsToRemove.size() > 0) {
                this.myItems.removeAll(this.itemsToRemove);
                this.itemsToRemove.clear();
                this.hasChanged = true;
            }
        }
        if (this.hasChanged) {
            this.sendTravelingItemsPacket();
            this.hasChanged = false;
        }
    }
    
    public ItemStack insertItem(final EnumFacing from, final ItemStack item, final boolean simulate) {
        final int side = from.ordinal();
        if (!this.isInput(side) && (!this.isOutput(side) || !this.parent.getConnectionType(side).allowTransfer)) {
            return item;
        }
        if (this.grid == null) {
            return item;
        }
        final RouteCache<DuctUnitItem, GridItem> routeCache = this.getCache(false);
        final TravelingItem routeForItem = ServoItem.findRouteForItem(ItemHelper.cloneStack(item, Math.min(DuctUnitItem.INSERT_SIZE, item.func_190916_E())), ServoItem.getRoutesWithDestinations(routeCache.outputRoutes).filter(t -> t.endPoint != this || t.getLastSide() != side).iterator(), this, side, ServoItem.range[0], (byte)1);
        if (routeForItem == null) {
            return item;
        }
        if (!simulate) {
            this.insertNewItem(routeForItem);
        }
        return ItemHelper.cloneStack(item, item.func_190916_E() - routeForItem.stack.func_190916_E());
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        super.readFromNBT(nbt);
        this.itemsToAdd.clear();
        this.myItems.clear();
        if (nbt.func_150297_b("TravellingItems", 9)) {
            final NBTTagList list = nbt.func_150295_c("TravellingItems", 10);
            for (int i = 0; i < list.func_74745_c(); ++i) {
                final NBTTagCompound compound = list.func_150305_b(i);
                final TravelingItem travelingItem = new TravelingItem(compound);
                if (!travelingItem.stack.func_190926_b()) {
                    this.myItems.add(travelingItem);
                }
            }
        }
        this.pathWeightType = nbt.func_74771_c("Weight");
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        super.writeToNBT(nbt);
        final NBTTagList items = new NBTTagList();
        for (final TravelingItem travelingItem : Iterables.concat((Iterable)this.itemsToAdd, (Iterable)this.myItems)) {
            final NBTTagCompound tag = new NBTTagCompound();
            travelingItem.toNBT(tag);
            items.func_74742_a((NBTBase)tag);
        }
        if (items.func_74745_c() > 0) {
            nbt.func_74782_a("TravellingItems", (NBTBase)items);
        }
        if (this.pathWeightType != 0) {
            nbt.func_74774_a("Weight", this.pathWeightType);
        }
        return nbt;
    }
    
    public void sendTravelingItemsPacket() {
        if (!this.getDuctType().opaque) {
            final PacketTileInfo myPayload = this.newPacketTileInfo();
            myPayload.addByte((byte)2);
            int loopStop = this.myItems.size();
            loopStop = Math.min(loopStop, 6);
            myPayload.addByte(loopStop);
            for (int i = 0; i < loopStop; ++i) {
                this.myItems.get(i).writePacket((PacketBase)myPayload);
            }
            PacketHandler.sendToAllAround((PacketBase)myPayload, (TileEntity)this.parent);
        }
    }
    
    @Override
    public void handleInfoPacket(final PacketBase payload, final boolean isServer, final EntityPlayer thePlayer) {
        final int b = payload.getByte();
        this.handlePacketType(payload, b);
    }
    
    public void handlePacketType(final PacketBase payload, final int b) {
        if (b == 5) {
            final int c = payload.getByte();
            for (int i = 0; i < 6; ++i) {
                if ((c & 1 << i) != 0x0) {
                    this.centerLineSub[i] = 10;
                }
            }
            this.centerLine = 10;
            if (!TickHandlerClient.tickBlocks.contains(this) && !TickHandlerClient.tickBlocksToAdd.contains(this)) {
                TickHandlerClient.tickBlocksToAdd.add(this);
            }
        }
        else if (b == 2) {
            this.myItems.clear();
            final byte n = payload.getByte();
            if (n > 0) {
                for (byte j = 0; j < n; ++j) {
                    this.myItems.add(TravelingItem.fromPacket(payload, this));
                }
                if (!TickHandlerClient.tickBlocks.contains(this) && !TickHandlerClient.tickBlocksToAdd.contains(this)) {
                    TickHandlerClient.tickBlocksToAdd.add(this);
                }
            }
        }
    }
    
    public void removeItem(final TravelingItem travelingItem, final boolean disappearing) {
        if (disappearing) {
            this.signalRepoll();
        }
        this.itemsToRemove.add(travelingItem);
    }
    
    @Override
    public void writeToTilePacket(final PacketBase payload) {
        payload.addByte(this.pathWeightType);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void handleTilePacket(final PacketBase payload) {
        this.pathWeightType = payload.getByte();
    }
    
    @Override
    public void onPlaced(final EntityLivingBase living, final ItemStack stack) {
        super.onPlaced(living, stack);
        if (stack.func_77942_o()) {
            final byte b = stack.func_77978_p().func_74771_c("DenseType");
            if (b == 1 || b == 2) {
                this.pathWeightType = b;
            }
        }
        this.ticksExisted = 10;
    }
    
    @Override
    public void dropAdditional(final ArrayList<ItemStack> ret) {
        for (final TravelingItem travelingItem : Iterables.concat((Iterable)this.myItems, (Iterable)this.itemsToAdd)) {
            ret.add(travelingItem.stack);
        }
        super.dropAdditional(ret);
    }
    
    @Override
    public ItemStack addNBTToItemStackDrop(final ItemStack drop) {
        if (this.pathWeightType != 0) {
            if (!drop.func_77942_o()) {
                drop.func_77982_d(new NBTTagCompound());
            }
            drop.func_77978_p().func_74774_a("DenseType", this.pathWeightType);
        }
        return drop;
    }
    
    public void tickItemsClient() {
        if (this.centerLine > 0) {
            --this.centerLine;
            for (int i = 0; i < 6; ++i) {
                if (this.centerLineSub[i] > 0) {
                    final int[] centerLineSub = this.centerLineSub;
                    final int n = i;
                    --centerLineSub[n];
                }
            }
        }
        if (this.itemsToAdd.size() > 0) {
            this.myItems.addAll(this.itemsToAdd);
            this.itemsToAdd.clear();
        }
        if (this.myItems.size() > 0) {
            for (final TravelingItem myItem : this.myItems) {
                myItem.tickClientForward(this);
            }
            if (this.itemsToRemove.size() > 0) {
                this.myItems.removeAll(this.itemsToRemove);
                this.itemsToRemove.clear();
            }
        }
        else if (this.centerLine == 0) {
            TickHandlerClient.tickBlocksToRemove.add(this);
        }
    }
    
    public int canRouteItem(final ItemStack anItem, final byte i) {
        if (this.grid == null) {
            return -1;
        }
        if (this.isOutput(i) && this.parent.getConnectionType(i).allowTransfer && this.itemPassesFiltering(i, anItem) && ((Cache[])this.tileCache)[i] != null) {
            final ItemStack curItem = anItem.func_77946_l();
            curItem.func_190920_e(Math.min(this.getMoveStackSize(i), curItem.func_190916_E()));
            if (curItem.func_190916_E() > 0) {
                int stackSizeLeft = this.simTransferI(i, curItem.func_77946_l());
                stackSizeLeft += anItem.func_190916_E() - curItem.func_190916_E();
                if (stackSizeLeft < anItem.func_190916_E()) {
                    this.internalSideCounter = this.tickInternalSideCounter(i + 1);
                    return stackSizeLeft;
                }
            }
        }
        return -1;
    }
    
    public int simTransferI(final int side, final ItemStack insertingItem) {
        if (this.grid == null) {
            return 0;
        }
        final Cache cache = ((Cache[])this.tileCache)[side];
        if (cache == null) {
            return 0;
        }
        try {
            final ItemStack itemStack = this.simTransfer(side, insertingItem);
            return itemStack.func_190926_b() ? 0 : itemStack.func_190916_E();
        }
        catch (final Exception err) {
            final IItemHandler handler = cache.getItemHandler(side ^ 0x1);
            final CrashReport crashReport = CrashHelper.makeDetailedCrashReport((Throwable)err, "Inserting", (Object)this, new Object[] { "Inserting Item", insertingItem, "Side", side, "Cache", handler, "Grid", this.grid });
            CrashHelper.addSurroundingDetails(crashReport, "ItemDuct", (TileEntity)this.parent);
            CrashHelper.addInventoryContents(crashReport, "Destination Inventory", handler);
            throw new ReportedException(crashReport);
        }
    }
    
    public ItemStack simTransfer(final int side, final ItemStack insertingItem) {
        final EnumFacing face = EnumFacing.field_82609_l[side];
        if (insertingItem.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        final Cache cache = ((Cache[])this.tileCache)[side];
        if (this.grid == null || cache == null) {
            return insertingItem;
        }
        final boolean routeItems = cache.filter.shouldIncRouteItems();
        final int maxStock = cache.filter.getMaxStock();
        final IItemHandler itemHandler = cache.getItemHandler(side ^ 0x1);
        if (!routeItems) {
            return simulateInsertItemStackIntoInventory(itemHandler, insertingItem, side ^ 0x1, maxStock);
        }
        final StackMap travelingItems = ((GridItem)this.grid).travelingItems.get(this.pos().func_177972_a(face));
        if (travelingItems == null || travelingItems.isEmpty()) {
            return simulateInsertItemStackIntoInventory(itemHandler, insertingItem, side ^ 0x1, maxStock);
        }
        if (travelingItems.size() == 1) {
            if (ItemHelper.itemsIdentical(insertingItem, travelingItems.getItems().next())) {
                insertingItem.func_190917_f(travelingItems.getItems().next().func_190916_E());
                return simulateInsertItemStackIntoInventory(itemHandler, insertingItem, side ^ 0x1, maxStock);
            }
        }
        else {
            int s = 0;
            for (final ItemStack travelingItem : travelingItems.getItems()) {
                if (!ItemHelper.itemsIdentical(insertingItem, travelingItem)) {
                    s = -1;
                    break;
                }
                s += travelingItem.func_190916_E();
            }
            if (s >= 0) {
                insertingItem.func_190917_f(s);
                return simulateInsertItemStackIntoInventory(itemHandler, insertingItem, side ^ 0x1, maxStock);
            }
        }
        final SimulatedInv simulatedInv = SimulatedInv.wrapHandler(itemHandler);
        final TObjectIntIterator<StackMap.ItemEntry> iterator = (TObjectIntIterator<StackMap.ItemEntry>)travelingItems.iterator();
        while (iterator.hasNext()) {
            iterator.advance();
            final StackMap.ItemEntry itemEntry = (StackMap.ItemEntry)iterator.key();
            if (itemEntry.side != side && cache.areEquivalentHandlers(itemHandler, itemEntry.side)) {
                continue;
            }
            if (!InventoryHelper.insertStackIntoInventory((IItemHandler)simulatedInv, itemEntry.toItemStack(iterator.value()), false).func_190926_b() && ItemHelper.itemsIdentical(insertingItem, itemEntry.toItemStack(iterator.value()))) {
                return insertingItem;
            }
        }
        return simulateInsertItemStackIntoInventory((IItemHandler)simulatedInv, insertingItem, side ^ 0x1, maxStock);
    }
    
    @Override
    public byte getStuffedSide() {
        for (byte i = 0; i < 6; ++i) {
            final Attachment attachment = this.parent.getAttachment(i);
            if (attachment instanceof IStuffable && ((IStuffable)attachment).canStuff()) {
                return i;
            }
        }
        for (byte i = 0; i < 6; ++i) {
            if (this.parent.getAttachment(i) instanceof IStuffable) {
                return i;
            }
        }
        throw new RuntimeException("IStuffable disappeared during calculation!");
    }
    
    @Override
    public boolean acceptingStuff() {
        for (byte i = 0; i < 6; ++i) {
            if (this.parent.getAttachment(i) instanceof IStuffable) {
                return ((IStuffable)this.parent.getAttachment(i)).canStuff();
            }
        }
        return false;
    }
    
    private boolean stuffed() {
        return false;
    }
    
    private boolean itemPassesFiltering(final byte i, final ItemStack anItem) {
        final Cache cache = ((Cache[])this.tileCache)[i];
        return cache == null || cache.filter == null || cache.filter.matchesFilter(anItem);
    }
    
    public int getMoveStackSize(final byte side) {
        return 64;
    }
    
    public int insertIntoInventory(final ItemStack stack, final int direction) {
        final Cache cache = ((Cache[])this.tileCache)[direction];
        if (cache == null) {
            return stack.func_190916_E();
        }
        if (!cache.filter.matchesFilter(stack)) {
            return stack.func_190916_E();
        }
        return this.insertIntoInventory_do(stack, direction);
    }
    
    public void signalRepoll() {
        if (this.grid != null) {
            ((GridItem)this.grid).shouldRepoll = true;
        }
    }
    
    public int insertIntoInventory_do(ItemStack stack, final int direction) {
        final Cache cache = ((Cache[])this.tileCache)[direction];
        final IItemHandler itemHandler = cache.getItemHandler(direction ^ 0x1);
        if (itemHandler == null) {
            return stack.func_190916_E();
        }
        this.signalRepoll();
        stack = insertItemStackIntoInventory(itemHandler, stack, direction ^ 0x1, cache.filter.getMaxStock());
        return stack.func_190926_b() ? 0 : stack.func_190916_E();
    }
    
    @Override
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY;
    }
    
    @Override
    public <CAP> CAP getCapability(final Capability<CAP> capability, final EnumFacing facing) {
        final Attachment attachment = this.parent.getAttachment(facing.ordinal());
        if (attachment instanceof ServoItem) {
            return (CAP)CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast((Object)attachment);
        }
        return (CAP)CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast((Object)new IItemHandler() {
            public int getSlots() {
                return 1;
            }
            
            @Nonnull
            public ItemStack getStackInSlot(final int slot) {
                return ItemStack.field_190927_a;
            }
            
            @Nonnull
            public ItemStack insertItem(final int slot, @Nonnull final ItemStack stack, final boolean simulate) {
                if (DuctUnitItem.searching || stack.func_190926_b()) {
                    return stack;
                }
                try {
                    DuctUnitItem.searching = true;
                    return DuctUnitItem.this.insertItem(facing, stack, simulate);
                }
                finally {
                    DuctUnitItem.searching = false;
                }
            }
            
            @Nonnull
            public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
                return ItemStack.field_190927_a;
            }
            
            public int getSlotLimit(final int slot) {
                return 64;
            }
        });
    }
    
    static {
        DuctUnitItem._DUCT_LEN = new int[] { 40, 10, 40, 10 };
        DuctUnitItem._DUCT_HALF_LEN = new int[] { DuctUnitItem._DUCT_LEN[0] / 2, DuctUnitItem._DUCT_LEN[1] / 2, DuctUnitItem._DUCT_LEN[2] / 2, DuctUnitItem._DUCT_LEN[3] / 2 };
        DuctUnitItem._DUCT_TICK_LEN = new float[] { 1.0f / DuctUnitItem._DUCT_LEN[0], 1.0f / DuctUnitItem._DUCT_LEN[1], 1.0f / DuctUnitItem._DUCT_LEN[2], 1.0f / DuctUnitItem._DUCT_LEN[3] };
        DuctUnitItem._SIDE_MODS = new float[4][6][3];
        DuctUnitItem.INSERT_SIZE = 16;
        DuctUnitItem.searching = false;
        for (int i = 0; i < 4; ++i) {
            final float j = DuctUnitItem._DUCT_TICK_LEN[i];
            DuctUnitItem._SIDE_MODS[i][0] = new float[] { 0.0f, -j, 0.0f };
            DuctUnitItem._SIDE_MODS[i][1] = new float[] { 0.0f, j, 0.0f };
            DuctUnitItem._SIDE_MODS[i][2] = new float[] { 0.0f, 0.0f, -j };
            DuctUnitItem._SIDE_MODS[i][3] = new float[] { 0.0f, 0.0f, j };
            DuctUnitItem._SIDE_MODS[i][4] = new float[] { -j, 0.0f, 0.0f };
            DuctUnitItem._SIDE_MODS[i][5] = new float[] { j, 0.0f, 0.0f };
        }
    }
    
    public static class Cache
    {
        @Nonnull
        public final TileEntity tile;
        @Nonnull
        public final IFilterItems filter;
        
        public Cache(@Nonnull final TileEntity tile, @Nullable final Attachment attachment) {
            this.tile = tile;
            if (attachment instanceof IFilterAttachment) {
                this.filter = ((IFilterAttachment)attachment).getItemFilter();
            }
            else {
                this.filter = IFilterItems.nullFilter;
            }
        }
        
        public IItemHandler getItemHandler(final int face) {
            return this.getItemHandler(EnumFacing.field_82609_l[face]);
        }
        
        public IItemHandler getItemHandler(final EnumFacing face) {
            if (InventoryHelper.hasItemHandlerCap(this.tile, face)) {
                final IItemHandler capability = InventoryHelper.getItemHandlerCap(this.tile, face);
                if (capability != null) {
                    return capability;
                }
            }
            return EmptyHandler.INSTANCE;
        }
        
        public boolean areEquivalentHandlers(@Nonnull final IItemHandler itemHandler, final int side) {
            final EnumFacing facing = EnumFacing.field_82609_l[side];
            return InventoryHelper.hasItemHandlerCap(this.tile, facing) && itemHandler.equals(InventoryHelper.getItemHandlerCap(this.tile, facing));
        }
    }
    
    public class TileInfoPackets
    {
        public static final byte GUI_BUTTON = 0;
        public static final byte STUFFED_UPDATE = 1;
        public static final byte TRAVELING_ITEMS = 2;
        public static final byte STUFFED_ITEMS = 3;
        public static final byte REQUEST_STUFFED_ITEMS = 4;
        public static final byte PULSE_LINE = 5;
        public static final byte ENDER_POWER = 6;
    }
}
