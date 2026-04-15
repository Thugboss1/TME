// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.block.tile;

import com.jaquadro.minecraft.storagedrawers.item.EnumUpgradeStorage;
import com.jaquadro.minecraft.storagedrawers.core.ModItems;
import com.jaquadro.minecraft.storagedrawers.capabilities.BasicDrawerAttributes;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import com.jaquadro.minecraft.storagedrawers.network.CountUpdateMessage;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import java.util.EnumSet;
import com.jaquadro.minecraft.storagedrawers.api.storage.attribute.LockAttribute;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawer;
import com.jaquadro.minecraft.storagedrawers.item.EnumUpgradeRedstone;
import com.jaquadro.minecraft.storagedrawers.api.security.ISecurityProvider;
import com.jaquadro.minecraft.storagedrawers.StorageDrawers;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawerAttributes;
import com.jaquadro.minecraft.chameleon.block.tiledata.TileDataShim;
import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.Capability;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawerAttributesModifiable;
import java.util.UUID;
import com.jaquadro.minecraft.storagedrawers.block.tile.tiledata.ControllerData;
import com.jaquadro.minecraft.storagedrawers.block.tile.tiledata.UpgradeData;
import com.jaquadro.minecraft.storagedrawers.block.tile.tiledata.MaterialData;
import com.jaquadro.minecraft.chameleon.block.tiledata.CustomNameData;
import net.minecraft.world.IWorldNameable;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawerGroup;
import com.jaquadro.minecraft.storagedrawers.api.storage.attribute.IProtectable;
import com.jaquadro.minecraft.storagedrawers.api.storage.attribute.ISealable;
import com.jaquadro.minecraft.chameleon.block.ChamTileEntity;

public abstract class TileEntityDrawers extends ChamTileEntity implements ISealable, IProtectable, IDrawerGroup, IWorldNameable
{
    private CustomNameData customNameData;
    private MaterialData materialData;
    private UpgradeData upgradeData;
    public final ControllerData controllerData;
    private int direction;
    private String material;
    private int drawerCapacity;
    private boolean taped;
    private UUID owner;
    private String securityKey;
    private IDrawerAttributesModifiable drawerAttributes;
    private long lastClickTime;
    private UUID lastClickUUID;
    @CapabilityInject(IDrawerGroup.class)
    public static Capability<IDrawerGroup> DRAWER_GROUP_CAPABILITY;
    
    protected TileEntityDrawers() {
        this.customNameData = new CustomNameData("storagedrawers.container.drawers");
        this.materialData = new MaterialData();
        this.upgradeData = new DrawerUpgradeData();
        this.controllerData = new ControllerData();
        this.drawerCapacity = 1;
        this.taped = false;
        this.drawerAttributes = new DrawerAttributes();
        this.upgradeData.setDrawerAttributes(this.drawerAttributes);
        this.injectPortableData((TileDataShim)this.customNameData);
        this.injectPortableData((TileDataShim)this.upgradeData);
        this.injectPortableData((TileDataShim)this.materialData);
        this.injectData((TileDataShim)this.controllerData);
    }
    
    public abstract IDrawerGroup getGroup();
    
    public IDrawerAttributes getDrawerAttributes() {
        return this.drawerAttributes;
    }
    
    public UpgradeData upgrades() {
        return this.upgradeData;
    }
    
    public MaterialData material() {
        return this.materialData;
    }
    
    public int getDirection() {
        return this.direction;
    }
    
    public void setDirection(final int direction) {
        this.direction = direction % 6;
    }
    
    public String getMaterial() {
        return this.material;
    }
    
    public String getMaterialOrDefault() {
        final String mat = this.getMaterial();
        return (mat != null) ? mat : "oak";
    }
    
    public void setMaterial(final String material) {
        this.material = material;
    }
    
    public int getDrawerCapacity() {
        return this.drawerCapacity;
    }
    
    public int getEffectiveDrawerCapacity() {
        if (this.upgradeData.hasOneStackUpgrade()) {
            return 1;
        }
        return this.getDrawerCapacity();
    }
    
    public UUID getOwner() {
        if (!StorageDrawers.config.cache.enablePersonalUpgrades) {
            return null;
        }
        return this.owner;
    }
    
