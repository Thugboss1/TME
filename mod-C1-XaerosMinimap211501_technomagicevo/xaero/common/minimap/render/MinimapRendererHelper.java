// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.minimap.render;

import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.GlStateManager;
import java.nio.ByteBuffer;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;

public class MinimapRendererHelper
{
    public void drawMyTexturedModalRect(final float x, final float y, final int textureX, final int textureY, final float width, final float height, final float factor) {
        this.drawMyTexturedModalRect(x, y, textureX, textureY, width, height, height, factor);
    }
    
    public void drawMyTexturedModalRect(final float x, final float y, final int textureX, final int textureY, final float width, final float height, final float theight, final float factor) {
        final float f2;
        final float f = f2 = 1.0f / factor;
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexBuffer = tessellator.func_178180_c();
        vertexBuffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        vertexBuffer.func_181662_b((double)(x + 0.0f), (double)(y + height), 0.0).func_187315_a((double)((textureX + 0) * f), (double)((textureY + 0) * f2)).func_181675_d();
        vertexBuffer.func_181662_b((double)(x + width), (double)(y + height), 0.0).func_187315_a((double)((textureX + width) * f), (double)((textureY + 0) * f2)).func_181675_d();
        vertexBuffer.func_181662_b((double)(x + width), (double)(y + 0.0f), 0.0).func_187315_a((double)((textureX + width) * f), (double)((textureY + theight) * f2)).func_181675_d();
        vertexBuffer.func_181662_b((double)(x + 0.0f), (double)(y + 0.0f), 0.0).func_187315_a((double)((textureX + 0) * f), (double)((textureY + theight) * f2)).func_181675_d();
        tessellator.func_78381_a();
    }
    
    void drawTexturedElipseInsideRectangle(final int sides, final float x, final float y, final int textureX, final int textureY, final float width, final float widthFactor) {
        this.drawTexturedElipseInsideRectangle(sides, x, y, textureX, textureY, width, width, widthFactor);
    }
    
    void drawTexturedElipseInsideRectangle(final int sides, final float x, final float y, final int textureX, final int textureY, final float width, final float theight, final float widthFactor) {
        final float f2;
        final float f = f2 = 1.0f / widthFactor;
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexBuffer = tessellator.func_178180_c();
        final float halfWidth = width / 2.0f;
        final double centerX = x + halfWidth;
        final double centerY = y + halfWidth;
        final float centerU = (textureX + halfWidth) * f;
        final float centerV = (float)((textureY + theight * 0.5) * f2);
        final double fullCircle = 6.283185307179586;
        float prevVertexLocalX = 0.0f;
        float prevVertexLocalY = 0.0f;
        float prevVertexLocalV = 0.0f;
        vertexBuffer.func_181668_a(4, DefaultVertexFormats.field_181707_g);
        for (int i = 0; i <= sides; ++i) {
            final double angle = i / (double)sides * fullCircle;
            final double sin = Math.sin(angle);
            final double cos = Math.cos(angle);
            final float vertexLocalX = halfWidth + (float)(halfWidth * sin);
            final float vertexLocalY = (float)(halfWidth * (1.0 - cos));
            final float vertexLocalV = (float)(theight * (1.0 - 0.5 * (1.0 - cos)));
            if (i > 0) {
                vertexBuffer.func_181662_b((double)(x + vertexLocalX), (double)(y + vertexLocalY), 0.0).func_187315_a((double)((textureX + vertexLocalX) * f), (double)((textureY + vertexLocalV) * f2)).func_181675_d();
                vertexBuffer.func_181662_b((double)(x + prevVertexLocalX), (double)(y + prevVertexLocalY), 0.0).func_187315_a((double)((textureX + prevVertexLocalX) * f), (double)((textureY + prevVertexLocalV) * f2)).func_181675_d();
                vertexBuffer.func_181662_b(centerX, centerY, 0.0).func_187315_a((double)centerU, (double)centerV).func_181675_d();
            }
            prevVertexLocalX = vertexLocalX;
            prevVertexLocalY = vertexLocalY;
            prevVertexLocalV = vertexLocalV;
        }
        tessellator.func_78381_a();
    }
    
    void drawTexturedElipseInsideRectangleFrame(final int sides, final float thickness, final float x, final float y, final int textureX, final int textureY, final float width, final float theight, final float widthFactor) {
        final float f2;
        final float f = f2 = 1.0f / widthFactor;
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexBuffer = tessellator.func_178180_c();
        final float halfWidth = width / 2.0f;
        final double fullCircle = 6.283185307179586;
        float prevVertexLocalX = 0.0f;
        float prevVertexLocalY = 0.0f;
        float prevVertexLocalOuterX = 0.0f;
        float prevVertexLocalOuterY = 0.0f;
        vertexBuffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        final float sectionOuterWidth = (float)(fullCircle / sides * (halfWidth + thickness));
        final float sectionInnerWidth = (float)(fullCircle / sides * halfWidth);
        for (int i = 0; i <= sides; ++i) {
            final double angle = i / (double)sides * fullCircle;
            final double sin = Math.sin(angle);
            final double cos = Math.cos(angle);
            final float vertexLocalX = halfWidth + (float)(halfWidth * sin);
            final float vertexLocalY = (float)(halfWidth * (1.0 - cos));
            final float vertexLocalOuterX = halfWidth + (float)((halfWidth + thickness) * sin);
            final float vertexLocalOuterY = (float)(halfWidth - (halfWidth + thickness) * cos);
            if (i > 0) {
                vertexBuffer.func_181662_b((double)(x + prevVertexLocalX), (double)(y + prevVertexLocalY), 0.0).func_187315_a((double)(textureX * f), (double)((textureY + theight) * f2)).func_181675_d();
                vertexBuffer.func_181662_b((double)(x + vertexLocalX), (double)(y + vertexLocalY), 0.0).func_187315_a((double)((textureX + sectionInnerWidth) * f), (double)((textureY + theight) * f2)).func_181675_d();
                vertexBuffer.func_181662_b((double)(x + vertexLocalOuterX), (double)(y + vertexLocalOuterY), 0.0).func_187315_a((double)((textureX + sectionOuterWidth) * f), (double)(textureY * f2)).func_181675_d();
                vertexBuffer.func_181662_b((double)(x + prevVertexLocalOuterX), (double)(y + prevVertexLocalOuterY), 0.0).func_187315_a((double)(textureX * f), (double)(textureY * f2)).func_181675_d();
            }
            prevVertexLocalX = vertexLocalX;
            prevVertexLocalY = vertexLocalY;
            prevVertexLocalOuterX = vertexLocalOuterX;
            prevVertexLocalOuterY = vertexLocalOuterY;
        }
        tessellator.func_78381_a();
    }
    
