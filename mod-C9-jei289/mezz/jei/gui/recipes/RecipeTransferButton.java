// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.gui.recipes;

import mezz.jei.gui.TooltipRenderer;
import mezz.jei.util.Translator;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.Minecraft;
import mezz.jei.transfer.RecipeTransferErrorInternal;
import mezz.jei.transfer.RecipeTransferUtil;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;
import mezz.jei.api.gui.IDrawable;
import javax.annotation.Nullable;
import mezz.jei.api.recipe.transfer.IRecipeTransferError;
import mezz.jei.gui.elements.GuiIconButtonSmall;

public class RecipeTransferButton extends GuiIconButtonSmall
{
    private final RecipeLayout recipeLayout;
    @Nullable
    private IRecipeTransferError recipeTransferError;
    
    public RecipeTransferButton(final int id, final int xPos, final int yPos, final int width, final int height, final IDrawable icon, final RecipeLayout recipeLayout) {
        super(id, xPos, yPos, width, height, icon);
        this.recipeLayout = recipeLayout;
    }
    
    public void init(@Nullable final Container container, final EntityPlayer player) {
        if (container != null) {
            this.recipeTransferError = RecipeTransferUtil.getTransferRecipeError(container, this.recipeLayout, player);
        }
        else {
            this.recipeTransferError = RecipeTransferErrorInternal.INSTANCE;
        }
        if (this.recipeTransferError == null) {
            this.field_146124_l = true;
            this.field_146125_m = true;
        }
        else {
            this.field_146124_l = false;
            final IRecipeTransferError.Type type = this.recipeTransferError.getType();
            this.field_146125_m = (type == IRecipeTransferError.Type.USER_FACING);
        }
    }
    
    public void drawToolTip(final Minecraft mc, final int mouseX, final int mouseY) {
        if (this.field_146123_n && this.field_146125_m) {
            if (this.recipeTransferError != null) {
                this.recipeTransferError.showError(mc, mouseX, mouseY, this.recipeLayout, this.recipeLayout.getPosX(), this.recipeLayout.getPosY());
            }
            else {
                final String tooltipTransfer = Translator.translateToLocal("jei.tooltip.transfer");
                TooltipRenderer.drawHoveringText(mc, tooltipTransfer, mouseX, mouseY);
            }
        }
    }
}
