// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.util.math.MathHelper;
import org.lwjgl.input.Mouse;
import java.io.IOException;
import org.lwjgl.input.Keyboard;
import net.minecraft.client.gui.GuiScreen;

public abstract class T extends GuiScreen
{
    private final GuiScreen a;
    private boolean b;
    private boolean c;
    private M d;
    private J e;
    
    public T(final GuiScreen parent) {
        this.a = parent;
    }
    
    public GuiScreen c() {
        return this.a;
    }
    
    public M d() {
        return this.d;
    }
    
    public void a(final M rootWidget) {
        this.d = rootWidget;
    }
    
    protected J e() {
        return this.e;
    }
    
    public void f() {
        this.field_146297_k.func_147108_a(this.a);
    }
    
    protected void b() {
        this.func_146276_q_();
    }
    
    public void func_73866_w_() {
        Keyboard.enableRepeatEvents(true);
        if (!this.b) {
            this.a();
            this.b = true;
        }
        this.e = new J(new F(this.field_146294_l, this.field_146295_m));
        this.d.a(0, 0, this.field_146294_l, this.field_146295_m);
        ag.a(this.d, this.e, true);
        if (this.c) {
            this.g();
            this.c = false;
        }
    }
    
    public void func_146281_b() {
        this.c = true;
        Keyboard.enableRepeatEvents(false);
    }
    
    public void func_73876_c() {
        ah.a(this.d);
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        ag.a(this.d, this.e, false);
        this.b();
        Z.a(this.d, this.e, mouseX, mouseY);
    }
    
    public void func_146274_d() {
        try {
            super.func_146274_d();
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
        int delta = Mouse.getEventDWheel();
        if (delta != 0) {
            final int mouseX = Mouse.getEventX() * this.field_146294_l / this.field_146297_k.field_71443_c;
            final int mouseY = this.field_146295_m - Mouse.getEventY() * this.field_146295_m / this.field_146297_k.field_71440_d - 1;
            delta = MathHelper.func_76125_a(delta, -5, 5);
            ae.a(this.d, this.e, mouseX, mouseY, delta);
        }
    }
    
    protected void func_73864_a(final int mouseX, final int mouseY, final int code) {
        ac.a(this.d, this.e, mouseX, mouseY, G.a(code));
    }
    
    protected void func_146286_b(final int mouseX, final int mouseY, final int code) {
        ad.a(this.d, this.e, mouseX, mouseY, G.a(code));
    }
    
    protected void func_73869_a(final char typedChar, final int keyCode) {
        if (ab.a(this.d, typedChar, keyCode) != null) {
            return;
        }
        if (this.d instanceof P && keyCode == 15) {
            int shift = 1;
            if (Keyboard.isKeyDown(42) || Keyboard.isKeyDown(54)) {
                shift = -1;
            }
            aa.a((P)this.d, shift);
            return;
        }
        this.a(typedChar, keyCode);
    }
    
    protected abstract void a();
    
    protected void g() {
    }
    
    protected void a(final char typedChar, final int keyCode) {
        if (keyCode == 1) {
            this.f();
        }
    }
}
