// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes.jei.centrifuge;

import java.util.Iterator;
import forestry.api.recipes.ICentrifugeRecipe;
import forestry.api.recipes.RecipeManagers;
import java.util.ArrayList;
import java.util.List;

public class CentrifugeRecipeMaker
{
    private CentrifugeRecipeMaker() {
    }
    
    public static List<CentrifugeRecipeWrapper> getCentrifugeRecipe() {
        final List<CentrifugeRecipeWrapper> recipes = new ArrayList<CentrifugeRecipeWrapper>();
        for (final ICentrifugeRecipe recipe : RecipeManagers.centrifugeManager.recipes()) {
            recipes.add(new CentrifugeRecipeWrapper(recipe));
        }
        return recipes;
    }
}
