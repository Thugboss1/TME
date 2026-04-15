// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util;

public enum TriBool
{
    TRUE(true), 
    FALSE(false), 
    NONE(false);
    
    public final boolean value;
    
    private TriBool(final boolean value) {
        this.value = value;
    }
    
    public static TriBool wrap(final boolean value) {
        return value ? TriBool.TRUE : TriBool.FALSE;
    }
}
