// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import java.awt.Color;
import net.minecraft.util.math.BlockPos;

public class bJ extends br<bJ>
{
    private BlockPos g;
    private by h;
    private by i;
    protected Color e;
    protected Color f;
    private float j;
    private float k;
    private float l;
    
    public bJ() {
        this((BlockPos)null);
    }
    
    public bJ(final BlockPos pos) {
        this.e = new Color(255, 255, 255, 170);
        this.f = new Color(255, 255, 255, 80);
        this.j = 1.8f;
        this.k = 0.8f;
        this.l = 0.03f;
        this.g = pos;
        this.h = new by(pos).c(true).h(this.j, this.e);
        this.i = new by(pos).c(true).h(this.k, this.f).a(this.l);
    }
    
    public bJ(final bJ blockPosition) {
        this.e = new Color(255, 255, 255, 170);
        this.f = new Color(255, 255, 255, 80);
        this.j = 1.8f;
        this.k = 0.8f;
        this.l = 0.03f;
        this.g = blockPosition.g;
        this.h = new by(blockPosition.g).c(blockPosition.c).a(blockPosition.a).h(blockPosition.j, blockPosition.e);
        this.i = new by(blockPosition.g).c(blockPosition.c).a(blockPosition.a).h(blockPosition.k, blockPosition.f).a(blockPosition.l);
    }
    
    public bJ a(final BlockPos blockPos) {
        this.g = blockPos;
        if (this.g != null) {
            this.h.a(this.g);
            this.i.a(this.g);
        }
        return this;
    }
    
    public bJ a(final Color color) {
        this.e = color;
        this.h.h(this.j, this.e);
        return this;
    }
    
    public bJ b(final Color color) {
        this.f = color;
        this.i.h(this.k, this.f);
        return this;
    }
    
    public bJ a(final float width) {
        this.j = width;
        this.h.h(this.j, this.e);
        return this;
    }
    
    public bJ b(final float width) {
        this.k = width;
        this.i.h(this.k, this.f);
        return this;
    }
    
    public bJ c(final float gap) {
        this.l = gap;
        this.i.a(gap);
        return this;
    }
    
    public bJ d(final boolean blend) {
        this.h.a(blend);
        this.i.a(blend);
        return super.a(blend);
    }
    
    public bJ e(final boolean transparency) {
        this.h.b(transparency);
        this.i.b(transparency);
        return super.b(transparency);
    }
    
    public bJ f(final boolean hidden) {
        this.h.c(hidden);
        this.i.c(hidden);
        return super.c(hidden);
    }
    
    public BlockPos d() {
        return this.g;
    }
    
    public void a(final BlockPos blockPos, final bI viewPos) {
        this.h.a(blockPos).a(viewPos);
        this.i.a(blockPos).a(viewPos);
    }
    
    public void a(final bI viewPos) {
        this.h.a(viewPos);
        this.i.a(viewPos);
    }
}
