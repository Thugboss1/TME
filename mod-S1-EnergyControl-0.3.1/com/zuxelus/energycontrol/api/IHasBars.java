// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.api;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.item.ItemStack;

public interface IHasBars
{
    boolean enableBars(final ItemStack p0);
    
    void renderBars(final TextureManager p0, final double p1, final double p2, final ICardReader p3);
    
    default void drawTransparentRect(final double left, final double top, final double right, final double bottom, final double zLevel, final int color) {
        GlStateManager.func_179090_x();
        GlStateManager.func_179147_l();
        GlStateManager.func_179118_c();
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        GlStateManager.func_179103_j(7425);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder bufferbuilder = tessellator.func_178180_c();
        bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181706_f);
        drawPositionColor(bufferbuilder, left, top, right, bottom, zLevel, color);
        tessellator.func_78381_a();
        GlStateManager.func_179103_j(7424);
        GlStateManager.func_179084_k();
        GlStateManager.func_179141_d();
        GlStateManager.func_179098_w();
    }
    
    default void drawPositionColor(final BufferBuilder builder, final double left, final double top, final double right, final double bottom, final double zLevel, final int color) {
        final float f = (color >> 24 & 0xFF) / 255.0f;
        final float f2 = (color >> 16 & 0xFF) / 255.0f;
        final float f3 = (color >> 8 & 0xFF) / 255.0f;
        final float f4 = (color & 0xFF) / 255.0f;
        builder.func_181662_b(right, top, zLevel).func_181666_a(f2, f3, f4, f).func_181675_d();
        builder.func_181662_b(left, top, zLevel).func_181666_a(f2, f3, f4, f).func_181675_d();
        builder.func_181662_b(left, bottom, zLevel).func_181666_a(f2, f3, f4, f).func_181675_d();
        builder.func_181662_b(right, bottom, zLevel).func_181666_a(f2, f3, f4, f).func_181675_d();
    }
}
