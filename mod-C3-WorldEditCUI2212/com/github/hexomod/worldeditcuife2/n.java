// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

public class n extends i
{
    private aV e;
    private aO f;
    private ba g;
    private aV h;
    private aO i;
    private aO j;
    private ba k;
    private aV l;
    private aO m;
    private aO n;
    private ba o;
    private aV p;
    private aO q;
    private aO r;
    private ba s;
    private aV t;
    private aO u;
    private aO v;
    private ba w;
    private aV x;
    private static int y;
    
    public n(final d parent) {
        super(parent);
    }
    
    @Override
    protected void c() {
        this.e = new aV(bd.a("worldeditcuife2", "gui.options.cui.ellipsoid"));
        this.a(this.e);
        (this.f = new aO()).b(cg.t());
        this.f.b(30, 16);
        this.f.b(colorPicker -> {
            cg.l(colorPicker.d());
            com.github.hexomod.worldeditcuife2.b.b();
            return;
        });
        (this.g = new ba(new az.b())).c(Float.toString(cg.u()));
        this.g.b((textField, typedChar, keyCode) -> {
            float width = 0.0f;
            try {
                width = Float.parseFloat(textField.q());
            }
            catch (final NumberFormatException ex) {}
            cg.i(width);
            com.github.hexomod.worldeditcuife2.b.b();
            return;
        });
        this.g.a_(com.github.hexomod.worldeditcuife2.n.y);
        this.h = new aV(bd.a("worldeditcuife2", "gui.options.cui.ellipsoid.main"));
        this.a(this.f, this.g, this.h);
        (this.i = new aO()).b(cg.v());
        this.i.b(30, 16);
        this.i.b(colorPicker -> {
            cg.m(colorPicker.d());
            com.github.hexomod.worldeditcuife2.b.b();
            return;
        });
        (this.j = new aO()).b(cg.w());
        this.j.b(30, 16);
        this.j.b(colorPicker -> {
            cg.n(colorPicker.d());
            com.github.hexomod.worldeditcuife2.b.b();
            return;
        });
        (this.k = new ba(new az.b())).c(Float.toString(cg.x()));
        this.k.b((textField, typedChar, keyCode) -> {
            float width2 = 0.0f;
            try {
                width2 = Float.parseFloat(textField.q());
            }
            catch (final NumberFormatException ex2) {}
            cg.j(width2);
            com.github.hexomod.worldeditcuife2.b.b();
            return;
        });
        this.k.a_(com.github.hexomod.worldeditcuife2.n.y);
        this.l = new aV(bd.a("worldeditcuife2", "gui.options.cui.ellipsoid.center"));
        this.a(this.i, this.j, this.k, this.l);
        (this.m = new aO()).b(cg.y());
        this.m.b(30, 16);
        this.m.b(colorPicker -> {
            cg.o(colorPicker.d());
            com.github.hexomod.worldeditcuife2.b.b();
            return;
        });
        (this.n = new aO()).b(cg.z());
        this.n.b(30, 16);
        this.n.b(colorPicker -> {
            cg.p(colorPicker.d());
            com.github.hexomod.worldeditcuife2.b.b();
            return;
        });
        (this.o = new ba(new az.b())).c(Float.toString(cg.A()));
        this.o.b((textField, typedChar, keyCode) -> {
            float width3 = 0.0f;
            try {
                width3 = Float.parseFloat(textField.q());
            }
            catch (final NumberFormatException ex3) {}
            cg.k(width3);
            com.github.hexomod.worldeditcuife2.b.b();
            return;
        });
        this.o.a_(com.github.hexomod.worldeditcuife2.n.y);
        this.p = new aV(bd.a("worldeditcuife2", "gui.options.cui.ellipsoid.radx"));
        this.a(this.m, this.n, this.o, this.p);
        (this.q = new aO()).b(cg.B());
        this.q.b(30, 16);
        this.q.b(colorPicker -> {
            cg.q(colorPicker.d());
            com.github.hexomod.worldeditcuife2.b.b();
            return;
        });
        (this.r = new aO()).b(cg.C());
        this.r.b(30, 16);
        this.r.b(colorPicker -> {
            cg.r(colorPicker.d());
            com.github.hexomod.worldeditcuife2.b.b();
            return;
        });
        (this.s = new ba(new az.b())).c(Float.toString(cg.D()));
        this.s.b((textField, typedChar, keyCode) -> {
            float width4 = 0.0f;
            try {
                width4 = Float.parseFloat(textField.q());
            }
            catch (final NumberFormatException ex4) {}
            cg.l(width4);
            com.github.hexomod.worldeditcuife2.b.b();
            return;
        });
        this.s.a_(com.github.hexomod.worldeditcuife2.n.y);
        this.t = new aV(bd.a("worldeditcuife2", "gui.options.cui.ellipsoid.rady"));
        this.a(this.q, this.r, this.s, this.t);
        (this.u = new aO()).b(cg.E());
        this.u.b(30, 16);
        this.u.b(colorPicker -> {
            cg.s(colorPicker.d());
            com.github.hexomod.worldeditcuife2.b.b();
            return;
        });
        (this.v = new aO()).b(cg.F());
        this.v.b(30, 16);
        this.v.b(colorPicker -> {
            cg.t(colorPicker.d());
            com.github.hexomod.worldeditcuife2.b.b();
            return;
        });
        (this.w = new ba(new az.b())).c(Float.toString(cg.G()));
        this.w.b((textField, typedChar, keyCode) -> {
            float width5 = 0.0f;
            try {
                width5 = Float.parseFloat(textField.q());
            }
            catch (final NumberFormatException ex5) {}
            cg.m(width5);
            com.github.hexomod.worldeditcuife2.b.b();
            return;
        });
        this.w.a_(com.github.hexomod.worldeditcuife2.n.y);
        this.x = new aV(bd.a("worldeditcuife2", "gui.options.cui.ellipsoid.radz"));
        this.a(this.u, this.v, this.w, this.x);
    }
    
    public int e() {
        return 2 + this.e.e() + 2 + this.f.e() + 2 + this.i.e() + 2 + this.m.e() + 2 + this.q.e() + 2 + this.u.e();
    }
    
    @Override
    public void d() {
        this.b_(this.e());
        this.a_(200);
        this.e.a(0, 2);
        this.f.a(5, this.e.k() + 2);
        this.g.a(this.f.j() + 2, this.f.g());
        this.h.a(this.k.j() + 2, this.k.g() + 2);
        this.i.a(5, this.f.k() + 2);
        this.j.a(this.i.j() + 2, this.i.g());
        this.k.a(this.j.j() + 2, this.j.g());
        this.l.a(this.k.j() + 2, this.k.g() + 2);
        this.m.a(5, this.i.k() + 2);
        this.n.a(this.m.j() + 2, this.m.g());
        this.o.a(this.n.j() + 2, this.n.g());
        this.p.a(this.o.j() + 2, this.o.g() + 2);
        this.q.a(5, this.m.k() + 2);
        this.r.a(this.q.j() + 2, this.q.g());
        this.s.a(this.r.j() + 2, this.r.g());
        this.t.a(this.s.j() + 2, this.s.g() + 2);
        this.u.a(5, this.q.k() + 2);
        this.v.a(this.u.j() + 2, this.u.g());
        this.w.a(this.v.j() + 2, this.v.g());
        this.x.a(this.w.j() + 2, this.w.g() + 2);
    }
    
    @Override
    public void a(final J viewport, final int mx, final int my) {
        super.a(viewport, mx, my);
    }
    
    static {
        n.y = 30;
    }
}
