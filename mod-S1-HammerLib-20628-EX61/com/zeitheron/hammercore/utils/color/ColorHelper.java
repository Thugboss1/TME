// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.color;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.GlStateManager;

public class ColorHelper
{
    public static String getColorName(final int rgb) {
        return ColorNamePicker.getColorNameFromHex(rgb);
    }
    
    public static int getColorByName(final String name) {
        final Integer i = ColorNamePicker.trySearchColorFor(name);
        return (i != null) ? i : 16777215;
    }
    
    public static void glColor1ia(final int argb) {
        GlStateManager.func_179131_c(getRed(argb), getGreen(argb), getBlue(argb), getAlpha(argb));
    }
    
    public static void glColor1i(final int argb) {
        GlStateManager.func_179124_c(getRed(argb), getGreen(argb), getBlue(argb));
    }
    
    public static int multiply(final int argb, final float multi) {
        return packARGB(getAlpha(argb) * multi, getRed(argb) * multi, getGreen(argb) * multi, getBlue(argb) * multi);
    }
    
    public static int packARGB(final float a, final float r, final float g, final float b) {
        return (int)(a * 255.0f) << 24 | (int)(r * 255.0f) << 16 | (int)(g * 255.0f) << 8 | (int)(b * 255.0f);
    }
    
    public static int packRGB(final float r, final float g, final float b) {
        return (int)(r * 255.0f) << 16 | (int)(g * 255.0f) << 8 | (int)(b * 255.0f);
    }
    
    public static int packARGB(final int a, final int r, final int g, final int b) {
        return a << 24 | r << 16 | b << 8 | b;
    }
    
    public static int packRGB(final int r, final int g, final int b) {
        return r << 16 | b << 8 | b;
    }
    
    public static float getAlpha(final int rgb) {
        return (rgb >> 24 & 0xFF) / 255.0f;
    }
    
    public static float getRed(final int rgb) {
        return (rgb >> 16 & 0xFF) / 255.0f;
    }
    
    public static float getGreen(final int rgb) {
        return (rgb >> 8 & 0xFF) / 255.0f;
    }
    
    public static float getBlue(final int rgb) {
        return (rgb >> 0 & 0xFF) / 255.0f;
    }
    
    public static float getBrightnessF(final int rgb) {
        return getRed(rgb) * getGreen(rgb) * getBlue(rgb);
    }
    
    public static int getBrightnessRGB(final int rgb) {
        final int bri = (int)(getBrightnessF(rgb) * 255.0f);
        return bri << 16 | bri << 8 | bri;
    }
    
    @SideOnly(Side.CLIENT)
    public static void gl(final int rgba) {
        GlStateManager.func_179131_c(getRed(rgba), getGreen(rgba), getBlue(rgba), getAlpha(rgba));
    }
    
    public static int interpolateSine(final int a, final int b, final float progress) {
        return interpolate(a, b, (progress <= 0.0f) ? 0.0f : ((progress >= 1.0f) ? 1.0f : ((float)Math.sin(Math.toRadians(progress * 90.0f)))));
    }
    
    public static int interpolate(final int a, final int b, final float progress) {
        final float rs = getRed(a) * (1.0f - progress) + getRed(b) * progress;
        final float gs = getGreen(a) * (1.0f - progress) + getGreen(b) * progress;
        final float bs = getBlue(a) * (1.0f - progress) + getBlue(b) * progress;
        final float as = getAlpha(a) * (1.0f - progress) + getAlpha(b) * progress;
        return packARGB(as, rs, gs, bs);
    }
}
