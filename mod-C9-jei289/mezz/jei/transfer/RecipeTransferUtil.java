// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.transfer;

import mezz.jei.api.recipe.transfer.IRecipeTransferHandler;
import mezz.jei.recipes.RecipeRegistry;
import mezz.jei.runtime.JeiRuntime;
import mezz.jei.api.gui.IRecipeLayout;
import mezz.jei.util.Log;
import mezz.jei.Internal;
import javax.annotation.Nullable;
import mezz.jei.api.recipe.transfer.IRecipeTransferError;
import net.minecraft.entity.player.EntityPlayer;
import mezz.jei.gui.recipes.RecipeLayout;
import net.minecraft.inventory.Container;

public final class RecipeTransferUtil
{
    private RecipeTransferUtil() {
    }
    
    @Nullable
    public static IRecipeTransferError getTransferRecipeError(final Container container, final RecipeLayout recipeLayout, final EntityPlayer player) {
        return transferRecipe(container, recipeLayout, player, false, false);
    }
    
    public static boolean transferRecipe(final Container container, final RecipeLayout recipeLayout, final EntityPlayer player, final boolean maxTransfer) {
        final IRecipeTransferError error = transferRecipe(container, recipeLayout, player, maxTransfer, true);
        return error == null;
    }
    
    @Nullable
    private static IRecipeTransferError transferRecipe(final Container container, final RecipeLayout recipeLayout, final EntityPlayer player, final boolean maxTransfer, final boolean doTransfer) {
        final JeiRuntime runtime = Internal.getRuntime();
        if (runtime == null) {
            return RecipeTransferErrorInternal.INSTANCE;
        }
        final RecipeRegistry recipeRegistry = runtime.getRecipeRegistry();
        final IRecipeTransferHandler transferHandler = recipeRegistry.getRecipeTransferHandler(container, recipeLayout.getRecipeCategory());
        if (transferHandler == null) {
            if (doTransfer) {
                Log.get().error("No Recipe Transfer handler for container {}", (Object)container.getClass());
            }
            return RecipeTransferErrorInternal.INSTANCE;
        }
        return transferHandler.transferRecipe(container, recipeLayout, player, maxTransfer, doTransfer);
    }
}
