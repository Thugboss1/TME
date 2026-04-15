// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.util.math.BlockPos;

public class bP extends br<bP>
{
    private BlockPos e;
    private BlockPos f;
    private bR g;
    private bS h;
    private bQ i;
    
    public bP() {
        this.e = null;
        this.f = null;
        this.g = new bR();
        this.h = new bS();
        this.i = new bQ();
    }
    
    public bP(final BlockPos from, final BlockPos to) {
        this.e = null;
        this.f = null;
        this.g = new bR();
        this.h = new bS();
        this.i = new bQ();
        this.e = from;
        this.f = to;
        this.g = new bR(from);
        this.h = new bS(to);
        this.i = new bQ(from, to);
    }
    
    public bP a(final BlockPos from, final BlockPos to) {
        this.e = from;
        this.f = to;
        this.g.b(from);
        this.h.b(to);
        this.i.a(from, to);
        return this;
    }
    
    public bP a(final bB from) {
        this.e = from;
        this.g.b(from);
        this.i.a(from);
        return this;
    }
    
    public bP b(final bB to) {
        this.f = to;
        this.h.b(to);
        this.i.b(to);
        return this;
    }
    
    public bR d() {
        return this.g;
    }
    
    public bS e() {
        return this.h;
    }
    
    public bQ f() {
        return this.i;
    }
    
    public void a(final bB from, final bB to, final bI viewPos) {
        this.a(from, to).a(viewPos);
    }
    
    public void a(final bI viewPos) {
        if (this.e != null && this.f != null) {
            this.i.a(viewPos);
        }
        if (this.e != null) {
            this.g.a(viewPos);
        }
        if (this.f != null) {
            this.h.a(viewPos);
        }
    }
}
