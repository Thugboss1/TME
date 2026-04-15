// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.util;

public class ArrayUtils
{
    public static boolean contains(final Object[] arr, final Object val) {
        if (arr == null) {
            return false;
        }
        for (int i = 0; i < arr.length; ++i) {
            final Object obj = arr[i];
            if (obj == val) {
                return true;
            }
        }
        return false;
    }
}
