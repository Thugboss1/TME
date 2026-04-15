// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

public class g extends d
{
    private bo e;
    private bp f;
    private bp g;
    
    public g(final ar parent) {
        super(parent);
    }
    
    @Override
    protected void c() {
        this.e = new bo("worldeditcuife2", "textures/gui/logo.png", 400, 400);
        this.e.a(Boolean.valueOf(true)).b(this.e(), this.e());
        this.f = new bp(bd.a("worldeditcuife2", "gui.options.title"));
        this.g = new bp(bd.a("worldeditcuife2", "gui.options.description"));
        this.a(this.e, this.f, this.g);
    }
    
    public int e() {
        return 5 + com.github.hexomod.worldeditcuife2.c.d + 2 + com.github.hexomod.worldeditcuife2.c.d + 5;
    }
    
    @Override
    public void d() {
        this.e.a(0, 0);
        this.f.a((this.i() - this.f.i()) / 2, 5);
        this.g.a((this.i() - this.g.i()) / 2, this.f.k() + 2);
    }
    
    @Override
    public void a(final J viewport, final int mx, final int my) {
        super.a(viewport, mx, my);
    }
}
