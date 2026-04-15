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
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fluids.FluidStack;
import cofh.thermalexpansion.gui.container.machine.ContainerPulverizer;
import net.minecraft.tileentity.TileEntity;
import cofh.thermalexpansion.gui.client.machine.GuiPulverizer;
import net.minecraft.entity.player.InventoryPlayer;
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
import cofh.thermalexpansion.util.managers.machine.PulverizerManager;

public class TilePulverizer extends TileMachineBase
{
    private static final int TYPE;
    public static int basePower;
    public static final int FLUID_AMOUNT = 100;
    public static final int GEODE_ENERGY_MOD = 25;
    public static final int PETROTHEUM_ENERGY_MOD = 50;
    public static final int PETROTHEUM_SECONDARY_MOD = 25;
    private PulverizerManager.PulverizerRecipe curRecipe;
    private int inputTracker;
    private int outputTrackerPrimary;
    private int outputTrackerSecondary;
    private FluidTankCore tank;
    protected boolean augmentGeode;
    protected boolean augmentPetrotheum;
    protected boolean flagPetrotheum;
    
    public static void initialize() {
        TilePulverizer.SIDE_CONFIGS[TilePulverizer.TYPE] = new SideConfig();
        TilePulverizer.SIDE_CONFIGS[TilePulverizer.TYPE].numConfig = 7;
        TilePulverizer.SIDE_CONFIGS[TilePulverizer.TYPE].slotGroups = new int[][] { new int[0], { 0 }, { 1 }, { 2 }, { 1, 2 }, { 0, 1, 2 }, { 0, 1, 2 } };
        TilePulverizer.SIDE_CONFIGS[TilePulverizer.TYPE].sideTypes = new int[] { 0, 1, 2, 3, 4, 7, 8 };
        TilePulverizer.SIDE_CONFIGS[TilePulverizer.TYPE].defaultSides = new byte[] { 3, 1, 2, 2, 2, 2 };
        TilePulverizer.ALT_SIDE_CONFIGS[TilePulverizer.TYPE] = new SideConfig();
        TilePulverizer.ALT_SIDE_CONFIGS[TilePulverizer.TYPE].numConfig = 2;
        TilePulverizer.ALT_SIDE_CONFIGS[TilePulverizer.TYPE].slotGroups = new int[][] { new int[0], { 0 }, { 1 }, { 2 }, { 1, 2 }, { 0, 1, 2 }, { 0, 1, 2 } };
        TilePulverizer.ALT_SIDE_CONFIGS[TilePulverizer.TYPE].sideTypes = new int[] { 0, 7 };
        TilePulverizer.ALT_SIDE_CONFIGS[TilePulverizer.TYPE].defaultSides = new byte[] { 1, 1, 1, 1, 1, 1 };
        TilePulverizer.SLOT_CONFIGS[TilePulverizer.TYPE] = new SlotConfig();
        TilePulverizer.SLOT_CONFIGS[TilePulverizer.TYPE].allowInsertionSlot = new boolean[] { true, false, false, false };
        TilePulverizer.SLOT_CONFIGS[TilePulverizer.TYPE].allowExtractionSlot = new boolean[] { false, true, true, false };
        (TilePulverizer.VALID_AUGMENTS[TilePulverizer.TYPE] = new HashSet<String>()).add("machinePulverizerGeode");
        TilePulverizer.VALID_AUGMENTS[TilePulverizer.TYPE].add("machinePulverizerPetrotheum");
        TilePulverizer.VALID_AUGMENTS[TilePulverizer.TYPE].add("machineSecondary");
        TilePulverizer.VALID_AUGMENTS[TilePulverizer.TYPE].add("machineSecondaryNull");
        TilePulverizer.LIGHT_VALUES[TilePulverizer.TYPE] = 4;
        GameRegistry.registerTileEntity((Class)TilePulverizer.class, "thermalexpansion:machine_pulverizer");
        config();
    }
    
