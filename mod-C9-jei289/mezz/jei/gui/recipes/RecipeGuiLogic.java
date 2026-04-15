// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.gui.recipes;

import mezz.jei.util.MathUtil;
import java.util.ArrayList;
import com.google.common.collect.ImmutableList;
import javax.annotation.Nonnegative;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandler;
import net.minecraft.inventory.Container;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.Minecraft;
import mezz.jei.api.ingredients.IIngredientHelper;
import mezz.jei.gui.Focus;
import mezz.jei.api.recipe.IRecipeCategory;
import mezz.jei.api.recipe.IFocus;
import java.util.Collections;
import mezz.jei.api.recipe.IRecipeWrapper;
import java.util.List;
import java.util.Stack;
import mezz.jei.gui.ingredients.IngredientLookupState;
import mezz.jei.ingredients.IngredientRegistry;
import mezz.jei.api.IRecipeRegistry;

public class RecipeGuiLogic implements IRecipeGuiLogic
{
    private final IRecipeRegistry recipeRegistry;
    private final IRecipeLogicStateListener stateListener;
    private final IngredientRegistry ingredientRegistry;
    private boolean initialState;
    private IngredientLookupState state;
    private final Stack<IngredientLookupState> history;
    private List<IRecipeWrapper> recipes;
    
    public RecipeGuiLogic(final IRecipeRegistry recipeRegistry, final IRecipeLogicStateListener stateListener, final IngredientRegistry ingredientRegistry) {
        this.initialState = true;
        this.history = new Stack<IngredientLookupState>();
        this.recipes = Collections.emptyList();
        this.recipeRegistry = recipeRegistry;
        this.stateListener = stateListener;
        this.ingredientRegistry = ingredientRegistry;
        final List<IRecipeCategory> recipeCategories = recipeRegistry.getRecipeCategories();
        this.state = new IngredientLookupState(null, recipeCategories, 0, 0);
    }
    
    @Override
    public <V> boolean setFocus(IFocus<V> focus) {
        focus = Focus.check(focus);
        final IIngredientHelper<V> ingredientHelper = this.ingredientRegistry.getIngredientHelper(focus.getValue());
        final IFocus<?> translatedFocus = ingredientHelper.translateFocus(focus, Focus::new);
        final List<IRecipeCategory> recipeCategories = this.recipeRegistry.getRecipeCategories(translatedFocus);
        if (recipeCategories.isEmpty()) {
            return false;
        }
        if (!this.initialState) {
            this.history.push(this.state);
        }
        final int recipeCategoryIndex = this.getRecipeCategoryIndexToShowFirst(recipeCategories);
        final IngredientLookupState state = new IngredientLookupState(translatedFocus, recipeCategories, recipeCategoryIndex, 0);
        this.setState(state);
        return true;
    }
    
    @Nonnegative
    private int getRecipeCategoryIndexToShowFirst(final List<IRecipeCategory> recipeCategories) {
        final Minecraft minecraft = Minecraft.func_71410_x();
        final EntityPlayerSP player = minecraft.field_71439_g;
        if (player != null) {
            final Container openContainer = player.field_71070_bA;
            if (openContainer != null) {
                for (int i = 0; i < recipeCategories.size(); ++i) {
                    final IRecipeCategory recipeCategory = recipeCategories.get(i);
                    final IRecipeTransferHandler recipeTransferHandler = this.recipeRegistry.getRecipeTransferHandler(openContainer, recipeCategory);
                    if (recipeTransferHandler != null) {
                        return i;
                    }
                }
            }
        }
        return 0;
    }
    
    @Override
    public boolean back() {
        if (this.history.empty()) {
            return false;
        }
        final IngredientLookupState state = this.history.pop();
        this.setState(state);
        return true;
    }
    
    @Override
    public void clearHistory() {
        while (!this.history.empty()) {
            this.history.pop();
        }
    }
    
    private void setState(final IngredientLookupState state) {
        this.state = state;
        this.initialState = false;
        this.updateRecipes();
        this.stateListener.onStateChange();
    }
    
    @Override
    public boolean setCategoryFocus() {
        final IRecipeCategory recipeCategory = this.getSelectedRecipeCategory();
        if (!this.initialState) {
            this.history.push(this.state);
        }
        final List<IRecipeCategory> recipeCategories = this.recipeRegistry.getRecipeCategories();
        final int recipeCategoryIndex = recipeCategories.indexOf(recipeCategory);
        final IngredientLookupState state = new IngredientLookupState(null, recipeCategories, recipeCategoryIndex, 0);
        this.setState(state);
        return true;
    }
    
    @Override
    public boolean setCategoryFocus(final List<String> recipeCategoryUids) {
        final List<IRecipeCategory> recipeCategories = this.recipeRegistry.getRecipeCategories(recipeCategoryUids);
        if (recipeCategories.isEmpty()) {
            return false;
        }
        if (!this.initialState) {
            this.history.push(this.state);
        }
        final IngredientLookupState state = new IngredientLookupState(null, recipeCategories, 0, 0);
        this.setState(state);
        return true;
    }
    
    @Override
    public List<Object> getRecipeCatalysts() {
        final IRecipeCategory category = this.getSelectedRecipeCategory();
        return this.getRecipeCatalysts(category);
    }
    
