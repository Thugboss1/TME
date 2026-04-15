// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.util.helpers;

import java.util.Random;

public final class MathHelper
{
    public static final Random RANDOM;
    public static final double PHI = 1.618034;
    public static final double[] SIN_TABLE;
    
    private MathHelper() {
    }
    
    public static double sin(final double d) {
        return MathHelper.SIN_TABLE[(int)((float)d * 10430.378f) & 0xFFFF];
    }
    
    public static double cos(final double d) {
        return MathHelper.SIN_TABLE[(int)((float)d * 10430.378f + 16384.0f) & 0xFFFF];
    }
    
    public static int clamp(final int a, final int min, final int max) {
        return (a < min) ? min : ((a > max) ? max : a);
    }
    
    public static float clamp(final float a, final float min, final float max) {
        return (a < min) ? min : ((a > max) ? max : a);
    }
    
    public static double clamp(final double a, final double min, final double max) {
        return (a < min) ? min : ((a > max) ? max : a);
    }
    
    public static float approachLinear(final float a, final float b, final float max) {
        return (a > b) ? ((a - b < max) ? b : (a - max)) : ((b - a < max) ? b : (a + max));
    }
    
    public static double approachLinear(final double a, final double b, final double max) {
        return (a > b) ? ((a - b < max) ? b : (a - max)) : ((b - a < max) ? b : (a + max));
    }
    
    public static float interpolate(final float a, final float b, final float d) {
        return a + (b - a) * d;
    }
    
    public static double interpolate(final double a, final double b, final double d) {
        return a + (b - a) * d;
    }
    
    public static double approachExp(final double a, final double b, final double ratio) {
        return a + (b - a) * ratio;
    }
    
    public static double approachExp(final double a, final double b, final double ratio, final double cap) {
        double d = (b - a) * ratio;
        if (Math.abs(d) > cap) {
            d = Math.signum(d) * cap;
        }
        return a + d;
    }
    
    public static double retreatExp(final double a, final double b, final double c, final double ratio, final double kick) {
        final double d = (Math.abs(c - a) + kick) * ratio;
        if (d > Math.abs(b - a)) {
            return b;
        }
        return a + Math.signum(b - a) * d;
    }
    
    public static double clip(double value, final double min, final double max) {
        if (value > max) {
            value = max;
        }
        else if (value < min) {
            value = min;
        }
        return value;
    }
    
    public static boolean between(final double a, final double x, final double b) {
        return a <= x && x <= b;
    }
    
    public static int approachExpI(final int a, final int b, final double ratio) {
        final int r = (int)Math.round(approachExp(a, b, ratio));
        return (r == a) ? b : r;
    }
    
    public static int retreatExpI(final int a, final int b, final int c, final double ratio, final int kick) {
        final int r = (int)Math.round(retreatExp(a, b, c, ratio, kick));
        return (r == a) ? b : r;
    }
    
    public static int round(final double d) {
        return (int)(d + 0.5);
    }
    
    public static int ceil(final double d) {
        return (int)(d + 0.9999);
    }
    
    public static int floor(final double d) {
        final int i = (int)d;
        return (d < i) ? (i - 1) : i;
    }
    
    public static float minF(final float a, final float b) {
        return (a < b) ? a : b;
    }
    
    public static float minF(final int a, final float b) {
        return (a < b) ? ((float)a) : b;
    }
    
    public static float minF(final float a, final int b) {
        return (a < b) ? a : ((float)b);
    }
    
    public static float maxF(final float a, final float b) {
        return (a > b) ? a : b;
    }
    
    public static float maxF(final int a, final float b) {
        return (a > b) ? ((float)a) : b;
    }
    
    public static float maxF(final float a, final int b) {
        return (a > b) ? a : ((float)b);
    }
    
    public static double maxAbs(double a, double b) {
        if (a < 0.0) {
            a = -a;
        }
        if (b < 0.0) {
            b = -b;
        }
        return (a > b) ? a : b;
    }
    
    public static int setBit(int mask, final int bit, final boolean value) {
        mask |= (value ? 1 : 0) << bit;
        return mask;
    }
    
    public static boolean isBitSet(final int mask, final int bit) {
        return (mask & 1 << bit) != 0x0;
    }
    
    static {
        RANDOM = new Random();
        SIN_TABLE = new double[65536];
        for (int i = 0; i < 65536; ++i) {
            MathHelper.SIN_TABLE[i] = Math.sin(i / 65536.0 * 2.0 * 3.141592653589793);
        }
        MathHelper.SIN_TABLE[0] = 0.0;
        MathHelper.SIN_TABLE[16384] = 1.0;
        MathHelper.SIN_TABLE[32768] = 0.0;
        MathHelper.SIN_TABLE[49152] = -1.0;
    }
}
