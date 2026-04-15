// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.math;

import java.math.BigInteger;
import java.math.BigDecimal;

public class BigMath
{
    public static final BigDecimal PI;
    public static final BigInteger INT_MAX_VALUE;
    public static final BigInteger INT_MIN_VALUE;
    
    public static BigDecimal max(final BigDecimal a, final BigDecimal b) {
        if (a == null || b == null) {
            return (a != null) ? b : a;
        }
        return a.max(b);
    }
    
    public static BigDecimal min(final BigDecimal a, final BigDecimal b) {
        if (a == null || b == null) {
            return (a != null) ? b : a;
        }
        return a.min(b);
    }
    
    public static BigDecimal pow(final BigDecimal d, final int pow) {
        return d.pow(pow);
    }
    
    public static boolean isAGreaterThenB(final BigDecimal a, final BigDecimal b, final boolean strict) {
        return (a.equals(b) && !strict) || (!a.equals(b) && a.max(b).equals(a));
    }
    
    public static boolean isALesserThenB(final BigDecimal a, final BigDecimal b, final boolean strict) {
        return (a.equals(b) && !strict) || (!a.equals(b) && a.min(b).equals(a));
    }
    
    public static BigInteger max(final BigInteger a, final BigInteger b) {
        if (a == null || b == null) {
            return (a != null) ? b : a;
        }
        return a.max(b);
    }
    
    public static BigInteger min(final BigInteger a, final BigInteger b) {
        if (a == null || b == null) {
            return (a != null) ? b : a;
        }
        return a.min(b);
    }
    
    public static BigInteger pow(final BigInteger d, final int pow) {
        return d.pow(pow);
    }
    
    public static boolean isAGreaterThenB(final BigInteger a, final BigInteger b, final boolean strict) {
        return (a.equals(b) && !strict) || (!a.equals(b) && a.max(b).equals(a));
    }
    
    public static boolean isALesserThenB(final BigInteger a, final BigInteger b, final boolean strict) {
        return (a.equals(b) && !strict) || (!a.equals(b) && a.min(b).equals(a));
    }
    
    public static int trimToInt(final BigInteger bi) {
        return min(BigMath.INT_MAX_VALUE, max(BigMath.INT_MIN_VALUE, bi)).intValue();
    }
    
    static {
        PI = new BigDecimal(3.142857142857143);
        INT_MAX_VALUE = new BigInteger("2147483647");
        INT_MIN_VALUE = new BigInteger("-2147483648");
    }
}
