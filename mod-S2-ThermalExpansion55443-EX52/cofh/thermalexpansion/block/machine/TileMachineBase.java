// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.block.machine;

import net.minecraft.util.EnumFacing;
import net.minecraft.util.BlockRenderLayer;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fml.relauncher.SideOnly;
import cofh.thermalexpansion.init.TETextures;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import cofh.core.util.helpers.ServerHelper;
import cofh.api.item.IAugmentItem;
import cofh.core.network.PacketBase;
import net.minecraft.nbt.NBTTagCompound;
import cofh.core.init.CoreProps;
import net.minecraftforge.fml.relauncher.Side;
import cofh.core.util.helpers.MathHelper;
import cofh.api.item.IUpgradeItem;
import cofh.core.util.helpers.AugmentHelper;
import cofh.thermalexpansion.init.TEProps;
import java.util.Arrays;
import net.minecraft.item.ItemStack;
import cofh.redstoneflux.impl.EnergyStorage;
import cofh.thermalexpansion.ThermalExpansion;
import cofh.core.util.TimeTracker;
import java.util.HashSet;
import cofh.core.util.core.EnergyConfig;
import cofh.core.util.core.SlotConfig;
import cofh.core.util.core.SideConfig;
import net.minecraft.util.ITickable;
import cofh.api.core.IAccelerable;
import cofh.core.block.TilePowered;

public abstract class TileMachineBase extends TilePowered implements IAccelerable, ITickable
{
    public static final SideConfig[] SIDE_CONFIGS;
    public static final SideConfig[] ALT_SIDE_CONFIGS;
    public static final SlotConfig[] SLOT_CONFIGS;
    public static final EnergyConfig[] ENERGY_CONFIGS;
    public static final HashSet<String>[] VALID_AUGMENTS;
    public static final int[] LIGHT_VALUES;
    public static final int MIN_BASE_POWER = 10;
    public static final int MAX_BASE_POWER = 5000;
    public static int[] POWER_SCALING;
    public static int[] ENERGY_SCALING;
    public static byte[] NUM_AUGMENTS;
    protected static boolean enableCreative;
    protected static boolean enableSecurity;
    protected static boolean enableUpgrades;
    protected static boolean customAugmentScaling;
    protected static boolean customPowerScaling;
    protected static boolean customEnergyScaling;
    public static boolean disableAutoInput;
    public static boolean disableAutoOutput;
    public static boolean smallStorage;
    protected static final HashSet<String> VALID_AUGMENTS_BASE;
    protected static final int ENERGY_BASE = 100;
    protected static final int POWER_BASE = 100;
    protected static final int SECONDARY_BASE = 100;
    protected static final int SECONDARY_MIN = 5;
    protected static final int REUSE_BASE = 0;
    protected static final int REUSE_MAX = 95;
    int processMax;
    int processRem;
    boolean hasModeAugment;
    EnergyConfig energyConfig;
    TimeTracker tracker;
    int energyMod;
    int secondaryChance;
    int reuseChance;
    protected boolean augmentSecondaryNull;
    
