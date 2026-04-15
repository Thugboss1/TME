// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe.machines;

import mekanism.api.gas.GasTank;
import mekanism.api.gas.GasStack;
import mekanism.common.recipe.outputs.GasOutput;
import mekanism.common.recipe.inputs.GasInput;

public class GasCentrifugeRecipe extends MachineRecipe<GasInput, GasOutput, GasCentrifugeRecipe>
{
    public GasCentrifugeRecipe(final GasStack input, final GasStack output) {
        super(new GasInput(input), new GasOutput(output));
    }
    
    public GasCentrifugeRecipe(final GasInput input, final GasOutput output) {
        super(input, output);
    }
    
    @Override
    public GasCentrifugeRecipe copy() {
        return new GasCentrifugeRecipe(((MachineRecipe<GasInput, OUTPUT, RECIPE>)this).getInput(), ((MachineRecipe<INPUT, GasOutput, RECIPE>)this).getOutput());
    }
    
    public boolean canOperate(final GasTank inputTank, final GasTank outputTank) {
        return ((MachineRecipe<GasInput, OUTPUT, RECIPE>)this).getInput().useGas(inputTank, false, 1) && ((MachineRecipe<INPUT, GasOutput, RECIPE>)this).getOutput().applyOutputs(outputTank, false, 1);
    }
    
    public void operate(final GasTank inputTank, final GasTank outputTank) {
        if (((MachineRecipe<GasInput, OUTPUT, RECIPE>)this).getInput().useGas(inputTank, true, 1)) {
            ((MachineRecipe<INPUT, GasOutput, RECIPE>)this).getOutput().applyOutputs(outputTank, true, 1);
        }
    }
}
