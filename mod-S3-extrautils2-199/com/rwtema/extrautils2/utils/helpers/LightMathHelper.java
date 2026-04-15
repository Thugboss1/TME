// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.helpers;

import net.minecraft.util.math.MathHelper;

public class LightMathHelper
{
    static float[] APPROX_SQRT;
    
    public static float approxSqrt(final float v, final float r) {
        if (v <= 0.0f) {
            return 0.0f;
        }
        if (v >= r) {
            return 1.0f;
        }
        return LightMathHelper.APPROX_SQRT[(int)(v / r * 4096.0f) & 0xFFF];
    }
    
    public static float[] norm(final float a, final float b, final float c) {
        final float a2 = a * a;
        final float b2 = b * b;
        final float c2 = c * c;
        final float r = a2 + b2 + c2;
        return new float[] { approxSqrt(a2, r) * Math.signum(a), approxSqrt(b2, r) * Math.signum(b), approxSqrt(c2, r) * Math.signum(c) };
    }
    
    public static float partialDist(final float x, final float y, final float z, final float r) {
        return approxSqrt(x * x + y * y + z * z, r * r);
    }
    
    static {
        LightMathHelper.APPROX_SQRT = new float[4096];
        for (int i = 0; i < LightMathHelper.APPROX_SQRT.length; ++i) {
            LightMathHelper.APPROX_SQRT[i] = MathHelper.func_76129_c(i / 4096.0f);
        }
    }
}
