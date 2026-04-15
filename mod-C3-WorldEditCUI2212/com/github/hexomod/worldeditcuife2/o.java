// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

public class o extends i
{
    private aV e;
    private aO f;
    private ba g;
    private aV h;
    private aO i;
    private ba j;
    private aV k;
    private static int l;
    
    public o(final d parent) {
        super(parent);
    }
    
    @Override
    protected void c() {
        this.e = new aV(bd.a("worldeditcuife2", "gui.options.cui.polygon"));
        this.a(this.e);
        (this.f = new aO()).b(cg.O());
        this.f.b(30, 16);
        this.f.b(colorPicker -> {
            cg.y(colorPicker.d());
            com.github.hexomod.worldeditcuife2.b.b();
            return;
        });
        (this.g = new ba(new az.b())).c(Float.toString(cg.P()));
        this.g.b((textField, typedChar, keyCode) -> {
            float width = 0.0f;
            try {
                width = Float.parseFloat(textField.q());
            }
            catch (final NumberFormatException ex) {}
            cg.q(width);
            com.github.hexomod.worldeditcuife2.b.b();
            return;
        });
        this.g.a_(o.l);
        this.h = new aV(bd.a("worldeditcuife2", "gui.options.cui.polygon.main"));
        this.a(this.f, this.g, this.h);
        (this.i = new aO()).b(cg.Q());
        this.i.b(30, 16);
        this.i.b(colorPicker -> {
            cg.z(colorPicker.d());
            com.github.hexomod.worldeditcuife2.b.b();
            return;
        });
        (this.j = new ba(new az.b())).c(Float.toString(cg.R()));
        this.j.b((textField, typedChar, keyCode) -> {
            float width2 = 0.0f;
            try {
                width2 = Float.parseFloat(textField.q());
            }
            catch (final NumberFormatException ex2) {}
            cg.r(width2);
            com.github.hexomod.worldeditcuife2.b.b();
            return;
        });
        this.j.a_(o.l);
        this.k = new aV(bd.a("worldeditcuife2", "gui.options.cui.polygon.grid"));
        this.a(this.i, this.j, this.k);
    }
    
    public int e() {
        return 2 + this.e.e() + 2 + this.f.e() + 2 + this.i.e();
    }
    
    @Override
    public void d() {
        this.b_(this.e());
        this.a_(200);
        this.e.a(0, 2);
        this.f.a(5, this.e.k() + 2);
        this.g.a(this.f.j() + 2, this.f.g());
        this.h.a(this.g.j() + 2, this.g.g() + 2);
        this.i.a(5, this.f.k() + 2);
        this.j.a(this.i.j() + 2, this.i.g());
        this.k.a(this.j.j() + 2, this.j.g() + 2);
    }
    
    @Override
    public void a(final J viewport, final int mx, final int my) {
        super.a(viewport, mx, my);
    }
    
    static {
        o.l = 30;
    }
}
