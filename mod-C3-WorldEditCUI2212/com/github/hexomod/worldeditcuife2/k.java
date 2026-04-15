// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

public class k extends i
{
    private aV e;
    private aO f;
    private aO g;
    private ba h;
    private aV i;
    private aO j;
    private ba k;
    private aV l;
    private aO m;
    private ba n;
    private aV o;
    private static int p;
    
    public k(final d parent) {
        super(parent);
    }
    
    @Override
    protected void c() {
        this.e = new aV(bd.a("worldeditcuife2", "gui.options.cui.convex"));
        this.a(this.e);
        (this.f = new aO()).b(cg.H());
        this.f.b(30, 16);
        this.f.b(colorPicker -> {
            cg.u(colorPicker.d());
            com.github.hexomod.worldeditcuife2.b.b();
            return;
        });
        (this.g = new aO()).b(cg.I());
        this.g.b(30, 16);
        this.g.b(colorPicker -> {
            cg.v(colorPicker.d());
            com.github.hexomod.worldeditcuife2.b.b();
            return;
        });
        (this.h = new ba(new az.b())).c(Float.toString(cg.J()));
        this.h.b((textField, typedChar, keyCode) -> {
            float width = 0.0f;
            try {
                width = Float.parseFloat(textField.q());
            }
            catch (final NumberFormatException ex) {}
            cg.n(width);
            com.github.hexomod.worldeditcuife2.b.b();
            return;
        });
        this.h.a_(com.github.hexomod.worldeditcuife2.k.p);
        this.i = new aV(bd.a("worldeditcuife2", "gui.options.cui.convex.main"));
        this.a(this.f, this.g, this.h, this.i);
        (this.j = new aO()).b(cg.K());
        this.j.b(30, 16);
        this.j.b(colorPicker -> {
            cg.w(colorPicker.d());
            com.github.hexomod.worldeditcuife2.b.b();
            return;
        });
        (this.k = new ba(new az.b())).c(Float.toString(cg.L()));
        this.k.b((textField, typedChar, keyCode) -> {
            float width2 = 0.0f;
            try {
                width2 = Float.parseFloat(textField.q());
            }
            catch (final NumberFormatException ex2) {}
            cg.o(width2);
            com.github.hexomod.worldeditcuife2.b.b();
            return;
        });
        this.k.a_(com.github.hexomod.worldeditcuife2.k.p);
        this.l = new aV(bd.a("worldeditcuife2", "gui.options.cui.convex.secondary"));
        this.a(this.j, this.k, this.l);
        (this.m = new aO()).b(cg.M());
        this.m.b(30, 16);
        this.m.b(colorPicker -> {
            cg.x(colorPicker.d());
            com.github.hexomod.worldeditcuife2.b.b();
            return;
        });
        (this.n = new ba(new az.b())).c(Float.toString(cg.N()));
        this.n.b((textField, typedChar, keyCode) -> {
            float width3 = 0.0f;
            try {
                width3 = Float.parseFloat(textField.q());
            }
            catch (final NumberFormatException ex3) {}
            cg.p(width3);
            com.github.hexomod.worldeditcuife2.b.b();
            return;
        });
        this.n.a_(com.github.hexomod.worldeditcuife2.k.p);
        this.o = new aV(bd.a("worldeditcuife2", "gui.options.cui.convex.line"));
        this.a(this.m, this.n, this.o);
    }
    
    public int e() {
        return 2 + this.e.e() + 2 + this.f.e() + 2 + this.j.e() + 2 + this.m.e();
    }
    
    @Override
    public void d() {
        this.b_(this.e());
        this.a_(200);
        this.e.a(0, 2);
        this.f.a(5, this.e.k() + 2);
        this.g.a(this.f.j() + 2, this.f.g());
        this.h.a(this.g.j() + 2, this.g.g());
        this.i.a(this.h.j() + 2, this.h.g() + 2);
        this.j.a(5, this.f.k() + 2);
        this.k.a(this.j.j() + 2, this.j.g());
        this.l.a(this.k.j() + 2, this.k.g() + 2);
        this.m.a(5, this.j.k() + 2);
        this.n.a(this.m.j() + 2, this.m.g());
        this.o.a(this.n.j() + 2, this.n.g() + 2);
    }
    
    @Override
    public void a(final J viewport, final int mx, final int my) {
        super.a(viewport, mx, my);
    }
    
    static {
        k.p = 30;
    }
}
