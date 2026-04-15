// 
// Decompiled by Procyon v0.6.0
// 

package me.bob302.modulardecorations.common.integration.jei.render;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.client.util.ITooltipFlag;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import mezz.jei.api.ingredients.IIngredientRenderer;
import me.bob302.modulardecorations.common.integration.jei.ingredient.IFakeIngredient;

public class FakeIngredientRenderer<T extends IFakeIngredient> implements IIngredientRenderer<T>
{
    public void render(final Minecraft minecraft, final int xPosition, final int yPosition, @Nullable final IFakeIngredient ingredient) {
    }
    
    public List<String> getTooltip(final Minecraft minecraft, final T ingredient, final ITooltipFlag tooltipFlag) {
        return Lists.newArrayList();
    }
}