    public static void config() {
        String category = "Machine";
        String comment = "If TRUE, Machines are securable.";
        TileMachineBase.enableSecurity = ThermalExpansion.CONFIG.get(category, "Securable", true, comment);
        comment = "If TRUE, Machines are upgradable. If disabled, be sure and change the Augment Scaling config options as well.";
        TileMachineBase.enableUpgrades = ThermalExpansion.CONFIG.get(category, "Upgradable", TileMachineBase.enableUpgrades, comment);
        comment = "If TRUE, 'Classic' Crafting is enabled - Non-Creative Upgrade Kits WILL NOT WORK in a Crafting Grid.";
        BlockMachine.enableClassicRecipes = ThermalExpansion.CONFIG.get(category, "ClassicCrafting", BlockMachine.enableClassicRecipes, comment);
        comment = "If TRUE, Machines can be upgraded in a Crafting Grid using Kits. If Classic Crafting is enabled, only the Creative Conversion Kit may be used in this fashion.";
        BlockMachine.enableUpgradeKitCrafting = ThermalExpansion.CONFIG.get(category, "UpgradeKitCrafting", BlockMachine.enableUpgradeKitCrafting, comment);
        comment = "If TRUE, Machine Augment Slot scaling will use a custom set of values rather than default behavior (1/level).";
        TileMachineBase.customAugmentScaling = ThermalExpansion.CONFIG.get(category, "CustomAugmentScaling", TileMachineBase.customAugmentScaling, comment);
        comment = "If TRUE, Machine RF/t (POWER) scaling will use a custom set of values rather than default behavior. The default custom configuration provides a reasonable alternate progression.";
        TileMachineBase.customPowerScaling = ThermalExpansion.CONFIG.get(category, "CustomPowerScaling", TileMachineBase.customPowerScaling, comment);
        comment = "If TRUE, Machine Total RF (ENERGY) scaling will use a custom set of values rather than default behavior (no scaling). The default custom configuration provides an alternate progression where machines use 5% additional total RF per tier.";
        TileMachineBase.customEnergyScaling = ThermalExpansion.CONFIG.get(category, "CustomEnergyScaling", TileMachineBase.customEnergyScaling, comment);
        comment = "If TRUE, Machines will no longer have Auto-Input functionality. Not recommended, but knock yourself out.";
        TileMachineBase.disableAutoInput = ThermalExpansion.CONFIG.get(category, "DisableAutoInput", TileMachineBase.disableAutoInput, comment);
        comment = "If TRUE, Machines will no longer have Auto-Output functionality. Not recommended, but knock yourself out.";
        TileMachineBase.disableAutoOutput = ThermalExpansion.CONFIG.get(category, "DisableAutoOutput", TileMachineBase.disableAutoOutput, comment);
        comment = "If TRUE, Machines will have much smaller internal energy (RF) storage. Processing speed will no longer scale with internal energy.";
        TileMachineBase.smallStorage = ThermalExpansion.CONFIG.get(category, "SmallStorage", TileMachineBase.smallStorage, comment);
        final byte[] customAugments = { 0, 1, 2, 3, 4 };
        final int[] customPowerScale = { 100, 150, 250, 400, 600 };
        final int[] customEnergyScale = { 100, 105, 110, 115, 120 };
        category = "Machine.AugmentSlots";
        comment = "Adjust the number of augments that Machines have at any given Level.\nProgression will be checked for validity - upgrading a block cannot result in fewer slots.";
        ThermalExpansion.CONFIG.getCategory(category).setComment(comment);
        boolean validScaling = true;
        for (int i = 0; i <= 4; ++i) {
            customAugments[i] = (byte)ThermalExpansion.CONFIG.getConfiguration().getInt("Level" + i, category, (int)customAugments[i], 0, 9, "Augment Slots for Level " + i + " Machines.");
        }
        for (int i = 1; i < customAugments.length; ++i) {
            if (customAugments[i] < customAugments[i - 1]) {
                validScaling = false;
            }
        }
        if (TileMachineBase.customAugmentScaling) {
            if (!validScaling) {
                ThermalExpansion.LOG.error(category + " settings are invalid. They will not be used.");
            }
            else {
                System.arraycopy(customAugments, 0, TileMachineBase.NUM_AUGMENTS, 0, TileMachineBase.NUM_AUGMENTS.length);
            }
        }
        category = "Machine.CustomPowerScaling";
        comment = "ADVANCED FEATURE - ONLY EDIT IF YOU KNOW WHAT YOU ARE DOING.\nValues are expressed as a percentage of Base Power; Base Scale Factor is 100 percent.\nValues will be checked for validity and rounded down to the nearest 10.";
        ThermalExpansion.CONFIG.getCategory(category).setComment(comment);
        validScaling = true;
        for (int i = 1; i <= 4; ++i) {
            customPowerScale[i] = ThermalExpansion.CONFIG.getConfiguration().getInt("Level" + i, category, customPowerScale[i], 100, 100 * ((i + 1) * (i + 1)), "Scale Factor for Level " + i + " Machines.");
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
        if (TileMachineBase.customPowerScaling) {
            if (!validScaling) {
                ThermalExpansion.LOG.error(category + " settings are invalid. They will not be used.");
            }
            else {
                System.arraycopy(customPowerScale, 0, TileMachineBase.POWER_SCALING, 0, TileMachineBase.POWER_SCALING.length);
            }
        }
        category = "Machine.CustomEnergyScaling";
        comment = "ADVANCED FEATURE - ONLY EDIT IF YOU KNOW WHAT YOU ARE DOING.\nValues are expressed as a percentage of Base Energy; Base Scale Factor is 100 percent.\nValues will be checked for validity and rounded down to the nearest 5.";
        ThermalExpansion.CONFIG.getCategory(category).setComment(comment);
        validScaling = true;
        for (int i = 1; i <= 4; ++i) {
            customEnergyScale[i] = ThermalExpansion.CONFIG.getConfiguration().getInt("Level" + i, category, customEnergyScale[i], 100, 100 * ((i + 1) * (i + 1)), "Scale Factor for Level " + i + " Machines.");
        }
        for (int i = 1; i < customEnergyScale.length; ++i) {
            final int[] array3 = customEnergyScale;
            final int n3 = i;
            array3[n3] /= 20;
            final int[] array4 = customEnergyScale;
            final int n4 = i;
            array4[n4] *= 20;
            if (customEnergyScale[i] < customEnergyScale[i - 1]) {
                validScaling = false;
            }
        }
        if (TileMachineBase.customEnergyScaling) {
            if (!validScaling) {
                ThermalExpansion.LOG.error(category + " settings are invalid. They will not be used.");
            }
            else {
                System.arraycopy(customEnergyScale, 0, TileMachineBase.ENERGY_SCALING, 0, TileMachineBase.ENERGY_SCALING.length);
            }
        }
    }
    
    public TileMachineBase() {
        this.tracker = new TimeTracker();
        this.energyMod = 100;
        this.secondaryChance = 100;
        this.reuseChance = 0;
        this.sideConfig = TileMachineBase.SIDE_CONFIGS[this.getType()];
        this.slotConfig = TileMachineBase.SLOT_CONFIGS[this.getType()];
        this.energyConfig = TileMachineBase.ENERGY_CONFIGS[this.getType()].copy();
        this.energyStorage = new EnergyStorage(this.energyConfig.maxEnergy, this.energyConfig.maxPower * 4);
        Arrays.fill(this.augments, ItemStack.field_190927_a);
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
        return "tile.thermalexpansion.machine." + BlockMachine.Type.values()[this.getType()].func_176610_l() + ".name";
    }
    
    protected int getLevelAutoInput() {
        return TEProps.levelAutoInput;
    }
    
    protected int getLevelAutoOutput() {
        return TEProps.levelAutoOutput;
    }
    
    protected int getLevelRSControl() {
        return TEProps.levelRedstoneControl;
    }
    
    public int getLightValue() {
        return this.isActive ? TileMachineBase.LIGHT_VALUES[this.getType()] : 0;
    }
    
    public boolean enableSecurity() {
        return TileMachineBase.enableSecurity;
    }
    
    public boolean canUpgrade(final ItemStack upgrade) {
        if (!AugmentHelper.isUpgradeItem(upgrade) || !TileMachineBase.enableUpgrades) {
            return false;
        }
        final IUpgradeItem.UpgradeType uType = ((IUpgradeItem)upgrade.func_77973_b()).getUpgradeType(upgrade);
        final int uLevel = ((IUpgradeItem)upgrade.func_77973_b()).getUpgradeLevel(upgrade);
        switch (uType) {
            case INCREMENTAL: {
                if (uLevel == this.level + 1) {
                    return !BlockMachine.enableClassicRecipes;
                }
                break;
            }
            case FULL: {
                if (uLevel > this.level) {
                    return !BlockMachine.enableClassicRecipes;
                }
                break;
            }
            case CREATIVE: {
                return !this.isCreative && TileMachineBase.enableCreative;
            }
        }
        return false;
    }
    
    public boolean smallStorage() {
        return TileMachineBase.smallStorage;
    }
    
    protected boolean setLevel(final int level) {
        if (super.setLevel(level)) {
            this.energyConfig.setDefaultParams(this.getBasePower(this.level), TileMachineBase.smallStorage);
            this.energyStorage.setCapacity(this.energyConfig.maxEnergy).setMaxTransfer(this.energyConfig.maxPower * 4);
            return true;
        }
        return false;
    }
    
    protected int getNumAugmentSlots(final int level) {
        return TileMachineBase.NUM_AUGMENTS[MathHelper.clamp(level, 0, 4)];
    }
    
    protected void setLevelFlags() {
        super.setLevelFlags();
        if (TileMachineBase.disableAutoInput) {
            this.hasAutoInput = false;
        }
        if (TileMachineBase.disableAutoOutput) {
            this.hasAutoOutput = false;
        }
    }
    
    public void func_73660_a() {
        final boolean curActive = this.isActive;
        if (this.isActive) {
            this.processTick();
            if (this.canFinish()) {
                this.processFinish();
                this.transferOutput();
                this.transferInput();
                this.energyStorage.modifyEnergyStored(-this.processRem);
                if (!this.redstoneControlOrDisable() || !this.canStart()) {
                    this.processOff();
                }
                else {
                    this.processStart();
                }
            }
            else if (this.energyStorage.getEnergyStored() <= 0) {
                this.processOff();
            }
        }
        else if (this.redstoneControlOrDisable()) {
            if (this.timeCheck()) {
                this.transferOutput();
                this.transferInput();
            }
            if (this.timeCheckEighth() && this.canStart()) {
                this.processStart();
                this.processTick();
                this.isActive = true;
            }
        }
        this.updateIfChanged(curActive);
        this.chargeEnergy();
    }
    
    protected int getBasePower(final int level) {
        return TileMachineBase.ENERGY_CONFIGS[this.getType()].maxPower * TileMachineBase.POWER_SCALING[MathHelper.clamp(level, 0, 4)] / 100;
    }
    
    protected int getBaseEnergy(final int level) {
        return TileMachineBase.ENERGY_SCALING[MathHelper.clamp(level, 0, 4)] / 100;
    }
    
    protected int calcEnergy() {
        if (this.energyStorage.getEnergyStored() >= this.energyConfig.maxPowerLevel) {
            return this.energyConfig.maxPower;
        }
        if (this.energyStorage.getEnergyStored() < this.energyConfig.minPowerLevel) {
            return Math.min(this.energyConfig.minPower, this.energyStorage.getEnergyStored());
        }
        return this.energyStorage.getEnergyStored() / this.energyConfig.energyRamp;
    }
    
    protected int getMaxInputSlot() {
        return 0;
    }
    
    protected boolean canStart() {
        return false;
    }
    
    protected boolean canFinish() {
        return this.processRem <= 0 && this.hasValidInput();
    }
    
    protected boolean hasValidInput() {
        return true;
    }
    
    protected void clearRecipe() {
    }
    
    protected void getRecipe() {
    }
    
    protected void processStart() {
    }
    
    protected void processFinish() {
    }
    
    protected void processOff() {
        this.processRem = 0;
        this.isActive = false;
        this.wasActive = true;
        this.clearRecipe();
        if (this.field_145850_b != null) {
            this.tracker.markTime(this.field_145850_b);
        }
    }
    
    protected int processTick() {
        if (this.processRem <= 0) {
            return 0;
        }
        final int energy = this.calcEnergy();
        this.energyStorage.modifyEnergyStored(-energy);
        this.processRem -= energy;
        return energy;
    }
    
    protected void transferInput() {
    }
    
    protected void transferOutput() {
    }
    
    protected void updateIfChanged(final boolean curActive) {
        if (curActive != this.isActive && !this.wasActive) {
            if (TileMachineBase.LIGHT_VALUES[this.getType()] != 0) {
                this.updateLighting();
            }
            this.sendTilePacket(Side.CLIENT);
        }
        else if (this.wasActive && this.tracker.hasDelayPassed(this.field_145850_b, CoreProps.tileUpdateDelay)) {
            this.wasActive = false;
            if (TileMachineBase.LIGHT_VALUES[this.getType()] != 0) {
                this.updateLighting();
            }
            this.sendTilePacket(Side.CLIENT);
        }
    }
    
    public int getScaledProgress(final int scale) {
        if (!this.isActive || this.processMax <= 0 || this.processRem <= 0) {
            return 0;
        }
        return scale * (this.processMax - this.processRem) / this.processMax;
    }
    
    public int getScaledSpeed(final int scale) {
        if (!this.isActive) {
            return 0;
        }
        double power = this.energyStorage.getEnergyStored() / this.energyConfig.energyRamp;
        power = MathHelper.clip(power, (double)this.energyConfig.minPower, (double)this.energyConfig.maxPower);
        return MathHelper.round(scale * power / this.energyConfig.maxPower);
    }
    
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.processMax = nbt.func_74762_e("ProcMax");
        this.processRem = nbt.func_74762_e("ProcRem");
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        nbt.func_74768_a("ProcMax", this.processMax);
        nbt.func_74768_a("ProcRem", this.processRem);
        return nbt;
    }
    