    public boolean setOwner(final UUID owner) {
        if (!StorageDrawers.config.cache.enablePersonalUpgrades) {
            return false;
        }
        if ((this.owner != null && !this.owner.equals(owner)) || (owner != null && !owner.equals(this.owner))) {
            this.owner = owner;
            if (this.func_145831_w() != null && !this.func_145831_w().field_72995_K) {
                this.func_70296_d();
                this.markBlockForUpdate();
            }
        }
        return true;
    }
    
    public ISecurityProvider getSecurityProvider() {
        return StorageDrawers.securityRegistry.getProvider(this.securityKey);
    }
    
    public boolean setSecurityProvider(final ISecurityProvider provider) {
        if (!StorageDrawers.config.cache.enablePersonalUpgrades) {
            return false;
        }
        final String newKey = (provider == null) ? null : provider.getProviderID();
        if ((newKey != null && !newKey.equals(this.securityKey)) || (this.securityKey != null && !this.securityKey.equals(newKey))) {
            this.securityKey = newKey;
            if (this.func_145831_w() != null && !this.func_145831_w().field_72995_K) {
                this.func_70296_d();
                this.markBlockForUpdate();
            }
        }
        return true;
    }
    
    protected void onAttributeChanged() {
    }
    
    public boolean isSealed() {
        return StorageDrawers.config.cache.enableTape && this.taped;
    }
    
    public boolean setIsSealed(final boolean sealed) {
        if (!StorageDrawers.config.cache.enableTape) {
            return false;
        }
        if (this.taped != sealed) {
            this.taped = sealed;
            if (this.func_145831_w() != null && !this.func_145831_w().field_72995_K) {
                this.func_70296_d();
                this.markBlockForUpdate();
            }
        }
        return true;
    }
    
    public boolean isRedstone() {
        return StorageDrawers.config.cache.enableRedstoneUpgrades && this.upgradeData.getRedstoneType() != null;
    }
    
    public int getRedstoneLevel() {
        final EnumUpgradeRedstone type = this.upgradeData.getRedstoneType();
        if (type == null) {
            return 0;
        }
        switch (type) {
            case COMBINED: {
                return this.getCombinedRedstoneLevel();
            }
            case MAX: {
                return this.getMaxRedstoneLevel();
            }
            case MIN: {
                return this.getMinRedstoneLevel();
            }
            default: {
                return 0;
            }
        }
    }
    
    protected int getCombinedRedstoneLevel() {
        int active = 0;
        float fillRatio = 0.0f;
        for (int i = 0; i < this.getDrawerCount(); ++i) {
            final IDrawer drawer = this.getDrawer(i);
            if (drawer.isEnabled()) {
                if (drawer.getMaxCapacity() > 0) {
                    fillRatio += drawer.getStoredItemCount() / (float)drawer.getMaxCapacity();
                }
                ++active;
            }
        }
        if (active == 0) {
            return 0;
        }
        if (fillRatio == active) {
            return 15;
        }
        return (int)Math.ceil(fillRatio / active * 14.0f);
    }
    
    protected int getMinRedstoneLevel() {
        float minRatio = 2.0f;
        for (int i = 0; i < this.getDrawerCount(); ++i) {
            final IDrawer drawer = this.getDrawer(i);
            if (drawer.isEnabled()) {
                if (drawer.getMaxCapacity() > 0) {
                    minRatio = Math.min(minRatio, drawer.getStoredItemCount() / (float)drawer.getMaxCapacity());
                }
                else {
                    minRatio = 0.0f;
                }
            }
        }
        if (minRatio > 1.0f) {
            return 0;
        }
        if (minRatio == 1.0f) {
            return 15;
        }
        return (int)Math.ceil(minRatio * 14.0f);
    }
    
    protected int getMaxRedstoneLevel() {
        float maxRatio = 0.0f;
        for (int i = 0; i < this.getDrawerCount(); ++i) {
            final IDrawer drawer = this.getDrawer(i);
            if (drawer.isEnabled()) {
                if (drawer.getMaxCapacity() > 0) {
                    maxRatio = Math.max(maxRatio, drawer.getStoredItemCount() / (float)drawer.getMaxCapacity());
                }
            }
        }
        if (maxRatio == 1.0f) {
            return 15;
        }
        return (int)Math.ceil(maxRatio * 14.0f);
    }
    
