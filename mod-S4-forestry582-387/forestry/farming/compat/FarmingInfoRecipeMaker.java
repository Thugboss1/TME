// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.compat;

import forestry.api.farming.IFarmProperties;
import forestry.api.farming.IFarmLogic;
import forestry.api.circuits.ICircuit;
import java.util.Iterator;
import forestry.api.farming.IFarmCircuit;
import forestry.core.circuits.CircuitRecipe;
import forestry.core.circuits.SolderManager;
import java.util.ArrayList;
import java.util.List;

public class FarmingInfoRecipeMaker
{
    private FarmingInfoRecipeMaker() {
    }
    
    public static List<FarmingInfoRecipeWrapper> getRecipes() {
        final List<FarmingInfoRecipeWrapper> recipes = new ArrayList<FarmingInfoRecipeWrapper>();
        for (final CircuitRecipe circuitRecipe : SolderManager.getRecipes()) {
            final ICircuit circuit = circuitRecipe.getCircuit();
            if (circuit instanceof IFarmCircuit) {
                final IFarmCircuit farmCircuit = (IFarmCircuit)circuit;
                final IFarmLogic logic = farmCircuit.getFarmLogic();
                if (!logic.isManual()) {
                    continue;
                }
                final IFarmProperties properties = logic.getProperties();
                recipes.add(new FarmingInfoRecipeWrapper(circuitRecipe.getResource(), properties, circuit));
            }
        }
        return recipes;
    }
}
