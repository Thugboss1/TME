// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.helpers;

import net.minecraft.util.math.MathHelper;

public class ColorHelper
{
    public static int getA(final int col) {
        return (col & 0xFF000000) >>> 24;
    }
    
    public static int getR(final int col) {
        return (col & 0xFF0000) >> 16;
    }
    
    public static int getG(final int col) {
        return (col & 0xFF00) >> 8;
    }
    
    public static int getB(final int col) {
        return col & 0xFF;
    }
    
    public static float getRF(final int col) {
        return getR(col) / 255.0f;
    }
    
    public static float getGF(final int col) {
        return getG(col) / 255.0f;
    }
    
    public static float getBF(final int col) {
        return getB(col) / 255.0f;
    }
    
    public static float getAF(final int col) {
        return getA(col) / 255.0f;
    }
    
    public static int makeAlphaWhite(final int alpha) {
        if (alpha <= 0) {
            return 0;
        }
        if (alpha >= 255) {
            return -1;
        }
        return (alpha & 0xFF) << 24 | 0xFFFFFF;
    }
    
    public static int color(final int r, final int g, final int b, final int a) {
        return (a & 0xFF) << 24 | (r & 0xFF) << 16 | (g & 0xFF) << 8 | (b & 0xFF);
    }
    
    public static float[] colToFloat(final int rgb) {
        return new float[] { getA(rgb) / 255.0f, getR(rgb) / 255.0f, getG(rgb) / 255.0f, getB(rgb) / 255.0f };
    }
    
    public static int floatsToCol(final float[] rgb) {
        return color((int)(rgb[1] * 255.0f), (int)(rgb[2] * 255.0f), (int)(rgb[3] * 255.0f), (int)(rgb[0] * 255.0f));
    }
    
    public static int brightness(final int col) {
        return brightness(getR(col), getG(col), getB(col));
    }
    
    public static int brightness(final int r, final int g, final int b) {
        return r * 109 + g * 366 + b * 37 >> 9;
    }
    
    public static int makeGray(final int b) {
        return color(b, b, b, 255);
    }
    
    public static int colorClamp(final float r, final float g, final float b, final float a) {
        return color(clamp(r), clamp(g), clamp(b), clamp(a));
    }
    
    public static int clamp(final float f) {
        return MathHelper.func_76125_a((int)(f * 255.0f), 0, 255);
    }
    
    public static int multShade(final int input, final float perc) {
        if (perc >= 1.0f || input == 0) {
            return input;
        }
        if (perc <= 0.0f) {
            return input & 0xFF000000;
        }
        return color(Math.round(getR(input) * perc), Math.round(getG(input) * perc), Math.round(getB(input) * perc), getA(input));
    }
    
    public static int alpha(final int color, final float alpha) {
        if (alpha == 0.0f) {
            return 0;
        }
        final float af = getAF(color);
        if (af == 0.0f) {
            return 0;
        }
        return colorClamp(getRF(color), getGF(color), getBF(color), af * alpha);
    }
}