    public static void config() {
        final String category = "Machine.Pulverizer";
        BlockMachine.enable[TilePulverizer.TYPE] = ThermalExpansion.CONFIG.get(category, "Enable", true);
        final String comment = "Adjust this value to change the Energy consumption (in RF/t) for a Pulverizer. This base value will scale with block level and Augments.";
        TilePulverizer.basePower = ThermalExpansion.CONFIG.getConfiguration().getInt("BasePower", category, TilePulverizer.basePower, 10, 5000, comment);
        (TilePulverizer.ENERGY_CONFIGS[TilePulverizer.TYPE] = new EnergyConfig()).setDefaultParams(TilePulverizer.basePower, TilePulverizer.smallStorage);
    }
    
    public static int getPetrotheumOutputAmount(final ItemStack stack) {
        final int amount = stack.func_190916_E();
        return amount + Math.max(1, amount * 50 / 100);
    }
    
    public TilePulverizer() {
        this.tank = new FluidTankCore(4000);
        Arrays.fill(this.inventory = new ItemStack[4], ItemStack.field_190927_a);
        this.createAllSlots(this.inventory.length);
        this.tank.setLock(TFFluids.fluidPetrotheum);
    }
    
    public int getType() {
        return TilePulverizer.TYPE;
    }
    
    @Override
    protected boolean canStart() {
        if (this.inventory[0].func_190926_b() || this.energyStorage.getEnergyStored() <= 0) {
            return false;
        }
        this.getRecipe();
        if (this.curRecipe == null) {
            return false;
        }
        if (this.inventory[0].func_190916_E() < this.curRecipe.getInput().func_190916_E()) {
            return false;
        }
        final boolean augmentPetrotheumCheck = this.augmentPetrotheum && PulverizerManager.isOre(this.inventory[0]);
        if (augmentPetrotheumCheck && this.tank.getFluidAmount() < 100) {
            return false;
        }
        final ItemStack primaryItem = this.curRecipe.getPrimaryOutput();
        final ItemStack secondaryItem = this.curRecipe.getSecondaryOutput();
        if (!secondaryItem.func_190926_b() && !this.inventory[2].func_190926_b() && !this.augmentSecondaryNull) {
            if (!this.inventory[2].func_77969_a(secondaryItem)) {
                return false;
            }
            if (this.inventory[2].func_190916_E() + secondaryItem.func_190916_E() > secondaryItem.func_77976_d()) {
                return false;
            }
        }
        return this.inventory[1].func_190926_b() || (this.inventory[1].func_77969_a(primaryItem) && this.inventory[1].func_190916_E() + (augmentPetrotheumCheck ? getPetrotheumOutputAmount(primaryItem) : primaryItem.func_190916_E()) <= primaryItem.func_77976_d());
    }
    
    @Override
    protected boolean hasValidInput() {
        if (this.curRecipe == null) {
            this.getRecipe();
        }
        return this.curRecipe != null && (!this.augmentPetrotheum || !PulverizerManager.isOre(this.inventory[0]) || this.tank.getFluidAmount() >= 100) && this.curRecipe.getInput().func_190916_E() <= this.inventory[0].func_190916_E();
    }
    
    @Override
    protected void clearRecipe() {
        this.curRecipe = null;
    }
    
