// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes.jei.carpenter;

import java.util.Iterator;
import forestry.api.recipes.ICarpenterRecipe;
import forestry.api.recipes.RecipeManagers;
import java.util.ArrayList;
import java.util.List;

public class CarpenterRecipeMaker
{
    private CarpenterRecipeMaker() {
    }
    
    public static List<CarpenterRecipeWrapper> getCarpenterRecipes() {
        final List<CarpenterRecipeWrapper> recipes = new ArrayList<CarpenterRecipeWrapper>();
        for (final ICarpenterRecipe recipe : RecipeManagers.carpenterManager.recipes()) {
            recipes.add(new CarpenterRecipeWrapper(recipe));
        }
        return recipes;
    }
}
