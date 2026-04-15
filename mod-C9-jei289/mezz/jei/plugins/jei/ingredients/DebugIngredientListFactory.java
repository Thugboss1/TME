// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.plugins.jei.ingredients;

import java.util.List;
import java.util.ArrayList;
import java.util.Collection;

public final class DebugIngredientListFactory
{
    private DebugIngredientListFactory() {
    }
    
    public static Collection<DebugIngredient> create() {
        final List<DebugIngredient> ingredients = new ArrayList<DebugIngredient>();
        for (int i = 0; i < 10; ++i) {
            final DebugIngredient debugIngredient = new DebugIngredient(i);
            ingredients.add(debugIngredient);
        }
        return ingredients;
    }
}
