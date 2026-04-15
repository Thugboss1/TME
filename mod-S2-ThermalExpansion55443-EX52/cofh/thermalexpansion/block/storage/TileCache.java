// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.block.storage;

import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTBase;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import cofh.core.util.helpers.StringHelper;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.ITextComponent;
import java.util.List;
import cofh.thermalexpansion.init.TETextures;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import cofh.core.util.helpers.BlockHelper;
import net.minecraftforge.fml.relauncher.SideOnly;
import cofh.core.network.PacketBase;
import net.minecraft.nbt.NBTTagCompound;
import cofh.thermalexpansion.gui.container.storage.ContainerCache;
import net.minecraft.tileentity.TileEntity;
import cofh.thermalexpansion.gui.client.storage.GuiCache;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.core.util.helpers.ItemHelper;
import net.minecraftforge.fml.relauncher.Side;
import cofh.core.util.helpers.MathHelper;
import cofh.api.item.IUpgradeItem;
import cofh.core.util.helpers.AugmentHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.player.EntityPlayer;
import cofh.thermalexpansion.ThermalExpansion;
import net.minecraftforge.fml.common.registry.GameRegistry;
import cofh.api.tileentity.IInventoryRetainer;
import cofh.api.tileentity.ITileInfo;
import cofh.core.render.ISidedTexture;
import cofh.api.tileentity.IReconfigurableFacing;
import cofh.core.block.TileAugmentableSecure;

public class TileCache extends TileAugmentableSecure implements IReconfigurableFacing, ISidedTexture, ITileInfo, IInventoryRetainer
{
    public static final int CAPACITY_BASE = 20000;
    public static final int[] CAPACITY;
    private int compareTracker;
    private int meterTracker;
    byte facing;
    public short enchantHolding;
    boolean lock;
    private CacheItemHandler handler;
    
    public static void initialize() {
        GameRegistry.registerTileEntity((Class)TileCache.class, "thermalexpansion:storage_cache");
        config();
    }
    
    public static void config() {
        final String category = "Storage.Cache";
        String comment = "If TRUE, Caches are enabled.";
        BlockCache.enable = ThermalExpansion.CONFIG.get(category, "Enable", BlockCache.enable, comment);
        comment = "If TRUE, Caches may be turned into Creative versions using a Creative Conversion Kit.";
        BlockCache.enableCreative = ThermalExpansion.CONFIG.get(category, "Creative", BlockCache.enableCreative, comment);
        comment = "If TRUE, 'Classic' Crafting is enabled - Non-Creative Upgrade Kits WILL NOT WORK in a Crafting Grid.";
        BlockCache.enableClassicRecipes = ThermalExpansion.CONFIG.get(category, "ClassicCrafting", BlockCache.enableClassicRecipes, comment);
        comment = "If TRUE, Caches can be upgraded in a Crafting Grid using Kits. If Classic Crafting is enabled, only the Creative Conversion Kit may be used in this fashion.";
        BlockCache.enableUpgradeKitCrafting = ThermalExpansion.CONFIG.get(category, "UpgradeKitCrafting", BlockCache.enableUpgradeKitCrafting, comment);
        int capacity = 20000;
        comment = "Adjust this value to change the amount of Items stored by a Basic Cache. This base value will scale with block level.";
        capacity = ThermalExpansion.CONFIG.getConfiguration().getInt("BaseCapacity", category, capacity, 500, 500000, comment);
        for (int i = 0; i < TileCache.CAPACITY.length; ++i) {
            final int[] capacity2 = TileCache.CAPACITY;
            final int n = i;
            capacity2[n] *= capacity;
        }
    }
    
    public TileCache() {
        this.facing = 3;
        this.lock = false;
        this.handler = new CacheItemHandler(this, getMaxCapacity(0, 0));
    }
    
    protected Object getMod() {
        return ThermalExpansion.instance;
    }
    
    protected String getModVersion() {
        return "5.5.4";
    }
    
    protected String getTileName() {
        return "tile.thermalexpansion.storage.cache.name";
    }
    
    public boolean onWrench(final EntityPlayer player, final EnumFacing side) {
        return this.rotateBlock();
    }
    
    public int getComparatorInputOverride() {
        return this.compareTracker;
    }
    
    public boolean enableSecurity() {
        return BlockCache.enableSecurity;
    }
    
