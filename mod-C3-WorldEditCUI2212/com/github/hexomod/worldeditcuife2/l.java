// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

public class l extends i
{
    private aV e;
    private aO f;
    private aO g;
    private ba h;
    private aV i;
    private aO j;
    private aO k;
    private ba l;
    private aV m;
    private aO n;
    private ba o;
    private aV p;
    private aO q;
    private ba r;
    private aV s;
    private static int t;
    
    public l(final d parent) {
        super(parent);
    }
    
    @Override
    protected void c() {
        this.e = new aV(bd.a("worldeditcuife2", "gui.options.cui.cuboid"));
        this.a(this.e);
        (this.f = new aO()).b(cg.a());
        this.f.b(30, 16);
        this.f.b(colorPicker -> {
            cg.a(colorPicker.d());
            com.github.hexomod.worldeditcuife2.b.b();
            return;
        });
        (this.g = new aO()).b(cg.b());
        this.g.b(30, 16);
        this.g.b(colorPicker -> {
            cg.b(colorPicker.d());
            com.github.hexomod.worldeditcuife2.b.b();
            return;
        });
        (this.h = new ba(new az.b())).c(Float.toString(cg.c()));
        this.h.b((textField, typedChar, keyCode) -> {
            float width = 0.0f;
            try {
                width = Float.parseFloat(textField.q());
            }
            catch (final NumberFormatException ex) {}
            cg.a(width);
            com.github.hexomod.worldeditcuife2.b.b();
            return;
        });
        this.h.a_(com.github.hexomod.worldeditcuife2.l.t);
        this.i = new aV(bd.a("worldeditcuife2", "gui.options.cui.cuboid.first"));
        this.a(this.f, this.g, this.h, this.i);
        (this.j = new aO()).b(cg.d());
        this.j.b(30, 16);
        this.j.b(colorPicker -> {
            cg.c(colorPicker.d());
            com.github.hexomod.worldeditcuife2.b.b();
            return;
        });
        (this.k = new aO()).b(cg.e());
        this.k.b(30, 16);
        this.k.b(colorPicker -> {
            cg.d(colorPicker.d());
            com.github.hexomod.worldeditcuife2.b.b();
            return;
        });
        (this.l = new ba(new az.b())).c(Float.toString(cg.f()));
        this.l.b((textField, typedChar, keyCode) -> {
            float width2 = 0.0f;
            try {
                width2 = Float.parseFloat(textField.q());
            }
            catch (final NumberFormatException ex2) {}
            cg.b(width2);
            com.github.hexomod.worldeditcuife2.b.b();
            return;
        });
        this.l.a_(com.github.hexomod.worldeditcuife2.l.t);
        this.m = new aV(bd.a("worldeditcuife2", "gui.options.cui.cuboid.second"));
        this.a(this.j, this.k, this.l, this.m);
        (this.n = new aO()).b(cg.i());
        this.n.b(30, 16);
        this.n.b(colorPicker -> {
            cg.f(colorPicker.d());
            com.github.hexomod.worldeditcuife2.b.b();
            return;
        });
        (this.o = new ba(new az.b())).c(Float.toString(cg.j()));
        this.o.b((textField, typedChar, keyCode) -> {
            float width3 = 0.0f;
            try {
                width3 = Float.parseFloat(textField.q());
            }
            catch (final NumberFormatException ex3) {}
            cg.d(width3);
            com.github.hexomod.worldeditcuife2.b.b();
            return;
        });
        this.o.a_(com.github.hexomod.worldeditcuife2.l.t);
        this.p = new aV(bd.a("worldeditcuife2", "gui.options.cui.cuboid.edge"));
        this.a(this.n, this.o, this.p);
        (this.q = new aO()).b(cg.g());
        this.q.b(30, 16);
        this.q.b(colorPicker -> {
            cg.e(colorPicker.d());
            com.github.hexomod.worldeditcuife2.b.b();
            return;
        });
        (this.r = new ba(new az.b())).c(Float.toString(cg.h()));
        this.r.b((textField, typedChar, keyCode) -> {
            float width4 = 0.0f;
            try {
                width4 = Float.parseFloat(textField.q());
            }
            catch (final NumberFormatException ex4) {}
            cg.c(width4);
            com.github.hexomod.worldeditcuife2.b.b();
            return;
        });
        this.r.a_(com.github.hexomod.worldeditcuife2.l.t);
        this.s = new aV(bd.a("worldeditcuife2", "gui.options.cui.cuboid.grid"));
        this.a(this.q, this.r, this.s);
    }
    
    public int e() {
        return 2 + this.e.e() + 2 + this.f.e() + 2 + this.j.e() + 2 + this.n.e() + 2 + this.q.e();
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
        this.l.a(this.k.j() + 2, this.k.g());
        this.m.a(this.l.j() + 2, this.l.g() + 2);
        this.n.a(5, this.j.k() + 2);
        this.o.a(this.n.j() + 2, this.n.g());
        this.p.a(this.o.j() + 2, this.o.g() + 2);
        this.q.a(5, this.n.k() + 2);
        this.r.a(this.q.j() + 2, this.q.g());
        this.s.a(this.r.j() + 2, this.r.g() + 2);
    }
    
    @Override
    public void a(final J viewport, final int mx, final int my) {
        super.a(viewport, mx, my);
    }
    
    static {
        l.t = 30;
    }
}
