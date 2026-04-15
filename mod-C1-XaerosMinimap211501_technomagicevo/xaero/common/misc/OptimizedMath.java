// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.misc;

public class OptimizedMath
{
    public static int myFloor(final double d) {
        int asInt = (int)d;
        if (asInt != d && d < 0.0) {
            --asInt;
        }
        return asInt;
    }
}
