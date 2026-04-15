// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.jei.machine.other;

import java.util.List;
import mezz.jei.api.recipe.IIngredientType;
import java.util.Arrays;
import mekanism.common.recipe.outputs.ChemicalPairOutput;
import mekanism.api.gas.GasStack;
import mekanism.client.jei.MekanismJEI;
import mekanism.common.recipe.inputs.FluidInput;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.ingredients.IIngredients;
import mekanism.client.jei.machine.MekanismRecipeWrapper;
import mekanism.common.recipe.machines.SeparatorRecipe;

public class ElectrolyticSeparatorRecipeWrapper<RECIPE extends SeparatorRecipe> extends MekanismRecipeWrapper<RECIPE>
{
    public ElectrolyticSeparatorRecipeWrapper(final RECIPE recipe) {
        super(recipe);
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInput(VanillaTypes.FLUID, (Object)((FluidInput)this.recipe.recipeInput).ingredient);
        ingredients.setOutputs((IIngredientType)MekanismJEI.TYPE_GAS, (List)Arrays.asList(((ChemicalPairOutput)this.recipe.recipeOutput).leftGas, ((ChemicalPairOutput)this.recipe.recipeOutput).rightGas));
    }
}
