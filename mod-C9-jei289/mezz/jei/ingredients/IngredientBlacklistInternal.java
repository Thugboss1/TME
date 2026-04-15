// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.ingredients;

import java.util.Iterator;
import java.util.List;
import mezz.jei.config.Config;
import mezz.jei.api.ingredients.IIngredientHelper;
import java.util.HashSet;
import java.util.Set;

public class IngredientBlacklistInternal
{
    private final Set<String> ingredientBlacklist;
    
    public IngredientBlacklistInternal() {
        this.ingredientBlacklist = new HashSet<String>();
    }
    
    public <V> void addIngredientToBlacklist(final V ingredient, final IIngredientHelper<V> ingredientHelper) {
        final String uniqueName = ingredientHelper.getUniqueId(ingredient);
        this.ingredientBlacklist.add(uniqueName);
    }
    
    public <V> void removeIngredientFromBlacklist(final V ingredient, final IIngredientHelper<V> ingredientHelper) {
        final String uniqueName = ingredientHelper.getUniqueId(ingredient);
        this.ingredientBlacklist.remove(uniqueName);
    }
    
    public <V> boolean isIngredientBlacklisted(final V ingredient, final IIngredientHelper<V> ingredientHelper) {
        return this.isIngredientBlacklistedByApi(ingredient, (IIngredientHelper<Object>)ingredientHelper) || Config.isIngredientOnConfigBlacklist(ingredient, ingredientHelper);
    }
    
    public <V> boolean isIngredientBlacklistedByApi(final V ingredient, final IIngredientHelper<V> ingredientHelper) {
        final List<String> uids = IngredientInformation.getUniqueIdsWithWildcard(ingredientHelper, ingredient);
        for (final String uid : uids) {
            if (this.ingredientBlacklist.contains(uid)) {
                return true;
            }
        }
        return false;
    }
}
