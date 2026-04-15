// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.transfer;

import mezz.jei.gui.TooltipRenderer;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.Minecraft;
import net.minecraft.util.text.TextFormatting;
import mezz.jei.util.Translator;
import java.util.ArrayList;
import java.util.List;
import mezz.jei.api.recipe.transfer.IRecipeTransferError;

public class RecipeTransferErrorTooltip implements IRecipeTransferError
{
    private final List<String> message;
    
    public RecipeTransferErrorTooltip(final String message) {
        (this.message = new ArrayList<String>()).add(Translator.translateToLocal("jei.tooltip.transfer"));
        this.message.add(TextFormatting.RED + message);
    }
    
    @Override
    public Type getType() {
        return Type.USER_FACING;
    }
    
    @Override
    public void showError(final Minecraft minecraft, final int mouseX, final int mouseY, final IRecipeLayout recipeLayout, final int recipeX, final int recipeY) {
        TooltipRenderer.drawHoveringText(minecraft, this.message, mouseX, mouseY, 150);
    }
}
