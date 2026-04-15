// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.jei.machine.chemical;

import mekanism.common.recipe.outputs.GasOutput;
import mezz.jei.api.recipe.IIngredientType;
import mekanism.common.recipe.inputs.GasInput;
import mekanism.client.jei.MekanismJEI;
import net.minecraftforge.fluids.FluidStack;
import mekanism.common.tile.TileEntityChemicalWasher;
import net.minecraftforge.fluids.FluidRegistry;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.ingredients.IIngredients;
import mekanism.client.jei.machine.MekanismRecipeWrapper;
import mekanism.common.recipe.machines.WasherRecipe;

public class ChemicalWasherRecipeWrapper<RECIPE extends WasherRecipe> extends MekanismRecipeWrapper<RECIPE>
{
    public ChemicalWasherRecipeWrapper(final RECIPE recipe) {
        super(recipe);
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInput(VanillaTypes.FLUID, (Object)new FluidStack(FluidRegistry.WATER, TileEntityChemicalWasher.WATER_USAGE));
        ingredients.setInput((IIngredientType)MekanismJEI.TYPE_GAS, (Object)((GasInput)this.recipe.recipeInput).ingredient);
        ingredients.setOutput((IIngredientType)MekanismJEI.TYPE_GAS, (Object)((GasOutput)this.recipe.recipeOutput).output);
    }
}