    @Override
    public List<Object> getRecipeCatalysts(final IRecipeCategory recipeCategory) {
        return this.recipeRegistry.getRecipeCatalysts(recipeCategory);
    }
    
    @Override
    public void setRecipesPerPage(final int recipesPerPage) {
        if (this.state.getRecipesPerPage() != recipesPerPage) {
            this.state.setRecipesPerPage(recipesPerPage);
            this.updateRecipes();
        }
    }
    
    private void updateRecipes() {
        final IRecipeCategory recipeCategory = this.getSelectedRecipeCategory();
        final IFocus<?> focus = this.state.getFocus();
        if (focus != null) {
            this.recipes = this.recipeRegistry.getRecipeWrappers((IRecipeCategory<IRecipeWrapper>)recipeCategory, focus);
        }
        else {
            this.recipes = this.recipeRegistry.getRecipeWrappers((IRecipeCategory<IRecipeWrapper>)recipeCategory);
        }
    }
    
    @Override
    public IRecipeCategory getSelectedRecipeCategory() {
        return (IRecipeCategory)this.state.getRecipeCategories().get(this.state.getRecipeCategoryIndex());
    }
    
    @Override
    public ImmutableList<IRecipeCategory> getRecipeCategories() {
        return this.state.getRecipeCategories();
    }
    
    @Override
    public List<RecipeLayout> getRecipeLayouts(final int posX, final int posY, final int spacingY) {
        final List<RecipeLayout> recipeLayouts = new ArrayList<RecipeLayout>();
        final IRecipeCategory recipeCategory = this.getSelectedRecipeCategory();
        int recipeWidgetIndex = 0;
        int recipePosY = posY;
        int recipeIndex;
        for (int firstRecipeIndex = recipeIndex = this.state.getRecipeIndex() - this.state.getRecipeIndex() % this.state.getRecipesPerPage(); recipeIndex < this.recipes.size() && recipeLayouts.size() < this.state.getRecipesPerPage(); ++recipeIndex) {
            final IRecipeWrapper recipeWrapper = this.recipes.get(recipeIndex);
            final RecipeLayout recipeLayout = RecipeLayout.create(recipeWidgetIndex++, recipeCategory, recipeWrapper, this.state.getFocus(), posX, recipePosY);
            if (recipeLayout == null) {
                this.recipes.remove(recipeIndex);
                this.recipeRegistry.hideRecipe(recipeWrapper, recipeCategory.getUid());
                --recipeIndex;
            }
            else {
                recipeLayouts.add(recipeLayout);
                recipePosY += spacingY;
            }
        }
        return recipeLayouts;
    }
    
    @Override
    public void nextRecipeCategory() {
        final int recipesTypesCount = this.state.getRecipeCategories().size();
        this.state.setRecipeCategoryIndex((this.state.getRecipeCategoryIndex() + 1) % recipesTypesCount);
        this.state.setRecipeIndex(0);
        this.updateRecipes();
        this.stateListener.onStateChange();
    }
    
    @Override
    public void setRecipeCategory(final IRecipeCategory category) {
        final int index = this.state.getRecipeCategories().indexOf((Object)category);
        if (index < 0) {
            return;
        }
        this.state.setRecipeCategoryIndex(index);
        this.state.setRecipeIndex(0);
        this.updateRecipes();
        this.stateListener.onStateChange();
    }
    
    @Override
    public boolean hasMultiplePages() {
        return this.recipes.size() > this.state.getRecipesPerPage();
    }
    
    @Override
    public void previousRecipeCategory() {
        final int recipesTypesCount = this.state.getRecipeCategories().size();
        this.state.setRecipeCategoryIndex((recipesTypesCount + this.state.getRecipeCategoryIndex() - 1) % recipesTypesCount);
        this.state.setRecipeIndex(0);
        this.updateRecipes();
        this.stateListener.onStateChange();
    }
    
    @Override
    public void nextPage() {
        this.state.setRecipeIndex(this.state.getRecipeIndex() + this.state.getRecipesPerPage());
        if (this.state.getRecipeIndex() >= this.recipes.size()) {
            this.state.setRecipeIndex(0);
        }
        this.stateListener.onStateChange();
    }
    
    @Override
    public void previousPage() {
        this.state.setRecipeIndex(this.state.getRecipeIndex() - this.state.getRecipesPerPage());
        if (this.state.getRecipeIndex() < 0) {
            final int pageCount = this.pageCount(this.state.getRecipesPerPage());
            this.state.setRecipeIndex((pageCount - 1) * this.state.getRecipesPerPage());
        }
        this.stateListener.onStateChange();
    }
    
    private int pageCount(final int recipesPerPage) {
        if (this.recipes.size() <= 1) {
            return 1;
        }
        return MathUtil.divideCeil(this.recipes.size(), recipesPerPage);
    }
    
    @Override
    public String getPageString() {
        final int pageIndex = MathUtil.divideCeil(this.state.getRecipeIndex() + 1, this.state.getRecipesPerPage());
        return pageIndex + "/" + this.pageCount(this.state.getRecipesPerPage());
    }
    
    @Override
    public boolean hasMultipleCategories() {
        return this.state.getRecipeCategories().size() > 1;
    }
    
    @Override
    public boolean hasAllCategories() {
        return this.state.getRecipeCategories().size() == this.recipeRegistry.getRecipeCategories().size();
    }
}
