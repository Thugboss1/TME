// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.Validate;

public class F
{
    private final int a;
    private final int b;
    
    public F(final int width, final int height) {
        Validate.isTrue(width >= 0, "Width of dimension object must not be negative", new Object[0]);
        Validate.isTrue(height >= 0, "Height of dimension object must not be negative", new Object[0]);
        this.a = width;
        this.b = height;
    }
    
    public int a() {
        return this.a;
    }
    
    public F a(final int newWidth) {
        return new F(newWidth, this.b);
    }
    
    public int b() {
        return this.b;
    }
    
    public F b(final int newHeight) {
        return new F(this.a, newHeight);
    }
    
    public int a(final E axis) {
        return (axis == E.X) ? this.a : this.b;
    }
    
    public F a(final E axis, final int extent) {
        return (axis == E.X) ? this.a(extent) : this.b(extent);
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
        return "(w=" + this.a + "|h=" + this.b + ")";
    }
}
