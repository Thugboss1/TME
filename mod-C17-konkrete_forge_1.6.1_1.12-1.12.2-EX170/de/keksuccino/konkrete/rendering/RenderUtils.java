// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.rendering;

import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.DynamicTexture;
import java.awt.Color;
import java.awt.image.BufferedImage;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;

public class RenderUtils
{
    private static ResourceLocation WHITE;
    private static ResourceLocation BLANK;
    
    public static ResourceLocation getWhiteImageResource() {
        if (RenderUtils.WHITE != null) {
            return RenderUtils.WHITE;
        }
        if (Minecraft.func_71410_x().func_110434_K() == null) {
            return null;
        }
        final BufferedImage i = new BufferedImage(1, 1, 2);
        i.setRGB(0, 0, Color.WHITE.getRGB());
        final ResourceLocation r = Minecraft.func_71410_x().func_110434_K().func_110578_a("whiteback", new DynamicTexture(i));
        return RenderUtils.WHITE = r;
    }
    
    public static ResourceLocation getBlankImageResource() {
        if (RenderUtils.BLANK != null) {
            return RenderUtils.BLANK;
        }
        if (Minecraft.func_71410_x().func_110434_K() == null) {
            return null;
        }
        final BufferedImage i = new BufferedImage(1, 1, 2);
        i.setRGB(0, 0, new Color(255, 255, 255, 0).getRGB());
        final ResourceLocation r = Minecraft.func_71410_x().func_110434_K().func_110578_a("blankback", new DynamicTexture(i));
        return RenderUtils.BLANK = r;
    }
    
    public static void setScale(final float scale) {
        GlStateManager.func_179147_l();
        GlStateManager.func_179094_E();
        GlStateManager.func_179152_a(scale, scale, scale);
    }
    
    public static void postScale() {
        GlStateManager.func_179121_F();
    }
    
    public static void doubleBlit(final double x, final double y, final float f1, final float f2, final int w, final int h) {
        innerDoubleBlit(x, x + w, y, y + h, 0, (f1 + 0.0f) / w, (f1 + w) / w, (f2 + 0.0f) / h, (f2 + h) / h);
    }
    
    public static void innerDoubleBlit(final double x, final double xEnd, final double y, final double yEnd, final int z, final float f1, final float f2, final float f3, final float f4) {
        final Tessellator tesselator = Tessellator.func_178181_a();
        final BufferBuilder bufferbuilder = tesselator.func_178180_c();
        bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        bufferbuilder.func_181662_b(x, yEnd, (double)z).func_187315_a((double)f1, (double)f4).func_181675_d();
        bufferbuilder.func_181662_b(xEnd, yEnd, (double)z).func_187315_a((double)f2, (double)f4).func_181675_d();
        bufferbuilder.func_181662_b(xEnd, y, (double)z).func_187315_a((double)f2, (double)f3).func_181675_d();
        bufferbuilder.func_181662_b(x, y, (double)z).func_187315_a((double)f1, (double)f3).func_181675_d();
        tesselator.func_78381_a();
    }
    
    public static Color getColorFromHexString(String hex) {
        try {
            hex = hex.replace("#", "");
            if (hex.length() == 6) {
                return new Color(Integer.valueOf(hex.substring(0, 2), 16), Integer.valueOf(hex.substring(2, 4), 16), Integer.valueOf(hex.substring(4, 6), 16));
            }
            if (hex.length() == 8) {
                return new Color(Integer.valueOf(hex.substring(0, 2), 16), Integer.valueOf(hex.substring(2, 4), 16), Integer.valueOf(hex.substring(4, 6), 16), Integer.valueOf(hex.substring(6, 8), 16));
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public static void setZLevelPre(final int zLevel) {
        GlStateManager.func_179101_C();
        GlStateManager.func_179097_i();
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(0.0, 0.0, (double)zLevel);
    }
    
    public static void setZLevelPost() {
        GlStateManager.func_179121_F();
        GlStateManager.func_179091_B();
        GlStateManager.func_179126_j();
    }
    
    public static void bindTexture(final ResourceLocation texture, final boolean depthTest) {
        Minecraft.func_71410_x().func_110434_K().func_110577_a(texture);
        GlStateManager.func_179147_l();
        if (depthTest) {
            GlStateManager.func_179126_j();
        }
    }
    
    public static void bindTexture(final ResourceLocation texture) {
        bindTexture(texture, false);
    }
    
    public static void fill(float minX, float minY, float maxX, float maxY, final int color, final float opacity) {
        if (minX < maxX) {
            final float i = minX;
            minX = maxX;
            maxX = i;
        }
        if (minY < maxY) {
            final float j = minY;
            minY = maxY;
            maxY = j;
        }
        final float r = (color >> 16 & 0xFF) / 255.0f;
        final float g = (color >> 8 & 0xFF) / 255.0f;
        final float b = (color & 0xFF) / 255.0f;
        float a = (color >> 24 & 0xFF) / 255.0f;
        a *= opacity;
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder bb = tessellator.func_178180_c();
        GlStateManager.func_179147_l();
        GlStateManager.func_179090_x();
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        GlStateManager.func_179131_c(r, g, b, a);
        bb.func_181668_a(7, DefaultVertexFormats.field_181705_e);
        bb.func_181662_b((double)minX, (double)maxY, 0.0).func_181675_d();
        bb.func_181662_b((double)maxX, (double)maxY, 0.0).func_181675_d();
        bb.func_181662_b((double)maxX, (double)minY, 0.0).func_181675_d();
        bb.func_181662_b((double)minX, (double)minY, 0.0).func_181675_d();
        tessellator.func_78381_a();
        GlStateManager.func_179098_w();
        GlStateManager.func_179084_k();
    }
    
    public static void enableScissor(final int x, final int y, final int width, final int height) {
        GL11.glEnable(3089);
        GL11.glScissor(x, y, width, height);
    }
    
    public static void disableScissor() {
        GL11.glDisable(3089);
    }
    
    static {
        RenderUtils.WHITE = null;
        RenderUtils.BLANK = null;
    }
}
