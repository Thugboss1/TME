// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.gui.ghost;

import java.util.Iterator;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.Minecraft;
import javax.annotation.Nullable;
import java.awt.Rectangle;
import mezz.jei.api.ingredients.IIngredientRenderer;
import java.util.List;
import mezz.jei.api.gui.IGhostIngredientHandler;
import java.awt.Color;

public class GhostIngredientDrag<T>
{
    private static final Color targetColor;
    private static final Color hoverColor;
    private final IGhostIngredientHandler<?> handler;
    private final List<IGhostIngredientHandler.Target<T>> targets;
    private final IIngredientRenderer<T> ingredientRenderer;
    private final T ingredient;
    @Nullable
    private final Rectangle origin;
    
    public GhostIngredientDrag(final IGhostIngredientHandler<?> handler, final List<IGhostIngredientHandler.Target<T>> targets, final IIngredientRenderer<T> ingredientRenderer, final T ingredient, @Nullable final Rectangle origin) {
        this.handler = handler;
        this.targets = targets;
        this.ingredientRenderer = ingredientRenderer;
        this.ingredient = ingredient;
        this.origin = origin;
    }
    
    public void drawTargets(final int mouseX, final int mouseY) {
        if (this.handler.shouldHighlightTargets()) {
            final List<IGhostIngredientHandler.Target<Object>> targets = (List<IGhostIngredientHandler.Target<Object>>)this.targets;
            drawTargets(mouseX, mouseY, targets);
        }
    }
    
    public void drawItem(final Minecraft minecraft, final int mouseX, final int mouseY) {
        if (this.origin != null) {
            final int originX = this.origin.x + this.origin.width / 2;
            final int originY = this.origin.y + this.origin.height / 2;
            final int xDist = originX - mouseX;
            final int yDist = originY - mouseY;
            float lineWidth = 2.0f;
            if (minecraft.field_71462_r != null) {
                final long distanceSq = xDist * xDist + yDist * yDist;
                final int screenDim = minecraft.field_71462_r.field_146294_l * minecraft.field_71462_r.field_146295_m;
                final float percentOfDim = Math.min(1.0f, distanceSq / (float)screenDim);
                lineWidth = 1.0f + (1.0f - percentOfDim) * 3.0f;
            }
            GL11.glDisable(3553);
            GlStateManager.func_179097_i();
            GL11.glLineWidth(lineWidth);
            GL11.glEnable(2848);
            GL11.glHint(3154, 4354);
            GL11.glBegin(1);
            GL11.glColor4f(GhostIngredientDrag.targetColor.getRed() / 255.0f, GhostIngredientDrag.targetColor.getGreen() / 255.0f, GhostIngredientDrag.targetColor.getBlue() / 255.0f, GhostIngredientDrag.targetColor.getAlpha() / 255.0f);
            GL11.glVertex3f((float)mouseX, (float)mouseY, 150.0f);
            GL11.glVertex3f((float)originX, (float)originY, 150.0f);
            GL11.glEnd();
            GlStateManager.func_179126_j();
            GL11.glEnable(3553);
        }
        final RenderItem func_175599_af;
        final RenderItem renderItem = func_175599_af = minecraft.func_175599_af();
        func_175599_af.field_77023_b += 150.0f;
        this.ingredientRenderer.render(minecraft, mouseX - 8, mouseY - 8, this.ingredient);
        final RenderItem renderItem2 = renderItem;
        renderItem2.field_77023_b -= 150.0f;
    }
    
    public static void drawTargets(final int mouseX, final int mouseY, final List<IGhostIngredientHandler.Target<Object>> targets) {
        GlStateManager.func_179140_f();
        GlStateManager.func_179097_i();
        for (final IGhostIngredientHandler.Target target : targets) {
            final Rectangle area = target.getArea();
            Color color;
            if (area.contains(mouseX, mouseY)) {
                color = GhostIngredientDrag.hoverColor;
            }
            else {
                color = GhostIngredientDrag.targetColor;
            }
            Gui.func_73734_a(area.x, area.y, area.x + area.width, area.y + area.height, color.getRGB());
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    public boolean onClick(final int mouseX, final int mouseY) {
        for (final IGhostIngredientHandler.Target<T> target : this.targets) {
            final Rectangle area = target.getArea();
            if (area.contains(mouseX, mouseY)) {
                target.accept(this.ingredient);
                this.handler.onComplete();
                return true;
            }
        }
        this.handler.onComplete();
        return false;
    }
    
    public void stop() {
        this.handler.onComplete();
    }
    
    public IIngredientRenderer<T> getIngredientRenderer() {
        return this.ingredientRenderer;
    }
    
    public T getIngredient() {
        return this.ingredient;
    }
    
    @Nullable
    public Rectangle getOrigin() {
        return this.origin;
    }
    
    static {
        targetColor = new Color(19, 201, 10, 64);
        hoverColor = new Color(76, 201, 25, 128);
    }
}
