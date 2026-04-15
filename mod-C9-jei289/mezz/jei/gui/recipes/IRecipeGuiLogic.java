// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.gui.recipes;

import com.google.common.collect.ImmutableList;
import java.util.List;
import mezz.jei.api.recipe.IFocus;
import mezz.jei.api.recipe.IRecipeCategory;

public interface IRecipeGuiLogic
{
    String getPageString();
    
    void setRecipesPerPage(final int p0);
    
    boolean hasMultipleCategories();
    
    boolean hasAllCategories();
    
    void previousRecipeCategory();
    
    void nextRecipeCategory();
    
    void setRecipeCategory(final IRecipeCategory p0);
    
    boolean hasMultiplePages();
    
    void previousPage();
    
    void nextPage();
    
     <V> boolean setFocus(final IFocus<V> p0);
    
    boolean back();
    
    void clearHistory();
    
    boolean setCategoryFocus();
    
    boolean setCategoryFocus(final List<String> p0);
    
    IRecipeCategory getSelectedRecipeCategory();
    
    ImmutableList<IRecipeCategory> getRecipeCategories();
    
    List<Object> getRecipeCatalysts();
    
    List<Object> getRecipeCatalysts(final IRecipeCategory p0);
    
    List<RecipeLayout> getRecipeLayouts(final int p0, final int p1, final int p2);
}
