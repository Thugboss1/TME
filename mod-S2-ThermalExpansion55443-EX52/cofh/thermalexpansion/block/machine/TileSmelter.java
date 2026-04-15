// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.block.machine;

import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidTankInfo;
import net.minecraftforge.fluids.capability.FluidTankProperties;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.common.capabilities.Capability;
import cofh.thermalexpansion.init.TESounds;
import cofh.thermalexpansion.init.TEProps;
import net.minecraft.util.SoundEvent;
import cofh.core.util.helpers.AugmentHelper;
import cofh.core.network.PacketBase;
import net.minecraftforge.fluids.FluidStack;
import cofh.thermalexpansion.gui.container.machine.ContainerSmelter;
import net.minecraft.tileentity.TileEntity;
import cofh.thermalexpansion.gui.client.machine.GuiSmelter;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import cofh.core.util.helpers.MathHelper;
import cofh.core.util.helpers.ItemHelper;
import cofh.thermalfoundation.init.TFFluids;
import java.util.Arrays;
import net.minecraft.item.ItemStack;
import cofh.core.util.core.EnergyConfig;
import cofh.thermalexpansion.ThermalExpansion;
import net.minecraftforge.fml.common.registry.GameRegistry;
import java.util.HashSet;
import cofh.core.util.core.SlotConfig;
import cofh.core.util.core.SideConfig;
import cofh.core.fluid.FluidTankCore;
import cofh.thermalexpansion.util.managers.machine.SmelterManager;

public class TileSmelter extends TileMachineBase
{
    private static final int TYPE;
    public static int basePower;
    public static final int FLUID_AMOUNT = 100;
    public static final int PYROTHEUM_ENERGY_MOD = 50;
    public static final int PYROTHEUM_SECONDARY_MOD = 30;
    private SmelterManager.SmelterRecipe curRecipe;
    private int inputTrackerPrimary;
    private int inputTrackerSecondary;
    private int outputTrackerPrimary;
    private int outputTrackerSecondary;
    public boolean lockPrimary;
    private FluidTankCore tank;
    protected boolean augmentPyrotheum;
    protected boolean flagPyrotheum;
    
    public static void initialize() {
        TileSmelter.SIDE_CONFIGS[TileSmelter.TYPE] = new SideConfig();
        TileSmelter.SIDE_CONFIGS[TileSmelter.TYPE].numConfig = 9;
        TileSmelter.SIDE_CONFIGS[TileSmelter.TYPE].slotGroups = new int[][] { new int[0], { 0, 1 }, { 2 }, { 3 }, { 2, 3 }, { 0 }, { 1 }, { 0, 1, 2, 3 }, { 0, 1, 2, 3 } };
        TileSmelter.SIDE_CONFIGS[TileSmelter.TYPE].sideTypes = new int[] { 0, 1, 2, 3, 4, 5, 6, 7, 8 };
        TileSmelter.SIDE_CONFIGS[TileSmelter.TYPE].defaultSides = new byte[] { 3, 1, 2, 2, 2, 2 };
        TileSmelter.ALT_SIDE_CONFIGS[TileSmelter.TYPE] = new SideConfig();
        TileSmelter.ALT_SIDE_CONFIGS[TileSmelter.TYPE].numConfig = 2;
        TileSmelter.ALT_SIDE_CONFIGS[TileSmelter.TYPE].slotGroups = new int[][] { new int[0], { 0, 1 }, { 2 }, { 3 }, { 2, 3 }, { 0 }, { 1 }, { 0, 1, 2, 3 }, { 0, 1, 2, 3 } };
        TileSmelter.ALT_SIDE_CONFIGS[TileSmelter.TYPE].sideTypes = new int[] { 0, 7 };
        TileSmelter.ALT_SIDE_CONFIGS[TileSmelter.TYPE].defaultSides = new byte[] { 1, 1, 1, 1, 1, 1 };
        TileSmelter.SLOT_CONFIGS[TileSmelter.TYPE] = new SlotConfig();
        TileSmelter.SLOT_CONFIGS[TileSmelter.TYPE].allowInsertionSlot = new boolean[] { true, true, false, false, false };
        TileSmelter.SLOT_CONFIGS[TileSmelter.TYPE].allowExtractionSlot = new boolean[] { false, false, true, true, false };
        (TileSmelter.VALID_AUGMENTS[TileSmelter.TYPE] = new HashSet<String>()).add("machineSmelterFlux");
        TileSmelter.VALID_AUGMENTS[TileSmelter.TYPE].add("machineSmelterPyrotheum");
        TileSmelter.VALID_AUGMENTS[TileSmelter.TYPE].add("machineSecondary");
        TileSmelter.VALID_AUGMENTS[TileSmelter.TYPE].add("machineSecondaryNull");
        TileSmelter.LIGHT_VALUES[TileSmelter.TYPE] = 14;
        GameRegistry.registerTileEntity((Class)TileSmelter.class, "thermalexpansion:machine_smelter");
        config();
    }
    
