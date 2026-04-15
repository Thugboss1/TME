// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import mekanism.common.recipe.machines.MachineRecipe;
import mekanism.common.recipe.inputs.MachineInput;
import mekanism.common.util.ItemDataUtils;
import mekanism.common.base.FluidHandlerWrapper;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import mekanism.common.capabilities.Capabilities;
import net.minecraftforge.common.capabilities.Capability;
import mekanism.api.gas.GasTankInfo;
import mekanism.api.gas.Gas;
import mekanism.api.gas.GasStack;
import net.minecraftforge.fluids.FluidTankInfo;
import mekanism.common.util.FluidContainerUtils;
import net.minecraftforge.fluids.FluidStack;
import java.util.Map;
import mekanism.common.util.LangUtils;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import mekanism.common.util.TileUtils;
import mekanism.api.TileNetworkList;
import net.minecraft.util.EnumFacing;
import mekanism.common.item.ItemUpgrade;
import mekanism.common.recipe.RecipeHandler;
import javax.annotation.Nonnull;
import mekanism.common.Upgrade;
import mekanism.common.base.IUpgradeTile;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.util.MekanismUtils;
import mekanism.api.energy.IStrictEnergyStorage;
import mekanism.common.util.ChargeUtils;
import mekanism.common.tile.component.TileComponentEjector;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import mekanism.common.SideData;
import mekanism.common.util.InventoryUtils;
import mekanism.api.EnumColor;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import mekanism.common.tile.component.TileComponentConfig;
import mekanism.api.transmitters.TransmissionType;
import net.minecraft.util.ResourceLocation;
import mekanism.common.block.states.BlockStateMachine;
import mekanism.api.gas.GasTank;
import net.minecraftforge.fluids.FluidTank;
import mekanism.common.base.ITankManager;
import mekanism.common.base.ISustainedData;
import mekanism.api.gas.IGasHandler;
import mekanism.common.base.IFluidHandlerWrapper;
import mekanism.common.recipe.machines.PressurizedRecipe;
import mekanism.common.recipe.outputs.PressurizedOutput;
import mekanism.common.recipe.inputs.PressurizedInput;
import mekanism.common.tile.prefab.TileEntityBasicMachine;

public class TileEntityPRC extends TileEntityBasicMachine<PressurizedInput, PressurizedOutput, PressurizedRecipe> implements IFluidHandlerWrapper, IGasHandler, ISustainedData, ITankManager
{
    private static final String[] methods;
    public FluidTank inputFluidTank;
    public GasTank inputGasTank;
    public GasTank outputGasTank;
    
