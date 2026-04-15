// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.api.recipe.wrapper;

import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;

public interface ICustomCraftingRecipeWrapper extends ICraftingRecipeWrapper
{
    void setRecipe(final IRecipeLayout p0, final IIngredients p1);
}
