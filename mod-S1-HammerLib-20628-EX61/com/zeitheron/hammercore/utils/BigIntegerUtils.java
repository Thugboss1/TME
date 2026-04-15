// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import java.lang.reflect.Field;
import java.math.BigInteger;

public class BigIntegerUtils
{
    public static int[] getMagnitude(final BigInteger bint) {
        try {
            final Field f = BigInteger.class.getDeclaredField("mag");
            f.setAccessible(true);
            return (int[])f.get(bint);
        }
        catch (final Throwable t) {
            return null;
        }
    }
    
    public static boolean isInt(final BigInteger bint) {
        if (bint == null) {
            return false;
        }
        final int[] mag = getMagnitude(bint);
        return (mag == null || mag.length <= 1) && bint.bitLength() <= 31;
    }
}
