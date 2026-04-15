// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.ingredients;

import mezz.jei.api.ingredients.IIngredientHelper;
import java.util.HashMap;
import java.util.Map;

public class IngredientOrderTracker
{
    private final Map<String, Integer> wildcardAddedOrder;
    private int addedIndex;
    
    public IngredientOrderTracker() {
        this.wildcardAddedOrder = new HashMap<String, Integer>();
        this.addedIndex = 0;
    }
    
    public <V> int getOrderIndex(final V ingredient, final IIngredientHelper<V> ingredientHelper) {
        final String uid = ingredientHelper.getWildcardId(ingredient);
        if (this.wildcardAddedOrder.containsKey(uid)) {
            return this.wildcardAddedOrder.get(uid);
        }
        final int index = this.addedIndex;
        this.wildcardAddedOrder.put(uid, index);
        ++this.addedIndex;
        return index;
    }
}
