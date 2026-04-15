// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

public class ba extends aJ
{
    private int g;
    private int h;
    
    public ba() {
        this(new az.e());
    }
    
    public ba(final az.a filter) {
        this(-16777216, -6250336, filter);
    }
    
    public ba(final int innerColor, final int outerColor) {
        this(innerColor, outerColor, new az.e());
    }
    
    public ba(final int innerColor, final int outerColor, final az.a filter) {
        super(filter);
        this.b(200, 16);
        this.g = innerColor;
        this.h = outerColor;
    }
    
    public int x() {
        return this.g;
    }
    
    public ba l(final int innerColor) {
        this.g = innerColor;
        return this;
    }
    
    public int y() {
        return this.h;
    }
    
    public ba m(final int outerColor) {
        this.h = outerColor;
        return this;
    }
    
    @Override
    protected int t() {
        return this.f() + 4;
    }
    
    @Override
    protected int u() {
        return this.g() + (this.e() - 8) / 2;
    }
    
    @Override
    public int v() {
        return this.i() - 8;
    }
    
    @Override
    protected void w() {
        func_73734_a(this.f(), this.g(), this.j(), this.k(), this.h);
        func_73734_a(this.f() + 1, this.g() + 1, this.j() - 1, this.k() - 1, this.g);
    }
}
