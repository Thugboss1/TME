// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe.machines;

import mekanism.api.gas.GasTank;
import mekanism.api.gas.GasStack;
import mekanism.common.recipe.outputs.GasOutput;
import mekanism.common.recipe.inputs.GasInput;

public class SolarNeutronRecipe extends MachineRecipe<GasInput, GasOutput, SolarNeutronRecipe>
{
    public SolarNeutronRecipe(final GasStack input, final GasStack output) {
        super(new GasInput(input), new GasOutput(output));
    }
    
    public SolarNeutronRecipe(final GasInput input, final GasOutput output) {
        super(input, output);
    }
    
    @Override
    public SolarNeutronRecipe copy() {
        return new SolarNeutronRecipe(((MachineRecipe<GasInput, OUTPUT, RECIPE>)this).getInput(), ((MachineRecipe<INPUT, GasOutput, RECIPE>)this).getOutput());
    }
    
    public boolean canOperate(final GasTank inputTank, final GasTank outputTank) {
        return ((MachineRecipe<GasInput, OUTPUT, RECIPE>)this).getInput().useGas(inputTank, false, 1) && ((MachineRecipe<INPUT, GasOutput, RECIPE>)this).getOutput().applyOutputs(outputTank, false, 1);
    }
    
    public void operate(final GasTank inputTank, final GasTank outputTank, final int scale) {
        if (((MachineRecipe<GasInput, OUTPUT, RECIPE>)this).getInput().useGas(inputTank, true, scale)) {
            ((MachineRecipe<INPUT, GasOutput, RECIPE>)this).getOutput().applyOutputs(outputTank, true, scale);
        }
    }
}
