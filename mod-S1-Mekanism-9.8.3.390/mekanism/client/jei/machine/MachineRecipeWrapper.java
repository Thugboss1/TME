// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.jei.machine;

import mekanism.common.recipe.machines.MachineRecipe;
import mekanism.common.recipe.outputs.ItemStackOutput;
import mekanism.common.recipe.inputs.ItemStackInput;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.ingredients.IIngredients;
import mekanism.common.recipe.machines.BasicMachineRecipe;

public class MachineRecipeWrapper<RECIPE extends BasicMachineRecipe<RECIPE>> extends MekanismRecipeWrapper<RECIPE>
{
    public MachineRecipeWrapper(final RECIPE recipe) {
        super(recipe);
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInput(VanillaTypes.ITEM, (Object)((MachineRecipe<ItemStackInput, OUTPUT, RECIPE>)this.recipe).getInput().ingredient);
        ingredients.setOutput(VanillaTypes.ITEM, (Object)((MachineRecipe<INPUT, ItemStackOutput, RECIPE>)this.recipe).getOutput().output);
    }
}
