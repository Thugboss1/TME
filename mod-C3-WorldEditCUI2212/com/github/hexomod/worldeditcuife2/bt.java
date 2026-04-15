// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;
import java.awt.Color;

public class bt
{
    private float a;
    private Color b;
    
    public bt(final float width, final Color color) {
        this.a = width;
        this.b = color;
    }
    
    public bt(final float width, final float r, final float g, final float b, final float a) {
        this(width, new Color(r, g, b, a));
    }
    
    public bt(final Color color) {
        this(0.0f, color);
    }
    
    public bt(final float r, final float g, final float b, final float a) {
        this(new Color(r, g, b, a));
    }
    
    public float a() {
        return this.a;
    }
    
    public Color b() {
        return this.b;
    }
    
    public float c() {
        return this.b.getRed() / 255.0f;
    }
    
    public float d() {
        return this.b.getGreen() / 255.0f;
    }
    
    public float e() {
        return this.b.getBlue() / 255.0f;
    }
    
    public float f() {
        return this.b.getAlpha() / 255.0f;
    }
    
    public void a(final float width) {
        this.a = width;
    }
    
    public void a(final int r, final int g, final int b, final int a) {
        this.b = new Color(r, g, b, a);
    }
    
    public void a(final float r, final float g, final float b, final float a) {
        this.b = new Color(r, g, b, a);
    }
    
    public void a(final Color color) {
        this.b = color;
    }
    
    public void g() {
        if (this.a > 0.0f) {
            GL11.glLineWidth(this.a);
        }
    }
    
    public void h() {
        GlStateManager.func_179131_c(this.b.getRed() / 255.0f, this.b.getGreen() / 255.0f, this.b.getBlue() / 255.0f, this.b.getAlpha() / 255.0f);
    }
}
