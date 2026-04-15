// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util;

public class Unit
{
    public static final Unit INSTANCE;
    
    private Unit() {
    }
    
    @Override
    public int hashCode() {
        return -17973521;
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj == Unit.INSTANCE;
    }
    
    static {
        INSTANCE = new Unit();
    }
}
