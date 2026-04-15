// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.gui.elements;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import mezz.jei.api.ingredients.IIngredientRenderer;
import mezz.jei.api.gui.IDrawable;

public class DrawableIngredient<V> implements IDrawable
{
    private final V ingredient;
    private final IIngredientRenderer<V> ingredientRenderer;
    
    public DrawableIngredient(final V ingredient, final IIngredientRenderer<V> ingredientRenderer) {
        this.ingredient = ingredient;
        this.ingredientRenderer = ingredientRenderer;
    }
    
    @Override
    public int getWidth() {
        return 16;
    }
    
    @Override
    public int getHeight() {
        return 16;
    }
    
    @Override
    public void draw(final Minecraft minecraft, final int xOffset, final int yOffset) {
        GlStateManager.func_179126_j();
        this.ingredientRenderer.render(minecraft, xOffset, yOffset, this.ingredient);
        GlStateManager.func_179141_d();
        GlStateManager.func_179097_i();
    }
}
