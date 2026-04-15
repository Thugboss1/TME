// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.jei.machine;

import mekanism.common.recipe.machines.MachineRecipe;
import mekanism.common.recipe.GasConversionHandler;
import net.minecraft.item.ItemStack;
import java.util.List;
import mekanism.api.gas.Gas;
import mekanism.common.recipe.outputs.ItemStackOutput;
import mezz.jei.api.recipe.IIngredientType;
import mekanism.api.gas.GasStack;
import mekanism.client.jei.MekanismJEI;
import mekanism.common.recipe.inputs.AdvancedMachineInput;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.ingredients.IIngredients;
import mekanism.common.recipe.machines.AdvancedMachineRecipe;

public class AdvancedMachineRecipeWrapper<RECIPE extends AdvancedMachineRecipe<RECIPE>> extends MekanismRecipeWrapper<RECIPE>
{
    public AdvancedMachineRecipeWrapper(final RECIPE recipe) {
        super(recipe);
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInput(VanillaTypes.ITEM, (Object)((MachineRecipe<AdvancedMachineInput, OUTPUT, RECIPE>)this.recipe).getInput().itemStack);
        ingredients.setInput((IIngredientType)MekanismJEI.TYPE_GAS, (Object)new GasStack(((MachineRecipe<AdvancedMachineInput, OUTPUT, RECIPE>)this.recipe).getInput().gasType, 200));
        ingredients.setOutput(VanillaTypes.ITEM, (Object)((MachineRecipe<INPUT, ItemStackOutput, RECIPE>)this.recipe).getOutput().output);
    }
    
    public List<ItemStack> getFuelStacks(final Gas gasType) {
        return GasConversionHandler.getStacksForGas(gasType);
    }
}
