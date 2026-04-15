// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.plugin.jei.drying;

import mezz.jei.api.recipe.IRecipeWrapper;
import javax.annotation.Nonnull;
import slimeknights.tconstruct.library.DryingRecipe;
import mezz.jei.api.recipe.IRecipeWrapperFactory;

public class DryingRecipeHandler implements IRecipeWrapperFactory<DryingRecipe>
{
    @Nonnull
    public IRecipeWrapper getRecipeWrapper(@Nonnull final DryingRecipe recipe) {
        return (IRecipeWrapper)new DryingRecipeWrapper(recipe);
    }
}
