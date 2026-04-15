// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

public class f extends d
{
    private as e;
    private ax f;
    private q g;
    private p h;
    private h i;
    private j j;
    private l k;
    private m l;
    private n m;
    private k n;
    private o o;
    
    public f(final ar parent) {
        super(parent);
    }
    
    @Override
    protected void c() {
        this.f = new aW(0);
        this.e = new aS(this.f);
        this.a(new K[] { this.e });
        this.e.a(this.g = new q(this));
        this.e.a(this.j = new j(this));
        this.e.a(this.k = new l(this));
        this.e.a(this.l = new m(this));
        this.e.a(this.m = new n(this));
        this.e.a(this.n = new k(this));
        this.e.a(this.o = new o(this));
        this.e.a(this.h = new p(this));
        this.e.a(this.i = new h(this));
        this.e.a(c -> this.f.a(this.e.i() - this.f.i(), 0)).a(new V(E.X, 0)).a(new X(E.Y, 0, 5));
        this.b(c -> this.g.d());
        this.b(c -> this.j.d());
        this.b(c -> this.k.d());
        this.b(c -> this.l.d());
        this.b(c -> this.m.d());
        this.b(c -> this.n.d());
        this.b(c -> this.o.d());
        this.b(c -> this.h.d());
        this.b(c -> this.i.d());
    }
    
    @Override
    public void d() {
        this.e.a(0, 0, this.i(), this.e());
        this.e.a(null, true);
    }
    
    @Override
    public void a(final J viewport, final int mx, final int my) {
        super.a(viewport, mx, my);
    }
}
