// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.plugin.jei.alloy;

import mezz.jei.api.recipe.IRecipeWrapper;
import javax.annotation.Nonnull;
import slimeknights.tconstruct.library.smeltery.AlloyRecipe;
import mezz.jei.api.recipe.IRecipeWrapperFactory;

public class AlloyRecipeHandler implements IRecipeWrapperFactory<AlloyRecipe>
{
    @Nonnull
    public IRecipeWrapper getRecipeWrapper(@Nonnull final AlloyRecipe recipe) {
        return (IRecipeWrapper)new AlloyRecipeWrapper(recipe);
    }
}
