// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import org.apache.commons.lang3.Validate;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;

public abstract class L extends Gui implements K
{
    protected static final Minecraft b;
    private I a;
    protected boolean c;
    
    public L() {
        this.a = new I(0, 0, 0, 0);
        this.c = false;
    }
    
    public int a(final E axis) {
        return this.a.a(axis);
    }
    
    public void a(final E axis, final int coord) {
        this.a = this.a.a(axis, coord);
    }
    
    public void a_(final int width) {
        Validate.isTrue(width >= 0, "Width of widget must not be negative", new Object[0]);
        this.a = this.a.c(width);
    }
    
    public void b_(final int height) {
        Validate.isTrue(height >= 0, "Height of widget must not be negative", new Object[0]);
        this.a = this.a.d(height);
    }
    
    public int b(final E axis) {
        return this.a.b(axis);
    }
    
    public void b(final E axis, final int extent) {
        Validate.isTrue(extent >= 0, ((axis == E.X) ? "Width" : "Height") + " of widget must not be negative", new Object[0]);
        this.a = this.a.b(axis, extent);
    }
    
    public void b(final int width, final int height) {
        this.a = this.a.b(width, height);
    }
    
    public void a(final F size) {
        this.a = this.a.a(size);
    }
    
    public void a(final int x, final int y, final int width, final int height) {
        this.a = new I(x, y, width, height);
    }
    
    public void a(final I bounds) {
        this.a = bounds;
    }
    
    protected void a_() {
        this.c = false;
    }
    
    public boolean a(final boolean force) {
        return this.a(null, force);
    }
    
    public boolean a(final J viewport, final boolean force) {
        if (!this.c || force) {
            this.d_();
            this.a(viewport);
            return this.c = true;
        }
        return false;
    }
    
    protected void d_() {
    }
    
    protected void a(final J viewport) {
    }
    
    public void n() {
    }
    
    public void a(final J viewport, final int mx, final int my) {
    }
    
    public boolean a(final J viewport, final int mx, final int my, final G mouseButton) {
        return false;
    }
    
    public void b(final J viewport, final int mx, final int my, final G mouseButton) {
    }
    
    public boolean a(final J viewport, final int mx, final int my, final int delta) {
        return false;
    }
    
    public boolean a(final char typedChar, final int keyCode) {
        return false;
    }
    
    static {
        b = Minecraft.func_71410_x();
    }
}
