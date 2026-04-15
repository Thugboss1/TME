// 
// Decompiled by Procyon v0.6.0
// 

package forestry.worktable.compat;

import net.minecraft.inventory.Container;
import javax.annotation.Nullable;
import net.minecraft.item.crafting.IRecipe;
import java.util.List;
import java.util.Iterator;
import forestry.worktable.recipes.MemorizedRecipe;
import net.minecraft.inventory.InventoryCrafting;
import forestry.core.recipes.RecipeUtil;
import net.minecraft.item.ItemStack;
import mezz.jei.api.gui.IGuiIngredient;
import java.util.Map;
import forestry.worktable.inventory.InventoryCraftingForestry;
import mezz.jei.api.recipe.transfer.IRecipeTransferError;
import net.minecraft.entity.player.EntityPlayer;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.worktable.gui.ContainerWorktable;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandler;

@SideOnly(Side.CLIENT)
class WorktableRecipeTransferHandler implements IRecipeTransferHandler<ContainerWorktable>
{
    public Class<ContainerWorktable> getContainerClass() {
        return ContainerWorktable.class;
    }
    
    @Nullable
    public IRecipeTransferError transferRecipe(final ContainerWorktable container, final IRecipeLayout recipeLayout, final EntityPlayer player, final boolean maxTransfer, final boolean doTransfer) {
        if (doTransfer) {
            final Map<Integer, ? extends IGuiIngredient<ItemStack>> guiIngredients = recipeLayout.getItemStacks().getGuiIngredients();
            final InventoryCraftingForestry inventory = new InventoryCraftingForestry(container);
            for (final Map.Entry<Integer, ? extends IGuiIngredient<ItemStack>> entry : guiIngredients.entrySet()) {
                final int recipeSlot = entry.getKey();
                final List<ItemStack> allIngredients = ((IGuiIngredient)entry.getValue()).getAllIngredients();
                if (!allIngredients.isEmpty() && recipeSlot != 0) {
                    final ItemStack firstIngredient = allIngredients.get(0);
                    inventory.func_70299_a(recipeSlot - 1, firstIngredient);
                }
            }
            final List<IRecipe> matchingRecipes = RecipeUtil.findMatchingRecipes(inventory, player.field_70170_p);
            if (!matchingRecipes.isEmpty()) {
                final MemorizedRecipe recipe = new MemorizedRecipe(inventory, matchingRecipes);
                container.sendWorktableRecipeRequest(recipe);
            }
        }
        return null;
    }
}
