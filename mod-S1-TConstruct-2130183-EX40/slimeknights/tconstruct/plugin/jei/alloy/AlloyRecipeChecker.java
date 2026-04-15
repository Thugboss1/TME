// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.plugin.jei.alloy;

import java.util.Iterator;
import slimeknights.tconstruct.library.TinkerRegistry;
import java.util.ArrayList;
import slimeknights.tconstruct.library.smeltery.AlloyRecipe;
import java.util.List;

public class AlloyRecipeChecker
{
    public static List<AlloyRecipe> getAlloyRecipes() {
        final List<AlloyRecipe> recipes = new ArrayList<AlloyRecipe>();
        for (final AlloyRecipe recipe : TinkerRegistry.getAlloys()) {
            if (recipe.getFluids() != null && recipe.getFluids().size() > 0 && recipe.getResult() != null && recipe.getResult().amount > 0) {
                recipes.add(recipe);
            }
        }
        return recipes;
    }
}
