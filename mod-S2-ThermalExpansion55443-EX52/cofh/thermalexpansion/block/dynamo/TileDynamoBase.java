// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.block.dynamo;

import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.world.IBlockAccess;
import net.minecraft.entity.Entity;
import cofh.api.item.IAugmentItem;
import cofh.core.network.PacketBase;
import net.minecraft.nbt.NBTTagCompound;
import cofh.core.fluid.FluidTankCore;
import cofh.redstoneflux.api.IEnergyStorage;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fml.relauncher.SideOnly;
import cofh.core.render.TextureHelper;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import cofh.core.init.CoreProps;
import net.minecraftforge.fml.relauncher.Side;
import cofh.core.util.helpers.BlockHelper;
import cofh.core.util.helpers.ServerHelper;
import net.minecraft.tileentity.TileEntity;
import cofh.core.util.helpers.EnergyHelper;
import cofh.core.util.helpers.FluidHelper;
import net.minecraftforge.fluids.FluidStack;
import cofh.thermalfoundation.init.TFFluids;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.player.EntityPlayer;
import cofh.core.util.helpers.MathHelper;
import cofh.api.item.IUpgradeItem;
import cofh.core.util.helpers.AugmentHelper;
import cofh.thermalexpansion.init.TEProps;
import java.util.Arrays;
import net.minecraft.item.ItemStack;
import cofh.thermalexpansion.ThermalExpansion;
import cofh.core.util.TimeTracker;
import cofh.core.util.core.EnergyConfig;
import cofh.redstoneflux.impl.EnergyStorage;
import cofh.redstoneflux.api.IEnergyReceiver;
import java.util.HashSet;
import cofh.api.tileentity.ISteamInfo;
import cofh.api.tileentity.IEnergyInfo;
import net.minecraft.inventory.ISidedInventory;
import cofh.api.tileentity.IReconfigurableFacing;
import cofh.redstoneflux.api.IEnergyProvider;
import cofh.api.core.IAccelerable;
import net.minecraft.util.ITickable;
import cofh.core.block.TileInventory;

public abstract class TileDynamoBase extends TileInventory implements ITickable, IAccelerable, IEnergyProvider, IReconfigurableFacing, ISidedInventory, IEnergyInfo, ISteamInfo
{
    protected static final int MIN_BASE_POWER = 10;
    protected static final int MAX_BASE_POWER = 1000;
    protected static int[] POWER_SCALING;
    protected static boolean enableCreative;
    protected static boolean enableSecurity;
    protected static boolean enableUpgrades;
    protected static boolean customAugmentScaling;
    protected static boolean customPowerScaling;
    public static boolean enableClassicRecipes;
    public static boolean enableUpgradeKitCrafting;
    public static boolean smallStorage;
    public static byte[] numAugments;
    protected static final HashSet<String> VALID_AUGMENTS_BASE;
    protected static final int ENERGY_BASE = 100;
    protected static final int POWER_BASE = 100;
    public static final int[] COIL_LIGHT;
    public static final boolean[] COIL_UNDERLAY;
    public byte facing;
    protected int fuelRF;
    protected int maxFuelRF;
    protected boolean hasModeAugment;
    protected int compareTracker;
    protected boolean cached;
    protected IEnergyReceiver adjacentReceiver;
    protected boolean adjacentHandler;
    protected EnergyStorage energyStorage;
    protected EnergyConfig energyConfig;
    protected TimeTracker tracker;
    protected boolean augmentCoilDuct;
    protected boolean augmentThrottle;
    protected boolean augmentBoiler;
    protected int renderCoil;
    protected int lastEnergy;
    protected int energyMod;
    
