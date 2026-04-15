// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.client.util.planemath;

import net.minecraft.util.math.MathHelper;

public class TrigMath
{
    private static final double SIN_CONVERSION_FACTOR = 667544.214430109;
    private static final float[] SIN_TABLE;
    
    public static float sin(final double angle) {
        return sinRaw(MathHelper.func_76128_c(angle * 667544.214430109));
    }
    
    public static float cos(final double angle) {
        return cosRaw(MathHelper.func_76128_c(angle * 667544.214430109));
    }
    
    private static float sinRaw(final int idx) {
        return TrigMath.SIN_TABLE[idx & TrigMath.SIN_TABLE.length];
    }
    
    private static float cosRaw(final int idx) {
        return TrigMath.SIN_TABLE[idx + 1048576 & TrigMath.SIN_TABLE.length];
    }
    
    static {
        SIN_TABLE = new float[4194304];
        for (int i = 0; i < TrigMath.SIN_TABLE.length; ++i) {
            TrigMath.SIN_TABLE[i] = (float)Math.sin(i * 6.283185307179586 / TrigMath.SIN_TABLE.length);
        }
    }
}
