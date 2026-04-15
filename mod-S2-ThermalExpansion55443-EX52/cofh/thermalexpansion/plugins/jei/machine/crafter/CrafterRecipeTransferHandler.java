// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.machine.crafter;

import net.minecraft.inventory.Container;
import javax.annotation.Nullable;
import java.util.List;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import mezz.jei.api.gui.IGuiIngredient;
import java.util.Map;
import mezz.jei.api.recipe.transfer.IRecipeTransferError;
import net.minecraft.entity.player.EntityPlayer;
import mezz.jei.api.gui.IRecipeLayout;
import cofh.thermalexpansion.gui.container.machine.ContainerCrafter;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandler;

public class CrafterRecipeTransferHandler implements IRecipeTransferHandler<ContainerCrafter>
{
    public Class<ContainerCrafter> getContainerClass() {
        return ContainerCrafter.class;
    }
    
    @Nullable
    public IRecipeTransferError transferRecipe(final ContainerCrafter container, final IRecipeLayout recipeLayout, final EntityPlayer player, final boolean maxTransfer, final boolean doTransfer) {
        if (doTransfer) {
            final Map<Integer, ? extends IGuiIngredient<ItemStack>> guiIngredients = recipeLayout.getItemStacks().getGuiIngredients();
            container.craftMatrix.func_174888_l();
            container.craftResult.func_174888_l();
            for (final Map.Entry<Integer, ? extends IGuiIngredient<ItemStack>> entry : guiIngredients.entrySet()) {
                final int recipeSlot = entry.getKey();
                final List<ItemStack> allIngredients = ((IGuiIngredient)entry.getValue()).getAllIngredients();
                if (!allIngredients.isEmpty() && recipeSlot != 0) {
                    container.craftMatrix.func_70299_a(recipeSlot - 1, (ItemStack)allIngredients.get(0));
                }
                container.calcCraftingGridClient();
                container.setRecipe();
            }
        }
        return null;
    }
}
