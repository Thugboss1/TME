// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.recipes.jei;

import mezz.jei.api.recipe.IRecipeWrapper;

public abstract class ForestryRecipeWrapper<R> implements IRecipeWrapper
{
    private final R recipe;
    
    public ForestryRecipeWrapper(final R recipe) {
        this.recipe = recipe;
    }
    
    public R getRecipe() {
        return this.recipe;
    }
}
