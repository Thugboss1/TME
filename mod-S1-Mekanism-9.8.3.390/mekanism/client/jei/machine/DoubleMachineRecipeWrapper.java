// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.jei.machine;

import mekanism.common.recipe.machines.MachineRecipe;
import mekanism.common.recipe.outputs.ItemStackOutput;
import java.util.List;
import java.util.Arrays;
import net.minecraft.item.ItemStack;
import mezz.jei.api.ingredients.VanillaTypes;
import mekanism.common.recipe.inputs.DoubleMachineInput;
import mezz.jei.api.ingredients.IIngredients;
import mekanism.common.recipe.machines.DoubleMachineRecipe;

public class DoubleMachineRecipeWrapper<RECIPE extends DoubleMachineRecipe<RECIPE>> extends MekanismRecipeWrapper<RECIPE>
{
    public DoubleMachineRecipeWrapper(final RECIPE recipe) {
        super(recipe);
    }
    
    public void getIngredients(final IIngredients ingredients) {
        final DoubleMachineInput input = ((MachineRecipe<DoubleMachineInput, OUTPUT, RECIPE>)this.recipe).getInput();
        ingredients.setInputs(VanillaTypes.ITEM, (List)Arrays.asList(input.itemStack, input.extraStack));
        ingredients.setOutput(VanillaTypes.ITEM, (Object)((MachineRecipe<INPUT, ItemStackOutput, RECIPE>)this.recipe).getOutput().output);
    }
}
