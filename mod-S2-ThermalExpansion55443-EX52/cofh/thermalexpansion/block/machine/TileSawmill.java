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
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import cofh.core.network.PacketBase;
import net.minecraft.nbt.NBTTagCompound;
import cofh.thermalexpansion.gui.container.machine.ContainerSawmill;
import cofh.thermalexpansion.gui.client.machine.GuiSawmill;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.tileentity.TileEntity;
import cofh.core.util.helpers.FluidHelper;
import net.minecraft.util.EnumFacing;
import cofh.core.util.helpers.ItemHelper;
import cofh.thermalexpansion.util.managers.device.TapperManager;
import java.util.Arrays;
import net.minecraft.item.ItemStack;
import cofh.thermalfoundation.init.TFFluids;
import cofh.core.util.core.EnergyConfig;
import cofh.thermalexpansion.ThermalExpansion;
import net.minecraftforge.fml.common.registry.GameRegistry;
import java.util.HashSet;
import cofh.core.util.core.SlotConfig;
import cofh.core.util.core.SideConfig;
import net.minecraftforge.fluids.FluidStack;
import cofh.core.fluid.FluidTankCore;
import cofh.thermalexpansion.util.managers.machine.SawmillManager;

public class TileSawmill extends TileMachineBase
{
    private static final int TYPE;
    public static int basePower;
    public static final int TAPPER_ENERGY_MOD = 50;
    private SawmillManager.SawmillRecipe curRecipe;
    private int inputTracker;
    private int outputTrackerPrimary;
    private int outputTrackerSecondary;
    private int outputTrackerFluid;
    private FluidTankCore tank;
    private FluidStack renderFluid;
    protected boolean augmentTapper;
    protected boolean flagTapper;
    
    public static void initialize() {
        TileSawmill.SIDE_CONFIGS[TileSawmill.TYPE] = new SideConfig();
        TileSawmill.SIDE_CONFIGS[TileSawmill.TYPE].numConfig = 7;
        TileSawmill.SIDE_CONFIGS[TileSawmill.TYPE].slotGroups = new int[][] { new int[0], { 0 }, { 1 }, { 2 }, { 1, 2 }, { 0, 1, 2 }, { 0, 1, 2 } };
        TileSawmill.SIDE_CONFIGS[TileSawmill.TYPE].sideTypes = new int[] { 0, 1, 2, 3, 4, 7, 8 };
        TileSawmill.SIDE_CONFIGS[TileSawmill.TYPE].defaultSides = new byte[] { 3, 1, 2, 2, 2, 2 };
        TileSawmill.ALT_SIDE_CONFIGS[TileSawmill.TYPE] = new SideConfig();
        TileSawmill.ALT_SIDE_CONFIGS[TileSawmill.TYPE].numConfig = 2;
        TileSawmill.ALT_SIDE_CONFIGS[TileSawmill.TYPE].slotGroups = new int[][] { new int[0], { 0 }, { 1 }, { 2 }, { 1, 2 }, { 0, 1, 2 }, { 0, 1, 2 } };
        TileSawmill.ALT_SIDE_CONFIGS[TileSawmill.TYPE].sideTypes = new int[] { 0, 7 };
        TileSawmill.ALT_SIDE_CONFIGS[TileSawmill.TYPE].defaultSides = new byte[] { 1, 1, 1, 1, 1, 1 };
        TileSawmill.SLOT_CONFIGS[TileSawmill.TYPE] = new SlotConfig();
        TileSawmill.SLOT_CONFIGS[TileSawmill.TYPE].allowInsertionSlot = new boolean[] { true, false, false, false };
        TileSawmill.SLOT_CONFIGS[TileSawmill.TYPE].allowExtractionSlot = new boolean[] { false, true, true, false };
        (TileSawmill.VALID_AUGMENTS[TileSawmill.TYPE] = new HashSet<String>()).add("machineSawmillTapper");
        TileSawmill.VALID_AUGMENTS[TileSawmill.TYPE].add("machineSecondary");
        TileSawmill.VALID_AUGMENTS[TileSawmill.TYPE].add("machineSecondaryNull");
        GameRegistry.registerTileEntity((Class)TileSawmill.class, "thermalexpansion:machine_sawmill");
        config();
    }
    
    public static void config() {
        final String category = "Machine.Sawmill";
        BlockMachine.enable[TileSawmill.TYPE] = ThermalExpansion.CONFIG.get(category, "Enable", true);
        final String comment = "Adjust this value to change the Energy consumption (in RF/t) for a Sawmill. This base value will scale with block level and Augments.";
        TileSawmill.basePower = ThermalExpansion.CONFIG.getConfiguration().getInt("BasePower", category, TileSawmill.basePower, 10, 5000, comment);
        (TileSawmill.ENERGY_CONFIGS[TileSawmill.TYPE] = new EnergyConfig()).setDefaultParams(TileSawmill.basePower, TileSawmill.smallStorage);
    }
    
