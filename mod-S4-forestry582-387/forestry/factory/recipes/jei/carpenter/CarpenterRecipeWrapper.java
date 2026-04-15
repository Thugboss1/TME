// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes.jei.carpenter;

import net.minecraftforge.fluids.FluidStack;
import mezz.jei.api.ingredients.VanillaTypes;
import java.util.Collections;
import mezz.jei.api.ingredients.IIngredients;
import java.util.Iterator;
import net.minecraft.util.NonNullList;
import forestry.api.recipes.IDescriptiveRecipe;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import java.util.List;
import forestry.api.recipes.ICarpenterRecipe;
import forestry.core.recipes.jei.ForestryRecipeWrapper;

public class CarpenterRecipeWrapper extends ForestryRecipeWrapper<ICarpenterRecipe>
{
    private final List<List<ItemStack>> inputStacks;
    
    public CarpenterRecipeWrapper(final ICarpenterRecipe recipe) {
        super(recipe);
        final IDescriptiveRecipe craftingGridRecipe = recipe.getCraftingGridRecipe();
        final NonNullList<NonNullList<ItemStack>> inputs = craftingGridRecipe.getRawIngredients();
        this.inputStacks = new ArrayList<List<ItemStack>>();
        for (final List<ItemStack> stacks : inputs) {
            final List<ItemStack> copy = new ArrayList<ItemStack>();
            copy.addAll(stacks);
            this.inputStacks.add(copy);
        }
    }
    
    public void getIngredients(final IIngredients ingredients) {
        final ICarpenterRecipe recipe = this.getRecipe();
        final IDescriptiveRecipe craftingGridRecipe = recipe.getCraftingGridRecipe();
        final List<List<ItemStack>> inputStacks = new ArrayList<List<ItemStack>>();
        final ItemStack box = recipe.getBox();
        if (!box.func_190926_b()) {
            inputStacks.add(Collections.singletonList(box));
        }
        inputStacks.addAll(this.getInputStacks());
        ingredients.setInputLists(VanillaTypes.ITEM, (List)inputStacks);
        final FluidStack fluidResource = recipe.getFluidResource();
        if (fluidResource != null) {
            ingredients.setInputs(VanillaTypes.FLUID, (List)Collections.singletonList(fluidResource));
        }
        final ItemStack recipeOutput = craftingGridRecipe.getOutput();
        ingredients.setOutput(VanillaTypes.ITEM, (Object)recipeOutput);
    }
    
    public List<List<ItemStack>> getInputStacks() {
        return this.inputStacks;
    }
}
