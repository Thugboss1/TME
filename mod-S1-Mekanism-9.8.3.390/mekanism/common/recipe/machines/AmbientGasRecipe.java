// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe.machines;

import mekanism.api.gas.GasStack;
import mekanism.api.gas.GasRegistry;
import mekanism.common.recipe.outputs.GasOutput;
import mekanism.common.recipe.inputs.IntegerInput;

public class AmbientGasRecipe extends MachineRecipe<IntegerInput, GasOutput, AmbientGasRecipe>
{
    public AmbientGasRecipe(final IntegerInput input, final GasOutput output) {
        super(input, output);
    }
    
    public AmbientGasRecipe(final int input, final String output) {
        this(new IntegerInput(input), new GasOutput(new GasStack(GasRegistry.getGas(output), 1)));
    }
    
    @Override
    public AmbientGasRecipe copy() {
        return new AmbientGasRecipe(((MachineRecipe<IntegerInput, OUTPUT, RECIPE>)this).getInput().copy(), ((MachineRecipe<INPUT, GasOutput, RECIPE>)this).getOutput().copy());
    }
}
