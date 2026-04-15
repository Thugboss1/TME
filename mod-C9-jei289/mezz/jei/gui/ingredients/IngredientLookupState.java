// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.gui.ingredients;

import mezz.jei.gui.Focus;
import com.google.common.base.Preconditions;
import java.util.Collection;
import mezz.jei.util.ErrorUtil;
import java.util.List;
import mezz.jei.api.recipe.IRecipeCategory;
import com.google.common.collect.ImmutableList;
import javax.annotation.Nullable;
import mezz.jei.api.recipe.IFocus;

public class IngredientLookupState
{
    @Nullable
    private final IFocus<?> focus;
    private final ImmutableList<IRecipeCategory> recipeCategories;
    private int recipeCategoryIndex;
    private int recipeIndex;
    private int recipesPerPage;
    
    public IngredientLookupState(@Nullable IFocus<?> focus, final List<IRecipeCategory> recipeCategories, final int recipeCategoryIndex, final int recipeIndex) {
        ErrorUtil.checkNotEmpty(recipeCategories, "recipeCategories");
        Preconditions.checkArgument(recipeCategoryIndex >= 0, (Object)"Recipe category index cannot be negative.");
        Preconditions.checkArgument(recipeIndex >= 0, (Object)"Recipe index cannot be negative.");
        if (focus != null) {
            focus = Focus.check(focus);
        }
        this.focus = focus;
        this.recipeCategories = (ImmutableList<IRecipeCategory>)ImmutableList.copyOf((Collection)recipeCategories);
        this.setRecipeCategoryIndex(recipeCategoryIndex);
        this.setRecipeIndex(recipeIndex);
    }
    
    @Nullable
    public IFocus<?> getFocus() {
        return this.focus;
    }
    
    public ImmutableList<IRecipeCategory> getRecipeCategories() {
        return this.recipeCategories;
    }
    
    public int getRecipeCategoryIndex() {
        return this.recipeCategoryIndex;
    }
    
    public void setRecipeCategoryIndex(final int recipeCategoryIndex) {
        this.recipeCategoryIndex = recipeCategoryIndex;
    }
    
    public int getRecipeIndex() {
        return this.recipeIndex;
    }
    
    public void setRecipeIndex(final int recipeIndex) {
        this.recipeIndex = recipeIndex;
    }
    
    public int getRecipesPerPage() {
        return this.recipesPerPage;
    }
    
    public void setRecipesPerPage(final int recipesPerPage) {
        this.recipesPerPage = recipesPerPage;
    }
}