    @Nonnull
    public ItemStack takeItemsFromSlot(final int slot, final int count) {
        final IDrawer drawer = this.getGroup().getDrawer(slot);
        if (!drawer.isEnabled() || drawer.isEmpty()) {
            return ItemStack.field_190927_a;
        }
        final ItemStack stack = drawer.getStoredItemPrototype().func_77946_l();
        stack.func_190920_e(Math.min(count, drawer.getStoredItemCount()));
        drawer.setStoredItemCount(drawer.getStoredItemCount() - stack.func_190916_E());
        if (this.isRedstone() && this.func_145831_w() != null) {
            this.func_145831_w().func_175685_c(this.func_174877_v(), this.func_145838_q(), false);
            this.func_145831_w().func_175685_c(this.func_174877_v().func_177977_b(), this.func_145838_q(), false);
        }
        return stack;
    }
    
    public int putItemsIntoSlot(final int slot, @Nonnull final ItemStack stack, final int count) {
        IDrawer drawer = this.getGroup().getDrawer(slot);
        if (!drawer.isEnabled()) {
            return 0;
        }
        if (!drawer.canItemBeStored(stack)) {
            return 0;
        }
        if (drawer.isEmpty()) {
            drawer = drawer.setStoredItem(stack);
        }
        int countAdded = Math.min(count, stack.func_190916_E());
        if (!this.drawerAttributes.isVoid()) {
            countAdded = Math.min(countAdded, drawer.getRemainingCapacity());
        }
        drawer.setStoredItemCount(drawer.getStoredItemCount() + countAdded);
        stack.func_190918_g(countAdded);
        return countAdded;
    }
    
    public int interactPutCurrentItemIntoSlot(final int slot, final EntityPlayer player) {
        final IDrawer drawer = this.getDrawer(slot);
        if (!drawer.isEnabled()) {
            return 0;
        }
        int count = 0;
        final ItemStack playerStack = player.field_71071_by.func_70448_g();
        if (!playerStack.func_190926_b()) {
            count = this.putItemsIntoSlot(slot, playerStack, playerStack.func_190916_E());
        }
        return count;
    }
    
    public int interactPutCurrentInventoryIntoSlot(final int slot, final EntityPlayer player) {
        final IDrawer drawer = this.getGroup().getDrawer(slot);
        if (!drawer.isEnabled()) {
            return 0;
        }
        int count = 0;
        if (!drawer.isEmpty()) {
            for (int i = 0, n = player.field_71071_by.func_70302_i_(); i < n; ++i) {
                final ItemStack subStack = player.field_71071_by.func_70301_a(i);
                if (!subStack.func_190926_b()) {
                    final int subCount = this.putItemsIntoSlot(slot, subStack, subStack.func_190916_E());
                    if (subCount > 0 && subStack.func_190916_E() == 0) {
                        player.field_71071_by.func_70299_a(i, ItemStack.field_190927_a);
                    }
                    count += subCount;
                }
            }
        }
        if (count > 0) {
            StorageDrawers.proxy.updatePlayerInventory(player);
        }
        return count;
    }
    
    public int interactPutItemsIntoSlot(final int slot, final EntityPlayer player) {
        int count;
        if (this.func_145831_w().func_82737_E() - this.lastClickTime < 10L && player.getPersistentID().equals(this.lastClickUUID)) {
            count = this.interactPutCurrentInventoryIntoSlot(slot, player);
        }
        else {
            count = this.interactPutCurrentItemIntoSlot(slot, player);
        }
        this.lastClickTime = this.func_145831_w().func_82737_E();
        this.lastClickUUID = player.getPersistentID();
        return count;
    }
    
    protected void readFromFixedNBT(final NBTTagCompound tag) {
        super.readFromFixedNBT(tag);
        this.setDirection(tag.func_74771_c("Dir"));
        this.taped = false;
        if (tag.func_74764_b("Tape")) {
            this.taped = tag.func_74767_n("Tape");
        }
    }
    
    protected NBTTagCompound writeToFixedNBT(NBTTagCompound tag) {
        tag = super.writeToFixedNBT(tag);
        tag.func_74774_a("Dir", (byte)this.direction);
        if (this.taped) {
            tag.func_74757_a("Tape", true);
        }
        return tag;
    }
    