    public boolean canUpgrade(final ItemStack upgrade) {
        if (!AugmentHelper.isUpgradeItem(upgrade)) {
            return false;
        }
        final IUpgradeItem.UpgradeType uType = ((IUpgradeItem)upgrade.func_77973_b()).getUpgradeType(upgrade);
        final int uLevel = ((IUpgradeItem)upgrade.func_77973_b()).getUpgradeLevel(upgrade);
        switch (uType) {
            case INCREMENTAL: {
                if (uLevel == this.level + 1) {
                    return !BlockCache.enableClassicRecipes;
                }
                break;
            }
            case FULL: {
                if (uLevel > this.level) {
                    return !BlockCache.enableClassicRecipes;
                }
                break;
            }
            case CREATIVE: {
                return !this.isCreative && BlockCache.enableCreative;
            }
        }
        return false;
    }
    
    protected boolean setLevel(final int level) {
        final int curLevel = this.level;
        if (super.setLevel(level)) {
            this.handler.setCapacity(getMaxCapacity(level, this.enchantHolding));
            return true;
        }
        return false;
    }
    
    protected int getNumAugmentSlots(final int level) {
        return 0;
    }
    
    public static int getMaxCapacity(final int level, final int enchant) {
        return (int)Math.max(TileCache.CAPACITY[MathHelper.clamp(level, 0, 4)] + TileCache.CAPACITY[MathHelper.clamp(level, 0, 4)] * (double)enchant / 2.0, 0.0);
    }
    
    public CacheItemHandler getHandler() {
        return this.handler;
    }
    
    public ItemStack getStoredInstance() {
        return this.handler.storedInstance;
    }
    
    protected void updateTrackers() {
        int curScale = (this.getStoredCount() > 0) ? (1 + this.getScaledItemsStored(14)) : 0;
        if (this.compareTracker != curScale) {
            this.compareTracker = curScale;
            this.callNeighborTileChange();
        }
        curScale = ((this.getStoredCount() > 0) ? (1 + Math.min(this.getScaledItemsStored(8), 7)) : 0);
        if (this.meterTracker != curScale) {
            this.meterTracker = curScale;
            this.sendTilePacket(Side.CLIENT);
        }
    }
    
    public void setLocked(boolean lock) {
        if (this.getStoredInstance().func_190926_b()) {
            lock = false;
        }
        this.lock = lock;
        this.handler.setLocked(lock);
        this.sendTilePacket(Side.CLIENT);
    }
    
    public boolean isLocked() {
        return this.lock;
    }
    
    public int getScaledItemsStored(final int scale) {
        return MathHelper.round((double)(this.getStoredCount() * (long)scale / this.handler.getCapacity()));
    }
    
    public int getStoredCount() {
        return this.handler.storedStack.func_190916_E();
    }
    
    public ItemStack insertItem(final ItemStack stack, final boolean simulate) {
        if (this.isCreative) {
            this.handler.setItem(ItemHelper.cloneStack(stack, this.handler.getSlotLimit(0)));
            return stack;
        }
        return this.handler.insertItem(0, stack, simulate);
    }
    
    public ItemStack extractItem(final int maxExtract, final boolean simulate) {
        return this.handler.extractItem(0, maxExtract, this.isCreative || simulate);
    }
    
    public Object getConfigGuiClient(final InventoryPlayer inventory) {
        return new GuiCache(inventory, (TileEntity)this);
    }
    
    public Object getConfigGuiServer(final InventoryPlayer inventory) {
        return new ContainerCache(inventory, (TileEntity)this);
    }
    
    public boolean hasConfigGui() {
        return false;
    }
    
    public void toggleLock() {
        this.lock = !this.lock;
    }
    
    public void func_145839_a(final NBTTagCompound nbt) {
        this.enchantHolding = nbt.func_74765_d("EncHolding");
        super.func_145839_a(nbt);
        this.facing = nbt.func_74771_c("Facing");
        this.handler.readFromNBT(nbt);
        this.lock = this.handler.isLocked();
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        nbt.func_74777_a("EncHolding", this.enchantHolding);
        nbt.func_74774_a("Facing", this.facing);
        this.handler.writeToNBT(nbt);
        return nbt;
    }
    
    public PacketBase getModePacket() {
        final PacketBase payload = super.getModePacket();
        payload.addBool(this.lock);
        return payload;
    }
    
    protected void handleModePacket(final PacketBase payload) {
        super.handleModePacket(payload);
        this.setLocked(payload.getBool());
    }
    
    public PacketBase getGuiPacket() {
        final PacketBase payload = super.getGuiPacket();
        payload.addBool(this.lock);
        payload.addInt(this.handler.getCapacity());
        return payload;
    }
    
