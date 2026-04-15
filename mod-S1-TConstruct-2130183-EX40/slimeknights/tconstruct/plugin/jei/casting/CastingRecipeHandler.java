// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.plugin.jei.casting;

import mezz.jei.api.recipe.IRecipeWrapper;
import javax.annotation.Nonnull;
import mezz.jei.api.recipe.IRecipeWrapperFactory;

public class CastingRecipeHandler implements IRecipeWrapperFactory<CastingRecipeWrapper>
{
    @Nonnull
    public IRecipeWrapper getRecipeWrapper(@Nonnull final CastingRecipeWrapper recipe) {
        return (IRecipeWrapper)recipe;
    }
}
