// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

public class aV extends aG
{
    private int a;
    private int d;
    private boolean e;
    
    public aV(final String text) {
        this(text, 16777215, 16777215);
    }
    
    public aV(final String text, final int color, final int hoverColor) {
        super(text);
        this.b(text);
        this.a = color;
        this.d = hoverColor;
        this.e = true;
    }
    
    public int r() {
        return this.a;
    }
    
    public void f(final int color) {
        this.a = color;
    }
    
    public int s() {
        return this.d;
    }
    
    public void g(final int hoverColor) {
        this.d = hoverColor;
    }
    
    public boolean t() {
        return this.e;
    }
    
    public void b(final boolean shadowed) {
        this.e = shadowed;
    }
    
    @Override
    protected void d_() {
        this.b(aV.b.field_71466_p.func_78256_a(this.c()), 11);
    }
    
    @Override
    public void d(final J viewport, final int lmx, final int lmy) {
        final boolean hover = this.b(viewport, lmx, lmy);
        final int finalColor = hover ? this.d : this.a;
        if (this.e) {
            aV.b.field_71466_p.func_175063_a(this.c(), (float)this.f(), (float)(this.g() + 2), finalColor);
        }
        else {
            aV.b.field_71466_p.func_78276_b(this.c(), this.f(), this.g() + 2, finalColor);
        }
    }
}
