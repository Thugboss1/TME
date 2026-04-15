// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.jei;

import mezz.jei.api.ingredients.IIngredients;
import blusunrize.immersiveengineering.api.crafting.MultiblockRecipe;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import java.util.List;
import mezz.jei.api.recipe.IRecipeWrapper;

public class MultiblockRecipeWrapper implements IRecipeWrapper
{
    public List<ItemStack>[] recipeInputs;
    protected List<ItemStack> inputs;
    public List<ItemStack>[] recipeOutputs;
    protected List<ItemStack> outputs;
    protected List<FluidStack> fluidInputs;
    protected List<FluidStack> fluidOutputs;
    
    public MultiblockRecipeWrapper(final MultiblockRecipe recipe) {
        recipe.setupJEI();
        this.inputs = recipe.getJEITotalItemInputs();
        this.recipeInputs = recipe.jeiItemInputList;
        this.outputs = recipe.getJEITotalItemOutputs();
        this.recipeOutputs = recipe.jeiItemOutputList;
        this.fluidInputs = recipe.getJEITotalFluidInputs();
        this.fluidOutputs = recipe.getJEITotalFluidOutputs();
    }
    
    public void getIngredients(final IIngredients ingredients) {
        if (!this.inputs.isEmpty()) {
            ingredients.setInputs((Class)ItemStack.class, (List)this.inputs);
        }
        if (!this.outputs.isEmpty()) {
            ingredients.setOutputs((Class)ItemStack.class, (List)this.outputs);
        }
        if (!this.fluidInputs.isEmpty()) {
            ingredients.setInputs((Class)FluidStack.class, (List)this.fluidInputs);
        }
        if (!this.fluidOutputs.isEmpty()) {
            ingredients.setOutputs((Class)FluidStack.class, (List)this.fluidOutputs);
        }
    }
    
    public List<ItemStack> getItemIn() {
        return this.inputs;
    }
    
    public List<ItemStack> getItemOut() {
        return this.outputs;
    }
    
    public List<FluidStack> getFluidIn() {
        return this.fluidInputs;
    }
    
    public List<FluidStack> getFluidOut() {
        return this.fluidOutputs;
    }
}
