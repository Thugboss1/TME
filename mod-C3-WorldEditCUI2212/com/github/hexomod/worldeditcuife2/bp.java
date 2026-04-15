// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.client.renderer.GlStateManager;
import java.awt.Color;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class bp extends aG
{
    boolean a;
    private float e;
    boolean d;
    private static Color f;
    private static Color g;
    private static Color h;
    
    public bp(final be text) {
        super(text.a());
        this.a = true;
        this.e = 0.0f;
        this.d = true;
    }
    
    public bp(final String text) {
        this(new bg(text));
    }
    
    public aG a(final be text) {
        return this.b(text.a());
    }
    
    @Override
    public aG b(final String text) {
        return super.b(text);
    }
    
    public void b(final boolean enable) {
        this.a = enable;
    }
    
    public boolean a() {
        return this.a;
    }
    
    public void a(final float angle) {
        this.e = angle;
    }
    
    public float b() {
        return this.e;
    }
    
    public boolean d() {
        return this.d;
    }
    
    public void c(final boolean shadowed) {
        this.d = shadowed;
    }
    
    public static void a(final Color disableColor) {
        bp.f = disableColor;
    }
    
    public static Color q() {
        return bp.f;
    }
    
    public static void b(final Color enableColor) {
        bp.g = enableColor;
    }
    
    public static Color r() {
        return bp.g;
    }
    
    public static void c(final Color hoverColor) {
        bp.h = hoverColor;
    }
    
    public static Color s() {
        return bp.h;
    }
    
    public void c(final int x, final int y) {
        super.a(x - this.i() / 2, y);
    }
    
    @Override
    protected void d_() {
        this.b(bp.b.field_71466_p.func_78256_a(this.c()), 11);
    }
    
    @Override
    public void d(final J viewport, final int lmx, final int lmy) {
        final boolean hover = this.b(viewport, lmx, lmy);
        final Color finalColor = this.a ? (hover ? bp.h : bp.g) : bp.f;
        if (this.e != 0.0f) {
            GlStateManager.func_179114_b(this.e, 0.0f, 0.0f, 1.0f);
        }
        if (this.d) {
            bp.b.field_71466_p.func_175063_a(this.c(), (float)this.f(), (float)(this.g() + 2), finalColor.getRGB());
        }
        else {
            bp.b.field_71466_p.func_78276_b(this.c(), this.f(), this.g() + 2, finalColor.getRGB());
        }
    }
    
    static {
        bp.f = new Color(10526880);
        bp.g = new Color(15461355);
        bp.h = new Color(16777120);
    }
}
