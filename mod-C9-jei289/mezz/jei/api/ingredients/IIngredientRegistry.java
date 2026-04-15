// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.api.ingredients;

import net.minecraft.item.ItemStack;
import java.util.List;
import java.util.Collection;
import mezz.jei.api.recipe.IIngredientType;

public interface IIngredientRegistry
{
     <V> Collection<V> getAllIngredients(final IIngredientType<V> p0);
    
     <V> IIngredientHelper<V> getIngredientHelper(final V p0);
    
     <V> IIngredientHelper<V> getIngredientHelper(final IIngredientType<V> p0);
    
     <V> IIngredientRenderer<V> getIngredientRenderer(final V p0);
    
     <V> IIngredientRenderer<V> getIngredientRenderer(final IIngredientType<V> p0);
    
    Collection<IIngredientType> getRegisteredIngredientTypes();
    
    List<ItemStack> getFuels();
    
    List<ItemStack> getPotionIngredients();
    
     <V> void addIngredientsAtRuntime(final IIngredientType<V> p0, final Collection<V> p1);
    
     <V> void removeIngredientsAtRuntime(final IIngredientType<V> p0, final Collection<V> p1);
    
     <V> IIngredientType<V> getIngredientType(final V p0);
    
     <V> IIngredientType<V> getIngredientType(final Class<? extends V> p0);
    
    @Deprecated
     <V> Collection<V> getAllIngredients(final Class<V> p0);
    
    @Deprecated
     <V> IIngredientHelper<V> getIngredientHelper(final Class<? extends V> p0);
    
    @Deprecated
     <V> IIngredientRenderer<V> getIngredientRenderer(final Class<? extends V> p0);
    
    @Deprecated
    Collection<Class> getRegisteredIngredientClasses();
    
    @Deprecated
     <V> void addIngredientsAtRuntime(final Class<V> p0, final Collection<V> p1);
    
    @Deprecated
     <V> void removeIngredientsAtRuntime(final Class<V> p0, final Collection<V> p1);
    
    @Deprecated
     <V> void addIngredientsAtRuntime(final Class<V> p0, final List<V> p1);
    
    @Deprecated
     <V> void removeIngredientsAtRuntime(final Class<V> p0, final List<V> p1);
    
    @Deprecated
     <V> List<V> getIngredients(final Class<V> p0);
}