    @Override
    protected void getRecipe() {
        this.curRecipe = PulverizerManager.getRecipe(this.inventory[0]);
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
        final boolean augmentPetrotheumCheck = this.augmentPetrotheum && PulverizerManager.isOre(this.inventory[0]) && this.tank.getFluidAmount() >= 100;
        if (augmentPetrotheumCheck) {
            if (this.inventory[1].func_190926_b()) {
                this.inventory[1] = ItemHelper.cloneStack(primaryItem, getPetrotheumOutputAmount(primaryItem));
            }
            else {
                this.inventory[1].func_190917_f(getPetrotheumOutputAmount(primaryItem));
            }
            this.tank.modifyFluidStored(-100);
        }
        else if (this.inventory[1].func_190926_b()) {
            this.inventory[1] = ItemHelper.cloneStack(primaryItem);
        }
        else {
            this.inventory[1].func_190917_f(primaryItem.func_190916_E());
        }
        if (!secondaryItem.func_190926_b()) {
            int modifiedChance = augmentPetrotheumCheck ? (this.secondaryChance - 25) : this.secondaryChance;
            modifiedChance = MathHelper.clamp(modifiedChance, 5, 100);
            final int recipeChance = this.curRecipe.getSecondaryOutputChance();
            if (recipeChance >= 100 || this.field_145850_b.field_73012_v.nextInt(modifiedChance) < recipeChance) {
                if (this.inventory[2].func_190926_b()) {
                    this.inventory[2] = ItemHelper.cloneStack(secondaryItem);
                }
                else if (this.inventory[2].func_77969_a(secondaryItem)) {
                    this.inventory[2].func_190917_f(secondaryItem.func_190916_E());
                }
                if (recipeChance > modifiedChance && this.field_145850_b.field_73012_v.nextInt(100) < recipeChance - modifiedChance) {
                    this.inventory[2].func_190917_f(secondaryItem.func_190916_E());
                }
                if (this.inventory[2].func_190916_E() > this.inventory[2].func_77976_d()) {
                    this.inventory[2].func_190920_e(this.inventory[2].func_77976_d());
                }
            }
        }
        this.inventory[0].func_190918_g(this.curRecipe.getInput().func_190916_E());
        if (this.inventory[0].func_190916_E() <= 0) {
            this.inventory[0] = ItemStack.field_190927_a;
        }
    }
    
    @Override
    protected void transferInput() {
        if (!this.getTransferIn()) {
            return;
        }
        for (int i = this.inputTracker + 1; i <= this.inputTracker + 6; ++i) {
            final int side = i % 6;
            if (SideConfig.isPrimaryInput(this.sideConfig.sideTypes[this.sideCache[side]]) && this.extractItem(0, TilePulverizer.ITEM_TRANSFER[this.level], EnumFacing.field_82609_l[side])) {
                this.inputTracker = side;
                break;
            }
        }
    }
    
    @Override
    protected void transferOutput() {
        if (!this.getTransferOut()) {
            return;
        }
        if (!this.inventory[1].func_190926_b()) {
            for (int i = this.outputTrackerPrimary + 1; i <= this.outputTrackerPrimary + 6; ++i) {
                final int side = i % 6;
                if (SideConfig.isPrimaryOutput(this.sideConfig.sideTypes[this.sideCache[side]]) && this.transferItem(1, TilePulverizer.ITEM_TRANSFER[this.level], EnumFacing.field_82609_l[side])) {
                    this.outputTrackerPrimary = side;
                    break;
                }
            }
        }
        if (this.inventory[2].func_190926_b()) {
            return;
        }
        for (int i = this.outputTrackerSecondary + 1; i <= this.outputTrackerSecondary + 6; ++i) {
            final int side = i % 6;
            if (SideConfig.isSecondaryOutput(this.sideConfig.sideTypes[this.sideCache[side]]) && this.transferItem(2, TilePulverizer.ITEM_TRANSFER[this.level], EnumFacing.field_82609_l[side])) {
                this.outputTrackerSecondary = side;
                break;
            }
        }
    }
    
    public Object getGuiClient(final InventoryPlayer inventory) {
        return new GuiPulverizer(inventory, (TileEntity)this);
    }
    
    public Object getGuiServer(final InventoryPlayer inventory) {
        return new ContainerPulverizer(inventory, (TileEntity)this);
    }
    
    public FluidTankCore getTank() {
        return this.tank;
    }
    
    public FluidStack getTankFluid() {
        return this.tank.getFluid();
    }
    
    public boolean augmentPetrotheum() {
        return this.augmentPetrotheum && this.flagPetrotheum;
    }
    
