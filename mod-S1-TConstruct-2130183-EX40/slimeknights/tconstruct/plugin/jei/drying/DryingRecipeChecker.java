// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.plugin.jei.drying;

import java.util.Iterator;
import slimeknights.tconstruct.library.TinkerRegistry;
import java.util.ArrayList;
import slimeknights.tconstruct.library.DryingRecipe;
import java.util.List;

public class DryingRecipeChecker
{
    public static List<DryingRecipe> getDryingRecipes() {
        final List<DryingRecipe> recipes = new ArrayList<DryingRecipe>();
        for (final DryingRecipe recipe : TinkerRegistry.getAllDryingRecipes()) {
            if (recipe.output != null && recipe.input != null && recipe.input.getInputs() != null && recipe.input.getInputs().size() > 0) {
                recipes.add(recipe);
            }
        }
        return recipes;
    }
}
