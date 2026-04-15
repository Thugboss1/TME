// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.runtime;

import mezz.jei.api.IRecipeRegistry;
import mezz.jei.api.IRecipesGui;
import mezz.jei.api.IIngredientListOverlay;
import mezz.jei.api.IItemListOverlay;
import mezz.jei.api.IIngredientFilter;
import mezz.jei.ingredients.IngredientFilter;
import mezz.jei.gui.recipes.RecipesGui;
import mezz.jei.gui.overlay.ItemListOverlay;
import mezz.jei.api.IBookmarkOverlay;
import mezz.jei.gui.overlay.IngredientListOverlay;
import mezz.jei.recipes.RecipeRegistry;
import mezz.jei.api.IJeiRuntime;

public class JeiRuntime implements IJeiRuntime
{
    private final RecipeRegistry recipeRegistry;
    private final IngredientListOverlay ingredientListOverlay;
    private final IBookmarkOverlay bookmarkOverlay;
    private final ItemListOverlay itemListOverlay;
    private final RecipesGui recipesGui;
    private final IngredientFilter ingredientFilter;
    
    public JeiRuntime(final RecipeRegistry recipeRegistry, final IngredientListOverlay ingredientListOverlay, final IBookmarkOverlay bookmarkOverlay, final RecipesGui recipesGui, final IngredientFilter ingredientFilter) {
        this.recipeRegistry = recipeRegistry;
        this.ingredientListOverlay = ingredientListOverlay;
        this.bookmarkOverlay = bookmarkOverlay;
        this.recipesGui = recipesGui;
        this.ingredientFilter = ingredientFilter;
        this.itemListOverlay = new ItemListOverlay(ingredientListOverlay, ingredientFilter);
    }
    
    public void close() {
        this.recipesGui.close();
    }
    
    @Override
    public RecipeRegistry getRecipeRegistry() {
        return this.recipeRegistry;
    }
    
    @Override
    public ItemListOverlay getItemListOverlay() {
        return this.itemListOverlay;
    }
    
    @Override
    public IngredientFilter getIngredientFilter() {
        return this.ingredientFilter;
    }
    
    @Override
    public IngredientListOverlay getIngredientListOverlay() {
        return this.ingredientListOverlay;
    }
    
    @Override
    public IBookmarkOverlay getBookmarkOverlay() {
        return this.bookmarkOverlay;
    }
    
    @Override
    public RecipesGui getRecipesGui() {
        return this.recipesGui;
    }
}
