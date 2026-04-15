// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.jei.machine.chemical;

import mekanism.common.recipe.outputs.ItemStackOutput;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.recipe.IIngredientType;
import mekanism.common.recipe.inputs.GasInput;
import mekanism.client.jei.MekanismJEI;
import mezz.jei.api.ingredients.IIngredients;
import mekanism.client.jei.machine.MekanismRecipeWrapper;
import mekanism.common.recipe.machines.CrystallizerRecipe;

public class ChemicalCrystallizerRecipeWrapper<RECIPE extends CrystallizerRecipe> extends MekanismRecipeWrapper<RECIPE>
{
    public ChemicalCrystallizerRecipeWrapper(final RECIPE recipe) {
        super(recipe);
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInput((IIngredientType)MekanismJEI.TYPE_GAS, (Object)((GasInput)this.recipe.recipeInput).ingredient);
        ingredients.setOutput(VanillaTypes.ITEM, (Object)((ItemStackOutput)this.recipe.recipeOutput).output);
    }
}
