// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import java.util.Arrays;

public class h extends i
{
    private aV e;
    private aN f;
    private ba g;
    private aV h;
    private aO i;
    private ba j;
    private aV k;
    private aO l;
    private ba m;
    private aV n;
    private aO o;
    private static int p;
    
    public h(final d parent) {
        super(parent);
    }
    
    @Override
    protected void c() {
        this.e = new aV(bd.a("worldeditcuife2", "gui.options.chunk"));
        (this.f = new aN(bd.a("worldeditcuife2", "gui.options.chunk.enable"), cf.a)).b((checkbox, checked) -> {
            cf.a = checked;
            com.github.hexomod.worldeditcuife2.b.b();
            ((d)this.a).b();
            return;
        });
        this.f.a(new bb(Arrays.asList(bd.a("worldeditcuife2", "gui.options.chunk.enable.tooltip"))));
        (this.i = new aO()).b(cf.b());
        this.i.b(30, 16);
        this.i.b(colorPicker -> {
            cf.a(colorPicker.d());
            com.github.hexomod.worldeditcuife2.b.b();
            return;
        });
        (this.g = new ba(new az.b())).c(Float.toString(cf.c()));
        this.g.b((textField, typedChar, keyCode) -> {
            float width = 0.0f;
            try {
                width = Float.parseFloat(textField.q());
            }
            catch (final NumberFormatException ex) {}
            cf.a(width);
            com.github.hexomod.worldeditcuife2.b.b();
            return;
        });
        this.g.a_(com.github.hexomod.worldeditcuife2.h.p);
        this.h = new aV(bd.a("worldeditcuife2", "gui.options.chunk.chunk"));
        (this.l = new aO()).b(cf.d());
        this.l.b(30, 16);
        this.l.b(colorPicker -> {
            cf.b(colorPicker.d());
            com.github.hexomod.worldeditcuife2.b.b();
            return;
        });
        (this.j = new ba(new az.b())).c(Float.toString(cf.e()));
        this.j.b((textField, typedChar, keyCode) -> {
            float width2 = 0.0f;
            try {
                width2 = Float.parseFloat(textField.q());
            }
            catch (final NumberFormatException ex2) {}
            cf.b(width2);
            com.github.hexomod.worldeditcuife2.b.b();
            return;
        });
        this.j.a_(com.github.hexomod.worldeditcuife2.h.p);
        this.k = new aV(bd.a("worldeditcuife2", "gui.options.chunk.grid"));
        (this.o = new aO()).b(cf.f());
        this.o.b(30, 16);
        this.o.b(colorPicker -> {
            cf.c(colorPicker.d());
            com.github.hexomod.worldeditcuife2.b.b();
            return;
        });
        (this.m = new ba(new az.b())).c(Float.toString(cf.g()));
        this.m.b((textField, typedChar, keyCode) -> {
            float width3 = 0.0f;
            try {
                width3 = Float.parseFloat(textField.q());
            }
            catch (final NumberFormatException ex3) {}
            cf.c(width3);
            com.github.hexomod.worldeditcuife2.b.b();
            return;
        });
        this.m.a_(com.github.hexomod.worldeditcuife2.h.p);
        this.n = new aV(bd.a("worldeditcuife2", "gui.options.chunk.height"));
        this.a(this.e, this.f, this.i, this.g, this.h, this.l, this.j, this.k, this.o, this.m, this.n);
    }
    
    public int e() {
        return 2 + this.e.e() + 2 + this.f.e() + 2 + this.i.e() + 2 + this.l.e() + 2 + this.o.e() + 2;
    }
    
    @Override
    public void d() {
        this.b_(this.e());
        this.a_(200);
        this.e.a(0, 2);
        this.f.a(5, this.e.k() + 2);
        this.i.a(5, this.f.k() + 2);
        this.g.a(this.i.j() + 2, this.i.g());
        this.h.a(this.g.j() + 2, this.g.g() + 2);
        this.l.a(5, this.g.k() + 2);
        this.j.a(this.l.j() + 2, this.l.g());
        this.k.a(this.j.j() + 2, this.j.g() + 2);
        this.o.a(5, this.j.k() + 2);
        this.m.a(this.o.j() + 2, this.o.g());
        this.n.a(this.m.j() + 2, this.m.g() + 2);
    }
    
    @Override
    public void a(final J viewport, final int mx, final int my) {
        super.a(viewport, mx, my);
    }
    
    static {
        h.p = 30;
    }
}
