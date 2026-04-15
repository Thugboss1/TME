// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import java.util.Arrays;

public class j extends i
{
    private aV e;
    private aN f;
    private static int g;
    
    public j(final d parent) {
        super(parent);
    }
    
    @Override
    protected void c() {
        this.e = new aV(bd.a("worldeditcuife2", "gui.options.cui"));
        (this.f = new aN(bd.a("worldeditcuife2", "gui.options.cui.enable"), cg.a)).b((checkbox, checked) -> {
            cg.a = checked;
            com.github.hexomod.worldeditcuife2.b.b();
            if (cg.a) {
                cA.d();
                cA.e();
            }
            return;
        });
        this.f.a(new bb(Arrays.asList(bd.a("worldeditcuife2", "gui.options.cui.enable.tooltip"))));
        this.a(this.e, this.f);
    }
    
    public int e() {
        return 2 + this.e.e() + 2 + this.f.e();
    }
    
    @Override
    public void d() {
        this.b_(this.e());
        this.a_(200);
        this.e.a(0, 2);
        this.f.a(5, this.e.k() + 2);
    }
    
    @Override
    public void a(final J viewport, final int mx, final int my) {
        super.a(viewport, mx, my);
    }
    
    static {
        j.g = 30;
    }
}
