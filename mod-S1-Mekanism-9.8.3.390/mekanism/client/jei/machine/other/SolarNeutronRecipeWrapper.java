// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.jei.machine.other;

import mekanism.common.recipe.machines.MachineRecipe;
import mekanism.common.recipe.outputs.GasOutput;
import mezz.jei.api.recipe.IIngredientType;
import mekanism.common.recipe.inputs.GasInput;
import mekanism.client.jei.MekanismJEI;
import mezz.jei.api.ingredients.IIngredients;
import mekanism.client.jei.machine.MekanismRecipeWrapper;
import mekanism.common.recipe.machines.SolarNeutronRecipe;

public class SolarNeutronRecipeWrapper<RECIPE extends SolarNeutronRecipe> extends MekanismRecipeWrapper<RECIPE>
{
    public SolarNeutronRecipeWrapper(final RECIPE recipe) {
        super(recipe);
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInput((IIngredientType)MekanismJEI.TYPE_GAS, (Object)((MachineRecipe<GasInput, OUTPUT, RECIPE>)this.recipe).getInput().ingredient);
        ingredients.setOutput((IIngredientType)MekanismJEI.TYPE_GAS, (Object)((MachineRecipe<INPUT, GasOutput, RECIPE>)this.recipe).getOutput().output);
    }
}
