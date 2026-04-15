// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.jei;

import mezz.jei.api.recipe.IRecipeWrapper;
import appeng.api.features.IInscriberRecipe;
import mezz.jei.api.recipe.IRecipeWrapperFactory;

class InscriberRecipeHandler implements IRecipeWrapperFactory<IInscriberRecipe>
{
    public IRecipeWrapper getRecipeWrapper(final IInscriberRecipe recipe) {
        return (IRecipeWrapper)new InscriberRecipeWrapper(recipe);
    }
}
