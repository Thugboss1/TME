// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui.widget.render;

import xaero.common.gui.widget.Widget;
import net.minecraft.client.renderer.GlStateManager;
import xaero.common.gui.widget.ScalableWidget;

public abstract class ScalableWidgetRenderer<T extends ScalableWidget> implements WidgetRenderer<T>
{
    @Override
    public void render(final int width, final int height, final int mouseX, final int mouseY, final double guiScale, final T widget) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)widget.getX(width), (float)widget.getY(height), 0.0f);
        if (widget.isNoGuiScale()) {
            GlStateManager.func_179139_a(1.0 / guiScale, 1.0 / guiScale, 1.0);
        }
        GlStateManager.func_179139_a(widget.getScale(), widget.getScale(), 1.0);
        GlStateManager.func_179109_b((float)widget.getScaledOffsetX(), (float)widget.getScaledOffsetY(), 0.0f);
        this.renderScaled(width, height, mouseX, mouseY, guiScale, widget);
        GlStateManager.func_179121_F();
    }
    
    protected abstract void renderScaled(final int p0, final int p1, final int p2, final int p3, final double p4, final T p5);
}
