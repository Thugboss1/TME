// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.integration.jei.brewery;

import java.util.Iterator;
import binnie.extratrees.api.recipes.IBreweryRecipe;
import binnie.extratrees.api.recipes.ExtraTreesRecipeManager;
import java.util.ArrayList;
import java.util.List;

public class BreweryRecipeMaker
{
    public static List<BreweryRecipeWrapper> create() {
        final List<BreweryRecipeWrapper> recipes = new ArrayList<BreweryRecipeWrapper>();
        if (ExtraTreesRecipeManager.breweryManager == null) {
            return recipes;
        }
        for (final IBreweryRecipe breweryRecipe : ExtraTreesRecipeManager.breweryManager.recipes()) {
            recipes.add(new BreweryRecipeWrapper(breweryRecipe));
        }
        return recipes;
    }
}