    public PacketBase getGuiPacket() {
        final PacketBase payload = super.getGuiPacket();
        payload.addInt(this.processMax);
        payload.addInt(this.processRem);
        return payload;
    }
    
    protected void handleGuiPacket(final PacketBase payload) {
        super.handleGuiPacket(payload);
        this.processMax = payload.getInt();
        this.processRem = payload.getInt();
    }
    
    protected void preAugmentInstall() {
        this.energyConfig.setDefaultParams(this.getBasePower(this.level), TileMachineBase.smallStorage);
        this.energyMod = 100;
        this.secondaryChance = 100;
        this.reuseChance = 0;
        this.hasModeAugment = false;
        this.augmentSecondaryNull = false;
    }
    
    protected void postAugmentInstall() {
        this.energyStorage.setCapacity(this.energyConfig.maxEnergy).setMaxTransfer(this.energyConfig.maxPower * 4);
        this.energyMod *= this.getBaseEnergy(this.level);
        this.secondaryChance = MathHelper.clamp(this.secondaryChance, 5, 100);
        this.reuseChance = MathHelper.clamp(this.reuseChance, 0, 95);
    }
    
    protected boolean isValidAugment(final IAugmentItem.AugmentType type, final String id) {
        return (type != IAugmentItem.AugmentType.CREATIVE || this.isCreative) && (type != IAugmentItem.AugmentType.MODE || !this.hasModeAugment) && (!this.augmentSecondaryNull || !"machineSecondaryNull".equals(id)) && (TileMachineBase.VALID_AUGMENTS_BASE.contains(id) || TileMachineBase.VALID_AUGMENTS[this.getType()].contains(id) || super.isValidAugment(type, id));
    }
    
