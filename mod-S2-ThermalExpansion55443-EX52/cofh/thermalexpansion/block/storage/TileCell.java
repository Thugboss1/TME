// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.block.storage;

import net.minecraftforge.energy.IEnergyStorage;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import cofh.thermalexpansion.init.TETextures;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import cofh.core.init.CoreProps;
import net.minecraftforge.fml.relauncher.SideOnly;
import cofh.core.network.PacketBase;
import cofh.core.gui.container.ContainerTileAugmentable;
import cofh.thermalexpansion.gui.client.storage.GuiCell;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.tileentity.TileEntity;
import cofh.core.util.helpers.EnergyHelper;
import net.minecraft.util.EnumFacing;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import cofh.api.item.IUpgradeItem;
import cofh.core.util.helpers.AugmentHelper;
import net.minecraft.item.ItemStack;
import cofh.core.util.helpers.MathHelper;
import cofh.thermalexpansion.init.TEProps;
import cofh.redstoneflux.impl.EnergyStorage;
import cofh.thermalexpansion.ThermalExpansion;
import net.minecraftforge.fml.common.registry.GameRegistry;
import cofh.redstoneflux.api.IEnergyProvider;
import net.minecraft.util.ITickable;
import cofh.core.block.TilePowered;

public class TileCell extends TilePowered implements ITickable, IEnergyProvider
{
    public static final int CAPACITY_BASE = 2000000;
    public static final int XFER_BASE = 1000;
    public static final int[] XFER_SCALE;
    public static final int[] CAPACITY;
    public static final byte[] DEFAULT_SIDES;
    public static final byte[] CREATIVE_SIDES;
    public static final int[] RECV;
    public static final int[] SEND;
    private int compareTracker;
    private int meterTracker;
    private int outputTracker;
    public short enchantHolding;
    public int amountRecv;
    public int amountSend;
    
    public static void initialize() {
        GameRegistry.registerTileEntity((Class)TileCell.class, "thermalexpansion:storage_cell");
        config();
    }
    
    public static void config() {
        final String category = "Storage.Cell";
        String comment = "If TRUE, Energy Cells are enabled.";
        BlockCell.enable = ThermalExpansion.CONFIG.get(category, "Enable", BlockCell.enable, comment);
        comment = "If TRUE, Energy Cells may be turned into Creative versions using a Creative Conversion Kit.";
        BlockCell.enableCreative = ThermalExpansion.CONFIG.get(category, "Creative", BlockCell.enableCreative, comment);
        comment = "If TRUE, Energy Cells are securable.";
        BlockCell.enableSecurity = ThermalExpansion.CONFIG.get(category, "Securable", BlockCell.enableSecurity, comment);
        comment = "If TRUE, 'Classic' Crafting is enabled - Non-Creative Upgrade Kits WILL NOT WORK in a Crafting Grid.";
        BlockCell.enableClassicRecipes = ThermalExpansion.CONFIG.get(category, "ClassicCrafting", BlockCell.enableClassicRecipes, comment);
        comment = "If TRUE, Energy Cells can be upgraded in a Crafting Grid using Kits. If Classic Crafting is enabled, only the Creative Conversion Kit may be used in this fashion.";
        BlockCell.enableUpgradeKitCrafting = ThermalExpansion.CONFIG.get(category, "UpgradeKitCrafting", BlockCell.enableUpgradeKitCrafting, comment);
        int capacity = 2000000;
        comment = "Adjust this value to change the amount of Energy (in RF) stored by a Basic Cell. This base value will scale with block level.";
        capacity = ThermalExpansion.CONFIG.getConfiguration().getInt("BaseCapacity", category, capacity, 50000, capacity * 10, comment);
        int recv = 1000;
        comment = "Adjust this value to change the amount of Energy (in RF/t) that can be received by a Basic Cell. This base value will scale with block level.";
        recv = ThermalExpansion.CONFIG.getConfiguration().getInt("BaseReceive", category, recv, recv / 10, recv * 10, comment);
        int send = 1000;
        comment = "Adjust this value to change the amount of Energy (in RF/t) that can be sent by a Basic Cell. This base value will scale with block level.";
        send = ThermalExpansion.CONFIG.getConfiguration().getInt("BaseSend", category, send, send / 10, send * 10, comment);
        for (int i = 0; i < TileCell.CAPACITY.length; ++i) {
            final int[] capacity2 = TileCell.CAPACITY;
            final int n = i;
            capacity2[n] *= capacity;
            final int[] recv2 = TileCell.RECV;
            final int n2 = i;
            recv2[n2] *= recv;
            final int[] send2 = TileCell.SEND;
            final int n3 = i;
            send2[n3] *= send;
        }
    }
    