    public static void config() {
        String category = "Dynamo";
        String comment = "If TRUE, Dynamos are securable.";
        TileDynamoBase.enableSecurity = ThermalExpansion.CONFIG.get(category, "Securable", TileDynamoBase.enableSecurity, comment);
        comment = "If TRUE, Dynamos are upgradable. If disabled, be sure and change the Augment Progression.";
        TileDynamoBase.enableUpgrades = ThermalExpansion.CONFIG.get(category, "Upgradable", TileDynamoBase.enableUpgrades, comment);
        comment = "If TRUE, 'Classic' Crafting is enabled - Non-Creative Upgrade Kits WILL NOT WORK in a Crafting Grid.";
        TileDynamoBase.enableClassicRecipes = ThermalExpansion.CONFIG.get(category, "ClassicCrafting", TileDynamoBase.enableClassicRecipes, comment);
        comment = "If TRUE, Dynamos can be upgraded in a Crafting Grid using Kits. If Classic Crafting is enabled, only the Creative Conversion Kit may be used in this fashion.";
        TileDynamoBase.enableUpgradeKitCrafting = ThermalExpansion.CONFIG.get(category, "UpgradeKitCrafting", TileDynamoBase.enableUpgradeKitCrafting, comment);
        comment = "If TRUE, Dynamo Augment Slot scaling will use a custom set of values rather than default behavior (1/level).";
        TileDynamoBase.customAugmentScaling = ThermalExpansion.CONFIG.get(category, "CustomAugmentScaling", TileDynamoBase.customAugmentScaling, comment);
        comment = "If TRUE, Dynamo RF/t (POWER) scaling will use a custom set of values rather than default behavior. The default custom configuration provides a reasonable alternate progression.";
        TileDynamoBase.customPowerScaling = ThermalExpansion.CONFIG.get(category, "CustomPowerScaling", TileDynamoBase.customPowerScaling, comment);
        comment = "If TRUE, Dynamos will have much smaller internal energy (RF) storage. Generation speed will no longer scale with internal energy.";
        TileDynamoBase.smallStorage = ThermalExpansion.CONFIG.get(category, "SmallStorage", TileDynamoBase.smallStorage, comment);
        final byte[] customAugments = { 0, 1, 2, 3, 4 };
        final int[] customPowerScale = { 100, 150, 250, 400, 600 };
        final int[] customEnergyScale = { 100, 105, 110, 115, 120 };
        category = "Dynamo.AugmentSlots";
        comment = "Adjust the number of augments that Dynamos have at any given Level.\nProgression will be checked for validity - upgrading a block cannot result in fewer slots.";
        ThermalExpansion.CONFIG.getCategory(category).setComment(comment);
        boolean validScaling = true;
        for (int i = 0; i <= 4; ++i) {
            customAugments[i] = (byte)ThermalExpansion.CONFIG.getConfiguration().getInt("Level" + i, category, (int)customAugments[i], 0, 9, "Augment Slots for Level " + i + " Dynamos.");
        }
        for (int i = 1; i < customAugments.length; ++i) {
            if (customAugments[i] < customAugments[i - 1]) {
                validScaling = false;
            }
        }
        if (TileDynamoBase.customAugmentScaling) {
            if (!validScaling) {
                ThermalExpansion.LOG.error(category + " settings are invalid. They will not be used.");
            }
            else {
                System.arraycopy(customAugments, 0, TileDynamoBase.numAugments, 0, TileDynamoBase.numAugments.length);
            }
        }
        category = "Dynamo.CustomPowerScaling";
        comment = "ADVANCED FEATURE - ONLY EDIT IF YOU KNOW WHAT YOU ARE DOING.\nValues are expressed as a percentage of Base Power; Base Scale Factor is 100 percent.\nValues will be checked for validity and rounded down to the nearest 10.";
        ThermalExpansion.CONFIG.getCategory(category).setComment(comment);
        validScaling = true;
        for (int i = 1; i <= 4; ++i) {
            customPowerScale[i] = ThermalExpansion.CONFIG.getConfiguration().getInt("Level" + i, category, customPowerScale[i], 100, 100 * ((i + 1) * (i + 1)), "Scale Factor for Level " + i + " Dynamos.");
        }
        for (int i = 1; i < customPowerScale.length; ++i) {
            final int[] array = customPowerScale;
            final int n = i;
            array[n] /= 10;
            final int[] array2 = customPowerScale;
            final int n2 = i;
            array2[n2] *= 10;
            if (customPowerScale[i] < customPowerScale[i - 1]) {
                validScaling = false;
            }
        }
        if (TileDynamoBase.customPowerScaling) {
            if (!validScaling) {
                ThermalExpansion.LOG.error(category + " settings are invalid. They will not be used.");
            }
            else {
                System.arraycopy(customPowerScale, 0, TileDynamoBase.POWER_SCALING, 0, TileDynamoBase.POWER_SCALING.length);
            }
        }
    }
    
    public TileDynamoBase() {
        this.facing = 1;
        this.cached = false;
        this.adjacentReceiver = null;
        this.adjacentHandler = false;
        this.tracker = new TimeTracker();
        this.renderCoil = 0;
        this.energyMod = 100;
        this.energyConfig = this.getEnergyConfig().copy();
        this.energyStorage = new EnergyStorage(this.energyConfig.maxEnergy, this.energyConfig.maxPower * 2);
        Arrays.fill(this.augments, ItemStack.field_190927_a);
    }
    
