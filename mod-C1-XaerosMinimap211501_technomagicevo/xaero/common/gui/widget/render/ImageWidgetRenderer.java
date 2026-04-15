// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui.widget.render;

import xaero.common.gui.widget.ScalableWidget;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import xaero.common.gui.widget.ImageWidget;

public class ImageWidgetRenderer extends ScalableWidgetRenderer<ImageWidget>
{
    @Override
    protected void renderScaled(final int width, final int height, final int mouseX, final int mouseY, final double guiScale, final ImageWidget widget) {
        GlStateManager.func_179098_w();
        GlStateManager.func_179144_i(widget.getGlTexture());
        GlStateManager.func_179147_l();
        Gui.func_146110_a(0, 0, 0.0f, 0.0f, widget.getW(), widget.getH(), (float)widget.getW(), (float)widget.getH());
        GlStateManager.func_179144_i(0);
    }
}
