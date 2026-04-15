// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.transfer;

import java.util.Iterator;
import net.minecraft.item.ItemStack;
import java.util.Map;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.gui.IGuiIngredient;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.Minecraft;
import java.util.Collection;
import java.awt.Color;

public class RecipeTransferErrorSlots extends RecipeTransferErrorTooltip
{
    private static final Color highlightColor;
    private final Collection<Integer> slots;
    
    public RecipeTransferErrorSlots(final String message, final Collection<Integer> slots) {
        super(message);
        this.slots = slots;
    }
    
    @Override
    public void showError(final Minecraft minecraft, final int mouseX, final int mouseY, final IRecipeLayout recipeLayout, final int recipeX, final int recipeY) {
        final IGuiItemStackGroup itemStackGroup = recipeLayout.getItemStacks();
        final Map<Integer, ? extends IGuiIngredient<ItemStack>> ingredients = itemStackGroup.getGuiIngredients();
        for (final Integer slotIndex : this.slots) {
            final IGuiIngredient<ItemStack> ingredient = (IGuiIngredient<ItemStack>)ingredients.get(slotIndex);
            ingredient.drawHighlight(minecraft, RecipeTransferErrorSlots.highlightColor, recipeX, recipeY);
        }
        super.showError(minecraft, mouseX, mouseY, recipeLayout, recipeX, recipeY);
    }
    
    static {
        highlightColor = new Color(1.0f, 0.0f, 0.0f, 0.4f);
    }
}
