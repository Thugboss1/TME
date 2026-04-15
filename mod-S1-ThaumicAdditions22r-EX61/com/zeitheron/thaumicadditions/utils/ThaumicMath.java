// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.utils;

public class ThaumicMath
{
    public static double cap(final double value, final double mx) {
        double d = (value < 0.0) ? Math.min(value, -mx) : Math.max(value, mx);
        if (Math.abs(d) < mx) {
            d = Math.abs(d) / d * mx;
        }
        return d;
    }
    
    public static double mcap(final double value, final double mn) {
        return (value < 0.0) ? Math.max(value, -mn) : Math.min(value, mn);
    }
}