    public TileEntityPRC() {
        super("prc", BlockStateMachine.MachineType.PRESSURIZED_REACTION_CHAMBER, 3, 100, new ResourceLocation("mekanism", "gui/GuiPRC.png"));
        this.inputFluidTank = new FluidTank(10000);
        this.inputGasTank = new GasTank(10000);
        this.outputGasTank = new GasTank(10000);
        (this.configComponent = new TileComponentConfig(this, new TransmissionType[] { TransmissionType.ITEM, TransmissionType.ENERGY, TransmissionType.FLUID, TransmissionType.GAS })).addOutput(TransmissionType.ITEM, new SideData("None", EnumColor.GREY, InventoryUtils.EMPTY));
        this.configComponent.addOutput(TransmissionType.ITEM, new SideData("Input", EnumColor.DARK_RED, new int[] { 0 }));
        this.configComponent.addOutput(TransmissionType.ITEM, new SideData("Energy", EnumColor.DARK_GREEN, new int[] { 1 }));
        this.configComponent.addOutput(TransmissionType.ITEM, new SideData("Output", EnumColor.DARK_BLUE, new int[] { 2 }));
        this.configComponent.setConfig(TransmissionType.ITEM, new byte[] { 2, 1, 0, 0, 0, 3 });
        this.configComponent.addOutput(TransmissionType.FLUID, new SideData("None", EnumColor.GREY, InventoryUtils.EMPTY));
        this.configComponent.addOutput(TransmissionType.FLUID, new SideData("Fluid", EnumColor.YELLOW, new int[] { 0 }));
        this.configComponent.setConfig(TransmissionType.FLUID, new byte[] { 0, 0, 0, 1, 0, 0 });
        this.configComponent.setCanEject(TransmissionType.FLUID, false);
        this.configComponent.addOutput(TransmissionType.GAS, new SideData("None", EnumColor.GREY, InventoryUtils.EMPTY));
        this.configComponent.addOutput(TransmissionType.GAS, new SideData("Gas", EnumColor.DARK_RED, new int[] { 1 }));
        this.configComponent.addOutput(TransmissionType.GAS, new SideData("Output", EnumColor.DARK_BLUE, new int[] { 2 }));
        this.configComponent.setConfig(TransmissionType.GAS, new byte[] { 0, 0, 0, 0, 1, 2 });
        this.configComponent.setInputConfig(TransmissionType.ENERGY);
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(4, (Object)ItemStack.field_190927_a);
        (this.ejectorComponent = new TileComponentEjector(this)).setOutputData(TransmissionType.ITEM, this.configComponent.getOutputs(TransmissionType.ITEM).get(3));
        this.ejectorComponent.setOutputData(TransmissionType.GAS, this.configComponent.getOutputs(TransmissionType.GAS).get(2));
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (!this.field_145850_b.field_72995_K) {
            final PressurizedRecipe recipe = this.getRecipe();
            ChargeUtils.discharge(1, this);
            if (this.canOperate(recipe) && MekanismUtils.canFunction(this) && this.getEnergy() >= MekanismUtils.getEnergyPerTick(this, this.BASE_ENERGY_PER_TICK + recipe.extraEnergy)) {
                final boolean update = this.BASE_TICKS_REQUIRED != recipe.ticks;
                this.BASE_TICKS_REQUIRED = recipe.ticks;
                if (update) {
                    this.recalculateUpgradables(Upgrade.SPEED);
                }
                this.setActive(true);
                if (this.operatingTicks + 1 < this.ticksRequired) {
                    ++this.operatingTicks;
                    this.electricityStored -= MekanismUtils.getEnergyPerTick(this, this.BASE_ENERGY_PER_TICK + recipe.extraEnergy);
                }
                else if (this.operatingTicks + 1 >= this.ticksRequired && this.getEnergy() >= MekanismUtils.getEnergyPerTick(this, this.BASE_ENERGY_PER_TICK + recipe.extraEnergy)) {
                    this.operate(recipe);
                    this.operatingTicks = 0;
                    this.electricityStored -= MekanismUtils.getEnergyPerTick(this, this.BASE_ENERGY_PER_TICK + recipe.extraEnergy);
                }
            }
            else {
                this.BASE_TICKS_REQUIRED = 100;
                if (this.prevEnergy >= this.getEnergy()) {
                    this.setActive(false);
                }
            }
            if (!this.canOperate(recipe)) {
                this.operatingTicks = 0;
            }
            this.prevEnergy = this.getEnergy();
        }
    }
    
    public boolean func_94041_b(final int slotID, @Nonnull final ItemStack itemstack) {
        if (slotID == 0) {
            return RecipeHandler.isInPressurizedRecipe(itemstack);
        }
        if (slotID == 1) {
            return ChargeUtils.canBeDischarged(itemstack);
        }
        return slotID == 3 && itemstack.func_77973_b() instanceof ItemUpgrade;
    }
    
    @Override
    public PressurizedRecipe getRecipe() {
        final PressurizedInput input = this.getInput();
        if (this.cachedRecipe == null || !input.testEquality(((MachineRecipe<PressurizedInput, OUTPUT, RECIPE>)this.cachedRecipe).getInput())) {
            this.cachedRecipe = (RECIPE)RecipeHandler.getPRCRecipe(input);
        }
        return (PressurizedRecipe)this.cachedRecipe;
    }
    