    public TileSawmill() {
        this.tank = new FluidTankCore(4000);
        this.renderFluid = new FluidStack(TFFluids.fluidResin, 0);
        Arrays.fill(this.inventory = new ItemStack[4], ItemStack.field_190927_a);
        this.createAllSlots(this.inventory.length);
    }
    
    public int getType() {
        return TileSawmill.TYPE;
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
        return this.inventory[1].func_190926_b() || (this.inventory[1].func_77969_a(primaryItem) && this.inventory[1].func_190916_E() + primaryItem.func_190916_E() <= primaryItem.func_77976_d());
    }
    
    @Override
    protected boolean hasValidInput() {
        if (this.curRecipe == null) {
            this.getRecipe();
        }
        return this.curRecipe != null && this.curRecipe.getInput().func_190916_E() <= this.inventory[0].func_190916_E();
    }
    
    @Override
    protected void clearRecipe() {
        this.curRecipe = null;
    }
    
    @Override
    protected void getRecipe() {
        this.curRecipe = SawmillManager.getRecipe(this.inventory[0]);
    }
    
    @Override
    protected void processStart() {
        if (this.augmentTapper && TapperManager.mappingExists(this.inventory[0])) {
            this.renderFluid = new FluidStack(TapperManager.getFluid(this.inventory[0]).copy(), 0);
        }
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
        if (this.inventory[1].func_190926_b()) {
            this.inventory[1] = ItemHelper.cloneStack(primaryItem);
        }
        else {
            this.inventory[1].func_190917_f(primaryItem.func_190916_E());
        }
        if (!secondaryItem.func_190926_b()) {
            final int modifiedChance = this.secondaryChance;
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
        if (this.augmentTapper && TapperManager.mappingExists(this.inventory[0])) {
            final FluidStack treeFluid = TapperManager.getFluid(this.inventory[0]).copy();
            this.tank.fill(treeFluid, true);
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
            if (SideConfig.isPrimaryInput(this.sideConfig.sideTypes[this.sideCache[side]]) && this.extractItem(0, TileSawmill.ITEM_TRANSFER[this.level], EnumFacing.field_82609_l[side])) {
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
        if (this.augmentTapper) {
            this.transferOutputFluid();
        }
        if (!this.inventory[1].func_190926_b()) {
            for (int i = this.outputTrackerPrimary + 1; i <= this.outputTrackerPrimary + 6; ++i) {
                final int side = i % 6;
                if (SideConfig.isPrimaryOutput(this.sideConfig.sideTypes[this.sideCache[side]]) && this.transferItem(1, TileSawmill.ITEM_TRANSFER[this.level], EnumFacing.field_82609_l[side])) {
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
            if (SideConfig.isSecondaryOutput(this.sideConfig.sideTypes[this.sideCache[side]]) && this.transferItem(2, TileSawmill.ITEM_TRANSFER[this.level], EnumFacing.field_82609_l[side])) {
                this.outputTrackerSecondary = side;
                break;
            }
        }
    }
    
    private void transferOutputFluid() {
        if (!this.getTransferOut()) {
            return;
        }
        if (this.tank.getFluidAmount() <= 0) {
            return;
        }
        final FluidStack output = new FluidStack(this.tank.getFluid(), Math.min(this.tank.getFluidAmount(), TileSawmill.FLUID_TRANSFER[this.level]));
        for (int i = this.outputTrackerFluid + 1; i <= this.outputTrackerFluid + 6; ++i) {
            final int side = i % 6;
            if (SideConfig.isSecondaryOutput(this.sideConfig.sideTypes[this.sideCache[side]])) {
                final int toDrain = FluidHelper.insertFluidIntoAdjacentFluidHandler((TileEntity)this, EnumFacing.field_82609_l[side], output, true);
                if (toDrain > 0) {
                    this.tank.drain(toDrain, true);
                    this.outputTrackerFluid = side;
                    break;
                }
            }
        }
    }
    
    @Override
    public void func_73660_a() {
        if (this.augmentTapper && this.timeCheckEighth()) {
            this.transferOutput();
        }
        super.func_73660_a();
    }
    
    public Object getGuiClient(final InventoryPlayer inventory) {
        return new GuiSawmill(inventory, (TileEntity)this);
    }
    
    public Object getGuiServer(final InventoryPlayer inventory) {
        return new ContainerSawmill(inventory, (TileEntity)this);
    }
    
    public FluidTankCore getTank() {
        return this.tank;
    }
    
    public FluidStack getTankFluid() {
        return this.tank.getFluid();
    }
    
    public boolean augmentTapper() {
        return this.augmentTapper && this.flagTapper;
    }
    
    public boolean fluidArrow() {
        return this.augmentTapper && TapperManager.mappingExists(this.inventory[0]);
    }
    
    @Override
    public FluidStack getRenderFluid() {
        return this.renderFluid;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.inputTracker = nbt.func_74762_e("TrackIn");
        this.outputTrackerPrimary = nbt.func_74762_e("TrackOut");
        this.outputTrackerSecondary = nbt.func_74762_e("TrackOut2");
        this.outputTrackerFluid = nbt.func_74762_e("TrackOut3");
        this.tank.readFromNBT(nbt);
        if (this.tank.getFluid() != null) {
            this.renderFluid = this.tank.getFluid().copy();
        }
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        nbt.func_74768_a("TrackIn", this.inputTracker);
        nbt.func_74768_a("TrackOut", this.outputTrackerPrimary);
        nbt.func_74768_a("TrackOut2", this.outputTrackerSecondary);
        nbt.func_74768_a("Trackout3", this.outputTrackerFluid);
        this.tank.writeToNBT(nbt);
        return nbt;
    }
    
    @Override
    public PacketBase getGuiPacket() {
        final PacketBase payload = super.getGuiPacket();
        payload.addBool(this.augmentTapper);
        if (this.tank.getFluid() == null) {
            payload.addFluidStack(this.renderFluid);
        }
        else {
            payload.addFluidStack(this.tank.getFluid());
        }
        return payload;
    }
    
    public PacketBase getTilePacket() {
        final PacketBase payload = super.getTilePacket();
        payload.addFluidStack(this.renderFluid);
        return payload;
    }
    
    @Override
    protected void handleGuiPacket(final PacketBase payload) {
        super.handleGuiPacket(payload);
        this.augmentTapper = payload.getBool();
        this.flagTapper = this.augmentTapper;
        this.renderFluid = payload.getFluidStack();
        this.tank.setFluid(this.renderFluid);
    }
    
    @SideOnly(Side.CLIENT)
    public void handleTilePacket(final PacketBase payload) {
        super.handleTilePacket(payload);
        this.renderFluid = payload.getFluidStack();
    }
    
    @Override
    protected void preAugmentInstall() {
        super.preAugmentInstall();
        this.augmentTapper = false;
    }
    
    @Override
    protected void postAugmentInstall() {
        super.postAugmentInstall();
        if (!this.augmentTapper) {
            this.tank.clearLocked();
            this.tank.setFluid((FluidStack)null);
        }
    }
    
    @Override
    protected boolean installAugmentToSlot(final int slot) {
        final String id = AugmentHelper.getAugmentIdentifier(this.augments[slot]);
        if (!this.augmentTapper && "machineSawmillTapper".equals(id)) {
            this.augmentTapper = true;
            this.hasModeAugment = true;
            this.energyMod += 50;
            return true;
        }
        return super.installAugmentToSlot(slot);
    }
    
    public boolean func_94041_b(final int slot, final ItemStack stack) {
        return slot != 0 || SawmillManager.recipeExists(stack);
    }
    
    public SoundEvent getSoundEvent() {
        return TEProps.enableSounds ? TESounds.machineSawmill : null;
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing from) {
        return super.hasCapability((Capability)capability, from) || (this.augmentTapper && capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY);
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing from) {
        if (this.augmentTapper && capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)new IFluidHandler() {
                public IFluidTankProperties[] getTankProperties() {
                    final FluidTankInfo info = TileSawmill.this.tank.getInfo();
                    return new IFluidTankProperties[] { (IFluidTankProperties)new FluidTankProperties(info.fluid, info.capacity, true, false) };
                }
                
                public int fill(final FluidStack resource, final boolean doFill) {
                    return 0;
                }
                
                @Nullable
                public FluidStack drain(final FluidStack resource, final boolean doDrain) {
                    if (from == null || SideConfig.allowExtraction(TileSawmill.this.sideConfig.sideTypes[TileSawmill.this.sideCache[from.ordinal()]])) {
                        return TileSawmill.this.tank.drain(resource, doDrain);
                    }
                    return null;
                }
                
                @Nullable
                public FluidStack drain(final int maxDrain, final boolean doDrain) {
                    if (from == null || SideConfig.allowExtraction(TileSawmill.this.sideConfig.sideTypes[TileSawmill.this.sideCache[from.ordinal()]])) {
                        return TileSawmill.this.tank.drain(maxDrain, doDrain);
                    }
                    return null;
                }
            });
        }
        return (T)super.getCapability((Capability)capability, from);
    }
    
    static {
        TYPE = BlockMachine.Type.SAWMILL.getMetadata();
        TileSawmill.basePower = 20;
    }
}