    public static void config() {
        final String category = "Machine.Smelter";
        BlockMachine.enable[TileSmelter.TYPE] = ThermalExpansion.CONFIG.get(category, "Enable", true);
        final String comment = "Adjust this value to change the Energy consumption (in RF/t) for an Induction Smelter. This base value will scale with block level and Augments.";
        TileSmelter.basePower = ThermalExpansion.CONFIG.getConfiguration().getInt("BasePower", category, TileSmelter.basePower, 10, 5000, comment);
        (TileSmelter.ENERGY_CONFIGS[TileSmelter.TYPE] = new EnergyConfig()).setDefaultParams(TileSmelter.basePower, TileSmelter.smallStorage);
    }
    
    public static int getPyrotheumOutputAmount(final ItemStack stack) {
        final int amount = stack.func_190916_E();
        return amount + Math.max(1, amount * 50 / 100);
    }
    
    public TileSmelter() {
        this.lockPrimary = true;
        this.tank = new FluidTankCore(4000);
        Arrays.fill(this.inventory = new ItemStack[5], ItemStack.field_190927_a);
        this.createAllSlots(this.inventory.length);
        this.tank.setLock(TFFluids.fluidPyrotheum);
    }
    
    public int getType() {
        return TileSmelter.TYPE;
    }
    
    public int getMaxInputSlot() {
        return 1;
    }
    
    @Override
    protected boolean canStart() {
        if (this.inventory[0].func_190926_b() || this.inventory[1].func_190926_b() || this.energyStorage.getEnergyStored() <= 0) {
            return false;
        }
        this.getRecipe();
        if (this.curRecipe == null) {
            return false;
        }
        if (SmelterManager.isRecipeReversed(this.inventory[0], this.inventory[1])) {
            if (this.curRecipe.getPrimaryInput().func_190916_E() > this.inventory[1].func_190916_E() || this.curRecipe.getSecondaryInput().func_190916_E() > this.inventory[0].func_190916_E()) {
                return false;
            }
        }
        else if (this.curRecipe.getPrimaryInput().func_190916_E() > this.inventory[0].func_190916_E() || this.curRecipe.getSecondaryInput().func_190916_E() > this.inventory[1].func_190916_E()) {
            return false;
        }
        final boolean augmentPyrotheumCheck = this.augmentPyrotheum && (SmelterManager.isOre(this.inventory[0]) || SmelterManager.isOre(this.inventory[1]));
        if (augmentPyrotheumCheck && this.tank.getFluidAmount() < 100) {
            return false;
        }
        final ItemStack primaryItem = this.curRecipe.getPrimaryOutput();
        final ItemStack secondaryItem = this.curRecipe.getSecondaryOutput();
        if (!secondaryItem.func_190926_b() && !this.inventory[3].func_190926_b() && !this.augmentSecondaryNull) {
            if (!this.inventory[3].func_77969_a(secondaryItem)) {
                return false;
            }
            if (this.inventory[3].func_190916_E() + secondaryItem.func_190916_E() > secondaryItem.func_77976_d()) {
                return false;
            }
        }
        return this.inventory[2].func_190926_b() || (this.inventory[2].func_77969_a(primaryItem) && this.inventory[2].func_190916_E() + (augmentPyrotheumCheck ? getPyrotheumOutputAmount(primaryItem) : primaryItem.func_190916_E()) <= primaryItem.func_77976_d());
    }
    
    @Override
    protected boolean hasValidInput() {
        if (this.curRecipe == null) {
            this.getRecipe();
        }
        if (this.curRecipe == null) {
            return false;
        }
        if (this.augmentPyrotheum && (SmelterManager.isOre(this.inventory[0]) || SmelterManager.isOre(this.inventory[1])) && this.tank.getFluidAmount() < 100) {
            return false;
        }
        if (SmelterManager.isRecipeReversed(this.inventory[0], this.inventory[1])) {
            return this.curRecipe.getPrimaryInput().func_190916_E() <= this.inventory[1].func_190916_E() && this.curRecipe.getSecondaryInput().func_190916_E() <= this.inventory[0].func_190916_E();
        }
        return this.curRecipe.getPrimaryInput().func_190916_E() <= this.inventory[0].func_190916_E() && this.curRecipe.getSecondaryInput().func_190916_E() <= this.inventory[1].func_190916_E();
    }
    
