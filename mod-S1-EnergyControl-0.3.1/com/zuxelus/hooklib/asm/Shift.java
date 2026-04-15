// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.hooklib.asm;

public enum Shift
{
    BEFORE, 
    AFTER, 
    INSTEAD;
    
    public static Shift valueOfNullable(final String shift) {
        return (shift == null) ? Shift.AFTER : valueOf(shift);
    }
}
