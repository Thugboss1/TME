// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.circuits;

import java.util.ArrayList;
import java.util.Iterator;
import javax.annotation.Nullable;
import java.util.Collection;
import com.google.common.base.Preconditions;
import forestry.api.circuits.ICircuit;
import net.minecraft.item.ItemStack;
import forestry.api.circuits.ICircuitLayout;
import java.util.List;
import forestry.api.circuits.ISolderManager;

public class SolderManager implements ISolderManager
{
    private static final List<CircuitRecipe> recipes;
    
    @Override
    public void addRecipe(final ICircuitLayout layout, final ItemStack resource, final ICircuit circuit) {
        Preconditions.checkNotNull((Object)layout, (Object)"layout may not be null");
        Preconditions.checkNotNull((Object)resource, (Object)"resource may not be null");
        Preconditions.checkNotNull((Object)circuit, (Object)"circuit may not be null");
        SolderManager.recipes.add(new CircuitRecipe(layout, resource, circuit));
    }
    
    public static Collection<CircuitRecipe> getRecipes() {
        return SolderManager.recipes;
    }
    
    @Nullable
    public static ICircuit getCircuit(final ICircuitLayout layout, final ItemStack resource) {
        final CircuitRecipe circuitRecipe = getMatchingRecipe(layout, resource);
        if (circuitRecipe == null) {
            return null;
        }
        return circuitRecipe.getCircuit();
    }
    
    @Nullable
    public static CircuitRecipe getMatchingRecipe(@Nullable final ICircuitLayout layout, final ItemStack resource) {
        if (layout != null) {
            for (final CircuitRecipe recipe : SolderManager.recipes) {
                if (recipe.matches(layout, resource)) {
                    return recipe;
                }
            }
        }
        return null;
    }
    
    static {
        recipes = new ArrayList<CircuitRecipe>();
    }
}
