// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe.machines;

import net.minecraftforge.fluids.FluidTank;
import net.minecraftforge.fluids.FluidStack;
import mekanism.common.recipe.outputs.FluidOutput;
import mekanism.common.recipe.inputs.FluidInput;

public class ThermalEvaporationRecipe extends MachineRecipe<FluidInput, FluidOutput, ThermalEvaporationRecipe>
{
    public ThermalEvaporationRecipe(final FluidStack input, final FluidStack output) {
        super(new FluidInput(input), new FluidOutput(output));
    }
    
    public ThermalEvaporationRecipe(final FluidInput input, final FluidOutput output) {
        super(input, output);
    }
    
    @Override
    public ThermalEvaporationRecipe copy() {
        return new ThermalEvaporationRecipe(((MachineRecipe<FluidInput, OUTPUT, RECIPE>)this).getInput(), ((MachineRecipe<INPUT, FluidOutput, RECIPE>)this).getOutput());
    }
    
    public boolean canOperate(final FluidTank inputTank, final FluidTank outputTank) {
        return ((MachineRecipe<FluidInput, OUTPUT, RECIPE>)this).getInput().useFluid(inputTank, false, 1) && ((MachineRecipe<INPUT, FluidOutput, RECIPE>)this).getOutput().applyOutputs(outputTank, false);
    }
    
    public void operate(final FluidTank inputTank, final FluidTank outputTank) {
        if (((MachineRecipe<FluidInput, OUTPUT, RECIPE>)this).getInput().useFluid(inputTank, true, 1)) {
            ((MachineRecipe<INPUT, FluidOutput, RECIPE>)this).getOutput().applyOutputs(outputTank, true);
        }
    }
}
