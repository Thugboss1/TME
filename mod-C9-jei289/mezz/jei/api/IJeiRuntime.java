// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.api;

public interface IJeiRuntime
{
    IRecipeRegistry getRecipeRegistry();
    
    IRecipesGui getRecipesGui();
    
    IIngredientFilter getIngredientFilter();
    
    IIngredientListOverlay getIngredientListOverlay();
    
    IBookmarkOverlay getBookmarkOverlay();
    
    @Deprecated
    IItemListOverlay getItemListOverlay();
}
