// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes.jei.moistener;

import java.util.Iterator;
import forestry.api.fuels.MoistenerFuel;
import forestry.api.fuels.FuelManager;
import forestry.api.recipes.IMoistenerRecipe;
import forestry.api.recipes.RecipeManagers;
import java.util.ArrayList;
import java.util.List;

public class MoistenerRecipeMaker
{
    private MoistenerRecipeMaker() {
    }
    
    public static List<MoistenerRecipeWrapper> getMoistenerRecipes() {
        final List<MoistenerRecipeWrapper> recipes = new ArrayList<MoistenerRecipeWrapper>();
        for (final IMoistenerRecipe recipe : RecipeManagers.moistenerManager.recipes()) {
            for (final MoistenerFuel fuel : FuelManager.moistenerResource.values()) {
                recipes.add(new MoistenerRecipeWrapper(recipe, fuel));
            }
        }
        return recipes;
    }
}
