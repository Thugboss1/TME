// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.helpers;

public class CIELabHelper
{
    private static final float DELTA = 0.20689656f;
    private static final float DELTA2 = 0.042806186f;
    private static final float DELTA3 = 0.008856452f;
    private static final float xr = 0.964221f;
    private static final float yr = 1.0f;
    private static final float zr = 0.825211f;
    private static final double EPS = 0.06475065;
    
    public static int changeColor(final int inputColor, final int targetColor) {
        final float[] a = rgb2lab(inputColor, new float[3]);
        final float[] b = rgb2lab(targetColor, new float[3]);
        final float[] rgb = new float[3];
        lab2rgb((a[0] + 3.0f * b[0]) / 4.0f, b[1], b[2], rgb);
        return ColorHelper.colorClamp(rgb[0], rgb[1], rgb[2], ColorHelper.getAF(inputColor));
    }
    
    public static float[] lab2rgb(final float l, final float la, final float lb, final float[] rgb) {
        final float Ls = (l - 0.5f) / 2.55f;
        final float as = la - 0.5f;
        final float bs = lb - 0.5f;
        final float fy = (Ls + 16.0f) / 116.0f;
        final float fx = fy + as / 500.0f;
        final float fz = fy - bs / 200.0f;
        final float xr = applyFInv(fx);
        final float yr = applyFInv(fy);
        final float zr = applyFInv(fz);
        final float X = xr * 0.964221f;
        final float Y = yr * 1.0f;
        final float Z = zr * 0.825211f;
        final float r = clamp(3.1340513f * X - 1.6170278f * Y - 0.4906522f * Z);
        final float g = clamp(-0.97876275f * X + 1.9161422f * Y + 0.03344963f * Z);
        final float b = clamp(0.07194258f * X - 0.2289712f * Y + 1.4052184f * Z);
        rgb[0] = applyGInv(r);
        rgb[1] = applyGInv(g);
        rgb[2] = applyGInv(b);
        return rgb;
    }
    
    public static float clamp(final float x) {
        if (x < 0.0f) {
            return 0.0f;
        }
        if (x > 1.0f) {
            return 1.0f;
        }
        return x;
    }
    
    public static float[] rgb2lab(final int col, final float[] lab) {
        return rgb2lab(ColorHelper.getRF(col), ColorHelper.getGF(col), ColorHelper.getBF(col), lab);
    }
    
    public static float[] rgb2lab(float r, float g, float b, final float[] lab) {
        r = applyG(r);
        g = applyG(g);
        b = applyG(b);
        final float X = 0.43605202f * r + 0.3850816f * g + 0.14308742f * b;
        final float Y = 0.22249159f * r + 0.71688604f * g + 0.060621485f * b;
        final float Z = 0.013929122f * r + 0.097097f * g + 0.7141855f * b;
        final float xr = X / 0.964221f;
        final float yr = Y / 1.0f;
        final float zr = Z / 0.825211f;
        final float fx = applyF(xr);
        final float fy = applyF(yr);
        final float fz = applyF(zr);
        final float Ls = 116.0f * fy - 16.0f;
        final float as = 500.0f * (fx - fy);
        final float bs = 200.0f * (fy - fz);
        lab[0] = 2.55f * Ls + 0.5f;
        lab[1] = as + 0.5f;
        lab[2] = bs + 0.5f;
        return lab;
    }
    
    private static float applyG(final float t) {
        if (t <= 0.06475065) {
            return t / 12.0f;
        }
        return (float)Math.pow((t + 0.055) / 1.055, 2.4);
    }
    
    private static float applyGInv(final float t) {
        if (t <= 0.005395887500000001) {
            return t * 12.0f;
        }
        return (float)(Math.pow(t, 0.4166666666666667) * 1.055 - 0.055);
    }
    
    private static float applyF(final float xr) {
        float x;
        if (xr > 0.008856452f) {
            x = (float)Math.pow(xr, 0.3333333333333333);
        }
        else {
            x = xr / 0.12841856f + 0.13793103f;
        }
        return x;
    }
    
    private static float applyFInv(final float x) {
        float xr;
        if (x > 0.20689656f) {
            xr = (float)Math.pow(x, 3.0);
        }
        else {
            xr = 0.12841856f * (x - 0.13793103f);
        }
        return xr;
    }
    
    public static float[] lab2rgb(final float[] labf, final float[] rgb) {
        return lab2rgb(labf[0], labf[1], labf[2], rgb);
    }
}
