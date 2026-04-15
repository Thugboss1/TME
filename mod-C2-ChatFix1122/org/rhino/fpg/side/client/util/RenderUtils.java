// 
// Decompiled by Procyon v0.6.0
// 

package org.rhino.fpg.side.client.util;

import net.minecraft.client.shader.Framebuffer;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;

public final class RenderUtils
{
    public static float zLevel;
    
    private RenderUtils() {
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
    
    public static void setScissor(final int x, final int y, final int width, final int height, final int screenWidth, final int screenHeight) {
        GL11.glScissor(x, screenHeight - (y + height), width, height);
    }
    
    public static void clearFramebuffer(final Framebuffer framebuffer) {
        GL11.glClearColor(framebuffer.field_147625_i[0], framebuffer.field_147625_i[1], framebuffer.field_147625_i[2], framebuffer.field_147625_i[3]);
        int i = 16384;
        if (framebuffer.field_147619_e) {
            GL11.glClearDepth(1.0);
            i |= 0x100;
        }
        GL11.glClear(i);
    }
    
    public static void setTextureFilter(final int filter) {
        GL11.glTexParameteri(3553, 10241, filter);
        GL11.glTexParameteri(3553, 10240, filter);
    }
    
    public static void setTextureClamp(final int clamp) {
        GL11.glTexParameteri(3553, 10242, clamp);
        GL11.glTexParameteri(3553, 10243, clamp);
    }
    
    static {
        RenderUtils.zLevel = 0.0f;
    }
}