    @Override
    public PressurizedInput getInput() {
        return new PressurizedInput((ItemStack)this.inventory.get(0), this.inputFluidTank.getFluid(), this.inputGasTank.getGas());
    }
    
    @Override
    public void operate(final PressurizedRecipe recipe) {
        recipe.operate(this.inventory, this.inputFluidTank, this.inputGasTank, this.outputGasTank);
        this.func_70296_d();
    }
    
    @Override
    public boolean canOperate(final PressurizedRecipe recipe) {
        return recipe != null && recipe.canOperate(this.inventory, this.inputFluidTank, this.inputGasTank, this.outputGasTank);
    }
    
    public boolean func_180461_b(final int slotID, @Nonnull final ItemStack itemstack, @Nonnull final EnumFacing side) {
        if (slotID == 1) {
            return ChargeUtils.canBeOutputted(itemstack, false);
        }
        return slotID == 2 || slotID == 4;
    }
    
    @Override
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        super.getNetworkedData(data);
        TileUtils.addTankData(data, this.inputFluidTank);
        TileUtils.addTankData(data, this.inputGasTank);
        TileUtils.addTankData(data, this.outputGasTank);
        return data;
    }
    
    @Override
    public void handlePacketData(final ByteBuf dataStream) {
        super.handlePacketData(dataStream);
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            TileUtils.readTankData(dataStream, this.inputFluidTank);
            TileUtils.readTankData(dataStream, this.inputGasTank);
            TileUtils.readTankData(dataStream, this.outputGasTank);
        }
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbtTags) {
        super.func_145839_a(nbtTags);
        this.inputFluidTank.readFromNBT(nbtTags.func_74775_l("inputFluidTank"));
        this.inputGasTank.read(nbtTags.func_74775_l("inputGasTank"));
        this.outputGasTank.read(nbtTags.func_74775_l("outputGasTank"));
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        nbtTags.func_74782_a("inputFluidTank", (NBTBase)this.inputFluidTank.writeToNBT(new NBTTagCompound()));
        nbtTags.func_74782_a("inputGasTank", (NBTBase)this.inputGasTank.write(new NBTTagCompound()));
        nbtTags.func_74782_a("outputGasTank", (NBTBase)this.outputGasTank.write(new NBTTagCompound()));
        return nbtTags;
    }
    
    @Nonnull
    public String func_70005_c_() {
        return LangUtils.localize(this.func_145838_q().func_149739_a() + "." + this.fullName + ".short.name");
    }
    
    @Override
    public Map<PressurizedInput, PressurizedRecipe> getRecipes() {
        return null;
    }
    
    @Override
    public String[] getMethods() {
        return TileEntityPRC.methods;
    }
    
    @Override
    public Object[] invoke(final int method, final Object[] arguments) throws NoSuchMethodException {
        switch (method) {
            case 0: {
                return new Object[] { this.getEnergy() };
            }
            case 1: {
                return new Object[] { this.operatingTicks };
            }
            case 2: {
                return new Object[] { this.isActive };
            }
            case 3: {
                return new Object[] { this.facing };
            }
            case 4: {
                return new Object[] { this.canOperate(this.getRecipe()) };
            }
            case 5: {
                return new Object[] { this.getMaxEnergy() };
            }
            case 6: {
                return new Object[] { this.getMaxEnergy() - this.getEnergy() };
            }
            case 7: {
                return new Object[] { this.inputFluidTank.getFluidAmount() };
            }
            case 8: {
                return new Object[] { this.inputGasTank.getStored() };
            }
            default: {
                throw new NoSuchMethodException();
            }
        }
    }
    
    @Override
    public int fill(final EnumFacing from, @Nonnull final FluidStack resource, final boolean doFill) {
        return this.inputFluidTank.fill(resource, doFill);
    }
    
    @Override
    public boolean canFill(final EnumFacing from, @Nonnull final FluidStack fluid) {
        final SideData data = this.configComponent.getOutput(TransmissionType.FLUID, from, this.facing);
        return data.hasSlot(0) && FluidContainerUtils.canFill(this.inputFluidTank.getFluid(), fluid);
    }
    
    @Override
    public FluidTankInfo[] getTankInfo(final EnumFacing from) {
        final SideData data = this.configComponent.getOutput(TransmissionType.FLUID, from, this.facing);
        return data.getFluidTankInfo(this);
    }
    
    @Override
    public FluidTankInfo[] getAllTanks() {
        return new FluidTankInfo[] { this.inputFluidTank.getInfo() };
    }
    
    @Override
    public int receiveGas(final EnumFacing side, final GasStack stack, final boolean doTransfer) {
        if (this.canReceiveGas(side, stack.getGas())) {
            return this.inputGasTank.receive(stack, doTransfer);
        }
        return 0;
    }
    
    @Override
    public GasStack drawGas(final EnumFacing side, final int amount, final boolean doTransfer) {
        if (this.canDrawGas(side, null)) {
            return this.outputGasTank.draw(amount, doTransfer);
        }
        return null;
    }
    
    @Override
    public boolean canReceiveGas(final EnumFacing side, final Gas type) {
        return this.configComponent.getOutput(TransmissionType.GAS, side, this.facing).hasSlot(1) && this.inputGasTank.canReceive(type);
    }
    
    @Override
    public boolean canDrawGas(final EnumFacing side, final Gas type) {
        return this.configComponent.getOutput(TransmissionType.GAS, side, this.facing).hasSlot(2) && this.outputGasTank.canDraw(type);
    }
    
    @Nonnull
    @Override
    public GasTankInfo[] getTankInfo() {
        return new GasTankInfo[] { this.inputGasTank, this.outputGasTank };
    }
    
    @Override
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return !this.isCapabilityDisabled(capability, side) && (capability == Capabilities.GAS_HANDLER_CAPABILITY || capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY || super.hasCapability(capability, side));
    }
    
    @Override
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing side) {
        if (this.isCapabilityDisabled(capability, side)) {
            return null;
        }
        if (capability == Capabilities.GAS_HANDLER_CAPABILITY) {
            return (T)Capabilities.GAS_HANDLER_CAPABILITY.cast((Object)this);
        }
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)new FluidHandlerWrapper(this, side));
        }
        return super.getCapability(capability, side);
    }
    
    @Override
    public boolean isCapabilityDisabled(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return this.configComponent.isCapabilityDisabled(capability, side, this.facing) || super.isCapabilityDisabled(capability, side);
    }
    
    @Override
    public void writeSustainedData(final ItemStack itemStack) {
        if (this.inputFluidTank.getFluid() != null) {
            ItemDataUtils.setCompound(itemStack, "inputFluidTank", this.inputFluidTank.getFluid().writeToNBT(new NBTTagCompound()));
        }
        if (this.inputGasTank.getGas() != null) {
            ItemDataUtils.setCompound(itemStack, "inputGasTank", this.inputGasTank.getGas().write(new NBTTagCompound()));
        }
        if (this.outputGasTank.getGas() != null) {
            ItemDataUtils.setCompound(itemStack, "outputGasTank", this.outputGasTank.getGas().write(new NBTTagCompound()));
        }
    }
    
    @Override
    public void readSustainedData(final ItemStack itemStack) {
        this.inputFluidTank.setFluid(FluidStack.loadFluidStackFromNBT(ItemDataUtils.getCompound(itemStack, "inputFluidTank")));
        this.inputGasTank.setGas(GasStack.readFromNBT(ItemDataUtils.getCompound(itemStack, "inputGasTank")));
        this.outputGasTank.setGas(GasStack.readFromNBT(ItemDataUtils.getCompound(itemStack, "outputGasTank")));
    }
    
    @Override
    public Object[] getTanks() {
        return new Object[] { this.inputFluidTank, this.inputGasTank, this.outputGasTank };
    }
    
    static {
        methods = new String[] { "getEnergy", "getProgress", "isActive", "facing", "canOperate", "getMaxEnergy", "getEnergyNeeded", "getFluidStored", "getGasStored" };
    }
}
