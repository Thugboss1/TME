// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import java.util.Arrays;

public class q extends i
{
    private aV e;
    private aN f;
    
    public q(final d parent) {
        super(parent);
    }
    
    @Override
    protected void c() {
        this.e = new aV(bd.a("worldeditcuife2", "gui.options.general"));
        (this.f = new aN(bd.a("worldeditcuife2", "gui.options.general.enable"), com.github.hexomod.worldeditcuife2.b.l)).b((checkbox, checked) -> {
            com.github.hexomod.worldeditcuife2.b.l = checked;
            com.github.hexomod.worldeditcuife2.b.b();
            return;
        });
        this.f.a(new bb(Arrays.asList(bd.a("worldeditcuife2", "gui.options.general.enable.tooltip"))));
        this.a(this.e, this.f);
    }
    
    public int e() {
        return 2 + com.github.hexomod.worldeditcuife2.c.d + 2 + com.github.hexomod.worldeditcuife2.c.d + 2;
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
}
