// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.api.recipe;

@Deprecated
public interface IRecipeHandler<T>
{
    Class<T> getRecipeClass();
    
    String getRecipeCategoryUid(final T p0);
    
    IRecipeWrapper getRecipeWrapper(final T p0);
    
    boolean isRecipeValid(final T p0);
}
