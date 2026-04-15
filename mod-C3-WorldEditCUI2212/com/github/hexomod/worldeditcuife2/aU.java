// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

public class aU extends aV implements aw
{
    private Object a;
    private int d;
    private boolean e;
    
    public aU(final String text) {
        this(text, 16777215, 16777120, 2271999);
    }
    
    public aU(final String text, final int color, final int hoverColor, final int focusColor) {
        super(text, color, hoverColor);
        this.d = focusColor;
    }
    
    @Override
    public Object d() {
        return this.a;
    }
    
    public aU b(final Object userData) {
        this.a = userData;
        return this;
    }
    
    public int q() {
        return this.d;
    }
    
    public void e(final int focusColor) {
        this.d = focusColor;
    }
    
    @Override
    public boolean c_() {
        return this.e;
    }
    
    @Override
    public void d(final J viewport, final int lmx, final int lmy) {
        final boolean hover = this.b(viewport, lmx, lmy);
        final int finalColor = this.e ? this.d : (hover ? this.s() : this.r());
        if (this.t()) {
            aU.b.field_71466_p.func_175063_a(this.c(), (float)this.f(), (float)(this.g() + 2), finalColor);
        }
        else {
            aU.b.field_71466_p.func_78276_b(this.c(), this.f(), this.g() + 2, finalColor);
        }
    }
    
    @Override
    public boolean c(final J viewport, final int lmx, final int lmy, final G mouseButton) {
        return mouseButton == G.LEFT && this.b(viewport, lmx, lmy);
    }
    
    @Override
    public void a() {
        this.e = true;
    }
    
    @Override
    public void b() {
        this.e = false;
    }
}