    public void readFromPortableNBT(final NBTTagCompound tag) {
        super.readFromPortableNBT(tag);
        this.material = null;
        if (tag.func_74764_b("Mat")) {
            this.material = tag.func_74779_i("Mat");
        }
        this.drawerCapacity = tag.func_74762_e("Cap");
        this.drawerAttributes.setItemLocked(LockAttribute.LOCK_EMPTY, false);
        this.drawerAttributes.setItemLocked(LockAttribute.LOCK_POPULATED, false);
        if (tag.func_74764_b("Lock")) {
            final EnumSet<LockAttribute> attrs = LockAttribute.getEnumSet(tag.func_74771_c("Lock"));
            if (attrs != null) {
                this.drawerAttributes.setItemLocked(LockAttribute.LOCK_EMPTY, attrs.contains(LockAttribute.LOCK_EMPTY));
                this.drawerAttributes.setItemLocked(LockAttribute.LOCK_POPULATED, attrs.contains(LockAttribute.LOCK_POPULATED));
            }
        }
        this.drawerAttributes.setIsConcealed(false);
        if (tag.func_74764_b("Shr")) {
            this.drawerAttributes.setIsConcealed(tag.func_74767_n("Shr"));
        }
        this.drawerAttributes.setIsShowingQuantity(false);
        if (tag.func_74764_b("Qua")) {
            this.drawerAttributes.setIsShowingQuantity(tag.func_74767_n("Qua"));
        }
        this.owner = null;
        if (tag.func_74764_b("Own")) {
            this.owner = UUID.fromString(tag.func_74779_i("Own"));
        }
        this.securityKey = null;
        if (tag.func_74764_b("Sec")) {
            this.securityKey = tag.func_74779_i("Sec");
        }
    }
    
    public NBTTagCompound writeToPortableNBT(NBTTagCompound tag) {
        tag = super.writeToPortableNBT(tag);
        tag.func_74768_a("Cap", this.getDrawerCapacity());
        if (this.material != null) {
            tag.func_74778_a("Mat", this.material);
        }
        final EnumSet<LockAttribute> attrs = EnumSet.noneOf(LockAttribute.class);
        if (this.drawerAttributes.isItemLocked(LockAttribute.LOCK_EMPTY)) {
            attrs.add(LockAttribute.LOCK_EMPTY);
        }
        if (this.drawerAttributes.isItemLocked(LockAttribute.LOCK_POPULATED)) {
            attrs.add(LockAttribute.LOCK_POPULATED);
        }
        if (!attrs.isEmpty()) {
            tag.func_74774_a("Lock", (byte)LockAttribute.getBitfield(attrs));
        }
        if (this.drawerAttributes.isConcealed()) {
            tag.func_74757_a("Shr", true);
        }
        if (this.drawerAttributes.isShowingQuantity()) {
            tag.func_74757_a("Qua", true);
        }
        if (this.owner != null) {
            tag.func_74778_a("Own", this.owner.toString());
        }
        if (this.securityKey != null) {
            tag.func_74778_a("Sec", this.securityKey);
        }
        return tag;
    }
    
    public void func_70296_d() {
        if (this.isRedstone() && this.func_145831_w() != null) {
            this.func_145831_w().func_175685_c(this.func_174877_v(), this.func_145838_q(), false);
            this.func_145831_w().func_175685_c(this.func_174877_v().func_177977_b(), this.func_145838_q(), false);
        }
        super.func_70296_d();
    }
    
