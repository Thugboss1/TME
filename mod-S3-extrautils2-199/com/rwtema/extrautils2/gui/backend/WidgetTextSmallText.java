// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.gui.backend;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureManager;

public class WidgetTextSmallText extends WidgetTextMultiline
{
    double scale;
    
    public WidgetTextSmallText(final int x, final int y, final String msg, final int w) {
        super(x, y, msg, w);
        this.scale = 2.0;
    }
    
    public WidgetTextSmallText(final int x, final int y, final int align, final int color, final String msg) {
        super(x, y, align, color, msg);
        this.scale = 2.0;
    }
    
    public WidgetTextSmallText(final int x, final int y, final int w, final int h, final int align, final int color, final String msg) {
        super(x, y, w, h, align, color, msg);
        this.scale = 2.0;
    }
    
    public <T extends WidgetTextSmallText> T setScale(final double scale) {
        this.scale = scale;
        return (T)this;
    }
    
    @Override
    public void renderBackground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
        final String msg = this.getMsgClient();
        if (msg == null) {
            return;
        }
        final int width = (int)(gui.getFontRenderer().func_78256_a(msg) / this.scale);
        final int x1 = this.getX() + (1 - this.align) * (this.getW() - width) / 2;
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)(guiLeft + x1), (float)(guiTop + this.getY()), 0.0f);
        GlStateManager.func_179139_a(1.0 / this.scale, 1.0 / this.scale, 1.0);
        gui.getFontRenderer().func_78279_b(msg, 0, 0, (int)(this.getW() * this.scale), 4210752);
        GlStateManager.func_179137_b(0.1, 0.1, 0.0);
        gui.getFontRenderer().func_78279_b(msg, 0, 0, (int)(this.getW() * this.scale), 4210752);
        GlStateManager.func_179121_F();
        manager.func_110577_a(gui.getWidgetTexture());
    }
}
