// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.util;

import org.lwjgl.util.Dimension;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.gui.FontRenderer;

public final class RenderUtils
{
    public static float zLevel;
    
    private RenderUtils() {
    }
    
    public static void drawStringWithShadow(final FontRenderer fontRendererIn, final String text, final int x, final int y, final int color) {
        drawString(fontRendererIn, text, x, y, color, true);
    }
    
    public static void drawString(final FontRenderer fontRendererIn, final String text, final int x, final int y, final int color, final boolean dropShadow) {
        fontRendererIn.func_175065_a(text, (float)x, (float)y, color, dropShadow);
    }
    
    public static void drawCenteredStringWithShadow(final FontRenderer fontRendererIn, final String text, final int x, final int y, final int color) {
        fontRendererIn.func_175063_a(text, (float)(x - fontRendererIn.func_78256_a(text) / 2), (float)y, color);
    }
    
    public static void drawCenteredString(final FontRenderer fontRendererIn, final String text, final int x, final int y, final int color, final boolean dropShadow) {
        drawString(fontRendererIn, text, x - fontRendererIn.func_78256_a(text) / 2, y, color, dropShadow);
    }
    
    public static void drawTexturedModalRect(final int x, final int y, final int textureX, final int textureY, final int width, final int height) {
        final float f = 0.00390625f;
        final float f2 = 0.00390625f;
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder bufferbuilder = tessellator.func_178180_c();
        bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        bufferbuilder.func_181662_b((double)(x + 0), (double)(y + height), (double)RenderUtils.zLevel).func_187315_a((double)((textureX + 0) * 0.00390625f), (double)((textureY + height) * 0.00390625f)).func_181675_d();
        bufferbuilder.func_181662_b((double)(x + width), (double)(y + height), (double)RenderUtils.zLevel).func_187315_a((double)((textureX + width) * 0.00390625f), (double)((textureY + height) * 0.00390625f)).func_181675_d();
        bufferbuilder.func_181662_b((double)(x + width), (double)(y + 0), (double)RenderUtils.zLevel).func_187315_a((double)((textureX + width) * 0.00390625f), (double)((textureY + 0) * 0.00390625f)).func_181675_d();
        bufferbuilder.func_181662_b((double)(x + 0), (double)(y + 0), (double)RenderUtils.zLevel).func_187315_a((double)((textureX + 0) * 0.00390625f), (double)((textureY + 0) * 0.00390625f)).func_181675_d();
        tessellator.func_78381_a();
    }
    
    public static float getInterpolated(final float min, final float max, final float partial) {
        return (1.0f - partial) * min + partial * max;
    }
    
