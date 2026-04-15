// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.api.recipe;

import java.util.List;

public interface IRecipeRegistryPlugin
{
     <V> List<String> getRecipeCategoryUids(final IFocus<V> p0);
    
     <T extends IRecipeWrapper, V> List<T> getRecipeWrappers(final IRecipeCategory<T> p0, final IFocus<V> p1);
    
     <T extends IRecipeWrapper> List<T> getRecipeWrappers(final IRecipeCategory<T> p0);
}
