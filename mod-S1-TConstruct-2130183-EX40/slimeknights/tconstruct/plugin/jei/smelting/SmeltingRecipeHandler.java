// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.plugin.jei.smelting;

import mezz.jei.api.recipe.IRecipeWrapper;
import javax.annotation.Nonnull;
import slimeknights.tconstruct.library.smeltery.MeltingRecipe;
import mezz.jei.api.recipe.IRecipeWrapperFactory;

public class SmeltingRecipeHandler implements IRecipeWrapperFactory<MeltingRecipe>
{
    @Nonnull
    public IRecipeWrapper getRecipeWrapper(@Nonnull final MeltingRecipe recipe) {
        return (IRecipeWrapper)new SmeltingRecipeWrapper(recipe);
    }
}
