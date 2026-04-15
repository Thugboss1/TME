// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils;

import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.renderer.RenderHelper;
import java.util.function.Function;
import com.zeitheron.hammercore.utils.math.vec.Vector3;
import com.zeitheron.hammercore.utils.color.Color;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import com.zeitheron.hammercore.utils.color.ColorHelper;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import org.lwjgl.opengl.GL11;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import net.minecraft.client.Minecraft;
import java.util.Random;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class RenderUtil
{
    public static double zLevel;
    private static final Random rand;
    
    public static void glTask(final Runnable task) {
        try {
            Minecraft.func_71410_x().func_152344_a(task).get();
        }
        catch (final InterruptedException e) {
            e.printStackTrace();
        }
        catch (final ExecutionException e2) {
            e2.printStackTrace();
        }
    }
    
    public static <T> T glTask(final Callable<T> task) {
        try {
            return (T)Minecraft.func_71410_x().func_152343_a((Callable)task).get();
        }
        catch (final InterruptedException e) {
            e.printStackTrace();
        }
        catch (final ExecutionException e2) {
            e2.printStackTrace();
        }
        return null;
    }
    
    public static void glTaskAsync(final Runnable task) {
        Minecraft.func_71410_x().func_152344_a(task);
    }
    
    public static <T> ListenableFuture<T> glTaskAsync(final Callable<T> task) {
        return (ListenableFuture<T>)Minecraft.func_71410_x().func_152343_a((Callable)task);
    }
    
    public static void drawFullRectangleFit(final double x, final double y, final double width, final double height) {
        final int w = GL11.glGetTexLevelParameteri(3553, 0, 4096);
        final int h = GL11.glGetTexLevelParameteri(3553, 0, 4097);
        float ws = 1.0f;
        float hs = 1.0f;
        if (w > h) {
            hs = h / (float)w;
        }
        if (h > w) {
            ws = w / (float)h;
        }
        final double nw = width * ws;
        final double nh = height * hs;
        drawFullTexturedModalRect(x + (width - nw) / 2.0, y + (height - nh) / 2.0, nw, nh);
    }
    
    public static void drawTexturedModalRect(final double x, final double y, final double texX, final double texY, final double width, final double height) {
        final float n = 0.00390625f;
        final Tessellator tess = Tessellator.func_178181_a();
        final BufferBuilder vb = tess.func_178180_c();
        vb.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        vb.func_181662_b(x, y + height, RenderUtil.zLevel).func_187315_a(texX * n, (texY + height) * n).func_181675_d();
        vb.func_181662_b(x + width, y + height, RenderUtil.zLevel).func_187315_a((texX + width) * n, (texY + height) * n).func_181675_d();
        vb.func_181662_b(x + width, y, RenderUtil.zLevel).func_187315_a((texX + width) * n, texY * n).func_181675_d();
        vb.func_181662_b(x, y, RenderUtil.zLevel).func_187315_a(texX * n, texY * n).func_181675_d();
        tess.func_78381_a();
    }
    
    public static void drawFullTexturedModalRect(final double x, final double y, final double width, final double height) {
        final float n = 0.00390625f;
        final Tessellator tess = Tessellator.func_178181_a();
        final BufferBuilder vb = tess.func_178180_c();
        vb.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        vb.func_181662_b(x, y + height, RenderUtil.zLevel).func_187315_a(0.0, 1.0).func_181675_d();
        vb.func_181662_b(x + width, y + height, RenderUtil.zLevel).func_187315_a(1.0, 1.0).func_181675_d();
        vb.func_181662_b(x + width, y, RenderUtil.zLevel).func_187315_a(1.0, 0.0).func_181675_d();
        vb.func_181662_b(x, y, RenderUtil.zLevel).func_187315_a(0.0, 0.0).func_181675_d();
        tess.func_78381_a();
    }
    
    public static void drawColoredModalRect(final double x, final double y, final double width, final double height, final int rgb) {
        final float r = ColorHelper.getRed(rgb);
        final float g = ColorHelper.getGreen(rgb);
        final float b = ColorHelper.getBlue(rgb);
        final float a = ColorHelper.getAlpha(rgb);
        final float n = 0.00390625f;
        final Tessellator tess = Tessellator.func_178181_a();
        final BufferBuilder vb = tess.func_178180_c();
        vb.func_181668_a(7, DefaultVertexFormats.field_181706_f);
        vb.func_181662_b(x, y + height, RenderUtil.zLevel).func_181666_a(r, g, b, a).func_181675_d();
        vb.func_181662_b(x + width, y + height, RenderUtil.zLevel).func_181666_a(r, g, b, a).func_181675_d();
        vb.func_181662_b(x + width, y, RenderUtil.zLevel).func_181666_a(r, g, b, a).func_181675_d();
        vb.func_181662_b(x, y, RenderUtil.zLevel).func_181666_a(r, g, b, a).func_181675_d();
        tess.func_78381_a();
    }
    
    public static void drawTexturedModalRect(final double x, final double y, final double texX, final double texY, final double width, final double height, final double zLevel) {
        final float n = 0.00390625f;
        final Tessellator tess = Tessellator.func_178181_a();
        final BufferBuilder vb = tess.func_178180_c();
        vb.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        vb.func_181662_b(x, y + height, zLevel).func_187315_a(texX * n, (texY + height) * n).func_181675_d();
        vb.func_181662_b(x + width, y + height, zLevel).func_187315_a((texX + width) * n, (texY + height) * n).func_181675_d();
        vb.func_181662_b(x + width, y, zLevel).func_187315_a((texX + width) * n, texY * n).func_181675_d();
        vb.func_181662_b(x, y, zLevel).func_187315_a(texX * n, texY * n).func_181675_d();
        tess.func_78381_a();
    }
    
    public static void drawTexturedModalRect(final double xCoord, final double yCoord, final TextureAtlasSprite textureSprite, final double widthIn, final double heightIn) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        vertexbuffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        vertexbuffer.func_181662_b(xCoord, yCoord + heightIn, 0.0).func_187315_a((double)textureSprite.func_94209_e(), (double)textureSprite.func_94210_h()).func_181675_d();
        vertexbuffer.func_181662_b(xCoord + widthIn, yCoord + heightIn, 0.0).func_187315_a((double)textureSprite.func_94212_f(), (double)textureSprite.func_94210_h()).func_181675_d();
        vertexbuffer.func_181662_b(xCoord + widthIn, yCoord, 0.0).func_187315_a((double)textureSprite.func_94212_f(), (double)textureSprite.func_94206_g()).func_181675_d();
        vertexbuffer.func_181662_b(xCoord, yCoord, 0.0).func_187315_a((double)textureSprite.func_94209_e(), (double)textureSprite.func_94206_g()).func_181675_d();
        tessellator.func_78381_a();
    }
    
    public static void drawGradientRect(final double left, final double top, final double width, final double height, final int startColor, final int endColor) {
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
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        vertexbuffer.func_181668_a(7, DefaultVertexFormats.field_181706_f);
        vertexbuffer.func_181662_b(left + width, top, RenderUtil.zLevel).func_181666_a(f2, f3, f4, f).func_181675_d();
        vertexbuffer.func_181662_b(left, top, RenderUtil.zLevel).func_181666_a(f2, f3, f4, f).func_181675_d();
        vertexbuffer.func_181662_b(left, top + height, RenderUtil.zLevel).func_181666_a(f6, f7, f8, f5).func_181675_d();
        vertexbuffer.func_181662_b(left + width, top + height, RenderUtil.zLevel).func_181666_a(f6, f7, f8, f5).func_181675_d();
        tessellator.func_78381_a();
        GlStateManager.func_179103_j(7424);
        GlStateManager.func_179084_k();
        GlStateManager.func_179141_d();
        GlStateManager.func_179098_w();
    }
    
    public static void drawGradientRect(final double left, final double top, final double width, final double height, final int startColor, final int endColor, final double zLevel) {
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
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        vertexbuffer.func_181668_a(7, DefaultVertexFormats.field_181706_f);
        vertexbuffer.func_181662_b(left + width, top, zLevel).func_181666_a(f2, f3, f4, f).func_181675_d();
        vertexbuffer.func_181662_b(left, top, zLevel).func_181666_a(f2, f3, f4, f).func_181675_d();
        vertexbuffer.func_181662_b(left, top + height, zLevel).func_181666_a(f6, f7, f8, f5).func_181675_d();
        vertexbuffer.func_181662_b(left + width, top + height, zLevel).func_181666_a(f6, f7, f8, f5).func_181675_d();
        tessellator.func_78381_a();
        GlStateManager.func_179103_j(7424);
        GlStateManager.func_179084_k();
        GlStateManager.func_179141_d();
        GlStateManager.func_179098_w();
    }
    
    public static void drawTextRGBA(final FontRenderer font, final String s, final int x, final int y, final int r, final int g, final int b, final int a) {
        font.func_78276_b(s, x, y, Color.packARGB(r, g, b, a));
    }
    
    public static void drawLine(final Vector3 start, final Vector3 end, final int color, final float size) {
        GlStateManager.func_179141_d();
        GlStateManager.func_179147_l();
        GlStateManager.func_179090_x();
        Color.glColourRGBA(color);
        GL11.glPushMatrix();
        GL11.glLineWidth(size);
        GL11.glBegin(1);
        GL11.glVertex3d(start.x, start.y, start.z);
        GL11.glVertex3d(end.x, end.y, end.z);
        GL11.glEnd();
        GL11.glPopMatrix();
        GlStateManager.func_179098_w();
        Color.glColourRGBA(-1);
    }
    
    public static void drawBrokenLine(final int color, final float size, final Vector3... points) {
        GlStateManager.func_179141_d();
        GlStateManager.func_179147_l();
        GlStateManager.func_179090_x();
        Color.glColourRGBA(color);
        GL11.glPushMatrix();
        GL11.glLineWidth(size);
        GL11.glBegin(1);
        for (final Vector3 point : points) {
            GL11.glVertex3d(point.x, point.y, point.z);
        }
        GL11.glEnd();
        GL11.glPopMatrix();
        GlStateManager.func_179098_w();
        Color.glColourRGBA(-1);
    }
    
    public static void renderColorfulLightRayEffects(final double x, final double y, final double z, final Function<Integer, Integer> rgba, final long seed, final float progress, final int dstJump, final int countFancy, final int countNormal) {
        renderColorfulLightRayEffects(x, y, z, rgba, seed, progress, dstJump, 1.0f, countFancy, countNormal);
    }
    
    public static void renderLightRayEffects(final double x, final double y, final double z, final int rgba, final long seed, final float progress, final int dstJump, final int countFancy, final int countNormal) {
        renderLightRayEffects(x, y, z, rgba, seed, progress, dstJump, 1.0f, countFancy, countNormal);
    }
    
    public static void setGlClearColorFromInt(final int colorValue, final int opacity) {
        final int i = (colorValue & 0xFF0000) >> 16;
        final int j = (colorValue & 0xFF00) >> 8;
        final int k = colorValue & 0xFF;
        GlStateManager.func_179082_a(i / 255.0f, j / 255.0f, k / 255.0f, opacity / 255.0f);
    }
    
    public static void renderLightRayEffects(final double x, final double y, final double z, final int rgba, final long seed, final float progress, final int dstJump, final float scale, final int countFancy, final int countNormal) {
        RenderUtil.rand.setSeed(seed);
        GL11.glPushMatrix();
        GL11.glTranslated(x, y, z);
        final int fc = Minecraft.func_71410_x().field_71474_y.field_74347_j ? countFancy : countNormal;
        final Tessellator tes = Tessellator.func_178181_a();
        final BufferBuilder vb = tes.func_178180_c();
        final float r = ColorHelper.getRed(rgba);
        final float g = ColorHelper.getGreen(rgba);
        final float b = ColorHelper.getBlue(rgba);
        final float a = ColorHelper.getAlpha(rgba);
        RenderHelper.func_74518_a();
        GL11.glDisable(3553);
        GL11.glShadeModel(7425);
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 1);
        GL11.glDisable(3008);
        GL11.glDepthMask(false);
        GL11.glPushMatrix();
        for (int i = 0; i < fc; ++i) {
            GL11.glRotatef(RenderUtil.rand.nextFloat() * 360.0f, 1.0f, 0.0f, 0.0f);
            GL11.glRotatef(RenderUtil.rand.nextFloat() * 360.0f, 0.0f, 1.0f, 0.0f);
            GL11.glRotatef(RenderUtil.rand.nextFloat() * 360.0f, 0.0f, 0.0f, 1.0f);
            GL11.glRotatef(RenderUtil.rand.nextFloat() * 360.0f, 1.0f, 0.0f, 0.0f);
            GL11.glRotatef(RenderUtil.rand.nextFloat() * 360.0f, 0.0f, 1.0f, 0.0f);
            GL11.glRotatef(RenderUtil.rand.nextFloat() * 360.0f + progress * 360.0f, 0.0f, 0.0f, 1.0f);
            vb.func_181668_a(6, DefaultVertexFormats.field_181706_f);
            float fa = RenderUtil.rand.nextFloat() * 20.0f + 5.0f + a * 10.0f;
            float f4 = RenderUtil.rand.nextFloat() * 2.0f + 1.0f + a * 2.0f;
            fa /= 30.0f / (Math.min((float)dstJump, 10.0f * scale) / 10.0f);
            f4 /= 30.0f / (Math.min((float)dstJump, 10.0f * scale) / 10.0f);
            vb.func_181662_b(0.0, 0.0, 0.0).func_181666_a(r, g, b, (float)(int)(255.0f * a)).func_181675_d();
            vb.func_181662_b(-0.7 * f4, (double)fa, (double)(-0.5f * f4)).func_181666_a(r, g, b, 0.0f).func_181675_d();
            vb.func_181662_b(0.7 * f4, (double)fa, (double)(-0.5f * f4)).func_181666_a(r, g, b, 0.0f).func_181675_d();
            vb.func_181662_b(0.0, (double)fa, (double)(1.0f * f4)).func_181666_a(r, g, b, 0.0f).func_181675_d();
            vb.func_181662_b(-0.7 * f4, (double)fa, (double)(-0.5f * f4)).func_181666_a(r, g, b, 0.0f).func_181675_d();
            tes.func_78381_a();
        }
        GL11.glPopMatrix();
        GL11.glDepthMask(true);
        GL11.glBlendFunc(770, 771);
        GL11.glShadeModel(7424);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glEnable(3553);
        GL11.glEnable(3008);
        RenderHelper.func_74519_b();
        GL11.glPopMatrix();
    }
    
    public static void renderColorfulLightRayEffects(final double x, final double y, final double z, final Function<Integer, Integer> rgba, final long seed, final float progress, final int dstJump, final float scale, final int countFancy, final int countNormal) {
        RenderUtil.rand.setSeed(seed);
        GL11.glPushMatrix();
        GL11.glTranslated(x, y, z);
        final int fc = Minecraft.func_71410_x().field_71474_y.field_74347_j ? countFancy : countNormal;
        final Tessellator tes = Tessellator.func_178181_a();
        final BufferBuilder vb = tes.func_178180_c();
        RenderHelper.func_74518_a();
        GL11.glDisable(3553);
        GL11.glShadeModel(7425);
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 1);
        GL11.glDisable(3008);
        GL11.glDepthMask(false);
        GL11.glPushMatrix();
        for (int i = 0; i < fc; ++i) {
            final int irgba = rgba.apply(i);
            final float r = ColorHelper.getRed(irgba);
            final float g = ColorHelper.getGreen(irgba);
            final float b = ColorHelper.getBlue(irgba);
            final float a = ColorHelper.getAlpha(irgba);
            GL11.glRotatef(RenderUtil.rand.nextFloat() * 360.0f, 1.0f, 0.0f, 0.0f);
            GL11.glRotatef(RenderUtil.rand.nextFloat() * 360.0f, 0.0f, 1.0f, 0.0f);
            GL11.glRotatef(RenderUtil.rand.nextFloat() * 360.0f, 0.0f, 0.0f, 1.0f);
            GL11.glRotatef(RenderUtil.rand.nextFloat() * 360.0f, 1.0f, 0.0f, 0.0f);
            GL11.glRotatef(RenderUtil.rand.nextFloat() * 360.0f, 0.0f, 1.0f, 0.0f);
            GL11.glRotatef(RenderUtil.rand.nextFloat() * 360.0f + progress * 360.0f, 0.0f, 0.0f, 1.0f);
            vb.func_181668_a(6, DefaultVertexFormats.field_181706_f);
            float fa = RenderUtil.rand.nextFloat() * 20.0f + 5.0f + a * 10.0f;
            float f4 = RenderUtil.rand.nextFloat() * 2.0f + 1.0f + a * 2.0f;
            fa /= 30.0f / (Math.min((float)dstJump, 10.0f * scale) / 10.0f);
            f4 /= 30.0f / (Math.min((float)dstJump, 10.0f * scale) / 10.0f);
            vb.func_181662_b(0.0, 0.0, 0.0).func_181666_a(r, g, b, (float)(int)(255.0f * a)).func_181675_d();
            vb.func_181662_b(-0.7 * f4, (double)fa, (double)(-0.5f * f4)).func_181666_a(r, g, b, 0.0f).func_181675_d();
            vb.func_181662_b(0.7 * f4, (double)fa, (double)(-0.5f * f4)).func_181666_a(r, g, b, 0.0f).func_181675_d();
            vb.func_181662_b(0.0, (double)fa, (double)(1.0f * f4)).func_181666_a(r, g, b, 0.0f).func_181675_d();
            vb.func_181662_b(-0.7 * f4, (double)fa, (double)(-0.5f * f4)).func_181666_a(r, g, b, 0.0f).func_181675_d();
            tes.func_78381_a();
        }
        GL11.glPopMatrix();
        GL11.glDepthMask(true);
        GL11.glBlendFunc(770, 771);
        GL11.glDisable(3042);
        GL11.glShadeModel(7424);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glEnable(3553);
        GL11.glEnable(3008);
        RenderHelper.func_74519_b();
        GL11.glPopMatrix();
    }
    
    public static void drawHorizontalGradientRect(final float left, final float top, final float width, final float height, final int startColor, final int endColor) {
        final float f = (startColor >> 24 & 0xFF) / 255.0f;
        final float f2 = (startColor >> 16 & 0xFF) / 255.0f;
        final float f3 = (startColor >> 8 & 0xFF) / 255.0f;
        final float f4 = (startColor & 0xFF) / 255.0f;
        final float f5 = (endColor >> 24 & 0xFF) / 255.0f;
        final float f6 = (endColor >> 16 & 0xFF) / 255.0f;
        final float f7 = (endColor >> 8 & 0xFF) / 255.0f;
        final float f8 = (endColor & 0xFF) / 255.0f;
        final float right = left + width;
        final float bottom = top + height;
        GlStateManager.func_179090_x();
        GlStateManager.func_179147_l();
        GlStateManager.func_179118_c();
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        GlStateManager.func_179103_j(7425);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder bufferbuilder = tessellator.func_178180_c();
        bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181706_f);
        bufferbuilder.func_181662_b((double)right, (double)top, 0.0).func_181666_a(f2, f3, f4, f).func_181675_d();
        bufferbuilder.func_181662_b((double)left, (double)top, 0.0).func_181666_a(f2, f3, f4, f).func_181675_d();
        bufferbuilder.func_181662_b((double)left, (double)bottom, 0.0).func_181666_a(f6, f7, f8, f5).func_181675_d();
        bufferbuilder.func_181662_b((double)right, (double)bottom, 0.0).func_181666_a(f6, f7, f8, f5).func_181675_d();
        tessellator.func_78381_a();
        GlStateManager.func_179103_j(7424);
        GlStateManager.func_179084_k();
        GlStateManager.func_179141_d();
        GlStateManager.func_179098_w();
    }
    
    public static void drawVerticalGradientRect(final float left, final float top, final float width, final float height, final int startColor, final int endColor) {
        final float f = (startColor >> 24 & 0xFF) / 255.0f;
        final float f2 = (startColor >> 16 & 0xFF) / 255.0f;
        final float f3 = (startColor >> 8 & 0xFF) / 255.0f;
        final float f4 = (startColor & 0xFF) / 255.0f;
        final float f5 = (endColor >> 24 & 0xFF) / 255.0f;
        final float f6 = (endColor >> 16 & 0xFF) / 255.0f;
        final float f7 = (endColor >> 8 & 0xFF) / 255.0f;
        final float f8 = (endColor & 0xFF) / 255.0f;
        final float right = left + width;
        final float bottom = top + height;
        GlStateManager.func_179090_x();
        GlStateManager.func_179147_l();
        GlStateManager.func_179118_c();
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        GlStateManager.func_179103_j(7425);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder bufferbuilder = tessellator.func_178180_c();
        bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181706_f);
        bufferbuilder.func_181662_b((double)right, (double)top, 0.0).func_181666_a(f6, f7, f8, f5).func_181675_d();
        bufferbuilder.func_181662_b((double)left, (double)top, 0.0).func_181666_a(f2, f3, f4, f).func_181675_d();
        bufferbuilder.func_181662_b((double)left, (double)bottom, 0.0).func_181666_a(f2, f3, f4, f).func_181675_d();
        bufferbuilder.func_181662_b((double)right, (double)bottom, 0.0).func_181666_a(f6, f7, f8, f5).func_181675_d();
        tessellator.func_78381_a();
        GlStateManager.func_179103_j(7424);
        GlStateManager.func_179084_k();
        GlStateManager.func_179141_d();
        GlStateManager.func_179098_w();
    }
    
    static {
        RenderUtil.zLevel = 0.0;
        rand = new Random();
    }
    
    public static class PlayerRenderUtil
    {
        public static void rotateIfSneaking(final EntityPlayer player) {
            if (player.func_70093_af()) {
                applySneakingRotation();
            }
        }
        
        public static void applySneakingRotation() {
            GlStateManager.func_179109_b(0.0f, 0.2f, 0.0f);
            GlStateManager.func_179114_b(28.647888f, 1.0f, 0.0f, 0.0f);
        }
        
        public static void translateToHeadLevel(final EntityPlayer player) {
            GlStateManager.func_179109_b(0.0f, -player.getDefaultEyeHeight(), 0.0f);
            if (player.func_70093_af()) {
                GlStateManager.func_179109_b(0.25f * MathHelper.func_76126_a(player.field_70125_A * 3.1415927f / 180.0f), 0.25f * MathHelper.func_76134_b(player.field_70125_A * 3.1415927f / 180.0f), 0.0f);
            }
        }
        
        public static void translateToFace() {
            GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179114_b(180.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179109_b(0.0f, -4.35f, -1.27f);
        }
        
        public static void defaultTransforms() {
            GlStateManager.func_179137_b(0.0, 3.0, 1.0);
            GlStateManager.func_179139_a(0.55, 0.55, 0.55);
        }
        
        public static void translateToChest() {
            GlStateManager.func_179114_b(180.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179109_b(0.0f, -3.2f, -0.85f);
        }
    }
}
