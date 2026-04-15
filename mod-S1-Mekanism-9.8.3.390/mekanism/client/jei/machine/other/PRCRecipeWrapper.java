// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.jei.machine.other;

import mekanism.common.recipe.outputs.PressurizedOutput;
import mezz.jei.api.recipe.IIngredientType;
import mekanism.client.jei.MekanismJEI;
import mekanism.common.recipe.inputs.PressurizedInput;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.ingredients.IIngredients;
import mekanism.client.jei.machine.MekanismRecipeWrapper;
import mekanism.common.recipe.machines.PressurizedRecipe;

public class PRCRecipeWrapper<RECIPE extends PressurizedRecipe> extends MekanismRecipeWrapper<RECIPE>
{
    public PRCRecipeWrapper(final RECIPE recipe) {
        super(recipe);
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInput(VanillaTypes.ITEM, (Object)((PressurizedInput)this.recipe.recipeInput).getSolid());
        ingredients.setInput(VanillaTypes.FLUID, (Object)((PressurizedInput)this.recipe.recipeInput).getFluid());
        ingredients.setInput((IIngredientType)MekanismJEI.TYPE_GAS, (Object)((PressurizedInput)this.recipe.recipeInput).getGas());
        ingredients.setOutput(VanillaTypes.ITEM, (Object)((PressurizedOutput)this.recipe.recipeOutput).getItemOutput());
        ingredients.setOutput((IIngredientType)MekanismJEI.TYPE_GAS, (Object)((PressurizedOutput)this.recipe.recipeOutput).getGasOutput());
    }
}
