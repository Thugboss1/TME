// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.power;

import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;

public class PowerMultipliers
{
    public static final IWorldPowerMultiplier SOLAR;
    public static final IWorldPowerMultiplier LUNAR;
    public static final IWorldPowerMultiplier WIND;
    
    public static boolean isDaytime(final World world) {
        return MathHelper.func_76134_b(world.func_72826_c(1.0f) * 6.2831855f) >= 0.0f;
    }
    
    static {
        SOLAR = new IWorldPowerMultiplier() {
            @Override
            public float multiplier(final World world) {
                if (world == null) {
                    return 0.0f;
                }
                return PowerMultipliers.isDaytime(world) ? (world.func_72896_J() ? 0.95f : 1.0f) : 0.0f;
            }
            
            @Override
            public String toString() {
                return "SOLAR";
            }
        };
        LUNAR = new IWorldPowerMultiplier() {
            @Override
            public float multiplier(final World world) {
                if (world == null) {
                    return 0.0f;
                }
                return PowerMultipliers.isDaytime(world) ? 0.0f : (1.0f + world.func_130001_d() * 0.25f);
            }
            
            @Override
            public String toString() {
                return "LUNAR";
            }
        };
        WIND = new IWorldPowerMultiplier() {
            private static final int TIME_POWER = 8;
            private static final int MASK = 255;
            private static final float TIME_DIVISOR = 256.0f;
            private static final int RESULT_POW = 8;
            private static final int RESULT_MASK = 255;
            private static final float RESULT_DIVISOR = 256.0f;
            
            @Override
            public float multiplier(final World world) {
                if (world == null) {
                    return 0.0f;
                }
                final long t = world.func_82737_E();
                final float v = ((int)t & 0xFF) / 256.0f;
                long k = t >> 8;
                k += world.field_73011_w.getDimension() * 31L;
                final long a = k * k * 42317861L + k * 11L;
                final long b = a + (2L * k + 1L) * 42317861L + 11L;
                final float ai = (int)(a & 0xFFL) / 256.0f;
                final float bi = (int)(b & 0xFFL) / 256.0f;
                final float v2 = ai + (bi - ai) * v;
                return 0.5f + v2 * 2.0f + (world.func_72896_J() ? 1 : 0) + (world.func_72911_I() ? 2 : 0);
            }
            
            @Override
            public String toString() {
                return "WIND";
            }
        };
    }
}
