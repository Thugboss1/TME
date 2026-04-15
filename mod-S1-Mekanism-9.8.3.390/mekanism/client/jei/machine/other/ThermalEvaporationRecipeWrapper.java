// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.jei.machine.other;

import mekanism.common.recipe.machines.MachineRecipe;
import mekanism.common.recipe.outputs.FluidOutput;
import mekanism.common.recipe.inputs.FluidInput;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.ingredients.IIngredients;
import mekanism.client.jei.machine.MekanismRecipeWrapper;
import mekanism.common.recipe.machines.ThermalEvaporationRecipe;

public class ThermalEvaporationRecipeWrapper<RECIPE extends ThermalEvaporationRecipe> extends MekanismRecipeWrapper<RECIPE>
{
    public ThermalEvaporationRecipeWrapper(final RECIPE recipe) {
        super(recipe);
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInput(VanillaTypes.FLUID, (Object)((MachineRecipe<FluidInput, OUTPUT, RECIPE>)this.recipe).getInput().ingredient);
        ingredients.setOutput(VanillaTypes.FLUID, (Object)((MachineRecipe<INPUT, FluidOutput, RECIPE>)this.recipe).getOutput().output);
    }
}