    public void addTexturedRectToExistingBuffer(final BufferBuilder vertexBuffer, final float x, final float y, final int u, final int v, final int w, final int h) {
        final float f = 0.00390625f;
        final float normalizedU1 = u * f;
        final float normalizedV1 = v * f;
        final float normalizedU2 = (u + w) * f;
        final float normalizedV2 = (v + h) * f;
        vertexBuffer.func_181662_b((double)x, (double)(y + h), 0.0).func_187315_a((double)normalizedU1, (double)normalizedV2).func_181675_d();
        vertexBuffer.func_181662_b((double)(x + w), (double)(y + h), 0.0).func_187315_a((double)normalizedU2, (double)normalizedV2).func_181675_d();
        vertexBuffer.func_181662_b((double)(x + w), (double)y, 0.0).func_187315_a((double)normalizedU2, (double)normalizedV1).func_181675_d();
        vertexBuffer.func_181662_b((double)x, (double)y, 0.0).func_187315_a((double)normalizedU1, (double)normalizedV1).func_181675_d();
    }
    
    public void drawMyColoredRect(final float x1, final float y1, final float x2, final float y2) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexBuffer = tessellator.func_178180_c();
        vertexBuffer.func_181668_a(7, DefaultVertexFormats.field_181705_e);
        vertexBuffer.func_181662_b((double)x1, (double)y2, 0.0).func_181675_d();
        vertexBuffer.func_181662_b((double)x2, (double)y2, 0.0).func_181675_d();
        vertexBuffer.func_181662_b((double)x2, (double)y1, 0.0).func_181675_d();
        vertexBuffer.func_181662_b((double)x1, (double)y1, 0.0).func_181675_d();
        tessellator.func_78381_a();
    }
    
    public void addColoredLineToExistingBuffer(final BufferBuilder vertexBuffer, final float x1, final float y1, final float x2, final float y2, final float r, final float g, final float b, final float a) {
        vertexBuffer.func_181662_b((double)x1, (double)y1, 0.0).func_181666_a(r, g, b, a).func_181675_d();
        vertexBuffer.func_181662_b((double)x2, (double)y2, 0.0).func_181666_a(r, g, b, a).func_181675_d();
    }
    
    public void drawMyColoredRect(final float x1, final float y1, final float x2, final float y2, final int color) {
        final float a = (color >> 24 & 0xFF) / 255.0f;
        final float r = (color >> 16 & 0xFF) / 255.0f;
        final float g = (color >> 8 & 0xFF) / 255.0f;
        final float b = (color & 0xFF) / 255.0f;
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexBuffer = tessellator.func_178180_c();
        vertexBuffer.func_181668_a(7, DefaultVertexFormats.field_181706_f);
        vertexBuffer.func_181662_b((double)x1, (double)y2, 0.0).func_181666_a(r, g, b, a).func_181675_d();
        vertexBuffer.func_181662_b((double)x2, (double)y2, 0.0).func_181666_a(r, g, b, a).func_181675_d();
        vertexBuffer.func_181662_b((double)x2, (double)y1, 0.0).func_181666_a(r, g, b, a).func_181675_d();
        vertexBuffer.func_181662_b((double)x1, (double)y1, 0.0).func_181666_a(r, g, b, a).func_181675_d();
        tessellator.func_78381_a();
    }
    
    void bindTextureBuffer(final ByteBuffer image, final int width, final int height, final int par0) {
        GlStateManager.func_179144_i(par0);
        GL11.glTexImage2D(3553, 0, 6407, width, height, 0, 6407, 5121, image);
    }
    
    void putColor(final byte[] bytes, final int x, final int y, final int red, final int green, final int blue, final int size) {
        int pixel = (y * size + x) * 3;
        bytes[pixel] = (byte)red;
        bytes[++pixel] = (byte)green;
        bytes[++pixel] = (byte)blue;
    }
    
    void gridOverlay(final int[] result, final int grid, final int red, final int green, final int blue) {
        result[0] = (red * 3 + (grid >> 16 & 0xFF)) / 4;
        result[1] = (green * 3 + (grid >> 8 & 0xFF)) / 4;
        result[2] = (blue * 3 + (grid & 0xFF)) / 4;
    }
    
    void slimeOverlay(final int[] result, final int red, final int green, final int blue) {
        result[0] = (red + 82) / 2;
        result[1] = (green + 241) / 2;
        result[2] = (blue + 64) / 2;
    }
    
    public void defaultOrtho() {
        GlStateManager.func_179096_D();
        GlStateManager.func_179130_a(0.0, 512.0, 512.0, 0.0, 1000.0, 3000.0);
    }
}
