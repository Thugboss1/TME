// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe.machines;

import mekanism.api.gas.GasTank;
import net.minecraftforge.fluids.FluidTank;
import net.minecraft.util.NonNullList;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.api.gas.GasStack;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import mekanism.common.recipe.outputs.PressurizedOutput;
import mekanism.common.recipe.inputs.PressurizedInput;

public class PressurizedRecipe extends MachineRecipe<PressurizedInput, PressurizedOutput, PressurizedRecipe>
{
    public double extraEnergy;
    public int ticks;
    
    public PressurizedRecipe(final ItemStack inputSolid, final FluidStack inputFluid, final GasStack inputGas, final ItemStack outputSolid, final GasStack outputGas, final double energy, final int duration) {
        this(new PressurizedInput(inputSolid, inputFluid, inputGas), new PressurizedOutput(outputSolid, outputGas), energy, duration);
    }
    
    public PressurizedRecipe(final PressurizedInput pressurizedInput, final PressurizedOutput pressurizedProducts, final double energy, final int duration) {
        super(pressurizedInput, pressurizedProducts);
        this.extraEnergy = energy;
        this.ticks = duration;
    }
    
    public PressurizedRecipe(final PressurizedInput pressurizedInput, final PressurizedOutput pressurizedProducts, final NBTTagCompound extraNBT) {
        super(pressurizedInput, pressurizedProducts);
        this.extraEnergy = extraNBT.func_74769_h("extraEnergy");
        this.ticks = extraNBT.func_74762_e("duration");
    }
    
    @Override
    public PressurizedRecipe copy() {
        return new PressurizedRecipe(((MachineRecipe<PressurizedInput, OUTPUT, RECIPE>)this).getInput().copy(), ((MachineRecipe<INPUT, PressurizedOutput, RECIPE>)this).getOutput().copy(), this.extraEnergy, this.ticks);
    }
    
    public boolean canOperate(final NonNullList<ItemStack> inventory, final FluidTank inputFluidTank, final GasTank inputGasTank, final GasTank outputGasTank) {
        return ((MachineRecipe<PressurizedInput, OUTPUT, RECIPE>)this).getInput().use(inventory, 0, inputFluidTank, inputGasTank, false) && ((MachineRecipe<INPUT, PressurizedOutput, RECIPE>)this).getOutput().applyOutputs(inventory, 2, outputGasTank, false);
    }
    
    public void operate(final NonNullList<ItemStack> inventory, final FluidTank inputFluidTank, final GasTank inputGasTank, final GasTank outputGasTank) {
        if (((MachineRecipe<PressurizedInput, OUTPUT, RECIPE>)this).getInput().use(inventory, 0, inputFluidTank, inputGasTank, true)) {
            ((MachineRecipe<INPUT, PressurizedOutput, RECIPE>)this).getOutput().applyOutputs(inventory, 2, outputGasTank, true);
        }
    }
}
