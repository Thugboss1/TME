// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.jei.machine.chemical;

import mezz.jei.api.recipe.IIngredientType;
import mekanism.common.recipe.outputs.GasOutput;
import mekanism.client.jei.MekanismJEI;
import mekanism.common.recipe.inputs.ItemStackInput;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.ingredients.IIngredients;
import mekanism.client.jei.machine.MekanismRecipeWrapper;
import mekanism.common.recipe.machines.OxidationRecipe;

public class ChemicalOxidizerRecipeWrapper<RECIPE extends OxidationRecipe> extends MekanismRecipeWrapper<RECIPE>
{
    public ChemicalOxidizerRecipeWrapper(final RECIPE recipe) {
        super(recipe);
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInput(VanillaTypes.ITEM, (Object)((ItemStackInput)this.recipe.recipeInput).ingredient);
        ingredients.setOutput((IIngredientType)MekanismJEI.TYPE_GAS, (Object)((GasOutput)this.recipe.recipeOutput).output);
    }
}
