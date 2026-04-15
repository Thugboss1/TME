// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.jei.machine.chemical;

import mekanism.common.recipe.outputs.GasOutput;
import java.util.List;
import mezz.jei.api.recipe.IIngredientType;
import java.util.Arrays;
import mekanism.common.recipe.inputs.ChemicalPairInput;
import mekanism.api.gas.GasStack;
import mekanism.client.jei.MekanismJEI;
import mezz.jei.api.ingredients.IIngredients;
import mekanism.client.jei.machine.MekanismRecipeWrapper;
import mekanism.common.recipe.machines.ChemicalInfuserRecipe;

public class ChemicalInfuserRecipeWrapper<RECIPE extends ChemicalInfuserRecipe> extends MekanismRecipeWrapper<RECIPE>
{
    public ChemicalInfuserRecipeWrapper(final RECIPE recipe) {
        super(recipe);
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInputs((IIngredientType)MekanismJEI.TYPE_GAS, (List)Arrays.asList(((ChemicalPairInput)this.recipe.recipeInput).leftGas, ((ChemicalPairInput)this.recipe.recipeInput).rightGas));
        ingredients.setOutput((IIngredientType)MekanismJEI.TYPE_GAS, (Object)((GasOutput)this.recipe.recipeOutput).output);
    }
}
