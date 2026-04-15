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
import cofh.core.util.helpers.AugmentHelper;
import cofh.core.network.PacketBase;
import net.minecraft.nbt.NBTTagCompound;
import cofh.thermalexpansion.gui.container.machine.ContainerCentrifuge;
import cofh.thermalexpansion.gui.client.machine.GuiCentrifuge;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.tileentity.TileEntity;
import cofh.core.util.helpers.FluidHelper;
import net.minecraft.util.EnumFacing;
import cofh.core.util.helpers.ItemHelper;
import java.util.List;
import net.minecraftforge.fluids.FluidStack;
import java.util.Arrays;
import net.minecraft.item.ItemStack;
import cofh.core.util.core.EnergyConfig;
import cofh.thermalexpansion.ThermalExpansion;
import net.minecraftforge.fml.common.registry.GameRegistry;
import java.util.HashSet;
import cofh.core.util.core.SlotConfig;
import cofh.core.util.core.SideConfig;
import cofh.core.fluid.FluidTankCore;
import cofh.thermalexpansion.util.managers.machine.CentrifugeManager;

public class TileCentrifuge extends TileMachineBase
{
    private static final int TYPE;
    public static int basePower;
    private CentrifugeManager.CentrifugeRecipe curRecipe;
    private int inputTracker;
    private int outputTracker;
    private int outputTrackerFluid;
    private FluidTankCore tank;
    protected boolean augmentMobs;
    
    public static void initialize() {
        TileCentrifuge.SIDE_CONFIGS[TileCentrifuge.TYPE] = new SideConfig();
        TileCentrifuge.SIDE_CONFIGS[TileCentrifuge.TYPE].numConfig = 7;
        TileCentrifuge.SIDE_CONFIGS[TileCentrifuge.TYPE].slotGroups = new int[][] { new int[0], { 0 }, { 1, 2, 3, 4 }, new int[0], { 1, 2, 3, 4 }, { 0, 1, 2, 3, 4 }, { 0, 1, 2, 3, 4 } };
        TileCentrifuge.SIDE_CONFIGS[TileCentrifuge.TYPE].sideTypes = new int[] { 0, 1, 2, 3, 4, 7, 8 };
        TileCentrifuge.SIDE_CONFIGS[TileCentrifuge.TYPE].defaultSides = new byte[] { 3, 1, 2, 2, 2, 2 };
        TileCentrifuge.ALT_SIDE_CONFIGS[TileCentrifuge.TYPE] = new SideConfig();
        TileCentrifuge.ALT_SIDE_CONFIGS[TileCentrifuge.TYPE].numConfig = 2;
        TileCentrifuge.ALT_SIDE_CONFIGS[TileCentrifuge.TYPE].slotGroups = new int[][] { new int[0], { 0 }, { 1, 2, 3, 4 }, new int[0], { 1, 2, 3, 4 }, { 0, 1, 2, 3, 4 }, { 0, 1, 2, 3, 4 } };
        TileCentrifuge.ALT_SIDE_CONFIGS[TileCentrifuge.TYPE].sideTypes = new int[] { 0, 7 };
        TileCentrifuge.ALT_SIDE_CONFIGS[TileCentrifuge.TYPE].defaultSides = new byte[] { 1, 1, 1, 1, 1, 1 };
        TileCentrifuge.SLOT_CONFIGS[TileCentrifuge.TYPE] = new SlotConfig();
        TileCentrifuge.SLOT_CONFIGS[TileCentrifuge.TYPE].allowInsertionSlot = new boolean[] { true, false, false, false, false, false };
        TileCentrifuge.SLOT_CONFIGS[TileCentrifuge.TYPE].allowExtractionSlot = new boolean[] { false, true, true, true, true, false };
        (TileCentrifuge.VALID_AUGMENTS[TileCentrifuge.TYPE] = new HashSet<String>()).add("machineCentrifugeMobs");
        TileCentrifuge.VALID_AUGMENTS[TileCentrifuge.TYPE].add("machineSecondary");
        TileCentrifuge.VALID_AUGMENTS[TileCentrifuge.TYPE].add("machineSecondaryNull");
        TileCentrifuge.LIGHT_VALUES[TileCentrifuge.TYPE] = 4;
        GameRegistry.registerTileEntity((Class)TileCentrifuge.class, "thermalexpansion:machine_centrifuge");
        config();
    }
    
