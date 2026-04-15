// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.jei.machine.chemical;

import mekanism.common.recipe.outputs.GasOutput;
import mekanism.common.recipe.inputs.ItemStackInput;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.recipe.IIngredientType;
import mekanism.api.gas.GasStack;
import mekanism.common.MekanismFluids;
import mekanism.client.jei.MekanismJEI;
import mezz.jei.api.ingredients.IIngredients;
import mekanism.client.jei.machine.MekanismRecipeWrapper;
import mekanism.common.recipe.machines.DissolutionRecipe;

public class ChemicalDissolutionChamberRecipeWrapper<RECIPE extends DissolutionRecipe> extends MekanismRecipeWrapper<RECIPE>
{
    public ChemicalDissolutionChamberRecipeWrapper(final RECIPE recipe) {
        super(recipe);
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInput((IIngredientType)MekanismJEI.TYPE_GAS, (Object)new GasStack(MekanismFluids.SulfuricAcid, 100));
        ingredients.setInput(VanillaTypes.ITEM, (Object)((ItemStackInput)this.recipe.recipeInput).ingredient);
        ingredients.setOutput((IIngredientType)MekanismJEI.TYPE_GAS, (Object)((GasOutput)this.recipe.recipeOutput).output);
    }
}
