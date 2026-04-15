// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes.jei.still;

import java.util.Iterator;
import forestry.api.recipes.IStillRecipe;
import forestry.api.recipes.RecipeManagers;
import java.util.ArrayList;
import java.util.List;

public class StillRecipeMaker
{
    private StillRecipeMaker() {
    }
    
    public static List<StillRecipeWrapper> getStillRecipes() {
        final List<StillRecipeWrapper> recipes = new ArrayList<StillRecipeWrapper>();
        for (final IStillRecipe recipe : RecipeManagers.stillManager.recipes()) {
            recipes.add(new StillRecipeWrapper(recipe));
        }
        return recipes;
    }
}
