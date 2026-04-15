// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.ingredients;

import mezz.jei.api.ingredients.IIngredientHelper;
import mezz.jei.util.ErrorUtil;
import mezz.jei.api.ingredients.IIngredientRegistry;
import mezz.jei.api.ingredients.IIngredientBlacklist;

public class IngredientBlacklist implements IIngredientBlacklist
{
    private final IIngredientRegistry ingredientRegistry;
    private final IngredientBlacklistInternal internal;
    
    public IngredientBlacklist(final IIngredientRegistry ingredientRegistry, final IngredientBlacklistInternal internal) {
        this.ingredientRegistry = ingredientRegistry;
        this.internal = internal;
    }
    
    @Override
    public <V> void addIngredientToBlacklist(final V ingredient) {
        ErrorUtil.checkNotNull(ingredient, "ingredient");
        final IIngredientHelper<V> ingredientHelper = this.ingredientRegistry.getIngredientHelper(ingredient);
        this.internal.addIngredientToBlacklist(ingredient, ingredientHelper);
    }
    
    @Override
    public <V> void removeIngredientFromBlacklist(final V ingredient) {
        ErrorUtil.checkNotNull(ingredient, "ingredient");
        final IIngredientHelper<V> ingredientHelper = this.ingredientRegistry.getIngredientHelper(ingredient);
        this.internal.removeIngredientFromBlacklist(ingredient, ingredientHelper);
    }
    
    @Override
    public <V> boolean isIngredientBlacklisted(final V ingredient) {
        ErrorUtil.checkNotNull(ingredient, "ingredient");
        final IIngredientHelper<V> ingredientHelper = this.ingredientRegistry.getIngredientHelper(ingredient);
        return this.internal.isIngredientBlacklisted(ingredient, ingredientHelper);
    }
}
