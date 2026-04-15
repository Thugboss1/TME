// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.client.gui.GuiScreen;

public class e extends T
{
    private as a;
    private g b;
    private f c;
    
    public e(final GuiScreen parent) {
        super(parent);
    }
    
    @Override
    protected void a() {
        final as rootContainer = new aR(new K[0]);
        this.a(rootContainer);
        this.a = new aR(new K[0]);
        rootContainer.a(this.a);
        this.b = new g(this.a);
        this.c = new f(this.a);
        this.a.a(this.b, this.c);
        rootContainer.a(container -> this.a(container, rootContainer));
        this.a.a(container -> this.a(container));
        this.b.b(c -> this.b.d());
        this.c.b(c -> this.c.d());
    }
    
    private void a(final ar container, final ar rootContainer) {
        this.a.a(rootContainer.f(), rootContainer.g(), rootContainer.i(), rootContainer.e());
    }
    
    private void a(final ar container) {
        this.b.a(5, 5);
        this.b.a_(this.a.i() - 10);
        this.c.b(210, this.a.k() - this.b.k() - 5 - 25);
        this.c.a(this.b.j() - this.c.i(), this.b.k() + 5);
    }
    
    public void b() {
    }
    
    @Override
    protected void func_73869_a(final char typedChar, final int keyCode) {
        if (keyCode == 1) {
            this.f();
            return;
        }
        super.func_73869_a(typedChar, keyCode);
    }
}
