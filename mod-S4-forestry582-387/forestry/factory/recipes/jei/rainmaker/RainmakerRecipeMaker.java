// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes.jei.rainmaker;

import java.util.Iterator;
import forestry.api.fuels.RainSubstrate;
import forestry.api.fuels.FuelManager;
import java.util.ArrayList;
import java.util.List;

public class RainmakerRecipeMaker
{
    private RainmakerRecipeMaker() {
    }
    
    public static List<RainmakerRecipeWrapper> getRecipes() {
        final List<RainmakerRecipeWrapper> recipes = new ArrayList<RainmakerRecipeWrapper>();
        for (final RainSubstrate substrate : FuelManager.rainSubstrate.values()) {
            recipes.add(new RainmakerRecipeWrapper(substrate));
        }
        return recipes;
    }
}