    protected boolean installAugmentToSlot(final int slot) {
        final String id = AugmentHelper.getAugmentIdentifier(this.augments[slot]);
        if ("machinePower".equals(id)) {
            this.energyConfig.setDefaultParams(this.energyConfig.maxPower + this.getBasePower(this.level), TileMachineBase.smallStorage);
            this.energyMod += 10;
            return true;
        }
        if ("machineSecondary".equals(id)) {
            this.secondaryChance -= 15;
            this.energyMod += 10;
            return true;
        }
        if (!this.augmentSecondaryNull && "machineSecondaryNull".equals(id)) {
            return this.augmentSecondaryNull = true;
        }
        return super.installAugmentToSlot(slot);
    }
    
    public int updateAccelerable() {
        return this.processTick();
    }
    
    public ItemStack func_70298_a(final int slot, final int amount) {
        final ItemStack stack = super.func_70298_a(slot, amount);
        if (ServerHelper.isServerWorld(this.field_145850_b) && slot <= this.getMaxInputSlot() && this.isActive && (this.inventory[slot].func_190926_b() || !this.hasValidInput())) {
            this.processOff();
        }
        return stack;
    }
    
    public void func_70299_a(final int slot, final ItemStack stack) {
        if (ServerHelper.isServerWorld(this.field_145850_b) && slot <= this.getMaxInputSlot() && this.isActive && !this.inventory[slot].func_190926_b() && (stack.func_190926_b() || !stack.func_77969_a(this.inventory[slot]) || !this.hasValidInput())) {
            this.processOff();
        }
        super.func_70299_a(slot, stack);
    }
    