    public static void drawRect(final float x, final float y, final float width, final float height) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181705_e);
        bufferRect(buffer, x, y, width, height);
        tessellator.func_78381_a();
    }
    
    public static void drawBorder(final float x, final float y, final float width, final float height, final float top, final float bottom, final float left, final float right) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181705_e);
        bufferRect(buffer, x, y, width, top);
        bufferRect(buffer, x, y + height - bottom, width, bottom);
        bufferRect(buffer, x, y + top, left, height - (top + bottom));
        bufferRect(buffer, x + width - right, y + top, right, height - (top + bottom));
        tessellator.func_78381_a();
    }
    
    public static void drawGradientRect(final int x, final int y, final int width, final int height, final Color startColor, final Color endColor) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder bufferbuilder = tessellator.func_178180_c();
        bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181706_f);
        bufferbuilder.func_181662_b((double)(x + width), (double)y, 0.0).func_181666_a(startColor.getRed(), startColor.getGreen(), startColor.getBlue(), startColor.getAlpha()).func_181675_d();
        bufferbuilder.func_181662_b((double)x, (double)y, 0.0).func_181666_a(startColor.getRed(), startColor.getGreen(), startColor.getBlue(), startColor.getAlpha()).func_181675_d();
        bufferbuilder.func_181662_b((double)x, (double)(y + height), 0.0).func_181666_a(endColor.getRed(), endColor.getGreen(), endColor.getBlue(), endColor.getAlpha()).func_181675_d();
        bufferbuilder.func_181662_b((double)(x + width), (double)(y + height), 0.0).func_181666_a(endColor.getRed(), endColor.getGreen(), endColor.getBlue(), endColor.getAlpha()).func_181675_d();
        tessellator.func_78381_a();
    }
    
    public static void bufferRect(final BufferBuilder buffer, final float x, final float y, final float width, final float height) {
        buffer.func_181662_b((double)x, (double)(y + height), (double)RenderUtils.zLevel).func_181675_d();
        buffer.func_181662_b((double)(x + width), (double)(y + height), (double)RenderUtils.zLevel).func_181675_d();
        buffer.func_181662_b((double)(x + width), (double)y, (double)RenderUtils.zLevel).func_181675_d();
        buffer.func_181662_b((double)x, (double)y, (double)RenderUtils.zLevel).func_181675_d();
    }
    
    public static void drawTexturedRect(final float x, final float y, final float width, final float height, final float minU, final float minV, final float maxU, final float maxV) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        bufferTexturedRect(buffer, x, y, width, height, minU, minV, maxU, maxV);
        tessellator.func_78381_a();
    }
    
    public static void bufferTexturedRect(final BufferBuilder buffer, final float x, final float y, final float width, final float height, final float minU, final float minV, final float maxU, final float maxV) {
        buffer.func_181662_b((double)x, (double)(y + height), (double)RenderUtils.zLevel).func_187315_a((double)minU, (double)maxV).func_181675_d();
        buffer.func_181662_b((double)(x + width), (double)(y + height), (double)RenderUtils.zLevel).func_187315_a((double)maxU, (double)maxV).func_181675_d();
        buffer.func_181662_b((double)(x + width), (double)y, (double)RenderUtils.zLevel).func_187315_a((double)maxU, (double)minV).func_181675_d();
        buffer.func_181662_b((double)x, (double)y, (double)RenderUtils.zLevel).func_187315_a((double)minU, (double)minV).func_181675_d();
    }
    
    public static void drawSprite(final Sprite sprite, final float x, final float y, final float width, final float height) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        bufferSprite(buffer, sprite, x, y, width, height);
        tessellator.func_78381_a();
    }
    
    public static void bufferSprite(final BufferBuilder buffer, final Sprite sprite, final float x, final float y, final float width, final float height) {
        bufferTexturedRect(buffer, x, y, width, height, sprite.getMinU(), sprite.getMinV(), sprite.getMaxU(), sprite.getMaxV());
    }
    
    public static void drawTexturedStretchedRect(final float x, final float y, final float width, final float height, final Sprite sprite, final Dimension dim, final Insets insets) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        bufferTexturedStretchedRect(buffer, x, y, width, height, sprite, dim, insets);
        tessellator.func_78381_a();
    }
    
    public static void bufferTexturedStretchedRect(final BufferBuilder buffer, final float x, final float y, final float width, final float height, final Sprite sprite, final Dimension dim, final Insets insets) {
        bufferTexturedRect(buffer, x, y, (float)insets.getLeft(), (float)insets.getTop(), sprite.getMinU(), sprite.getMinV(), sprite.getInterpolatedU(insets.getLeft() / (float)dim.getWidth()), sprite.getInterpolatedV(insets.getTop() / (float)dim.getHeight()));
        bufferTexturedRect(buffer, x + width - insets.getRight(), y, (float)insets.getRight(), (float)insets.getTop(), sprite.getInterpolatedU(1.0f - insets.getRight() / (float)dim.getWidth()), sprite.getMinV(), sprite.getMaxU(), sprite.getInterpolatedV(insets.getTop() / (float)dim.getHeight()));
        bufferTexturedRect(buffer, x, y + height - insets.getBottom(), (float)insets.getLeft(), (float)insets.getBottom(), sprite.getMinU(), sprite.getInterpolatedV(1.0f - insets.getBottom() / (float)dim.getHeight()), sprite.getInterpolatedU(insets.getLeft() / (float)dim.getWidth()), sprite.getMaxV());
        bufferTexturedRect(buffer, x + width - insets.getRight(), y + height - insets.getBottom(), (float)insets.getRight(), (float)insets.getBottom(), sprite.getInterpolatedU(1.0f - insets.getRight() / (float)dim.getWidth()), sprite.getInterpolatedV(1.0f - insets.getBottom() / (float)dim.getHeight()), sprite.getMaxU(), sprite.getMaxV());
        final float w = width - (insets.getLeft() + insets.getRight());
        final float h = height - (insets.getTop() + insets.getBottom());
        if (w > 0.0f) {
            final float u = (insets.getLeft() + Math.min((float)(dim.getWidth() - (insets.getLeft() + insets.getRight())), w)) / dim.getWidth();
            bufferTexturedRect(buffer, x + insets.getLeft(), y, w, (float)insets.getTop(), sprite.getInterpolatedU(insets.getLeft() / (float)dim.getWidth()), sprite.getMinV(), sprite.getInterpolatedU(u), sprite.getInterpolatedV(insets.getTop() / (float)dim.getHeight()));
            bufferTexturedRect(buffer, x + insets.getLeft(), y + height - insets.getBottom(), w, (float)insets.getBottom(), sprite.getInterpolatedU(insets.getLeft() / (float)dim.getWidth()), sprite.getInterpolatedV(1.0f - insets.getBottom() / (float)dim.getHeight()), sprite.getInterpolatedU(u), sprite.getMaxV());
        }
        if (h > 0.0f) {
            final float v = (insets.getTop() + Math.min((float)(dim.getHeight() - (insets.getTop() + insets.getBottom())), h)) / dim.getHeight();
            bufferTexturedRect(buffer, x, y + insets.getTop(), (float)insets.getLeft(), h, sprite.getMinU(), sprite.getInterpolatedV(insets.getTop() / (float)dim.getHeight()), sprite.getInterpolatedU(insets.getLeft() / (float)dim.getWidth()), sprite.getInterpolatedV(v));
            bufferTexturedRect(buffer, x + width - insets.getRight(), y + insets.getTop(), (float)insets.getRight(), h, sprite.getInterpolatedU(1.0f - insets.getRight() / (float)dim.getWidth()), sprite.getInterpolatedV(insets.getTop() / (float)dim.getHeight()), sprite.getMaxU(), sprite.getInterpolatedV(v));
        }
        if (w > 0.0f && h > 0.0f) {
            final float u = (insets.getLeft() + Math.min((float)(dim.getWidth() - (insets.getLeft() + insets.getRight())), w)) / dim.getWidth();
            final float v2 = (insets.getTop() + Math.min((float)(dim.getHeight() - (insets.getTop() + insets.getBottom())), h)) / dim.getHeight();
            bufferTexturedRect(buffer, x + insets.getLeft(), y + insets.getTop(), w, h, sprite.getInterpolatedU(insets.getLeft() / (float)dim.getWidth()), sprite.getInterpolatedV(insets.getTop() / (float)dim.getHeight()), sprite.getInterpolatedU(u), sprite.getInterpolatedV(v2));
        }
    }
    
    static {
        RenderUtils.zLevel = 0.0f;
    }
}