    protected Object getMod() {
        return ThermalExpansion.instance;
    }
    
    protected String getModVersion() {
        return "5.5.4";
    }
    
    protected int getLevelRSControl() {
        return TEProps.levelRedstoneControl;
    }
    
    public int getComparatorInputOverride() {
        return this.compareTracker;
    }
    
    public int getLightValue() {
        return this.isActive ? TileDynamoBase.COIL_LIGHT[this.getCoil()] : 0;
    }
    
    public boolean enableSecurity() {
        return TileDynamoBase.enableSecurity;
    }
    
    public boolean canUpgrade(final ItemStack upgrade) {
        if (!AugmentHelper.isUpgradeItem(upgrade) || !TileDynamoBase.enableUpgrades) {
            return false;
        }
        final IUpgradeItem.UpgradeType uType = ((IUpgradeItem)upgrade.func_77973_b()).getUpgradeType(upgrade);
        final int uLevel = ((IUpgradeItem)upgrade.func_77973_b()).getUpgradeLevel(upgrade);
        switch (uType) {
            case INCREMENTAL: {
                if (uLevel == this.level + 1) {
                    return !TileDynamoBase.enableClassicRecipes;
                }
                break;
            }
            case FULL: {
                if (uLevel > this.level) {
                    return !TileDynamoBase.enableClassicRecipes;
                }
                break;
            }
            case CREATIVE: {
                return !this.isCreative && TileDynamoBase.enableCreative;
            }
        }
        return false;
    }
    
    public boolean smallStorage() {
        return TileDynamoBase.smallStorage;
    }
    
    public boolean setLevel(final int level) {
        if (super.setLevel(level)) {
            this.energyConfig.setDefaultParams(this.getBasePower(this.level), TileDynamoBase.smallStorage);
            this.energyStorage.setCapacity(this.energyConfig.maxEnergy).setMaxTransfer(this.energyConfig.maxPower * 4);
            return true;
        }
        return false;
    }
    
    protected int getNumAugmentSlots(final int level) {
        return TileDynamoBase.numAugments[MathHelper.clamp(level, 0, 4)];
    }
    
    public boolean onWrench(final EntityPlayer player, final EnumFacing side) {
        return this.rotateBlock();
    }
    
    public void func_145843_s() {
        this.cached = false;
        super.func_145843_s();
    }
    
    public void onNeighborBlockChange() {
        super.onNeighborBlockChange();
        this.updateAdjacentHandlers();
    }
    
    public void onNeighborTileChange(final BlockPos pos) {
        super.onNeighborTileChange(pos);
        this.updateAdjacentHandlers();
    }
    
    public final void setEnergyStored(final int quantity) {
        this.energyStorage.setEnergyStored(quantity);
    }
    
    public void func_73660_a() {
        final boolean curActive = this.isActive;
        if (this.isActive) {
            this.processTick();
            if (this.canFinish()) {
                if (!this.redstoneControlOrDisable() || !this.canStart()) {
                    this.processOff();
                }
                else {
                    this.processStart();
                }
            }
        }
        else if (this.redstoneControlOrDisable() && this.timeCheck() && this.canStart()) {
            this.processStart();
            this.processTick();
            this.isActive = true;
        }
        if (this.timeCheck()) {
            final int curScale = (this.energyStorage.getEnergyStored() > 0) ? (1 + this.getScaledEnergyStored(14)) : 0;
            if (curScale != this.compareTracker) {
                this.compareTracker = curScale;
                this.callNeighborTileChange();
            }
            if (!this.cached) {
                this.updateAdjacentHandlers();
            }
            if (!this.isActive) {
                this.processIdle();
            }
        }
        this.updateIfChanged(curActive);
    }
    
    protected abstract EnergyConfig getEnergyConfig();
    
    protected abstract HashSet<String> getValidAugments();
    
    protected int getBasePower(final int level) {
        return this.getEnergyConfig().maxPower * TileDynamoBase.POWER_SCALING[MathHelper.clamp(level, 0, 4)] / 100;
    }
    
    protected int calcEnergy() {
        if (this.energyStorage.getEnergyStored() <= this.energyConfig.minPowerLevel) {
            return this.energyConfig.maxPower;
        }
        if (this.energyStorage.getEnergyStored() > this.energyConfig.maxPowerLevel) {
            return this.energyConfig.minPower;
        }
        return (this.energyStorage.getMaxEnergyStored() - this.energyStorage.getEnergyStored()) / this.energyConfig.energyRamp;
    }
    