    @Override
    protected void clearRecipe() {
        this.curRecipe = null;
    }
    
    @Override
    protected void getRecipe() {
        this.curRecipe = SmelterManager.getRecipe(this.inventory[1], this.inventory[0]);
    }
    
    @Override
    protected void processStart() {
        this.processMax = this.curRecipe.getEnergy() * this.energyMod / 100;
        this.processRem = this.processMax;
    }
    
    @Override
    protected void processFinish() {
        if (this.curRecipe == null) {
            this.getRecipe();
        }
        if (this.curRecipe == null) {
            this.processOff();
            return;
        }
        final ItemStack primaryItem = this.curRecipe.getPrimaryOutput();
        final ItemStack secondaryItem = this.curRecipe.getSecondaryOutput();
        final boolean augmentPyrotheumCheck = this.augmentPyrotheum && (SmelterManager.isOre(this.inventory[0]) || SmelterManager.isOre(this.inventory[1])) && this.tank.getFluidAmount() >= 100;
        if (augmentPyrotheumCheck) {
            if (this.inventory[2].func_190926_b()) {
                this.inventory[2] = ItemHelper.cloneStack(primaryItem, getPyrotheumOutputAmount(primaryItem));
            }
            else {
                this.inventory[2].func_190917_f(getPyrotheumOutputAmount(primaryItem));
            }
            this.tank.modifyFluidStored(-100);
        }
        else if (this.inventory[2].func_190926_b()) {
            this.inventory[2] = ItemHelper.cloneStack(primaryItem);
        }
        else {
            this.inventory[2].func_190917_f(primaryItem.func_190916_E());
        }
        if (!secondaryItem.func_190926_b()) {
            int modifiedChance = augmentPyrotheumCheck ? (this.secondaryChance - 30) : this.secondaryChance;
            modifiedChance = MathHelper.clamp(modifiedChance, 5, 100);
            final int recipeChance = this.curRecipe.getSecondaryOutputChance();
            if (recipeChance >= 100 || this.field_145850_b.field_73012_v.nextInt(modifiedChance) < recipeChance) {
                if (this.inventory[3].func_190926_b()) {
                    this.inventory[3] = ItemHelper.cloneStack(secondaryItem);
                }
                else if (this.inventory[3].func_77969_a(secondaryItem)) {
                    this.inventory[3].func_190917_f(secondaryItem.func_190916_E());
                }
                if (recipeChance > modifiedChance && this.field_145850_b.field_73012_v.nextInt(100) < recipeChance - modifiedChance) {
                    this.inventory[3].func_190917_f(secondaryItem.func_190916_E());
                }
                if (this.inventory[3].func_190916_E() > this.inventory[3].func_77976_d()) {
                    this.inventory[3].func_190920_e(this.inventory[3].func_77976_d());
                }
            }
        }
        if (this.curRecipe.hasFlux()) {
            final int countInput = this.curRecipe.getPrimaryInput().func_190916_E();
            final int countFlux = this.curRecipe.getSecondaryInput().func_190916_E();
            if (this.reuseChance > 0) {
                if (SmelterManager.isItemFlux(this.inventory[0])) {
                    if (this.field_145850_b.field_73012_v.nextInt(100) >= this.reuseChance) {
                        this.inventory[0].func_190918_g(countFlux);
                    }
                    this.inventory[1].func_190918_g(countInput);
                }
                else {
                    if (this.field_145850_b.field_73012_v.nextInt(100) >= this.reuseChance) {
                        this.inventory[1].func_190918_g(countFlux);
                    }
                    this.inventory[0].func_190918_g(countInput);
                }
            }
            else if (SmelterManager.isItemFlux(this.inventory[0])) {
                this.inventory[0].func_190918_g(countFlux);
                this.inventory[1].func_190918_g(countInput);
            }
            else {
                this.inventory[1].func_190918_g(countFlux);
                this.inventory[0].func_190918_g(countInput);
            }
        }
        else {
            final int count1 = this.curRecipe.getPrimaryInput().func_190916_E();
            final int count2 = this.curRecipe.getSecondaryInput().func_190916_E();
            if (SmelterManager.isRecipeReversed(this.inventory[0], this.inventory[1])) {
                this.inventory[1].func_190918_g(count1);
                this.inventory[0].func_190918_g(count2);
            }
            else {
                this.inventory[0].func_190918_g(count1);
                this.inventory[1].func_190918_g(count2);
            }
        }
        if (this.inventory[0].func_190916_E() <= 0) {
            this.inventory[0] = ItemStack.field_190927_a;
        }
        if (this.inventory[1].func_190916_E() <= 0) {
            this.inventory[1] = ItemStack.field_190927_a;
        }
    }
    
