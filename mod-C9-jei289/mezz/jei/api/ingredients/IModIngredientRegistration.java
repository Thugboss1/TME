// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.api.ingredients;

import java.util.Collection;
import mezz.jei.api.recipe.IIngredientType;

public interface IModIngredientRegistration
{
     <V> void register(final IIngredientType<V> p0, final Collection<V> p1, final IIngredientHelper<V> p2, final IIngredientRenderer<V> p3);
    
    @Deprecated
     <V> void register(final Class<V> p0, final Collection<V> p1, final IIngredientHelper<V> p2, final IIngredientRenderer<V> p3);
}