    public TileCell() {
        this.energyStorage = new EnergyStorage(getMaxCapacity(0, 0));
        this.setDefaultSides();
        this.enableAutoOutput = true;
    }
    
    protected Object getMod() {
        return ThermalExpansion.instance;
    }
    
    protected String getModVersion() {
        return "5.5.4";
    }
    
    protected String getTileName() {
        return "tile.thermalexpansion.storage.cell.name";
    }
    
    protected int getLevelRSControl() {
        return TEProps.levelRedstoneControl;
    }
    
    public int getComparatorInputOverride() {
        return this.compareTracker;
    }
    
    public int getLightValue() {
        return MathHelper.clamp((this.energyStorage.getEnergyStored() > 0) ? (1 + this.getScaledEnergyStored(8)) : 0, 0, 8);
    }
    
    public byte[] getDefaultSides() {
        return TileCell.DEFAULT_SIDES.clone();
    }
    
    public boolean enableSecurity() {
        return BlockCell.enableSecurity;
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
                    return !BlockCell.enableClassicRecipes;
                }
                break;
            }
            case FULL: {
                if (uLevel > this.level) {
                    return !BlockCell.enableClassicRecipes;
                }
                break;
            }
            case CREATIVE: {
                return !this.isCreative && BlockCell.enableCreative;
            }
        }
        return false;
    }
    
    public boolean installUpgrade(final ItemStack upgrade) {
        final boolean isCreative = this.isCreative;
        final boolean installUpgrade = super.installUpgrade(upgrade);
        if (installUpgrade && !isCreative && this.isCreative) {
            for (int i = 0; i < 6; ++i) {
                this.sideCache[i] = 2;
            }
            this.sendTilePacket(Side.CLIENT);
            this.callNeighborTileChange();
        }
        return installUpgrade;
    }
    
    protected boolean setLevel(final int level) {
        final int curLevel = this.level;
        if (super.setLevel(level)) {
            this.energyStorage.setCapacity(getMaxCapacity(level, this.enchantHolding));
            this.amountRecv = this.amountRecv * TileCell.XFER_SCALE[level] / TileCell.XFER_SCALE[curLevel];
            this.amountSend = this.amountSend * TileCell.XFER_SCALE[level] / TileCell.XFER_SCALE[curLevel];
            if (this.isCreative) {
                this.energyStorage.setEnergyStored(this.energyStorage.getMaxEnergyStored());
            }
            if (this.field_145850_b != null) {
                this.updateTrackers();
            }
            return true;
        }
        return false;
    }
    
    protected boolean readPortableTagInternal(final EntityPlayer player, final NBTTagCompound tag) {
        this.amountRecv = tag.func_74762_e("Recv") * TileCell.XFER_SCALE[this.level] / 1000;
        this.amountSend = tag.func_74762_e("Send") * TileCell.XFER_SCALE[this.level] / 1000;
        return super.readPortableTagInternal(player, tag);
    }
    
    protected boolean writePortableTagInternal(final EntityPlayer player, final NBTTagCompound tag) {
        tag.func_74768_a("Recv", this.amountRecv * 1000 / TileCell.XFER_SCALE[this.level]);
        tag.func_74768_a("Send", this.amountSend * 1000 / TileCell.XFER_SCALE[this.level]);
        return super.writePortableTagInternal(player, tag);
    }
    
    protected int getNumAugmentSlots(final int level) {
        return 0;
    }
    
    public void func_73660_a() {
        if (this.redstoneControlOrDisable()) {
            this.transferEnergy();
        }
        if (this.timeCheck()) {
            this.updateTrackers();
        }
    }
    
    public static int getMaxCapacity(final int level, final int enchant) {
        return (int)Math.max(TileCell.CAPACITY[MathHelper.clamp(level, 0, 4)] + TileCell.CAPACITY[MathHelper.clamp(level, 0, 4)] * (double)enchant / 2.0, 0.0);
    }
    
    public int getScaledEnergyStored(final int scale) {
        return MathHelper.round((double)(this.energyStorage.getEnergyStored() * (long)scale / getMaxCapacity(this.level, this.enchantHolding)));
    }
    
    protected void transferEnergy() {
        for (int i = this.outputTracker; i < 6 && this.energyStorage.getEnergyStored() > 0; ++i) {
            if (this.sideCache[i] == 2) {
                if (this.isCreative) {
                    EnergyHelper.insertEnergyIntoAdjacentEnergyReceiver((TileEntity)this, EnumFacing.field_82609_l[i], this.amountSend, false);
                }
                else {
                    this.energyStorage.modifyEnergyStored(-EnergyHelper.insertEnergyIntoAdjacentEnergyReceiver((TileEntity)this, EnumFacing.field_82609_l[i], Math.min(this.amountSend, this.energyStorage.getEnergyStored()), false));
                }
            }
        }
        for (int i = 0; i < this.outputTracker && this.energyStorage.getEnergyStored() > 0; ++i) {
            if (this.sideCache[i] == 2) {
                if (this.isCreative) {
                    EnergyHelper.insertEnergyIntoAdjacentEnergyReceiver((TileEntity)this, EnumFacing.field_82609_l[i], this.amountSend, false);
                }
                else {
                    this.energyStorage.modifyEnergyStored(-EnergyHelper.insertEnergyIntoAdjacentEnergyReceiver((TileEntity)this, EnumFacing.field_82609_l[i], Math.min(this.amountSend, this.energyStorage.getEnergyStored()), false));
                }
            }
        }
        ++this.outputTracker;
        this.outputTracker %= 6;
    }
    
    protected void updateTrackers() {
        int curScale = (this.energyStorage.getEnergyStored() > 0) ? (1 + this.getScaledEnergyStored(14)) : 0;
        if (curScale != this.compareTracker) {
            this.compareTracker = curScale;
            this.callNeighborTileChange();
        }
        curScale = ((this.energyStorage.getEnergyStored() > 0) ? (1 + Math.min(this.getScaledEnergyStored(8), 7)) : 0);
        if (this.meterTracker != curScale) {
            this.meterTracker = curScale;
            this.updateLighting();
            this.sendTilePacket(Side.CLIENT);
        }
    }
    
    public Object getGuiClient(final InventoryPlayer inventory) {
        return new GuiCell(inventory, (TileEntity)this);
    }
    
    public Object getGuiServer(final InventoryPlayer inventory) {
        return new ContainerTileAugmentable(inventory, (TileEntity)this);
    }
    
    public void func_145839_a(final NBTTagCompound nbt) {
        this.enchantHolding = nbt.func_74765_d("EncHolding");
        super.func_145839_a(nbt);
        this.outputTracker = nbt.func_74771_c("Tracker");
        this.amountRecv = nbt.func_74762_e("Recv");
        this.amountSend = nbt.func_74762_e("Send");
        (this.energyStorage = new EnergyStorage(getMaxCapacity(this.level, this.enchantHolding))).readFromNBT(nbt);
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        nbt.func_74777_a("EncHolding", this.enchantHolding);
        nbt.func_74768_a("TrackOut", this.outputTracker);
        nbt.func_74768_a("Recv", this.amountRecv);
        nbt.func_74768_a("Send", this.amountSend);
        return nbt;
    }
    
    public PacketBase getModePacket() {
        final PacketBase payload = super.getModePacket();
        payload.addInt(MathHelper.clamp(this.amountRecv, 0, TileCell.RECV[this.level]));
        payload.addInt(MathHelper.clamp(this.amountSend, 0, TileCell.SEND[this.level]));
        return payload;
    }
    
    protected void handleModePacket(final PacketBase payload) {
        super.handleModePacket(payload);
        this.amountRecv = payload.getInt();
        this.amountSend = payload.getInt();
    }
    
    public PacketBase getGuiPacket() {
        final PacketBase payload = super.getGuiPacket();
        payload.addInt(this.amountRecv);
        payload.addInt(this.amountSend);
        return payload;
    }
    
    public PacketBase getTilePacket() {
        final PacketBase payload = super.getTilePacket();
        payload.addShort(this.enchantHolding);
        payload.addInt(this.amountRecv);
        payload.addInt(this.amountSend);
        return payload;
    }
    
    protected void handleGuiPacket(final PacketBase payload) {
        super.handleGuiPacket(payload);
        this.amountRecv = payload.getInt();
        this.amountSend = payload.getInt();
    }
    
    @SideOnly(Side.CLIENT)
    public void handleTilePacket(final PacketBase payload) {
        super.handleTilePacket(payload);
        this.enchantHolding = payload.getShort();
        this.amountRecv = payload.getInt();
        this.amountSend = payload.getInt();
        this.callBlockUpdate();
    }
    
    public int extractEnergy(final EnumFacing from, final int maxExtract, final boolean simulate) {
        if (from != null && this.sideCache[from.ordinal()] != 2) {
            return 0;
        }
        if (this.isCreative) {
            return maxExtract;
        }
        return this.energyStorage.extractEnergy(Math.min(maxExtract, this.amountSend), simulate);
    }
    
    public int receiveEnergy(final EnumFacing from, final int maxReceive, final boolean simulate) {
        if (from != null && this.sideCache[from.ordinal()] != 1) {
            return 0;
        }
        if (this.isCreative) {
            return maxReceive;
        }
        return this.energyStorage.receiveEnergy(Math.min(maxReceive, this.amountRecv), simulate);
    }
    
    public int getEnergyStored(final EnumFacing from) {
        return this.isCreative ? this.energyStorage.getMaxEnergyStored() : this.energyStorage.getEnergyStored();
    }
    
    public int getMaxEnergyStored(final EnumFacing from) {
        return this.energyStorage.getMaxEnergyStored();
    }
    
    public boolean canConnectEnergy(final EnumFacing from) {
        return true;
    }
    
    public final boolean decrSide(final int side) {
        final byte[] sideCache = this.sideCache;
        sideCache[side] += (byte)(this.getNumConfig(side) - 1);
        final byte[] sideCache2 = this.sideCache;
        sideCache2[side] %= (byte)this.getNumConfig(side);
        this.sendConfigPacket();
        return true;
    }
    
    public final boolean incrSide(final int side) {
        final byte[] sideCache = this.sideCache;
        ++sideCache[side];
        final byte[] sideCache2 = this.sideCache;
        sideCache2[side] %= (byte)this.getNumConfig(side);
        this.sendConfigPacket();
        return true;
    }
    
    public boolean setSide(final int side, final int config) {
        if (this.sideCache[side] == config || config >= this.getNumConfig(side)) {
            return false;
        }
        this.sideCache[side] = (byte)config;
        this.sendConfigPacket();
        return true;
    }
    
    public int getNumConfig(final int side) {
        return 3;
    }
    
    public int[] func_180463_a(final EnumFacing side) {
        return CoreProps.EMPTY_INVENTORY;
    }
    
    public boolean func_180462_a(final int slot, final ItemStack stack, final EnumFacing side) {
        return false;
    }
    
    public boolean func_180461_b(final int slot, final ItemStack stack, final EnumFacing side) {
        return false;
    }
    
    public int getNumPasses() {
        return 4;
    }
    
    @SideOnly(Side.CLIENT)
    public TextureAtlasSprite getTexture(final int side, final int pass) {
        if (pass == 0) {
            return TETextures.CELL_CENTER_1;
        }
        if (pass == 1) {
            return this.isCreative ? TETextures.CELL_SIDE_C : TETextures.CELL_SIDE[this.level];
        }
        if (pass == 2) {
            return TETextures.CELL_CONFIG[this.sideCache[side]];
        }
        if (side != this.facing) {
            return TETextures.CONFIG_NONE;
        }
        return this.isCreative ? TETextures.CELL_METER_C : TETextures.CELL_METER[MathHelper.clamp((this.energyStorage.getEnergyStored() > 0) ? (1 + this.getScaledEnergyStored(8)) : 0, 0, 8)];
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing from) {
        return capability != CapabilityItemHandler.ITEM_HANDLER_CAPABILITY && (capability == CapabilityEnergy.ENERGY || super.hasCapability((Capability)capability, from));
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing from) {
        if (capability == CapabilityEnergy.ENERGY) {
            return (T)CapabilityEnergy.ENERGY.cast((Object)new IEnergyStorage() {
                public int receiveEnergy(final int maxReceive, final boolean simulate) {
                    return TileCell.this.receiveEnergy(from, maxReceive, simulate);
                }
                
                public int extractEnergy(final int maxExtract, final boolean simulate) {
                    return TileCell.this.extractEnergy(from, maxExtract, simulate);
                }
                
                public int getEnergyStored() {
                    return TileCell.this.getEnergyStored(from);
                }
                
                public int getMaxEnergyStored() {
                    return TileCell.this.getMaxEnergyStored(from);
                }
                
                public boolean canExtract() {
                    return true;
                }
                
                public boolean canReceive() {
                    return true;
                }
            });
        }
        return (T)super.getCapability((Capability)capability, from);
    }
    
    static {
        XFER_SCALE = new int[] { 1, 4, 9, 16, 25 };
        CAPACITY = new int[] { 1, 4, 9, 16, 25 };
        DEFAULT_SIDES = new byte[] { 2, 1, 1, 1, 1, 1 };
        CREATIVE_SIDES = new byte[] { 2, 2, 2, 2, 2, 2 };
        RECV = new int[] { 1, 4, 9, 16, 25 };
        SEND = new int[] { 1, 4, 9, 16, 25 };
    }
}
