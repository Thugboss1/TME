// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.math;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;

public class MathHelper
{
    public static final double phi = 1.618033988749894;
    public static final double pi = 3.141592653589793;
    public static final double todeg = 57.29577951308232;
    public static final double torad = 0.017453292519943;
    public static final double sqrt2 = 1.414213562373095;
    public static double[] SIN_TABLE;
    
    public static double sin(final double d) {
        return MathHelper.SIN_TABLE[(int)((float)d * 10430.378f) & 0xFFFF];
    }
    
    public static double cos(final double d) {
        return MathHelper.SIN_TABLE[(int)((float)d * 10430.378f + 16384.0f) & 0xFFFF];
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
        if (value < min) {
            value = min;
        }
        return value;
    }
    
    public static float clip(float value, final float min, final float max) {
        if (value > max) {
            value = max;
        }
        if (value < min) {
            value = min;
        }
        return value;
    }
    
    public static int clip(int value, final int min, final int max) {
        if (value > max) {
            value = max;
        }
        if (value < min) {
            value = min;
        }
        return value;
    }
    
    public static double map(final double valueIn, final double inMin, final double inMax, final double outMin, final double outMax) {
        return (valueIn - inMin) * (outMax - outMin) / (inMax - inMin) + outMin;
    }
    
    public static float map(final float valueIn, final float inMin, final float inMax, final float outMin, final float outMax) {
        return (valueIn - inMin) * (outMax - outMin) / (inMax - inMin) + outMin;
    }
    
    public static double round(final double number, final double multiplier) {
        return Math.round(number * multiplier) / multiplier;
    }
    
    public static float round(final float number, final float multiplier) {
        return Math.round(number * multiplier) / multiplier;
    }
    
    public static boolean between(final double min, final double value, final double max) {
        return min <= value && value <= max;
    }
    
    public static int approachExpI(final int a, final int b, final double ratio) {
        final int r = (int)Math.round(approachExp(a, b, ratio));
        return (r == a) ? b : r;
    }
    
    public static int retreatExpI(final int a, final int b, final int c, final double ratio, final int kick) {
        final int r = (int)Math.round(retreatExp(a, b, c, ratio, kick));
        return (r == a) ? b : r;
    }
    
    public static int floor(final double d) {
        return net.minecraft.util.math.MathHelper.func_76128_c(d);
    }
    
    public static int floor(final float d) {
        return net.minecraft.util.math.MathHelper.func_76141_d(d);
    }
    
    public static int ceil(final double d) {
        return net.minecraft.util.math.MathHelper.func_76143_f(d);
    }
    
    public static int ceil(final float d) {
        return net.minecraft.util.math.MathHelper.func_76123_f(d);
    }
    
    public static float sqrt(final float f) {
        return net.minecraft.util.math.MathHelper.func_76129_c(f);
    }
    
    public static float sqrt(final double f) {
        return net.minecraft.util.math.MathHelper.func_76133_a(f);
    }
    
    public static int roundAway(final double d) {
        return (int)((d < 0.0) ? Math.floor(d) : Math.ceil(d));
    }
    
    public static int compare(final int a, final int b) {
        return (a == b) ? 0 : ((a < b) ? -1 : 1);
    }
    
    public static int compare(final double a, final double b) {
        return (a == b) ? 0 : ((a < b) ? -1 : 1);
    }
    
    public static BlockPos min(final Vec3i pos1, final Vec3i pos2) {
        return new BlockPos(Math.min(pos1.func_177958_n(), pos2.func_177958_n()), Math.min(pos1.func_177956_o(), pos2.func_177956_o()), Math.min(pos1.func_177952_p(), pos2.func_177952_p()));
    }
    
    public static BlockPos max(final Vec3i pos1, final Vec3i pos2) {
        return new BlockPos(Math.max(pos1.func_177958_n(), pos2.func_177958_n()), Math.max(pos1.func_177956_o(), pos2.func_177956_o()), Math.max(pos1.func_177952_p(), pos2.func_177952_p()));
    }
    
    public static int absSum(final BlockPos pos) {
        return ((pos.func_177958_n() < 0) ? (-pos.func_177958_n()) : pos.func_177958_n()) + ((pos.func_177956_o() < 0) ? (-pos.func_177956_o()) : pos.func_177956_o()) + ((pos.func_177952_p() < 0) ? (-pos.func_177952_p()) : pos.func_177952_p());
    }
    
    public static boolean isAxial(final BlockPos pos) {
        return (pos.func_177958_n() == 0) ? (pos.func_177956_o() == 0 || pos.func_177952_p() == 0) : (pos.func_177956_o() == 0 && pos.func_177952_p() == 0);
    }
    
    public static int toSide(final BlockPos pos) {
        if (!isAxial(pos)) {
            return -1;
        }
        if (pos.func_177956_o() < 0) {
            return 0;
        }
        if (pos.func_177956_o() > 0) {
            return 1;
        }
        if (pos.func_177952_p() < 0) {
            return 2;
        }
        if (pos.func_177952_p() > 0) {
            return 3;
        }
        if (pos.func_177958_n() < 0) {
            return 4;
        }
        if (pos.func_177958_n() > 0) {
            return 5;
        }
        return -1;
    }
    
    static {
        MathHelper.SIN_TABLE = new double[65536];
        for (int i = 0; i < 65536; ++i) {
            MathHelper.SIN_TABLE[i] = Math.sin(i / 65536.0 * 2.0 * 3.141592653589793);
        }
        MathHelper.SIN_TABLE[0] = 0.0;
        MathHelper.SIN_TABLE[16384] = 1.0;
        MathHelper.SIN_TABLE[32768] = 0.0;
        MathHelper.SIN_TABLE[49152] = 1.0;
    }
}
