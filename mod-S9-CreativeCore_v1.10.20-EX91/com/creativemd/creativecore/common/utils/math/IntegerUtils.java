// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.math;

public class IntegerUtils
{
    public static boolean bitIs(final int number, final int index) {
        return (number & 1 << index) > 0;
    }
    
    private static int getMask(final int offset) {
        return 1 << offset;
    }
    
    public static int set(final int number, final int index, final boolean value) {
        if (value) {
            return set(number, index);
        }
        return unset(number, index);
    }
    
    public static int unset(final int number, final int index) {
        return number & ~getMask(index);
    }
    
    public static int set(final int number, final int index) {
        return number | getMask(index);
    }
}
