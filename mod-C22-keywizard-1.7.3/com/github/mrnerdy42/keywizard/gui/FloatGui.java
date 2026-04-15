// 
// Decompiled by Procyon v0.6.0
// 

package com.github.mrnerdy42.keywizard.gui;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class FloatGui
{
    public static final ResourceLocation OPTIONS_BACKGROUND;
    public static final ResourceLocation STAT_ICONS;
    public static final ResourceLocation ICONS;
    protected float zLevel;
    
    protected void drawHorizontalLine(double startX, double endX, final double y, final int color) {
        if (endX < startX) {
            final double i = startX;
            startX = endX;
            endX = i;
        }
        this.drawRect(startX, y, endX + 1.0, y + 1.0, color);
    }
    
    protected void drawVerticalLine(final double x, double startY, double endY, final int color) {
        if (endY < startY) {
            final double i = startY;
            startY = endY;
            endY = i;
        }
        this.drawRect(x, startY + 1.0, x + 1.0, endY, color);
    }
    
    protected void drawNoFillRect(final double left, final double top, final double right, final double bottom, final int color) {
        this.drawHorizontalLine(left, right, top, color);
        this.drawHorizontalLine(left, right, bottom, color);
        this.drawVerticalLine(left, top, bottom, color);
        this.drawVerticalLine(right, top, bottom, color);
    }
    
    public void drawRect(double left, double top, double right, double bottom, final int color) {
        if (left < right) {
            final double i = left;
            left = right;
            right = i;
        }
        if (top < bottom) {
            final double j = top;
            top = bottom;
            bottom = j;
        }
        final float f3 = (color >> 24 & 0xFF) / 255.0f;
        final float f4 = (color >> 16 & 0xFF) / 255.0f;
        final float f5 = (color >> 8 & 0xFF) / 255.0f;
        final float f6 = (color & 0xFF) / 255.0f;
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder bufferbuilder = tessellator.func_178180_c();
        GlStateManager.func_179147_l();
        GlStateManager.func_179090_x();
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        GlStateManager.func_179131_c(f4, f5, f6, f3);
        bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181705_e);
        bufferbuilder.func_181662_b(left, bottom, (double)this.zLevel).func_181675_d();
        bufferbuilder.func_181662_b(right, bottom, (double)this.zLevel).func_181675_d();
        bufferbuilder.func_181662_b(right, top, (double)this.zLevel).func_181675_d();
        bufferbuilder.func_181662_b(left, top, (double)this.zLevel).func_181675_d();
        tessellator.func_78381_a();
        GlStateManager.func_179098_w();
        GlStateManager.func_179084_k();
    }
    
    protected void drawGradientRect(final double left, final double top, final double right, final double bottom, final int startColor, final int endColor) {
        final float f = (startColor >> 24 & 0xFF) / 255.0f;
        final float f2 = (startColor >> 16 & 0xFF) / 255.0f;
        final float f3 = (startColor >> 8 & 0xFF) / 255.0f;
        final float f4 = (startColor & 0xFF) / 255.0f;
        final float f5 = (endColor >> 24 & 0xFF) / 255.0f;
        final float f6 = (endColor >> 16 & 0xFF) / 255.0f;
        final float f7 = (endColor >> 8 & 0xFF) / 255.0f;
        final float f8 = (endColor & 0xFF) / 255.0f;
        GlStateManager.func_179090_x();
        GlStateManager.func_179147_l();
        GlStateManager.func_179118_c();
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        GlStateManager.func_179103_j(7425);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder bufferbuilder = tessellator.func_178180_c();
        bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181706_f);
        bufferbuilder.func_181662_b(right, top, (double)this.zLevel).func_181666_a(f2, f3, f4, f).func_181675_d();
        bufferbuilder.func_181662_b(left, top, (double)this.zLevel).func_181666_a(f2, f3, f4, f).func_181675_d();
        bufferbuilder.func_181662_b(left, bottom, (double)this.zLevel).func_181666_a(f6, f7, f8, f5).func_181675_d();
        bufferbuilder.func_181662_b(right, bottom, (double)this.zLevel).func_181666_a(f6, f7, f8, f5).func_181675_d();
        tessellator.func_78381_a();
        GlStateManager.func_179103_j(7424);
        GlStateManager.func_179084_k();
        GlStateManager.func_179141_d();
        GlStateManager.func_179098_w();
    }
    
    public void drawCenteredString(final FontRenderer fontRendererIn, final String text, final float x, final float y, final int color) {
        fontRendererIn.func_175063_a(text, x - fontRendererIn.func_78256_a(text) / 2, y, color);
    }
    
    public void drawString(final FontRenderer fontRendererIn, final String text, final float x, final float y, final int color) {
        fontRendererIn.func_175063_a(text, x, y, color);
    }
    
    public void drawTexturedModalRect(final double x, final double y, final int textureX, final int textureY, final double width, final double height) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder bufferbuilder = tessellator.func_178180_c();
        bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        bufferbuilder.func_181662_b(x + 0.0, y + height, (double)this.zLevel).func_187315_a((double)((textureX + 0) * 0.00390625f), (double)((float)(textureY + height) * 0.00390625f)).func_181675_d();
        bufferbuilder.func_181662_b(x + width, y + height, (double)this.zLevel).func_187315_a((double)((float)(textureX + width) * 0.00390625f), (double)((float)(textureY + height) * 0.00390625f)).func_181675_d();
        bufferbuilder.func_181662_b(x + width, y + 0.0, (double)this.zLevel).func_187315_a((double)((float)(textureX + width) * 0.00390625f), (double)((textureY + 0) * 0.00390625f)).func_181675_d();
        bufferbuilder.func_181662_b(x + 0.0, y + 0.0, (double)this.zLevel).func_187315_a((double)((textureX + 0) * 0.00390625f), (double)((textureY + 0) * 0.00390625f)).func_181675_d();
        tessellator.func_78381_a();
    }
    
    public void drawTexturedModalRect(final int xCoord, final int yCoord, final int minU, final int minV, final int maxU, final int maxV) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder bufferbuilder = tessellator.func_178180_c();
        bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        bufferbuilder.func_181662_b((double)(xCoord + 0.0f), (double)(yCoord + (float)maxV), (double)this.zLevel).func_187315_a((double)((minU + 0) * 0.00390625f), (double)((minV + maxV) * 0.00390625f)).func_181675_d();
        bufferbuilder.func_181662_b((double)(xCoord + (float)maxU), (double)(yCoord + (float)maxV), (double)this.zLevel).func_187315_a((double)((minU + maxU) * 0.00390625f), (double)((minV + maxV) * 0.00390625f)).func_181675_d();
        bufferbuilder.func_181662_b((double)(xCoord + (float)maxU), (double)(yCoord + 0.0f), (double)this.zLevel).func_187315_a((double)((minU + maxU) * 0.00390625f), (double)((minV + 0) * 0.00390625f)).func_181675_d();
        bufferbuilder.func_181662_b((double)(xCoord + 0.0f), (double)(yCoord + 0.0f), (double)this.zLevel).func_187315_a((double)((minU + 0) * 0.00390625f), (double)((minV + 0) * 0.00390625f)).func_181675_d();
        tessellator.func_78381_a();
    }
    
    public void drawTexturedModalRect(final int xCoord, final int yCoord, final TextureAtlasSprite textureSprite, final int widthIn, final int heightIn) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder bufferbuilder = tessellator.func_178180_c();
        bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        bufferbuilder.func_181662_b((double)(xCoord + 0), (double)(yCoord + heightIn), (double)this.zLevel).func_187315_a((double)textureSprite.func_94209_e(), (double)textureSprite.func_94210_h()).func_181675_d();
        bufferbuilder.func_181662_b((double)(xCoord + widthIn), (double)(yCoord + heightIn), (double)this.zLevel).func_187315_a((double)textureSprite.func_94212_f(), (double)textureSprite.func_94210_h()).func_181675_d();
        bufferbuilder.func_181662_b((double)(xCoord + widthIn), (double)(yCoord + 0), (double)this.zLevel).func_187315_a((double)textureSprite.func_94212_f(), (double)textureSprite.func_94206_g()).func_181675_d();
        bufferbuilder.func_181662_b((double)(xCoord + 0), (double)(yCoord + 0), (double)this.zLevel).func_187315_a((double)textureSprite.func_94209_e(), (double)textureSprite.func_94206_g()).func_181675_d();
        tessellator.func_78381_a();
    }
    
    public static void drawModalRectWithCustomSizedTexture(final int x, final int y, final float u, final float v, final int width, final int height, final float textureWidth, final float textureHeight) {
        final float f = 1.0f / textureWidth;
        final float f2 = 1.0f / textureHeight;
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder bufferbuilder = tessellator.func_178180_c();
        bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        bufferbuilder.func_181662_b((double)x, (double)(y + height), 0.0).func_187315_a((double)(u * f), (double)((v + height) * f2)).func_181675_d();
        bufferbuilder.func_181662_b((double)(x + width), (double)(y + height), 0.0).func_187315_a((double)((u + width) * f), (double)((v + height) * f2)).func_181675_d();
        bufferbuilder.func_181662_b((double)(x + width), (double)y, 0.0).func_187315_a((double)((u + width) * f), (double)(v * f2)).func_181675_d();
        bufferbuilder.func_181662_b((double)x, (double)y, 0.0).func_187315_a((double)(u * f), (double)(v * f2)).func_181675_d();
        tessellator.func_78381_a();
    }
    
    public static void drawScaledCustomSizeModalRect(final int x, final int y, final float u, final float v, final int uWidth, final int vHeight, final int width, final int height, final float tileWidth, final float tileHeight) {
        final float f = 1.0f / tileWidth;
        final float f2 = 1.0f / tileHeight;
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder bufferbuilder = tessellator.func_178180_c();
        bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        bufferbuilder.func_181662_b((double)x, (double)(y + height), 0.0).func_187315_a((double)(u * f), (double)((v + vHeight) * f2)).func_181675_d();
        bufferbuilder.func_181662_b((double)(x + width), (double)(y + height), 0.0).func_187315_a((double)((u + uWidth) * f), (double)((v + vHeight) * f2)).func_181675_d();
        bufferbuilder.func_181662_b((double)(x + width), (double)y, 0.0).func_187315_a((double)((u + uWidth) * f), (double)(v * f2)).func_181675_d();
        bufferbuilder.func_181662_b((double)x, (double)y, 0.0).func_187315_a((double)(u * f), (double)(v * f2)).func_181675_d();
        tessellator.func_78381_a();
    }
    
    static {
        OPTIONS_BACKGROUND = new ResourceLocation("textures/gui/options_background.png");
        STAT_ICONS = new ResourceLocation("textures/gui/container/stats_icons.png");
        ICONS = new ResourceLocation("textures/gui/icons.png");
    }
}
