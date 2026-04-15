// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.config;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import codechicken.lib.render.CCRenderState;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import java.awt.Dimension;
import java.awt.Rectangle;
import codechicken.lib.gui.GuiScrollPane;

public abstract class OptionScrollPane extends GuiScrollPane
{
    public OptionScrollPane() {
        super(0, 0, 0, 0);
        this.setMargins(24, 4, 20, 4);
    }
    
    public void drawBackground(final float frame) {
        final Rectangle sbar = this.scrollbarBounds();
        func_73734_a(sbar.x, this.y, sbar.x + sbar.width, this.y + this.height, -16777216);
    }
    
    public void drawOverlay(final float frame) {
        drawOverlay(this.y, this.height, this.parentScreen.field_146294_l, this.field_73735_i);
    }
    
    public Dimension scrollbarDim() {
        final Dimension dim = super.scrollbarDim();
        dim.width = 6;
        return dim;
    }
    
    public int scrollbarGuideAlignment() {
        return 0;
    }
    
    public void resize() {
        final int width = Math.min(this.parentScreen.field_146294_l - 80, 320);
        this.setSize((this.parentScreen.field_146294_l - width) / 2, 20, width, this.parentScreen.field_146295_m - 50);
    }
    
    public void mouseScrolled(final int x, final int y, final int scroll) {
        this.scroll(-scroll);
    }
    
    public static void drawOverlay(final int y, final int height, final int screenwidth, final float zLevel) {
        drawOverlayTex(0, 0, screenwidth, y, zLevel);
        drawOverlayTex(0, y + height, screenwidth, screenwidth - y - height, zLevel);
        drawOverlayGrad(0, screenwidth, y, y + 4, zLevel);
        drawOverlayGrad(0, screenwidth, y + height, y + height - 4, zLevel);
    }
    
    public static void drawOverlayTex(final int x, final int y, final int w, final int h, final float zLevel) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(Gui.field_110325_k);
        final CCRenderState ccrs = CCRenderState.instance();
        final BufferBuilder buffer = ccrs.startDrawing(7, DefaultVertexFormats.field_181707_g);
        buffer.func_181662_b((double)x, (double)y, (double)zLevel).func_187315_a(0.0, 0.0).func_181675_d();
        buffer.func_181662_b((double)x, (double)(y + h), (double)zLevel).func_187315_a(0.0, h / 16.0).func_181675_d();
        buffer.func_181662_b((double)(x + w), (double)(y + h), (double)zLevel).func_187315_a(w / 16.0, h / 16.0).func_181675_d();
        buffer.func_181662_b((double)(x + w), (double)y, (double)zLevel).func_187315_a(w / 16.0, 0.0).func_181675_d();
        ccrs.draw();
    }
    
    public static void drawOverlayGrad(final int x1, final int x2, final int y1, final int y2, final float zLevel) {
        GlStateManager.func_179090_x();
        GlStateManager.func_179129_p();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179103_j(7425);
        final CCRenderState ccrs = CCRenderState.instance();
        final BufferBuilder buffer = ccrs.startDrawing(7, DefaultVertexFormats.field_181706_f);
        buffer.func_181662_b((double)x2, (double)y1, (double)zLevel).func_181669_b(0, 0, 0, 255).func_181675_d();
        buffer.func_181662_b((double)x1, (double)y1, (double)zLevel).func_181669_b(0, 0, 0, 255).func_181675_d();
        buffer.func_181662_b((double)x1, (double)y2, (double)zLevel).func_181669_b(0, 0, 0, 0).func_181675_d();
        buffer.func_181662_b((double)x2, (double)y2, (double)zLevel).func_181669_b(0, 0, 0, 0).func_181675_d();
        ccrs.draw();
        GlStateManager.func_179084_k();
        GlStateManager.func_179089_o();
        GlStateManager.func_179098_w();
    }
}
