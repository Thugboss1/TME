// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.api.recipe;

@FunctionalInterface
public interface IRecipeWrapperFactory<T>
{
    IRecipeWrapper getRecipeWrapper(final T p0);
}