    protected int getScaledEnergyStored(final int scale) {
        return this.energyStorage.getEnergyStored() * scale / this.energyStorage.getMaxEnergyStored();
    }
    
    protected abstract boolean canStart();
    
    protected boolean canFinish() {
        return this.fuelRF <= 0;
    }
    
    protected abstract void processStart();
    
    protected void processFinish() {
    }
    
    protected void processIdle() {
    }
    
    protected void processOff() {
        this.isActive = false;
        this.wasActive = true;
        this.tracker.markTime(this.field_145850_b);
    }
    
    protected int processTick() {
        this.lastEnergy = this.calcEnergy();
        this.energyStorage.modifyEnergyStored(this.lastEnergy);
        this.fuelRF -= this.lastEnergy;
        this.transferEnergy();
        return this.lastEnergy;
    }
    
    protected void transferSteam() {
        FluidHelper.insertFluidIntoAdjacentFluidHandler(this.field_145850_b, this.field_174879_c, EnumFacing.field_82609_l[this.facing], new FluidStack(TFFluids.fluidSteam, this.energyConfig.maxPower), true);
    }
    
    protected void transferEnergy() {
        if (this.adjacentReceiver == null) {
            if (this.adjacentHandler) {
                this.energyStorage.modifyEnergyStored(-EnergyHelper.insertEnergyIntoAdjacentEnergyReceiver((TileEntity)this, EnumFacing.field_82609_l[this.facing], Math.min(this.energyStorage.getMaxExtract(), this.energyStorage.getEnergyStored()), false));
            }
            return;
        }
        this.energyStorage.modifyEnergyStored(-this.adjacentReceiver.receiveEnergy(EnumFacing.field_82609_l[this.facing ^ 0x1], Math.min(this.energyStorage.getMaxExtract(), this.energyStorage.getEnergyStored()), false));
    }
    
    protected void updateAdjacentHandlers() {
        if (ServerHelper.isClientWorld(this.field_145850_b)) {
            return;
        }
        final TileEntity tile = BlockHelper.getAdjacentTileEntity((TileEntity)this, (int)this.facing);
        if (EnergyHelper.isEnergyReceiverFromSide(tile, EnumFacing.field_82609_l[this.facing ^ 0x1])) {
            this.adjacentReceiver = (IEnergyReceiver)tile;
            this.adjacentHandler = false;
        }
        else if (EnergyHelper.isEnergyHandler(tile, EnumFacing.field_82609_l[this.facing ^ 0x1])) {
            this.adjacentReceiver = null;
            this.adjacentHandler = true;
        }
        else {
            this.adjacentReceiver = null;
            this.adjacentHandler = false;
        }
        this.cached = true;
    }
    
    protected void updateIfChanged(final boolean curActive) {
        if (curActive != this.isActive && !this.wasActive) {
            this.updateLighting();
            this.sendTilePacket(Side.CLIENT);
        }
        else if (this.wasActive && this.tracker.hasDelayPassed(this.field_145850_b, CoreProps.tileUpdateDelay)) {
            this.wasActive = false;
            this.updateLighting();
            this.sendTilePacket(Side.CLIENT);
        }
    }
    
    public int getCoil() {
        return this.augmentBoiler ? 1 : 0;
    }
    
    @SideOnly(Side.CLIENT)
    public TextureAtlasSprite getCoilUnderlayTexture() {
        return TextureHelper.getTexture(TFFluids.fluidSteam.getStill());
    }
    
    @SideOnly(Side.CLIENT)
    public TextureAtlasSprite getBaseUnderlayTexture() {
        return TextureHelper.getTexture(FluidRegistry.WATER.getStill());
    }
    
    public int getScaledDuration(final int scale) {
        return this.isActive ? scale : 0;
    }
    
    public IEnergyStorage getEnergyStorage() {
        return (IEnergyStorage)this.energyStorage;
    }
    
    public FluidTankCore getTank(final int tankIndex) {
        return null;
    }
    
    public boolean showEnergyTab() {
        return !this.augmentBoiler;
    }
    
    public boolean showSteamTab() {
        return this.augmentBoiler;
    }
    
    public boolean isSteamProducer() {
        return this.augmentBoiler;
    }
    
