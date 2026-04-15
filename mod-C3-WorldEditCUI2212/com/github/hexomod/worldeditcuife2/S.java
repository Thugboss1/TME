// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

public abstract class S extends L
{
    @Override
    public void a(final J viewport, final int mx, final int my) {
        viewport.a(mx, my, new J.a() {
            @Override
            public void a(final int lmx, final int lmy) {
                S.this.d(viewport, lmx, lmy);
            }
        });
        this.e(viewport, mx, my);
    }
    
    public void d(final J viewport, final int lmx, final int lmy) {
    }
    
    public void e(final J viewport, final int mx, final int my) {
    }
    
    @Override
    public boolean a(final J viewport, final int mx, final int my, final G mouseButton) {
        return this.d(viewport, mx, my, mouseButton) || this.c(viewport, viewport.a(mx), viewport.c(my), mouseButton);
    }
    
    public boolean c(final J viewport, final int lmx, final int lmy, final G mouseButton) {
        return false;
    }
    
    public boolean d(final J viewport, final int mx, final int my, final G mouseButton) {
        return false;
    }
    
    @Override
    public void b(final J viewport, final int mx, final int my, final G mouseButton) {
        this.f(viewport, mx, my, mouseButton);
        this.e(viewport, viewport.a(mx), viewport.c(my), mouseButton);
    }
    
    public void e(final J viewport, final int lmx, final int lmy, final G mouseButton) {
    }
    
    public void f(final J viewport, final int mx, final int my, final G mouseButton) {
    }
    
    @Override
    public boolean a(final J viewport, final int mx, final int my, final int delta) {
        return this.c(viewport, mx, my, delta) || this.b(viewport, viewport.a(mx), viewport.c(my), delta);
    }
    
    public boolean b(final J viewport, final int lmx, final int lmy, final int delta) {
        return false;
    }
    
    public boolean c(final J viewport, final int mx, final int my, final int delta) {
        return false;
    }
    
    @Override
    public boolean a(final char typedChar, final int keyCode) {
        return false;
    }
}
