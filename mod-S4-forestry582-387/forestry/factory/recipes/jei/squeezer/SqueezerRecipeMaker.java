// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes.jei.squeezer;

import forestry.factory.recipes.ISqueezerContainerRecipe;
import forestry.factory.recipes.SqueezerRecipeManager;
import net.minecraft.item.ItemStack;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.ingredients.IIngredientRegistry;
import java.util.Iterator;
import forestry.api.recipes.ISqueezerRecipe;
import forestry.api.recipes.RecipeManagers;
import java.util.ArrayList;
import java.util.List;

public class SqueezerRecipeMaker
{
    private SqueezerRecipeMaker() {
    }
    
    public static List<SqueezerRecipeWrapper> getSqueezerRecipes() {
        final List<SqueezerRecipeWrapper> recipes = new ArrayList<SqueezerRecipeWrapper>();
        for (final ISqueezerRecipe recipe : RecipeManagers.squeezerManager.recipes()) {
            recipes.add(new SqueezerRecipeWrapper(recipe));
        }
        return recipes;
    }
    
    public static List<SqueezerContainerRecipeWrapper> getSqueezerContainerRecipes(final IIngredientRegistry ingredientRegistry) {
        final List<SqueezerContainerRecipeWrapper> recipes = new ArrayList<SqueezerContainerRecipeWrapper>();
        for (final ItemStack stack : ingredientRegistry.getAllIngredients(VanillaTypes.ITEM)) {
            final ISqueezerContainerRecipe containerRecipe = SqueezerRecipeManager.findMatchingContainerRecipe(stack);
            if (containerRecipe != null) {
                recipes.add(new SqueezerContainerRecipeWrapper(containerRecipe, stack));
            }
        }
        return recipes;
    }
}
