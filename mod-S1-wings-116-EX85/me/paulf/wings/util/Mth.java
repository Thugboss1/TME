// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.util;

import net.minecraft.util.math.MathHelper;

public final class Mth
{
    public static final float PI = 3.1415927f;
    public static final float TAU = 6.2831855f;
    private static final float DEG_TO_RAD = 0.017453292f;
    private static final float RAD_TO_DEG = 57.29578f;
    
    private Mth() {
    }
    
    public static float toRadians(final float degrees) {
        return degrees * 0.017453292f;
    }
    
    public static float toDegrees(final float degrees) {
        return degrees * 57.29578f;
    }
    
    public static float lerp(final float a, final float b, final float t) {
        return (t <= 0.0f) ? a : ((t >= 1.0f) ? b : (a + (b - a) * t));
    }
    
    public static float lerpDegrees(final float a, final float b, final float t) {
        return a + t * getDifference(a, b, 360.0f);
    }
    
    public static double lerpDegrees(final double a, final double b, final double t) {
        return a + t * getDifference(a, b, 360.0);
    }
    
    private static float getDifference(final float a, final float b, final float rot) {
        return mod(b - a + rot / 2.0f, rot) - rot / 2.0f;
    }
    
    private static double getDifference(final double a, final double b, final double rot) {
        return mod(b - a + rot / 2.0, rot) - rot / 2.0;
    }
    
    public static int mod(final int a, final int b) {
        return (a % b + b) % b;
    }
    
    public static float mod(final float a, final float b) {
        return (a % b + b) % b;
    }
    
    public static double mod(final double a, final double b) {
        return (a % b + b) % b;
    }
    
    public static float easeInOut(final float t) {
        return -(MathHelper.func_76134_b(3.1415927f * t) - 1.0f) / 2.0f;
    }
    
    public static float easeOutCirc(final float t) {
        return MathHelper.func_76129_c(1.0f - (t - 1.0f) * (t - 1.0f));
    }
    
    public static float transform(final float x, final float domainMin, final float domainMax, final float rangeMin, final float rangeMax) {
        if (x <= domainMin) {
            return rangeMin;
        }
        if (x >= domainMax) {
            return rangeMax;
        }
        return (rangeMax - rangeMin) * (x - domainMin) / (domainMax - domainMin) + rangeMin;
    }
}
