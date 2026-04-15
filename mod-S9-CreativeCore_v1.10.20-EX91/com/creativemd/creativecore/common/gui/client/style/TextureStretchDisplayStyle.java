// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.client.style;

import net.minecraft.client.renderer.GlStateManager;
import com.creativemd.creativecore.common.gui.GuiRenderHelper;
import net.minecraft.util.ResourceLocation;

public class TextureStretchDisplayStyle extends TextureDisplayStyle
{
    public int h;
    public int w;
    
    public TextureStretchDisplayStyle(final ResourceLocation location, final int u, final int v, final int width, final int height) {
        super(location, u, v);
        this.h = height;
        this.w = width;
    }
    
    @Override
    public void renderStyle(final GuiRenderHelper helper, final int width, final int height) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179147_l();
        this.colorize();
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        GlStateManager.func_179141_d();
        GlStateManager.func_179098_w();
        helper.drawTexturedModalRect(this.location, 0, 0, this.u, this.v, width, height, this.w, this.h);
        GlStateManager.func_179121_F();
    }
}