    public int getFuelEnergy(final ItemStack stack) {
        return 0;
    }
    
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.energyStorage.readFromNBT(nbt);
        this.facing = (byte)(nbt.func_74771_c("Facing") % 6);
        this.fuelRF = nbt.func_74762_e("Fuel");
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        this.energyStorage.writeToNBT(nbt);
        nbt.func_74774_a("Facing", this.facing);
        nbt.func_74768_a("Fuel", this.fuelRF);
        return nbt;
    }
    
    public PacketBase getGuiPacket() {
        final PacketBase payload = super.getGuiPacket();
        payload.addInt(this.energyStorage.getMaxEnergyStored());
        payload.addInt(this.energyStorage.getEnergyStored());
        payload.addInt(this.fuelRF);
        payload.addInt(this.lastEnergy);
        payload.addBool(this.augmentBoiler);
        return payload;
    }
    
    public PacketBase getTilePacket() {
        final PacketBase payload = super.getTilePacket();
        payload.addByte(this.facing);
        payload.addBool(this.hasRedstoneControl);
        payload.addBool(this.augmentBoiler);
        return payload;
    }
    
    protected void handleGuiPacket(final PacketBase payload) {
        super.handleGuiPacket(payload);
        this.energyStorage.setCapacity(payload.getInt());
        this.energyStorage.setEnergyStored(payload.getInt());
        this.fuelRF = payload.getInt();
        this.lastEnergy = payload.getInt();
        this.augmentBoiler = payload.getBool();
    }
    
    @SideOnly(Side.CLIENT)
    public void handleTilePacket(final PacketBase payload) {
        super.handleTilePacket(payload);
        this.facing = payload.getByte();
        this.hasRedstoneControl = payload.getBool();
        this.augmentBoiler = payload.getBool();
    }
    
    protected void preAugmentInstall() {
        this.renderCoil = this.getCoil();
        this.energyConfig.setDefaultParams(this.getBasePower(this.level), TileDynamoBase.smallStorage);
        this.energyMod = 100;
        this.hasModeAugment = false;
        this.augmentThrottle = false;
        this.augmentCoilDuct = false;
        this.augmentBoiler = false;
        this.renderCoil = this.getCoil();
    }
    
    protected void postAugmentInstall() {
        if (this.augmentThrottle) {
            this.energyConfig.minPower = 0;
        }
        this.energyStorage.setCapacity(this.energyConfig.maxEnergy).setMaxTransfer(this.energyConfig.maxPower * 4);
        if (this.field_145850_b != null && ServerHelper.isServerWorld(this.field_145850_b) && this.renderCoil != this.getCoil()) {
            this.sendTilePacket(Side.CLIENT);
        }
    }
    
    protected boolean isValidAugment(final IAugmentItem.AugmentType type, final String id) {
        return (type != IAugmentItem.AugmentType.CREATIVE || this.isCreative) && (type != IAugmentItem.AugmentType.MODE || !this.hasModeAugment) && (!this.augmentCoilDuct || !"dynamoCoilDuct".equals(id)) && (!this.augmentThrottle || !"dynamoThrottle".equals(id)) && (this.getValidAugments().contains(id) || super.isValidAugment(type, id));
    }
    
    protected boolean installAugmentToSlot(final int slot) {
        final String id = AugmentHelper.getAugmentIdentifier(this.augments[slot]);
        if ("dynamoPower".equals(id)) {
            this.energyConfig.setDefaultParams(this.energyConfig.maxPower + this.getBasePower(this.level), TileDynamoBase.smallStorage);
            return true;
        }
        if ("dynamoEfficiency".equals(id)) {
            this.energyMod += 15;
            return true;
        }
        if (!this.augmentCoilDuct && "dynamoCoilDuct".equals(id)) {
            return this.augmentCoilDuct = true;
        }
        if (!this.augmentThrottle && "dynamoThrottle".equals(id)) {
            return this.augmentThrottle = true;
        }
        return super.installAugmentToSlot(slot);
    }
    
    public int updateAccelerable() {
        if (!this.isActive || this.canFinish()) {
            return 0;
        }
        return this.processTick();
    }
    
    public int extractEnergy(final EnumFacing from, final int maxExtract, final boolean simulate) {
        return (from.ordinal() != this.facing) ? 0 : this.energyStorage.extractEnergy(Math.min(this.energyConfig.maxPower * 2, maxExtract), simulate);
    }
    
    public int getEnergyStored(final EnumFacing from) {
        return this.energyStorage.getEnergyStored();
    }
    
    public int getMaxEnergyStored(final EnumFacing from) {
        return this.energyStorage.getMaxEnergyStored();
    }
    
    public boolean canConnectEnergy(final EnumFacing from) {
        return true;
    }
    
    public int getInfoEnergyPerTick() {
        if (!this.isActive) {
            return 0;
        }
        return this.lastEnergy;
    }
    
    public int getInfoMaxEnergyPerTick() {
        return this.energyConfig.maxPower;
    }
    
    public int getInfoEnergyStored() {
        return this.energyStorage.getEnergyStored();
    }
    
    public int getInfoSteamPerTick() {
        if (!this.isActive) {
            return 0;
        }
        return this.augmentBoiler ? this.energyConfig.maxPower : this.lastEnergy;
    }
    
    public int getInfoMaxSteamPerTick() {
        return this.energyConfig.maxPower;
    }
    
    public String getDataType() {
        return "tile.thermalexpansion.dynamo";
    }
    
    public int getFacing() {
        return this.facing;
    }
    
    public boolean allowYAxisFacing() {
        return true;
    }
    
    public boolean rotateBlock() {
        if (this.field_145850_b.func_72872_a((Class)Entity.class, this.func_145838_q().func_185496_a(this.field_145850_b.func_180495_p(this.field_174879_c), (IBlockAccess)this.field_145850_b, this.field_174879_c)).size() != 0) {
            return false;
        }
        ++this.facing;
        this.facing %= 6;
        this.updateAdjacentHandlers();
        this.markChunkDirty();
        this.sendTilePacket(Side.CLIENT);
        return true;
    }
    
    public boolean setFacing(final int side, final boolean alternate) {
        if (alternate) {
            this.facing = (byte)(side ^ 0x1);
            this.markChunkDirty();
            this.sendTilePacket(Side.CLIENT);
        }
        return true;
    }
    
    public int[] func_180463_a(final EnumFacing side) {
        return CoreProps.EMPTY_INVENTORY;
    }
    
    public boolean func_180462_a(final int slot, final ItemStack stack, final EnumFacing side) {
        return (this.augmentCoilDuct || side.ordinal() != this.facing) && this.func_94041_b(slot, stack);
    }
    
    public boolean func_180461_b(final int slot, final ItemStack stack, final EnumFacing side) {
        return this.augmentCoilDuct || side.ordinal() != this.facing;
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing from) {
        return super.hasCapability((Capability)capability, from) || capability == CapabilityEnergy.ENERGY;
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing from) {
        if (capability == CapabilityEnergy.ENERGY) {
            return (T)CapabilityEnergy.ENERGY.cast((Object)new net.minecraftforge.energy.IEnergyStorage() {
                public int receiveEnergy(final int maxReceive, final boolean simulate) {
                    return 0;
                }
                
                public int extractEnergy(final int maxExtract, final boolean simulate) {
                    return TileDynamoBase.this.extractEnergy(from, maxExtract, simulate);
                }
                
                public int getEnergyStored() {
                    return TileDynamoBase.this.getEnergyStored(from);
                }
                
                public int getMaxEnergyStored() {
                    return TileDynamoBase.this.getMaxEnergyStored(from);
                }
                
                public boolean canExtract() {
                    return true;
                }
                
                public boolean canReceive() {
                    return false;
                }
            });
        }
        return (T)super.getCapability((Capability)capability, from);
    }
    
    static {
        TileDynamoBase.POWER_SCALING = new int[] { 100, 150, 200, 250, 300 };
        TileDynamoBase.enableCreative = false;
        TileDynamoBase.enableSecurity = true;
        TileDynamoBase.enableUpgrades = true;
        TileDynamoBase.customAugmentScaling = false;
        TileDynamoBase.customPowerScaling = false;
        TileDynamoBase.enableClassicRecipes = false;
        TileDynamoBase.enableUpgradeKitCrafting = false;
        TileDynamoBase.smallStorage = false;
        TileDynamoBase.numAugments = new byte[] { 0, 1, 2, 3, 4 };
        VALID_AUGMENTS_BASE = new HashSet<String>();
        COIL_LIGHT = new int[] { 7, 0 };
        COIL_UNDERLAY = new boolean[] { false, true };
        TileDynamoBase.VALID_AUGMENTS_BASE.add("dynamoPower");
        TileDynamoBase.VALID_AUGMENTS_BASE.add("dynamoEfficiency");
        TileDynamoBase.VALID_AUGMENTS_BASE.add("dynamoCoilDuct");
        TileDynamoBase.VALID_AUGMENTS_BASE.add("dynamoThrottle");
    }
}
