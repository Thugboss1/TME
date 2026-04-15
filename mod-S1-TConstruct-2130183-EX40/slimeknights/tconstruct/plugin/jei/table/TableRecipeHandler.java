// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.plugin.jei.table;

import mezz.jei.api.recipe.IRecipeWrapper;
import javax.annotation.Nonnull;
import slimeknights.tconstruct.tools.common.TableRecipeFactory;
import mezz.jei.api.recipe.IRecipeWrapperFactory;

public class TableRecipeHandler implements IRecipeWrapperFactory<TableRecipeFactory.TableRecipe>
{
    @Nonnull
    public IRecipeWrapper getRecipeWrapper(@Nonnull final TableRecipeFactory.TableRecipe recipe) {
        return (IRecipeWrapper)new TableRecipeWrapper(recipe);
    }
}
