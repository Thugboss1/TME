// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

public interface K
{
    default int f() {
        return this.a(E.X);
    }
    
    default void a(final int x) {
        this.a(E.X, x);
    }
    
    default int g() {
        return this.a(E.Y);
    }
    
    default void b(final int y) {
        this.a(E.Y, y);
    }
    
    int a(final E p0);
    
    void a(final E p0, final int p1);
    
    default H h() {
        return new H(this.f(), this.g());
    }
    
    default void a(final int x, final int y) {
        this.a(x);
        this.b(y);
    }
    
    default void a(final H position) {
        this.a(position.a(), position.b());
    }
    
    default int i() {
        return this.b(E.X);
    }
    
    default int j() {
        return this.f() + this.i();
    }
    
    default int e() {
        return this.b(E.Y);
    }
    
    default int k() {
        return this.g() + this.e();
    }
    
    int b(final E p0);
    
    default F l() {
        return new F(this.i(), this.e());
    }
    
    default I m() {
        return new I(this.h(), this.l());
    }
    
    void n();
    
    void a(final J p0, final int p1, final int p2);
    
    boolean a(final J p0, final int p1, final int p2, final G p3);
    
    void b(final J p0, final int p1, final int p2, final G p3);
    
    boolean a(final J p0, final int p1, final int p2, final int p3);
    
    boolean a(final char p0, final int p1);
    
    default boolean b(final J viewport, final int lx, final int ly) {
        return viewport.a(lx, ly) && lx >= this.f() && ly >= this.g() && lx < this.j() && ly < this.k();
    }
    
    default boolean c(final J viewport, final int gx, final int gy) {
        return this.b(viewport, viewport.a(gx), viewport.c(gy));
    }
}
