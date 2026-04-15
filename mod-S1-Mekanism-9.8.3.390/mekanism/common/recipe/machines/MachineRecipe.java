// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe.machines;

import mekanism.common.recipe.outputs.MachineOutput;
import mekanism.common.recipe.inputs.MachineInput;

public abstract class MachineRecipe<INPUT extends MachineInput, OUTPUT extends MachineOutput, RECIPE extends MachineRecipe<INPUT, OUTPUT, RECIPE>>
{
    public INPUT recipeInput;
    public OUTPUT recipeOutput;
    
    public MachineRecipe(final INPUT input, final OUTPUT output) {
        this.recipeInput = input;
        this.recipeOutput = output;
    }
    
    public INPUT getInput() {
        return this.recipeInput;
    }
    
    public OUTPUT getOutput() {
        return this.recipeOutput;
    }
    
    public abstract RECIPE copy();
}