    public void func_70296_d() {
        if (this.isActive && !this.hasValidInput()) {
            this.processOff();
        }
        super.func_70296_d();
    }
    
    public int getInfoEnergyPerTick() {
        if (!this.isActive) {
            return 0;
        }
        return this.calcEnergy();
    }
    
    public int getInfoMaxEnergyPerTick() {
        return this.energyConfig.maxPower;
    }
    
    public boolean setFacing(final int side, final boolean alternate) {
        if (side < 2 || side > 5) {
            return false;
        }
        this.sideCache[side] = 0;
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
                return TETextures.MACHINE_BOTTOM;
            }
            if (side == 1) {
                return TETextures.MACHINE_TOP;
            }
            return (side != this.facing) ? TETextures.MACHINE_SIDE : (this.isActive ? TETextures.MACHINE_ACTIVE[this.getType()] : TETextures.MACHINE_FACE[this.getType()]);
        }
        else {
            if (side < 6) {
                return TETextures.CONFIG[this.sideConfig.sideTypes[this.sideCache[side]]];
            }
            return TETextures.MACHINE_SIDE;
        }
    }
    
    public boolean hasFluidUnderlay() {
        return false;
    }
    
    public FluidStack getRenderFluid() {
        return null;
    }
    
    public int getColorMask(final BlockRenderLayer layer, final EnumFacing side) {
        return -1;
    }
    
    static {
        SIDE_CONFIGS = new SideConfig[BlockMachine.Type.values().length];
        ALT_SIDE_CONFIGS = new SideConfig[BlockMachine.Type.values().length];
        SLOT_CONFIGS = new SlotConfig[BlockMachine.Type.values().length];
        ENERGY_CONFIGS = new EnergyConfig[BlockMachine.Type.values().length];
        VALID_AUGMENTS = new HashSet[BlockMachine.Type.values().length];
        LIGHT_VALUES = new int[BlockMachine.Type.values().length];
        TileMachineBase.POWER_SCALING = new int[] { 100, 150, 200, 250, 300 };
        TileMachineBase.ENERGY_SCALING = new int[] { 100, 100, 100, 100, 100 };
        TileMachineBase.NUM_AUGMENTS = new byte[] { 0, 1, 2, 3, 4 };
        TileMachineBase.enableCreative = false;
        TileMachineBase.enableSecurity = true;
        TileMachineBase.enableUpgrades = true;
        TileMachineBase.customAugmentScaling = false;
        TileMachineBase.customPowerScaling = false;
        TileMachineBase.customEnergyScaling = false;
        TileMachineBase.disableAutoInput = false;
        TileMachineBase.disableAutoOutput = false;
        TileMachineBase.smallStorage = false;
        (VALID_AUGMENTS_BASE = new HashSet<String>()).add("machinePower");
    }
}
