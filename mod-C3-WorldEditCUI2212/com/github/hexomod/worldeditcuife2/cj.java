// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

public class cj extends ci
{
    private int a;
    private int b;
    private int c;
    private double d;
    private double e;
    
    public cj(final cs cmdArgEvent) {
        super(cmdArgEvent);
        this.a = cmdArgEvent.a(0);
        this.b = cmdArgEvent.a(1);
        this.c = cmdArgEvent.a(2);
        this.d = cmdArgEvent.b(3);
        this.e = cmdArgEvent.b(4);
    }
    
    @Override
    public cq a() {
        return cq.POINT;
    }
    
    public int d() {
        return this.a;
    }
    
    public int e() {
        return this.b;
    }
    
    public int f() {
        return this.c;
    }
    
    public double g() {
        return this.d;
    }
    
    public double h() {
        return this.e;
    }
}
