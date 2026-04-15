// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.plugin.jei.smelting;

import java.util.Iterator;
import slimeknights.tconstruct.library.TinkerRegistry;
import java.util.ArrayList;
import slimeknights.tconstruct.library.smeltery.MeltingRecipe;
import java.util.List;

public class SmeltingRecipeChecker
{
    public static List<MeltingRecipe> getSmeltingRecipes() {
        final List<MeltingRecipe> recipes = new ArrayList<MeltingRecipe>();
        for (final MeltingRecipe recipe : TinkerRegistry.getAllMeltingRecipies()) {
            if (recipe.output != null && recipe.input != null && recipe.input.getInputs() != null && recipe.input.getInputs().size() > 0) {
                recipes.add(recipe);
            }
        }
        return recipes;
    }
}
