// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes.jei.fabricator;

import java.util.Iterator;
import net.minecraft.util.NonNullList;
import java.util.Collections;
import mezz.jei.api.ingredients.VanillaTypes;
import java.util.Collection;
import net.minecraft.item.ItemStack;
import java.util.List;
import java.util.ArrayList;
import mezz.jei.api.ingredients.IIngredients;
import forestry.api.recipes.IFabricatorRecipe;
import forestry.core.recipes.jei.ForestryRecipeWrapper;

public class FabricatorRecipeWrapper extends ForestryRecipeWrapper<IFabricatorRecipe>
{
    public FabricatorRecipeWrapper(final IFabricatorRecipe recipe) {
        super(recipe);
    }
    
    public void getIngredients(final IIngredients ingredients) {
        final IFabricatorRecipe recipe = this.getRecipe();
        final NonNullList<NonNullList<ItemStack>> itemInputs = recipe.getIngredients();
        final List<List<ItemStack>> inputStacks = new ArrayList<List<ItemStack>>();
        for (final List<ItemStack> stacks : itemInputs) {
            final List<ItemStack> copy = new ArrayList<ItemStack>(stacks);
            inputStacks.add(copy);
        }
        ingredients.setInputLists(VanillaTypes.ITEM, (List)inputStacks);
        ingredients.setInputs(VanillaTypes.FLUID, (List)Collections.singletonList(this.getRecipe().getLiquid()));
        ingredients.setOutput(VanillaTypes.ITEM, (Object)recipe.getRecipeOutput());
    }
}
