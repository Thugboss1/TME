// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.gui.ghost;

import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.gui.GuiScreen;
import java.awt.geom.Point2D;
import net.minecraft.client.Minecraft;
import javax.annotation.Nullable;
import java.awt.Rectangle;
import java.awt.Point;
import mezz.jei.api.ingredients.IIngredientRenderer;

public class GhostIngredientReturning<T>
{
    private static final long DURATION_PER_SCREEN_WIDTH = 500L;
    private final IIngredientRenderer<T> ingredientRenderer;
    private final T ingredient;
    private final Point start;
    private final Point end;
    private final long startTime;
    private final long duration;
    
    @Nullable
    public static <T> GhostIngredientReturning<T> create(final GhostIngredientDrag<T> ghostIngredientDrag, final int mouseX, final int mouseY) {
        final Rectangle origin = ghostIngredientDrag.getOrigin();
        if (origin != null) {
            final IIngredientRenderer<T> ingredientRenderer = ghostIngredientDrag.getIngredientRenderer();
            final T ingredient = ghostIngredientDrag.getIngredient();
            final Point end = new Point(origin.x, origin.y);
            final Point start = new Point(mouseX - 8, mouseY - 8);
            return new GhostIngredientReturning<T>(ingredientRenderer, ingredient, start, end);
        }
        return null;
    }
    
    private GhostIngredientReturning(final IIngredientRenderer<T> ingredientRenderer, final T ingredient, final Point start, final Point end) {
        this.ingredientRenderer = ingredientRenderer;
        this.ingredient = ingredient;
        this.start = start;
        this.end = end;
        this.startTime = System.currentTimeMillis();
        final GuiScreen currentScreen = Minecraft.func_71410_x().field_71462_r;
        if (currentScreen != null) {
            final int width = currentScreen.field_146294_l;
            final float durationPerPixel = 500.0f / width;
            final float distance = (float)start.distance(end);
            this.duration = Math.round(durationPerPixel * distance);
        }
        else {
            this.duration = Math.round(250.0f);
        }
    }
    
    public void drawItem(final Minecraft minecraft) {
        final long time = System.currentTimeMillis();
        final long elapsed = time - this.startTime;
        final float percent = Math.min(elapsed / (float)this.duration, 1.0f);
        final int dx = this.end.x - this.start.x;
        final int dy = this.end.y - this.start.y;
        final int x = this.start.x + Math.round(dx * percent);
        final int y = this.start.y + Math.round(dy * percent);
        final RenderItem func_175599_af;
        final RenderItem renderItem = func_175599_af = minecraft.func_175599_af();
        func_175599_af.field_77023_b += 150.0f;
        this.ingredientRenderer.render(minecraft, x, y, this.ingredient);
        final RenderItem renderItem2 = renderItem;
        renderItem2.field_77023_b -= 150.0f;
    }
    
    public boolean isComplete() {
        final long time = System.currentTimeMillis();
        return this.startTime + this.duration < time;
    }
}
