// 
// Decompiled by Procyon v0.6.0
// 

package me.bob302.modulardecorations.common.integration.jei.recipelayout;

import net.minecraft.client.Minecraft;
import me.bob302.modulardecorations.common.integration.jei.render.FakeIngredientRenderer;
import mezz.jei.api.ingredients.IIngredientRenderer;
import java.awt.Point;
import me.bob302.modulardecorations.common.integration.jei.ingredient.Animation;
import hellfirepvp.modularmachinery.common.integration.recipe.RecipeLayoutPart;

public class LayoutAnimation extends RecipeLayoutPart<Animation>
{
    public LayoutAnimation(final Point offset) {
        super(offset);
    }
    
    public int getComponentWidth() {
        return 5;
    }
    
    public int getComponentHeight() {
        return 63;
    }
    
    public Class<Animation> getLayoutTypeClass() {
        return Animation.class;
    }
    
    public IIngredientRenderer<Animation> provideIngredientRenderer() {
        return (IIngredientRenderer<Animation>)new FakeIngredientRenderer();
    }
    
    public int getRendererPaddingX() {
        return 0;
    }
    
    public int getRendererPaddingY() {
        return 0;
    }
    
    public int getMaxHorizontalCount() {
        return 1;
    }
    
    public int getComponentHorizontalGap() {
        return 4;
    }
    
    public int getComponentVerticalGap() {
        return 4;
    }
    
    public int getComponentHorizontalSortingOrder() {
        return 900;
    }
    
    public boolean canBeScaled() {
        return true;
    }
    
    public void drawBackground(final Minecraft mc) {
    }
}
