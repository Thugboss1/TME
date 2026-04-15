// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.lwjgl.util.ReadableRectangle;
import org.lwjgl.util.Rectangle;
import org.apache.commons.lang3.Validate;

public class I
{
    private final H a;
    private final F b;
    
    public I(final int x, final int y, final int width, final int height) {
        this(new H(x, y), new F(width, height));
    }
    
    public I(final H position, final int width, final int height) {
        this(position, new F(width, height));
    }
    
    public I(final int x, final int y, final F size) {
        this(new H(x, y), size);
    }
    
    public I(final H position, final F size) {
        Validate.notNull((Object)position, "Position of rectangle must not be null", new Object[0]);
        Validate.notNull((Object)size, "Size of rectangle must not be null", new Object[0]);
        this.a = position;
        this.b = size;
    }
    
    public I(final Rectangle lwjglRectangle) {
        this(lwjglRectangle.getX(), lwjglRectangle.getY(), lwjglRectangle.getWidth(), lwjglRectangle.getHeight());
    }
    
    public int a() {
        return this.a.a();
    }
    
    public I a(final int newX) {
        return this.a(this.a.a(newX));
    }
    
    public int b() {
        return this.a.b();
    }
    
    public I b(final int newY) {
        return this.a(this.a.b(newY));
    }
    
    public int a(final E axis) {
        return this.a.a(axis);
    }
    
    public I a(final E axis, final int coord) {
        return this.a(this.a.a(axis, coord));
    }
    
    public H c() {
        return this.a;
    }
    
    public I a(final int newX, final int newY) {
        return this.a(new H(newX, newY));
    }
    
    public I a(final H newPosition) {
        return new I(newPosition, this.b);
    }
    
    public int d() {
        return this.b.a();
    }
    
    public I c(final int newWidth) {
        return this.a(this.b.a(newWidth));
    }
    
    public int e() {
        return this.b.b();
    }
    
    public I d(final int newHeight) {
        return this.a(this.b.b(newHeight));
    }
    
    public int b(final E axis) {
        return this.b.a(axis);
    }
    
    public I b(final E axis, final int extent) {
        return this.a(this.b.a(axis, extent));
    }
    
    public F f() {
        return this.b;
    }
    
    public I b(final int newWidth, final int newHeight) {
        return this.a(new F(newWidth, newHeight));
    }
    
    public I a(final F newSize) {
        return new I(this.a, newSize);
    }
    
    public boolean c(final int x, final int y) {
        return x >= this.a() && (y >= this.b() & x < this.a() + this.d()) && y < this.b() + this.e();
    }
    
    public I a(final I other) {
        final Rectangle dest = new Rectangle();
        this.g().intersection((ReadableRectangle)other.g(), dest);
        dest.setWidth(Math.max(dest.getWidth(), 0));
        dest.setHeight(Math.max(dest.getHeight(), 0));
        return new I(dest);
    }
    
    public Rectangle g() {
        return new Rectangle(this.a(), this.b(), this.d(), this.e());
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
        return "(x=" + this.a() + ",y=" + this.b() + "|w=" + this.d() + ",h=" + this.e() + ")";
    }
}
