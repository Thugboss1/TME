// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.jei;

import mezz.jei.api.recipe.IRecipeWrapper;
import appeng.api.features.IGrinderRecipe;
import mezz.jei.api.recipe.IRecipeWrapperFactory;

class GrinderRecipeHandler implements IRecipeWrapperFactory<IGrinderRecipe>
{
    public IRecipeWrapper getRecipeWrapper(final IGrinderRecipe recipe) {
        return (IRecipeWrapper)new GrinderRecipeWrapper(recipe);
    }
}
