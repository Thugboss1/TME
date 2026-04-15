// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

public interface ax extends Q
{
    ar a();
    
    void a(final ar p0);
    
    int b();
    
    void c(final int p0);
    
    default void d(final int delta) {
        this.c(this.b() + delta);
    }
    
    void e(final int p0);
}