    @Override
    protected void transferInput() {
        if (!this.getTransferIn()) {
            return;
        }
        for (int i = this.inputTrackerPrimary + 1; i <= this.inputTrackerPrimary + 6; ++i) {
            final int side = i % 6;
            if (SideConfig.isPrimaryInput(this.sideConfig.sideTypes[this.sideCache[side]]) && this.extractItem(0, TileSmelter.ITEM_TRANSFER[this.level], EnumFacing.field_82609_l[side])) {
                this.inputTrackerPrimary = side;
                break;
            }
        }
        for (int i = this.inputTrackerSecondary + 1; i <= this.inputTrackerSecondary + 6; ++i) {
            final int side = i % 6;
            if (SideConfig.isSecondaryInput(this.sideConfig.sideTypes[this.sideCache[side]]) && this.extractItem(1, TileSmelter.ITEM_TRANSFER[this.level], EnumFacing.field_82609_l[side])) {
                this.inputTrackerSecondary = side;
                break;
            }
        }
    }
    
    @Override
    protected void transferOutput() {
        if (!this.getTransferOut()) {
            return;
        }
        if (!this.inventory[2].func_190926_b()) {
            for (int i = this.outputTrackerPrimary + 1; i <= this.outputTrackerPrimary + 6; ++i) {
                final int side = i % 6;
                if (SideConfig.isPrimaryOutput(this.sideConfig.sideTypes[this.sideCache[side]]) && this.transferItem(2, TileSmelter.ITEM_TRANSFER[this.level], EnumFacing.field_82609_l[side])) {
                    this.outputTrackerPrimary = side;
                    break;
                }
            }
        }
        if (this.inventory[3].func_190926_b()) {
            return;
        }
        for (int i = this.outputTrackerSecondary + 1; i <= this.outputTrackerSecondary + 6; ++i) {
            final int side = i % 6;
            if (SideConfig.isSecondaryOutput(this.sideConfig.sideTypes[this.sideCache[side]]) && this.transferItem(3, TileSmelter.ITEM_TRANSFER[this.level], EnumFacing.field_82609_l[side])) {
                this.outputTrackerSecondary = side;
                break;
            }
        }
    }
    
    protected boolean readPortableTagInternal(final EntityPlayer player, final NBTTagCompound tag) {
        if (!super.readPortableTagInternal(player, tag)) {
            return false;
        }
        this.lockPrimary = tag.func_74767_n("SlotLock");
        return true;
    }
    
    protected boolean writePortableTagInternal(final EntityPlayer player, final NBTTagCompound tag) {
        if (!super.writePortableTagInternal(player, tag)) {
            return false;
        }
        tag.func_74757_a("SlotLock", this.lockPrimary);
        return true;
    }
    
    public Object getGuiClient(final InventoryPlayer inventory) {
        return new GuiSmelter(inventory, (TileEntity)this);
    }
    
    public Object getGuiServer(final InventoryPlayer inventory) {
        return new ContainerSmelter(inventory, (TileEntity)this);
    }
    
    public FluidTankCore getTank() {
        return this.tank;
    }
    
    public FluidStack getTankFluid() {
        return this.tank.getFluid();
    }
    
    public boolean augmentPyrotheum() {
        return this.augmentPyrotheum && this.flagPyrotheum;
    }
    
    public boolean fluidArrow() {
        return this.augmentPyrotheum && this.tank.getFluidAmount() >= 100 && (SmelterManager.isOre(this.inventory[0]) || SmelterManager.isOre(this.inventory[1]));
    }
    
    public void setMode(final boolean mode) {
        final boolean lastMode = this.lockPrimary;
        this.lockPrimary = mode;
        this.sendModePacket();
        this.lockPrimary = lastMode;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.inputTrackerPrimary = nbt.func_74762_e("TrackIn");
        this.inputTrackerSecondary = nbt.func_74762_e("TrackIn2");
        this.outputTrackerPrimary = nbt.func_74762_e("TrackOut");
        this.outputTrackerSecondary = nbt.func_74762_e("TrackOut2");
        this.lockPrimary = nbt.func_74767_n("SlotLock");
        this.tank.readFromNBT(nbt);
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        nbt.func_74768_a("TrackIn", this.inputTrackerPrimary);
        nbt.func_74768_a("TrackIn2", this.inputTrackerSecondary);
        nbt.func_74768_a("TrackOut", this.outputTrackerPrimary);
        nbt.func_74768_a("TrackOut2", this.outputTrackerSecondary);
        nbt.func_74757_a("SlotLock", this.lockPrimary);
        this.tank.writeToNBT(nbt);
        return nbt;
    }
    
