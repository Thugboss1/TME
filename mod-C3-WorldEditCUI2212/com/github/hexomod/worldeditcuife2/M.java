// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

public interface M extends K
{
    default void a_(final int width) {
        this.b(E.X, width);
    }
    
    default void b_(final int height) {
        this.b(E.Y, height);
    }
    
    void b(final E p0, final int p1);
    
    default void b(final int width, final int height) {
        this.a_(width);
        this.b_(height);
    }
    
    default void a(final F size) {
        this.b(size.a(), size.b());
    }
    
    default void a(final int x, final int y, final int width, final int height) {
        this.a(x, y);
        this.b(width, height);
    }
    
    default void a(final I bounds) {
        this.a(bounds.a(), bounds.b(), bounds.d(), bounds.e());
    }
    
    boolean a(final J p0, final boolean p1);
}
