// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes.jei.fabricator;

import java.util.Iterator;
import forestry.api.recipes.IFabricatorRecipe;
import forestry.api.recipes.RecipeManagers;
import java.util.ArrayList;
import java.util.List;

public class FabricatorRecipeMaker
{
    private FabricatorRecipeMaker() {
    }
    
    public static List<FabricatorRecipeWrapper> getFabricatorRecipes() {
        final List<FabricatorRecipeWrapper> recipes = new ArrayList<FabricatorRecipeWrapper>();
        for (final IFabricatorRecipe recipe : RecipeManagers.fabricatorManager.recipes()) {
            recipes.add(new FabricatorRecipeWrapper(recipe));
        }
        return recipes;
    }
}
