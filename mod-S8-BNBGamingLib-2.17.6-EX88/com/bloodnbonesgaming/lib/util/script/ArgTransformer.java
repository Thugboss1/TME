// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.lib.util.script;

import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.Biome;
import java.math.BigDecimal;

public class ArgTransformer
{
    public static Integer toInt(final Object arg) {
        if (arg instanceof BigDecimal) {
            return ((BigDecimal)arg).intValueExact();
        }
        return null;
    }
    
    public static Long toLong(final Object arg) {
        if (arg instanceof BigDecimal) {
            return ((BigDecimal)arg).longValueExact();
        }
        return null;
    }
    
    public static Float toFloat(final Object arg) {
        if (arg instanceof BigDecimal) {
            return ((BigDecimal)arg).floatValue();
        }
        return null;
    }
    
    public static Double toDouble(final Object arg) {
        if (arg instanceof BigDecimal) {
            return ((BigDecimal)arg).doubleValue();
        }
        return null;
    }
    
    public static String toString(final Object arg) {
        if (arg instanceof String) {
            return (String)arg;
        }
        if (arg instanceof Long) {
            return ((Long)arg).toString();
        }
        return null;
    }
    
    public static Integer toBiomeInt(final Object arg) {
        if (arg instanceof BigDecimal) {
            return ((BigDecimal)arg).intValueExact();
        }
        if (!(arg instanceof String)) {
            return null;
        }
        final Biome biome = (Biome)Biome.field_185377_q.func_82594_a((Object)new ResourceLocation((String)arg));
        if (biome != null) {
            return Biome.func_185362_a(biome);
        }
        return null;
    }
    
    public static int[] toBiomeIntArray(final Object arg) {
        if (arg instanceof BigDecimal) {
            return new int[] { ((BigDecimal)arg).intValueExact() };
        }
        if (arg instanceof String) {
            final Biome biome = (Biome)Biome.field_185377_q.func_82594_a((Object)new ResourceLocation((String)arg));
            if (biome != null) {
                return new int[] { Biome.func_185362_a(biome) };
            }
            return null;
        }
        else {
            if (arg instanceof int[]) {
                return (int[])arg;
            }
            if (arg instanceof String[]) {
                final String[] array = (String[])arg;
                if (array.length > 0) {
                    final int[] intArray = new int[array.length];
                    for (int i = 0; i < array.length; ++i) {
                        final Biome biome2 = (Biome)Biome.field_185377_q.func_82594_a((Object)new ResourceLocation(array[i]));
                        if (biome2 == null) {
                            return null;
                        }
                        intArray[i] = Biome.func_185362_a(biome2);
                    }
                    return intArray;
                }
            }
            return null;
        }
    }
}
