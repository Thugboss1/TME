// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.util;

public class MathUtils
{
    public static final float PI = 3.1415927f;
    public static final float PI2 = 6.2831855f;
    public static final float PId2 = 1.5707964f;
    private static final float[] ASIN_TABLE;
    
    public static float asin(final float value) {
        return MathUtils.ASIN_TABLE[(int)((value + 1.0f) * 32767.5) & 0xFFFF];
    }
    
    public static float acos(final float value) {
        return 1.5707964f - MathUtils.ASIN_TABLE[(int)((value + 1.0f) * 32767.5) & 0xFFFF];
    }
    
    public static int getAverage(final int[] vals) {
        if (vals.length <= 0) {
            return 0;
        }
        final int sum = getSum(vals);
        final int avg = sum / vals.length;
        return avg;
    }
    
    public static int getSum(final int[] vals) {
        if (vals.length <= 0) {
            return 0;
        }
        int sum = 0;
        for (int i = 0; i < vals.length; ++i) {
            final int val = vals[i];
            sum += val;
        }
        return sum;
    }
    
    public static int roundDownToPowerOfTwo(final int val) {
        final int po2 = rk.c(val);
        if (val == po2) {
            return po2;
        }
        return po2 / 2;
    }
    
    public static boolean equalsDelta(final float f1, final float f2, final float delta) {
        return Math.abs(f1 - f2) <= delta;
    }
    
    public static float toDeg(final float angle) {
        return angle * 180.0f / rk.PI;
    }
    
    public static float toRad(final float angle) {
        return angle / 180.0f * rk.PI;
    }
    
    public static float roundToFloat(final double d) {
        return (float)(Math.round(d * 1.0E8) / 1.0E8);
    }
    
    static {
        ASIN_TABLE = new float[65536];
        for (int i = 0; i < 65536; ++i) {
            MathUtils.ASIN_TABLE[i] = (float)Math.asin(i / 32767.5 - 1.0);
        }
        for (int i = -1; i < 2; ++i) {
            MathUtils.ASIN_TABLE[(int)((i + 1.0) * 32767.5) & 0xFFFF] = (float)Math.asin(i);
        }
    }
}