    protected void syncClientCount(final int slot, final int count) {
        if (this.func_145831_w() != null && this.func_145831_w().field_72995_K) {
            return;
        }
        final NetworkRegistry.TargetPoint point = new NetworkRegistry.TargetPoint(this.func_145831_w().field_73011_w.getDimension(), (double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p(), 500.0);
        StorageDrawers.network.sendToAllAround((IMessage)new CountUpdateMessage(this.func_174877_v(), slot, count), point);
    }
    
    @SideOnly(Side.CLIENT)
    public void clientUpdateCount(final int slot, final int count) {
        if (!this.func_145831_w().field_72995_K) {
            return;
        }
        Minecraft.func_71410_x().func_152344_a(() -> this.clientUpdateCountAsync(slot, count));
    }
    
    @SideOnly(Side.CLIENT)
    private void clientUpdateCountAsync(final int slot, final int count) {
        final IDrawer drawer = this.getDrawer(slot);
        if (drawer.isEnabled() && drawer.getStoredItemCount() != count) {
            drawer.setStoredItemCount(count);
        }
    }
    
    public boolean dataPacketRequiresRenderUpdate() {
        return true;
    }
    
    public boolean shouldRefresh(final World world, final BlockPos pos, final IBlockState oldState, final IBlockState newSate) {
        return oldState.func_177230_c() != newSate.func_177230_c();
    }
    
    @Deprecated
    public int getDrawerCount() {
        return this.getGroup().getDrawerCount();
    }
    
    @Nonnull
    @Deprecated
    public IDrawer getDrawer(final int slot) {
        return this.getGroup().getDrawer(slot);
    }
    
    @Nonnull
    @Deprecated
    public int[] getAccessibleDrawerSlots() {
        return this.getGroup().getAccessibleDrawerSlots();
    }
    
    public String func_70005_c_() {
        return this.customNameData.func_70005_c_();
    }
    
    public boolean func_145818_k_() {
        return this.customNameData.func_145818_k_();
    }
    
    public ITextComponent func_145748_c_() {
        return this.customNameData.func_145748_c_();
    }
    
    public void setInventoryName(final String name) {
        this.customNameData.setName(name);
    }
    
    public <T> T getCapability(@Nonnull final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == TileEntityDrawers.DRAWER_GROUP_CAPABILITY) {
            return (T)this.getGroup();
        }
        if (this.getGroup().hasCapability(capability, facing)) {
            return this.getGroup().getCapability(capability, facing);
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == TileEntityDrawers.DRAWER_GROUP_CAPABILITY || this.getGroup().hasCapability(capability, facing) || super.hasCapability((Capability)capability, facing);
    }
    
    static {
        TileEntityDrawers.DRAWER_GROUP_CAPABILITY = null;
    }
    
    private class DrawerAttributes extends BasicDrawerAttributes
    {
        @Override
        protected void onAttributeChanged() {
            TileEntityDrawers.this.onAttributeChanged();
            if (TileEntityDrawers.this.func_145831_w() != null && !TileEntityDrawers.this.func_145831_w().field_72995_K) {
                TileEntityDrawers.this.func_70296_d();
                TileEntityDrawers.this.markBlockForUpdate();
            }
        }
    }
    
    private class DrawerUpgradeData extends UpgradeData
    {
        DrawerUpgradeData() {
            super(7);
        }
        
        @Override
        public boolean canAddUpgrade(@Nonnull final ItemStack upgrade) {
            if (!super.canAddUpgrade(upgrade)) {
                return false;
            }
            if (upgrade.func_77973_b() == ModItems.upgradeOneStack) {
                final int lostStackCapacity = TileEntityDrawers.this.upgradeData.getStorageMultiplier() * (TileEntityDrawers.this.getEffectiveDrawerCapacity() - 1);
                if (!this.stackCapacityCheck(lostStackCapacity)) {
                    return false;
                }
            }
            return true;
        }
        
        @Override
        public boolean canRemoveUpgrade(final int slot) {
            if (!super.canRemoveUpgrade(slot)) {
                return false;
            }
            final ItemStack upgrade = this.getUpgrade(slot);
            if (upgrade.func_77973_b() == ModItems.upgradeStorage) {
                final int storageLevel = EnumUpgradeStorage.byMetadata(upgrade.func_77960_j()).getLevel();
                int storageMult = StorageDrawers.config.getStorageUpgradeMultiplier(storageLevel);
                final int effectiveStorageMult = TileEntityDrawers.this.upgradeData.getStorageMultiplier();
                if (effectiveStorageMult == storageMult) {
                    --storageMult;
                }
                final int addedStackCapacity = storageMult * TileEntityDrawers.this.getEffectiveDrawerCapacity();
                if (!this.stackCapacityCheck(addedStackCapacity)) {
                    return false;
                }
            }
            return true;
        }
        
        @Override
        protected void onUpgradeChanged(final ItemStack oldUpgrade, final ItemStack newUpgrade) {
            if (TileEntityDrawers.this.func_145831_w() != null && !TileEntityDrawers.this.func_145831_w().field_72995_K) {
                TileEntityDrawers.this.func_70296_d();
                TileEntityDrawers.this.markBlockForUpdate();
            }
        }
        
        private boolean stackCapacityCheck(final int stackCapacity) {
            for (int i = 0; i < TileEntityDrawers.this.getDrawerCount(); ++i) {
                final IDrawer drawer = TileEntityDrawers.this.getDrawer(i);
                if (drawer.isEnabled()) {
                    if (!drawer.isEmpty()) {
                        final int addedItemCapacity = stackCapacity * drawer.getStoredItemStackSize();
                        if (drawer.getMaxCapacity() - addedItemCapacity < drawer.getStoredItemCount()) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }
    }
}
