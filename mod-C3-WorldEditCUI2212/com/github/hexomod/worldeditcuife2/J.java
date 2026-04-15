// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.client.gui.ScaledResolution;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.GlStateManager;
import org.apache.commons.lang3.Validate;
import net.minecraft.client.Minecraft;

public class J
{
    private static final Minecraft a;
    private final F b;
    private final H c;
    private final I d;
    
    public J(final F screenSize) {
        this(screenSize, new H(0, 0));
    }
    
    public J(final F screenSize, final H widgetOffset) {
        this(screenSize, widgetOffset, new I(0, 0, screenSize));
    }
    
    public J(final F screenSize, final I scissor) {
        this(screenSize, new H(0, 0), scissor);
    }
    
    public J(final F screenSize, final H widgetOffset, final I scissor) {
        Validate.notNull((Object)screenSize, "Screen size of viewport must no be null", new Object[0]);
        Validate.notNull((Object)widgetOffset, "Widget offset of viewport must no be null", new Object[0]);
        Validate.notNull((Object)scissor, "Scissor rectangle of viewport must no be null", new Object[0]);
        this.b = screenSize;
        this.c = widgetOffset;
        this.d = scissor;
    }
    
    public F a() {
        return this.b;
    }
    
    public H b() {
        return this.c;
    }
    
    public J a(final H newWidgetOffset) {
        return new J(this.b, newWidgetOffset, this.d);
    }
    
    public J c() {
        return new J(this.b, new H(0, 0), this.d);
    }
    
    public I d() {
        return this.d;
    }
    
    public J a(final I newScissor) {
        return new J(this.b, this.c, newScissor);
    }
    
    public J e() {
        return new J(this.b, this.c, new I(0, 0, this.b));
    }
    
    public int a(final int globalX) {
        return globalX - this.c.a();
    }
    
    public int b(final int localX) {
        return localX + this.c.a();
    }
    
    public int c(final int globalY) {
        return globalY - this.c.b();
    }
    
    public int d(final int localY) {
        return localY + this.c.b();
    }
    
    public H b(final H globalPosition) {
        return new H(this.a(globalPosition.a()), this.c(globalPosition.b()));
    }
    
    public H c(final H localPosition) {
        return new H(this.b(localPosition.a()), this.d(localPosition.b()));
    }
    
    public boolean a(final int lx, final int ly) {
        return this.b(this.b(lx), this.d(ly));
    }
    
    public boolean b(final int gx, final int gy) {
        return this.d.c(gx, gy);
    }
    
    public void a(final int mx, final int my, final a drawer) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)this.c.a(), (float)this.c.b(), 0.0f);
        GL11.glEnable(3089);
        final int scale = new ScaledResolution(J.a).func_78325_e();
        GL11.glScissor(this.d.a() * scale, J.a.field_71440_d - this.d.b() * scale - this.d.e() * scale, this.d.d() * scale, this.d.e() * scale);
        drawer.a(this.a(mx), this.c(my));
        GL11.glDisable(3089);
        GlStateManager.func_179121_F();
    }
    
    static {
        a = Minecraft.func_71410_x();
    }
    
    public interface a
    {
        void a(final int p0, final int p1);
    }
}