    public PacketBase getModePacket() {
        final PacketBase payload = super.getModePacket();
        payload.addBool(this.lockPrimary);
        return payload;
    }
    
    protected void handleModePacket(final PacketBase payload) {
        super.handleModePacket(payload);
        this.lockPrimary = payload.getBool();
        this.callNeighborTileChange();
    }
    
    @Override
    public PacketBase getGuiPacket() {
        final PacketBase payload = super.getGuiPacket();
        payload.addBool(this.lockPrimary);
        payload.addBool(this.augmentPyrotheum);
        payload.addFluidStack(this.tank.getFluid());
        return payload;
    }
    
    @Override
    protected void handleGuiPacket(final PacketBase payload) {
        super.handleGuiPacket(payload);
        this.lockPrimary = payload.getBool();
        this.augmentPyrotheum = payload.getBool();
        this.flagPyrotheum = this.augmentPyrotheum;
        this.tank.setFluid(payload.getFluidStack());
    }
    
    @Override
    protected void preAugmentInstall() {
        super.preAugmentInstall();
        this.augmentPyrotheum = false;
    }
    
    @Override
    protected void postAugmentInstall() {
        super.postAugmentInstall();
        if (!this.augmentPyrotheum) {
            this.tank.drain(this.tank.getCapacity(), true);
        }
    }
    
    @Override
    protected boolean installAugmentToSlot(final int slot) {
        final String id = AugmentHelper.getAugmentIdentifier(this.augments[slot]);
        if ("machineSmelterFlux".equals(id)) {
            this.reuseChance += 15;
            this.energyMod += 15;
        }
        if (!this.augmentPyrotheum && "machineSmelterPyrotheum".equals(id)) {
            this.augmentPyrotheum = true;
            this.hasModeAugment = true;
            this.energyMod += 50;
            this.tank.setLock(TFFluids.fluidPyrotheum);
            return true;
        }
        return super.installAugmentToSlot(slot);
    }
    
    public boolean func_94041_b(final int slot, final ItemStack stack) {
        if (this.lockPrimary) {
            if (slot == 0) {
                return SmelterManager.isItemFlux(stack);
            }
            if (slot == 1) {
                return !SmelterManager.isItemFlux(stack) && SmelterManager.isItemValid(stack);
            }
        }
        return slot > 1 || SmelterManager.isItemValid(stack);
    }
    
    public SoundEvent getSoundEvent() {
        return TEProps.enableSounds ? TESounds.machineSmelter : null;
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing from) {
        return super.hasCapability((Capability)capability, from) || (this.augmentPyrotheum && capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY);
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing from) {
        if (this.augmentPyrotheum && capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)new IFluidHandler() {
                public IFluidTankProperties[] getTankProperties() {
                    final FluidTankInfo info = TileSmelter.this.tank.getInfo();
                    return new IFluidTankProperties[] { (IFluidTankProperties)new FluidTankProperties(info.fluid, info.capacity, true, false) };
                }
                
                public int fill(final FluidStack resource, final boolean doFill) {
                    return TileSmelter.this.tank.fill(resource, doFill);
                }
                
                @Nullable
                public FluidStack drain(final FluidStack resource, final boolean doDrain) {
                    if (TileSmelter.this.isActive) {
                        return null;
                    }
                    if (from == null || SideConfig.allowExtraction(TileSmelter.this.sideConfig.sideTypes[TileSmelter.this.sideCache[from.ordinal()]])) {
                        return TileSmelter.this.tank.drain(resource, doDrain);
                    }
                    return null;
                }
                
                @Nullable
                public FluidStack drain(final int maxDrain, final boolean doDrain) {
                    if (TileSmelter.this.isActive) {
                        return null;
                    }
                    if (from == null || SideConfig.allowExtraction(TileSmelter.this.sideConfig.sideTypes[TileSmelter.this.sideCache[from.ordinal()]])) {
                        return TileSmelter.this.tank.drain(maxDrain, doDrain);
                    }
                    return null;
                }
            });
        }
        return (T)super.getCapability((Capability)capability, from);
    }
    
    static {
        TYPE = BlockMachine.Type.SMELTER.getMetadata();
        TileSmelter.basePower = 20;
    }
}
