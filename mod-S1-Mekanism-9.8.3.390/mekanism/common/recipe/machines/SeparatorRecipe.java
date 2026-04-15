// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe.machines;

import mekanism.api.gas.GasTank;
import net.minecraftforge.fluids.FluidTank;
import mekanism.api.gas.GasStack;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.common.recipe.outputs.ChemicalPairOutput;
import mekanism.common.recipe.inputs.FluidInput;

public class SeparatorRecipe extends MachineRecipe<FluidInput, ChemicalPairOutput, SeparatorRecipe>
{
    public double energyUsage;
    
    public SeparatorRecipe(final FluidInput input, final double energy, final ChemicalPairOutput output) {
        super(input, output);
        this.energyUsage = energy;
    }
    
    public SeparatorRecipe(final FluidInput input, final ChemicalPairOutput output, final NBTTagCompound extraNBT) {
        super(input, output);
        this.energyUsage = extraNBT.func_74769_h("energyUsage");
    }
    
    public SeparatorRecipe(final FluidStack input, final double energy, final GasStack left, final GasStack right) {
        this(new FluidInput(input), energy, new ChemicalPairOutput(left, right));
    }
    
    @Override
    public SeparatorRecipe copy() {
        return new SeparatorRecipe(((MachineRecipe<FluidInput, OUTPUT, RECIPE>)this).getInput().copy(), this.energyUsage, ((MachineRecipe<INPUT, ChemicalPairOutput, RECIPE>)this).getOutput().copy());
    }
    
    public boolean canOperate(final FluidTank fluidTank, final GasTank leftTank, final GasTank rightTank) {
        return ((MachineRecipe<FluidInput, OUTPUT, RECIPE>)this).getInput().useFluid(fluidTank, false, 1) && ((MachineRecipe<INPUT, ChemicalPairOutput, RECIPE>)this).getOutput().applyOutputs(leftTank, rightTank, false, 1);
    }
    
    public void operate(final FluidTank fluidTank, final GasTank leftTank, final GasTank rightTank, final int scale) {
        if (((MachineRecipe<FluidInput, OUTPUT, RECIPE>)this).getInput().useFluid(fluidTank, true, scale)) {
            ((MachineRecipe<INPUT, ChemicalPairOutput, RECIPE>)this).getOutput().applyOutputs(leftTank, rightTank, true, scale);
        }
    }
}
