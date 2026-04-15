// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

public class cl extends ci
{
    private int a;
    private int b;
    
    public cl(final cs cmdArgEvent) {
        super(cmdArgEvent);
        this.a = cmdArgEvent.a(0);
        this.b = cmdArgEvent.a(1);
    }
    
    @Override
    public cq a() {
        return cq.POINT2D;
    }
    
    public int d() {
        return this.a;
    }
    
    public int e() {
        return this.b;
    }
}