    public boolean fluidArrow() {
        return this.augmentPetrotheum && this.tank.getFluidAmount() >= 100 && PulverizerManager.isOre(this.inventory[0]);
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.inputTracker = nbt.func_74762_e("TrackIn");
        this.outputTrackerPrimary = nbt.func_74762_e("TrackOut");
        this.outputTrackerSecondary = nbt.func_74762_e("TrackOut2");
        this.tank.readFromNBT(nbt);
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        nbt.func_74768_a("TrackIn", this.inputTracker);
        nbt.func_74768_a("TrackOut", this.outputTrackerPrimary);
        nbt.func_74768_a("TrackOut2", this.outputTrackerSecondary);
        this.tank.writeToNBT(nbt);
        return nbt;
    }
    
    @Override
    public PacketBase getGuiPacket() {
        final PacketBase payload = super.getGuiPacket();
        payload.addBool(this.augmentPetrotheum);
        payload.addFluidStack(this.tank.getFluid());
        return payload;
    }
    
    @Override
    protected void handleGuiPacket(final PacketBase payload) {
        super.handleGuiPacket(payload);
        this.augmentPetrotheum = payload.getBool();
        this.flagPetrotheum = this.augmentPetrotheum;
        this.tank.setFluid(payload.getFluidStack());
    }
    
    @Override
    protected void preAugmentInstall() {
        super.preAugmentInstall();
        this.augmentGeode = false;
        this.augmentPetrotheum = false;
    }
    
    @Override
    protected void postAugmentInstall() {
        super.postAugmentInstall();
        if (!this.augmentPetrotheum) {
            this.tank.drain(this.tank.getCapacity(), true);
        }
    }
    
    @Override
    protected boolean installAugmentToSlot(final int slot) {
        final String id = AugmentHelper.getAugmentIdentifier(this.augments[slot]);
        if (!this.augmentGeode && "machinePulverizerGeode".equals(id)) {
            this.augmentGeode = true;
            this.hasModeAugment = true;
            this.energyMod += 25;
            return true;
        }
        if (!this.augmentPetrotheum && "machinePulverizerPetrotheum".equals(id)) {
            this.augmentPetrotheum = true;
            this.hasModeAugment = true;
            this.energyMod += 50;
            this.tank.setLock(TFFluids.fluidPetrotheum);
            return true;
        }
        return super.installAugmentToSlot(slot);
    }
    
    public boolean func_94041_b(final int slot, final ItemStack stack) {
        return slot != 0 || PulverizerManager.recipeExists(stack);
    }
    
    public SoundEvent getSoundEvent() {
        return TEProps.enableSounds ? TESounds.machinePulverizer : null;
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing from) {
        return super.hasCapability((Capability)capability, from) || (this.augmentPetrotheum && capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY);
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing from) {
        if (this.augmentPetrotheum && capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)new IFluidHandler() {
                public IFluidTankProperties[] getTankProperties() {
                    final FluidTankInfo info = TilePulverizer.this.tank.getInfo();
                    return new IFluidTankProperties[] { (IFluidTankProperties)new FluidTankProperties(info.fluid, info.capacity, true, false) };
                }
                
                public int fill(final FluidStack resource, final boolean doFill) {
                    return TilePulverizer.this.tank.fill(resource, doFill);
                }
                
                @Nullable
                public FluidStack drain(final FluidStack resource, final boolean doDrain) {
                    if (TilePulverizer.this.isActive) {
                        return null;
                    }
                    if (from == null || SideConfig.allowExtraction(TilePulverizer.this.sideConfig.sideTypes[TilePulverizer.this.sideCache[from.ordinal()]])) {
                        return TilePulverizer.this.tank.drain(resource, doDrain);
                    }
                    return null;
                }
                
                @Nullable
                public FluidStack drain(final int maxDrain, final boolean doDrain) {
                    if (TilePulverizer.this.isActive) {
                        return null;
                    }
                    if (from == null || SideConfig.allowExtraction(TilePulverizer.this.sideConfig.sideTypes[TilePulverizer.this.sideCache[from.ordinal()]])) {
                        return TilePulverizer.this.tank.drain(maxDrain, doDrain);
                    }
                    return null;
                }
            });
        }
        return (T)super.getCapability((Capability)capability, from);
    }
    
    static {
        TYPE = BlockMachine.Type.PULVERIZER.getMetadata();
        TilePulverizer.basePower = 20;
    }
}
