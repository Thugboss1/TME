// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos;
import java.awt.Color;

public class bQ extends br<bQ>
{
    private bB e;
    private bB f;
    private by g;
    private Color h;
    private Color i;
    private float j;
    private float k;
    
    public bQ() {
        this.h = new Color(245, 0, 0, 170);
        this.i = new Color(245, 0, 0, 90);
        this.j = 1.8f;
        this.k = 1.4f;
        this.e = null;
        this.f = null;
        this.g = new by().d(true).a(true).b(true).c(true).h(this.j, this.h).a(this.k, this.i);
    }
    
    public bQ(final BlockPos from, final BlockPos to) {
        this.h = new Color(245, 0, 0, 170);
        this.i = new Color(245, 0, 0, 90);
        this.j = 1.8f;
        this.k = 1.4f;
        this.e = bB.a(from);
        this.f = bB.a(to);
        this.g = new by(new bD(this.e, this.f)).c(true).a(this.k, this.i);
    }
    
    public bQ a(final BlockPos from, final BlockPos to) {
        this.e = bB.a(from);
        this.f = bB.a(to);
        if (this.e != null && this.f != null) {
            this.g.a(new bD(this.e, this.f));
        }
        else {
            this.g.a(null, (Vec3d)null);
        }
        return this;
    }
    
    public bQ a(final BlockPos from) {
        this.e = bB.a(from);
        if (this.e != null && this.f != null) {
            this.g.a(new bD(this.e, this.f));
        }
        else {
            this.g.a(null, (Vec3d)null);
        }
        return this;
    }
    
    public bQ b(final BlockPos to) {
        this.f = bB.a(to);
        if (this.e != null && this.f != null) {
            this.g.a(new bD(this.e, this.f));
        }
        else {
            this.g.a(null, (Vec3d)null);
        }
        return this;
    }
    
    public bQ a(final Color edgeColor, final Color gridColor) {
        this.h = edgeColor;
        this.i = gridColor;
        this.g.h(this.j, edgeColor);
        this.g.a(this.k, gridColor);
        return this;
    }
    
    public bQ a(final float edgeWidth) {
        this.k = this.k;
        this.g.h(edgeWidth, this.h);
        return this;
    }
    
    public bQ a(final Color edgeColor) {
        this.h = edgeColor;
        this.g.h(this.j, edgeColor);
        return this;
    }
    
    public bQ b(final float gridWidth) {
        this.k = gridWidth;
        this.g.a(gridWidth, this.i);
        return this;
    }
    
    public bQ b(final Color gridColor) {
        this.i = gridColor;
        this.g.a(this.k, gridColor);
        return this;
    }
    
    public bQ d(final boolean blend) {
        if (this.g.a(blend) != null && super.a(blend) != null) {
            return this;
        }
        return null;
    }
    
    public bQ e(final boolean transparency) {
        if (this.g.b(transparency) != null && super.b(transparency) != null) {
            return this;
        }
        return null;
    }
    
    public bQ f(final boolean hidden) {
        if (this.g.c(hidden) != null && super.c(hidden) != null) {
            return this;
        }
        return null;
    }
    
    public void a(final bB from, final bB to, final bI viewPos) {
        this.g.a(new bD(from, to)).a(viewPos);
    }
    
    public void a(final bI viewPos) {
        this.g.a(viewPos);
    }
}
