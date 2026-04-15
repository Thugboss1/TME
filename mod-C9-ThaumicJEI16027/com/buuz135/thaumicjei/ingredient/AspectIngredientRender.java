// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.thaumicjei.ingredient;

import net.minecraft.client.gui.FontRenderer;
import java.util.Arrays;
import net.minecraft.util.text.TextFormatting;
import java.util.List;
import net.minecraft.client.util.ITooltipFlag;
import com.buuz135.thaumicjei.util.AspectUtils;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import thaumcraft.api.aspects.AspectList;
import mezz.jei.api.ingredients.IIngredientRenderer;

public class AspectIngredientRender implements IIngredientRenderer<AspectList>
{
    public void render(final Minecraft minecraft, final int xPosition, final int yPosition, @Nullable final AspectList ingredient) {
        if (ingredient != null && ingredient.size() > 0) {
            AspectUtils.renderAspectList(ingredient, xPosition, yPosition, minecraft);
        }
    }
    
    public List<String> getTooltip(final Minecraft minecraft, final AspectList ingredient, final ITooltipFlag tooltipFlag) {
        return (ingredient.size() > 0) ? Arrays.asList(TextFormatting.AQUA + ingredient.getAspects()[0].getName(), TextFormatting.GRAY + ingredient.getAspects()[0].getLocalizedDescription()) : Arrays.asList(new String[0]);
    }
    
    public FontRenderer getFontRenderer(final Minecraft minecraft, final AspectList ingredient) {
        return minecraft.field_71466_p;
    }
}