    public static void config() {
        final String category = "Machine.Centrifuge";
        BlockMachine.enable[TileCentrifuge.TYPE] = ThermalExpansion.CONFIG.get(category, "Enable", true);
        final String comment = "Adjust this value to change the Energy consumption (in RF/t) for a Centrifugal Separator. This base value will scale with block level and Augments.";
        TileCentrifuge.basePower = ThermalExpansion.CONFIG.getConfiguration().getInt("BasePower", category, TileCentrifuge.basePower, 10, 5000, comment);
        (TileCentrifuge.ENERGY_CONFIGS[TileCentrifuge.TYPE] = new EnergyConfig()).setDefaultParams(TileCentrifuge.basePower, TileCentrifuge.smallStorage);
    }
    
    public TileCentrifuge() {
        this.tank = new FluidTankCore(4000);
        Arrays.fill(this.inventory = new ItemStack[6], ItemStack.field_190927_a);
        this.createAllSlots(this.inventory.length);
    }
    
    public int getType() {
        return TileCentrifuge.TYPE;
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
        final FluidStack fluid = this.curRecipe.getFluid();
        final List<ItemStack> outputs = this.curRecipe.getOutput();
        if (outputs.isEmpty()) {
            return fluid != null && this.tank.fill(fluid, false) == fluid.amount;
        }
        if (fluid != null && !this.augmentSecondaryNull && this.tank.fill(fluid, false) != fluid.amount) {
            return false;
        }
        boolean valid = true;
        for (int i = 0; i < outputs.size(); ++i) {
            final ItemStack output = outputs.get(i);
            valid &= (this.inventory[i + 1].func_190926_b() || (this.inventory[i + 1].func_77969_a(output) && this.inventory[i + 1].func_190916_E() + output.func_190916_E() <= output.func_77976_d()));
        }
        return valid;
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
        this.curRecipe = (this.augmentMobs ? CentrifugeManager.getRecipeMob(this.inventory[0]) : CentrifugeManager.getRecipe(this.inventory[0]));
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
        final List<ItemStack> outputs = this.curRecipe.getOutput();
        final List<Integer> chances = this.curRecipe.getChance();
        if (this.augmentMobs) {
            for (int i = 0; i < outputs.size(); ++i) {
                for (int j = 0; j < outputs.get(i).func_190916_E(); ++j) {
                    if (this.field_145850_b.field_73012_v.nextInt(this.secondaryChance + j * 10) < chances.get(i)) {
                        if (this.inventory[i + 1].func_190926_b()) {
                            this.inventory[i + 1] = ItemHelper.cloneStack((ItemStack)outputs.get(i), 1);
                        }
                        else {
                            this.inventory[i + 1].func_190917_f(1);
                        }
                    }
                }
            }
        }
        else {
            for (int i = 0; i < outputs.size(); ++i) {
                if (this.field_145850_b.field_73012_v.nextInt(this.secondaryChance) < chances.get(i)) {
                    if (this.inventory[i + 1].func_190926_b()) {
                        this.inventory[i + 1] = ItemHelper.cloneStack((ItemStack)outputs.get(i));
                    }
                    else {
                        this.inventory[i + 1].func_190917_f(outputs.get(i).func_190916_E());
                    }
                }
            }
        }
        final FluidStack fluid = this.curRecipe.getFluid();
        this.tank.fill(fluid, true);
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
            if (SideConfig.isPrimaryInput(this.sideConfig.sideTypes[this.sideCache[side]]) && this.extractItem(0, TileCentrifuge.ITEM_TRANSFER[this.level], EnumFacing.field_82609_l[side])) {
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
        this.transferOutputFluid();
        boolean foundOutput = false;
        for (int i = this.outputTracker + 1; i <= this.outputTracker + 6; ++i) {
            final int side = i % 6;
            if (SideConfig.isPrimaryOutput(this.sideConfig.sideTypes[this.sideCache[side]])) {
                for (int j = 1; j < 5; ++j) {
                    if (this.transferItem(j, TileCentrifuge.ITEM_TRANSFER[this.level], EnumFacing.field_82609_l[side])) {
                        foundOutput = true;
                    }
                }
                if (foundOutput) {
                    this.outputTracker = side;
                    break;
                }
            }
        }
    }
    
    private void transferOutputFluid() {
        if (this.tank.getFluidAmount() <= 0) {
            return;
        }
        final FluidStack output = new FluidStack(this.tank.getFluid(), Math.min(this.tank.getFluidAmount(), TileCentrifuge.FLUID_TRANSFER[this.level]));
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
    
    public Object getGuiClient(final InventoryPlayer inventory) {
        return new GuiCentrifuge(inventory, (TileEntity)this);
    }
    
    public Object getGuiServer(final InventoryPlayer inventory) {
        return new ContainerCentrifuge(inventory, (TileEntity)this);
    }
    
    public FluidTankCore getTank() {
        return this.tank;
    }
    
    public FluidStack getTankFluid() {
        return this.tank.getFluid();
    }
    
    public boolean augmentMobs() {
        return this.augmentMobs;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.inputTracker = nbt.func_74762_e("TrackIn");
        this.outputTracker = nbt.func_74762_e("TrackOut");
        this.outputTrackerFluid = nbt.func_74762_e("TrackOut2");
        this.tank.readFromNBT(nbt);
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        nbt.func_74768_a("TrackIn", this.inputTracker);
        nbt.func_74768_a("TrackOut", this.outputTracker);
        nbt.func_74768_a("TrackOut2", this.outputTrackerFluid);
        this.tank.writeToNBT(nbt);
        return nbt;
    }
    
    @Override
    public PacketBase getGuiPacket() {
        final PacketBase payload = super.getGuiPacket();
        payload.addBool(this.augmentMobs);
        payload.addFluidStack(this.tank.getFluid());
        return payload;
    }
    
    @Override
    protected void handleGuiPacket(final PacketBase payload) {
        super.handleGuiPacket(payload);
        this.augmentMobs = payload.getBool();
        this.tank.setFluid(payload.getFluidStack());
    }
    
    @Override
    protected void preAugmentInstall() {
        super.preAugmentInstall();
        this.augmentMobs = false;
    }
    
    @Override
    protected boolean installAugmentToSlot(final int slot) {
        final String id = AugmentHelper.getAugmentIdentifier(this.augments[slot]);
        if (!this.augmentMobs && "machineCentrifugeMobs".equals(id)) {
            this.augmentMobs = true;
            return this.hasModeAugment = true;
        }
        return super.installAugmentToSlot(slot);
    }
    
    public boolean func_94041_b(final int slot, final ItemStack stack) {
        return slot != 0 || (this.augmentMobs ? CentrifugeManager.recipeExistsMob(stack) : CentrifugeManager.recipeExists(stack));
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing from) {
        return super.hasCapability((Capability)capability, from) || capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY;
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing from) {
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)new IFluidHandler() {
                public IFluidTankProperties[] getTankProperties() {
                    final FluidTankInfo info = TileCentrifuge.this.tank.getInfo();
                    return new IFluidTankProperties[] { (IFluidTankProperties)new FluidTankProperties(info.fluid, info.capacity, false, true) };
                }
                
                public int fill(final FluidStack resource, final boolean doFill) {
                    return 0;
                }
                
                @Nullable
                public FluidStack drain(final FluidStack resource, final boolean doDrain) {
                    if (from == null || SideConfig.allowExtraction(TileCentrifuge.this.sideConfig.sideTypes[TileCentrifuge.this.sideCache[from.ordinal()]])) {
                        return TileCentrifuge.this.tank.drain(resource, doDrain);
                    }
                    return null;
                }
                
                @Nullable
                public FluidStack drain(final int maxDrain, final boolean doDrain) {
                    if (from == null || SideConfig.allowExtraction(TileCentrifuge.this.sideConfig.sideTypes[TileCentrifuge.this.sideCache[from.ordinal()]])) {
                        return TileCentrifuge.this.tank.drain(maxDrain, doDrain);
                    }
                    return null;
                }
            });
        }
        return (T)super.getCapability((Capability)capability, from);
    }
    
    static {
        TYPE = BlockMachine.Type.CENTRIFUGE.getMetadata();
        TileCentrifuge.basePower = 20;
    }
}
