// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.plugins.jei.ingredients;

import net.minecraft.util.text.TextFormatting;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import java.awt.Color;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import mezz.jei.api.ingredients.IIngredientHelper;
import mezz.jei.api.ingredients.IIngredientRenderer;

public class DebugIngredientRenderer implements IIngredientRenderer<DebugIngredient>
{
    private final IIngredientHelper<DebugIngredient> ingredientHelper;
    
    public DebugIngredientRenderer(final IIngredientHelper<DebugIngredient> ingredientHelper) {
        this.ingredientHelper = ingredientHelper;
    }
    
    @Override
    public void render(final Minecraft minecraft, final int xPosition, final int yPosition, @Nullable final DebugIngredient ingredient) {
        if (ingredient != null) {
            final FontRenderer font = this.getFontRenderer(minecraft, ingredient);
            font.func_78276_b("JEI", xPosition, yPosition, Color.RED.getRGB());
            font.func_78276_b("#" + ingredient.getNumber(), xPosition, yPosition + 8, Color.RED.getRGB());
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        }
    }
    
    @Override
    public List<String> getTooltip(final Minecraft minecraft, final DebugIngredient ingredient, final ITooltipFlag tooltipFlag) {
        final List<String> tooltip = new ArrayList<String>();
        final String displayName = this.ingredientHelper.getDisplayName(ingredient);
        tooltip.add(displayName);
        tooltip.add(TextFormatting.GRAY + "debug ingredient");
        return tooltip;
    }
}
