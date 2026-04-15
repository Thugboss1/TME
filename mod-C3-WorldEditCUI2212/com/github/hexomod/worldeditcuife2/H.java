// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;

public class H
{
    private final int a;
    private final int b;
    
    public H(final int x, final int y) {
        this.a = x;
        this.b = y;
    }
    
    public int a() {
        return this.a;
    }
    
    public H a(final int newX) {
        return new H(newX, this.b);
    }
    
    public int b() {
        return this.b;
    }
    
    public H b(final int newY) {
        return new H(this.a, newY);
    }
    
    public int a(final E axis) {
        return (axis == E.X) ? this.a : this.b;
    }
    
    public H a(final E axis, final int coord) {
        return (axis == E.X) ? this.a(coord) : this.b(coord);
    }
    
    @Override
    public int hashCode() {
        return HashCodeBuilder.reflectionHashCode((Object)this, new String[0]);
    }
    
    @Override
    public boolean equals(final Object obj) {
        return EqualsBuilder.reflectionEquals((Object)this, obj, new String[0]);
    }
    
    @Override
    public String toString() {
        return "(" + this.a + "|" + this.b + ")";
    }
}