    public PacketBase getTilePacket() {
        final PacketBase payload = super.getTilePacket();
        payload.addShort(this.enchantHolding);
        payload.addByte(this.facing);
        payload.addBool(this.lock);
        payload.addItemStack(ItemHelper.cloneStack(this.getStoredInstance()));
        payload.addInt(this.handler.getCount());
        payload.addInt(this.handler.getCapacity());
        return payload;
    }
    
    protected void handleGuiPacket(final PacketBase payload) {
        super.handleGuiPacket(payload);
        this.lock = payload.getBool();
        this.handler.setCapacity(payload.getInt());
    }
    
    @SideOnly(Side.CLIENT)
    public void handleTilePacket(final PacketBase payload) {
        super.handleTilePacket(payload);
        this.enchantHolding = payload.getShort();
        this.facing = payload.getByte();
        this.lock = payload.getBool();
        this.handler.setItem(payload.getItemStack(), payload.getInt());
        this.handler.setCapacity(payload.getInt());
        this.callBlockUpdate();
    }
    
    public final int getFacing() {
        return this.facing;
    }
    
    public boolean allowYAxisFacing() {
        return false;
    }
    
    public boolean rotateBlock() {
        this.facing = BlockHelper.SIDE_LEFT[this.facing];
        this.markChunkDirty();
        this.sendTilePacket(Side.CLIENT);
        return true;
    }
    
    public boolean setFacing(final int side, final boolean alternate) {
        if (side < 2 || side > 5) {
            return false;
        }
        this.facing = (byte)side;
        this.markChunkDirty();
        this.sendTilePacket(Side.CLIENT);
        return true;
    }
    
    public int getNumPasses() {
        return 2;
    }
    
    @SideOnly(Side.CLIENT)
    public TextureAtlasSprite getTexture(final int side, final int pass) {
        if (pass == 0) {
            if (side == 0) {
                return this.isCreative ? TETextures.CACHE_BOTTOM_C : TETextures.CACHE_BOTTOM[this.level];
            }
            if (side == 1) {
                return this.isCreative ? TETextures.CACHE_TOP_C : TETextures.CACHE_TOP[this.level];
            }
            return (side != this.facing) ? (this.isCreative ? TETextures.CACHE_SIDE_C : TETextures.CACHE_SIDE[this.level]) : (this.isCreative ? TETextures.CACHE_FACE_C : TETextures.CACHE_FACE[this.level]);
        }
        else {
            if (side < 6) {
                return (side != this.facing) ? TETextures.CONFIG_NONE : (this.isCreative ? TETextures.CACHE_METER_C : TETextures.CACHE_METER[MathHelper.clamp((this.getStoredCount() > 0) ? (1 + this.getScaledItemsStored(8)) : 0, 0, 8)]);
            }
            return this.isCreative ? TETextures.CACHE_SIDE_C : TETextures.CACHE_SIDE[this.level];
        }
    }
    
    public void getTileInfo(final List<ITextComponent> info, final EnumFacing side, final EntityPlayer player, final boolean debug) {
        if (debug) {
            return;
        }
        if (!this.getStoredInstance().func_190926_b()) {
            info.add(new TextComponentTranslation("info.cofh.item", new Object[0]).func_150258_a(": " + StringHelper.getItemName(this.getStoredInstance())));
            info.add(new TextComponentTranslation("info.cofh.amount", new Object[0]).func_150258_a(": " + StringHelper.formatNumber((long)this.getStoredCount()) + "/" + StringHelper.formatNumber((long)this.handler.capacity)));
            info.add((ITextComponent)new TextComponentTranslation(this.lock ? "info.cofh.locked" : "info.cofh.unlocked", new Object[0]));
        }
        else {
            info.add(new TextComponentTranslation("info.cofh.item", new Object[0]).func_150258_a(": ").func_150257_a((ITextComponent)new TextComponentTranslation("info.cofh.empty", new Object[0])));
        }
    }
    
