// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

public abstract class d extends aR
{
    protected final ar a;
    
    public d(final ar parent) {
        super(new K[0]);
        this.a = parent;
        this.c();
        ag.a((K)this, null, true);
    }
    
    public ar a() {
        return this.a;
    }
    
    public void b() {
        if (this.a instanceof K) {
            ag.a(this.a, null, true);
        }
        this.a(true);
    }
    
    protected abstract void c();
    
    public abstract void d();
}
