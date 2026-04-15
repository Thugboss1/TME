// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.util.math.MathHelper;
import java.util.Iterator;

public abstract class aH extends S implements ax
{
    private final int a;
    private ar d;
    private int e;
    private int f;
    
    public aH(final int extraScrollHeight) {
        this(10, extraScrollHeight);
    }
    
    public aH(final int width, final int extraScrollHeight) {
        this.f = -1;
        this.a_(width);
        this.a = extraScrollHeight;
    }
    
    @Override
    public ar a() {
        return this.d;
    }
    
    @Override
    public void a(final ar container) {
        this.d = container;
    }
    
    protected int c() {
        int minY = Integer.MAX_VALUE;
        int maxY = Integer.MIN_VALUE;
        for (final K w : this.d.o()) {
            if (w.g() < minY) {
                minY = w.g();
            }
            if (w.g() + w.e() > maxY) {
                maxY = w.g() + w.e();
            }
        }
        return (minY > maxY) ? 0 : (maxY - minY + this.a);
    }
    
    protected int d() {
        return this.c() - this.e();
    }
    
    @Override
    public int b() {
        return this.e;
    }
    
    @Override
    public void c(final int widgetShift) {
        final int heightDiff = this.d();
        if (heightDiff > 0) {
            this.e = MathHelper.func_76125_a(widgetShift, 0, heightDiff);
        }
    }
    
    @Override
    public void e(final int p) {
        final int heightDiff = this.d();
        if (heightDiff > 0) {
            this.d((int)(p * (1.0f + heightDiff / (float)this.e())));
        }
    }
    
    @Override
    protected void d_() {
        this.b_(this.d.e());
    }
    
    @Override
    public void d(final J viewport, final int lmx, final int lmy) {
        if (this.d() <= 0) {
            return;
        }
        this.d(0);
        final int length = this.q();
        if (this.f != -1) {
            float scrollMultiplier = 1.0f;
            int diff = this.d();
            if (diff < 1) {
                diff = 1;
            }
            scrollMultiplier /= (this.e() - length) / (float)diff;
            this.d((int)((lmy - this.f) * scrollMultiplier));
            this.f = lmy;
        }
        this.r();
        int y = this.e * (this.e() - length) / this.d() + this.g();
        if (y < this.g()) {
            y = this.g();
        }
        this.c(y, length);
    }
    
    protected int q() {
        final int contentHeight = this.c();
        if (contentHeight == 0) {
            return 0;
        }
        int length = this.e() * this.e() / contentHeight;
        if (length < 32) {
            length = 32;
        }
        if (length > this.e() - 8) {
            length = this.e() - 8;
        }
        return length;
    }
    
    protected abstract void r();
    
    protected abstract void c(final int p0, final int p1);
    
    @Override
    public boolean c(final J viewport, final int lmx, final int lmy, final G mouseButton) {
        if (mouseButton == G.LEFT && this.b(viewport, lmx, lmy)) {
            this.f = lmy;
            return true;
        }
        return false;
    }
    
    @Override
    public void e(final J viewport, final int lmx, final int lmy, final G mouseButton) {
        if (mouseButton == G.LEFT) {
            this.f = -1;
        }
    }
}