    public boolean retainInventory() {
        return true;
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing from) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || super.hasCapability((Capability)capability, from);
    }
    
    @Nullable
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return (T)this.handler;
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    static {
        CAPACITY = new int[] { 1, 4, 9, 16, 25 };
    }
    
    public static class CacheItemHandler implements IItemHandler
    {
        protected TileCache tile;
        protected ItemStack storedInstance;
        protected ItemStack storedStack;
        protected int capacity;
        protected boolean locked;
        
        CacheItemHandler(final TileCache tile, final int capacity) {
            this(tile, ItemStack.field_190927_a, capacity);
        }
        
        CacheItemHandler(final TileCache tile, final ItemStack stack, final int capacity) {
            this.storedInstance = ItemStack.field_190927_a;
            this.storedStack = ItemStack.field_190927_a;
            this.tile = tile;
            this.setItem(stack);
            this.capacity = capacity;
        }
        
        public CacheItemHandler readFromNBT(final NBTTagCompound nbt) {
            this.locked = false;
            if (nbt.func_74764_b("Item")) {
                final ItemStack stack = new ItemStack(nbt.func_74775_l("Item"));
                this.storedInstance = ItemHelper.cloneStack(stack, 1);
                final int storedCount = nbt.func_74762_e("StoredCount");
                this.storedStack = ItemHelper.cloneStack(stack, storedCount);
                this.locked = nbt.func_74767_n("Lock");
            }
            return this;
        }
        
        public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
            nbt.func_74782_a("Item", (NBTBase)this.storedInstance.func_77955_b(new NBTTagCompound()));
            nbt.func_74768_a("StoredCount", this.storedStack.func_190916_E());
            nbt.func_74757_a("Lock", this.locked);
            return nbt;
        }
        
        public void setLocked(final boolean lock) {
            if (lock) {
                this.setLocked();
            }
            else {
                this.clearLocked();
            }
        }
        
        public void setLocked() {
            if (this.locked || this.storedInstance.func_190926_b()) {
                return;
            }
            this.locked = true;
        }
        
        public void clearLocked() {
            this.locked = false;
            if (this.storedStack.func_190926_b()) {
                this.setItem(ItemStack.field_190927_a);
            }
        }
        
        public void setItem(final ItemStack stack, final int count) {
            this.storedInstance = ItemHelper.cloneStack(stack, 1);
            this.storedStack = ItemHelper.cloneStack(stack, count);
        }
        
        public void setItem(final ItemStack stack) {
            final ItemStack curInstance = this.storedInstance.func_77946_l();
            this.storedInstance = ItemHelper.cloneStack(stack, 1);
            this.storedStack = stack;
            if (this.tile.field_145850_b != null) {
                this.tile.updateTrackers();
                if (!ItemHelper.itemsIdentical(curInstance, this.storedInstance)) {
                    this.tile.markChunkDirty();
                }
            }
        }
        
        public void setCapacity(final int capacity) {
            this.capacity = capacity;
        }
        
        public boolean isLocked() {
            return this.locked;
        }
        
        public int getCapacity() {
            return this.capacity;
        }
        
        public int getCount() {
            return this.storedStack.func_190916_E();
        }
        
        public int getSpace() {
            final int ret = this.capacity - this.storedStack.func_190916_E();
            return (ret < 0) ? 0 : ret;
        }
        
        public int getSlots() {
            return 1;
        }
        
        @Nonnull
        public ItemStack getStackInSlot(final int slot) {
            return this.storedStack;
        }
        
        @Nonnull
        public ItemStack insertItem(final int slot, @Nonnull final ItemStack stack, final boolean simulate) {
            if (stack.func_190926_b()) {
                return stack;
            }
            int toInsert = stack.func_190916_E();
            if (this.getSpace() < toInsert) {
                toInsert = this.getSpace();
            }
            final ItemStack ret = ItemHelper.cloneStack(stack, stack.func_190916_E() - toInsert);
            if (this.storedInstance.func_190926_b()) {
                if (!simulate) {
                    this.setItem(ItemHelper.cloneStack(stack, toInsert));
                }
                return ret;
            }
            if (!ItemHelper.itemsIdentical(stack, this.storedInstance)) {
                return stack;
            }
            if (!simulate) {
                this.storedStack.func_190917_f(toInsert);
                this.tile.updateTrackers();
                this.tile.markChunkDirty();
            }
            return ret;
        }
        
        @Nonnull
        public ItemStack extractItem(final int slot, final int amount, boolean simulate) {
            if (this.storedStack.func_190926_b()) {
                return ItemStack.field_190927_a;
            }
            int toExtract = Math.min(amount, this.storedStack.func_77976_d());
            if (this.storedStack.func_190916_E() < toExtract) {
                toExtract = this.storedStack.func_190916_E();
            }
            final ItemStack ret = ItemHelper.cloneStack(this.storedStack, toExtract);
            simulate |= this.tile.isCreative;
            if (!simulate) {
                this.storedStack.func_190918_g(toExtract);
                if (this.storedStack.func_190926_b() && !this.locked) {
                    this.setItem(ItemStack.field_190927_a);
                    this.tile.sendTilePacket(Side.CLIENT);
                }
                this.tile.updateTrackers();
                this.tile.markChunkDirty();
            }
            return ret;
        }
        
        public int getSlotLimit(final int slot) {
            return this.capacity;
        }
    }
}
