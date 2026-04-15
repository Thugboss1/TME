// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.startup;

import java.util.Iterator;
import com.google.common.collect.ImmutableMap;
import mezz.jei.util.IngredientSet;
import mezz.jei.ingredients.IngredientRegistry;
import mezz.jei.ingredients.IngredientBlacklistInternal;
import mezz.jei.util.ErrorUtil;
import java.util.IdentityHashMap;
import mezz.jei.api.ingredients.IIngredientRenderer;
import mezz.jei.api.ingredients.IIngredientHelper;
import java.util.Collection;
import mezz.jei.api.recipe.IIngredientType;
import java.util.Map;
import mezz.jei.api.ingredients.IModIngredientRegistration;

public class ModIngredientRegistration implements IModIngredientRegistration
{
    private final Map<IIngredientType, Collection> allIngredientsMap;
    private final Map<IIngredientType, IIngredientHelper> ingredientHelperMap;
    private final Map<IIngredientType, IIngredientRenderer> ingredientRendererMap;
    
    public ModIngredientRegistration() {
        this.allIngredientsMap = new IdentityHashMap<IIngredientType, Collection>();
        this.ingredientHelperMap = new IdentityHashMap<IIngredientType, IIngredientHelper>();
        this.ingredientRendererMap = new IdentityHashMap<IIngredientType, IIngredientRenderer>();
    }
    
    @Override
    public <V> void register(final IIngredientType<V> ingredientType, final Collection<V> allIngredients, final IIngredientHelper<V> ingredientHelper, final IIngredientRenderer<V> ingredientRenderer) {
        ErrorUtil.checkNotNull(ingredientType, "ingredientType");
        ErrorUtil.checkNotNull(allIngredients, "allIngredients");
        ErrorUtil.checkNotNull(ingredientHelper, "ingredientHelper");
        ErrorUtil.checkNotNull(ingredientRenderer, "ingredientRenderer");
        this.allIngredientsMap.put(ingredientType, allIngredients);
        this.ingredientHelperMap.put(ingredientType, ingredientHelper);
        this.ingredientRendererMap.put(ingredientType, ingredientRenderer);
    }
    
    @Deprecated
    @Override
    public <V> void register(final Class<V> ingredientClass, final Collection<V> allIngredients, final IIngredientHelper<V> ingredientHelper, final IIngredientRenderer<V> ingredientRenderer) {
        ErrorUtil.checkNotNull(ingredientClass, "ingredientClass");
        this.register(() -> ingredientClass, allIngredients, ingredientHelper, ingredientRenderer);
    }
    
    public IngredientRegistry createIngredientRegistry(final IModIdHelper modIdHelper, final IngredientBlacklistInternal blacklist) {
        final Map<IIngredientType, IngredientSet> ingredientsMap = new IdentityHashMap<IIngredientType, IngredientSet>();
        for (final Map.Entry<IIngredientType, Collection> entry : this.allIngredientsMap.entrySet()) {
            final IIngredientType ingredientType = entry.getKey();
            final IngredientSet ingredientSet = this.createIngredientSet(ingredientType, entry.getValue());
            ingredientsMap.put(ingredientType, ingredientSet);
        }
        return new IngredientRegistry(modIdHelper, blacklist, ingredientsMap, (ImmutableMap<IIngredientType, IIngredientHelper>)ImmutableMap.copyOf((Map)this.ingredientHelperMap), (ImmutableMap<IIngredientType, IIngredientRenderer>)ImmutableMap.copyOf((Map)this.ingredientRendererMap));
    }
    
    private <T> IngredientSet<T> createIngredientSet(final IIngredientType<T> ingredientType, final Collection<T> ingredients) {
        final IIngredientHelper<T> ingredientHelper = this.ingredientHelperMap.get(ingredientType);
        final IngredientSet<T> ingredientSet = IngredientSet.create(ingredientType, ingredientHelper);
        ingredientSet.addAll((Collection<?>)ingredients);
        return ingredientSet;
    }
}
