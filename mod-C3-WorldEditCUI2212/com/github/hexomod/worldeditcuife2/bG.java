// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

public class bG
{
    public static double a(final double x, final double y, final double z) {
        return Math.sqrt(x * x + y * y + z * z);
    }
    
    public static double a(final double x, final double z) {
        return Math.sqrt(x * x + z * z);
    }
    
    public static double b(final double x, final double y, final double z) {
        return x * x + y * y + z * z;
    }
    
    public static double b(final double x, final double z) {
        return x * x + z * z;
    }
}
