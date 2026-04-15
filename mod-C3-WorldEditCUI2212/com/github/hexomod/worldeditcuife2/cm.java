// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

public class cm extends ci
{
    private int a;
    private double b;
    private double c;
    private double d;
    
    public cm(final cs cmdArgEvent) {
        super(cmdArgEvent);
        this.a = cmdArgEvent.a(0);
        this.b = cmdArgEvent.b(1);
        this.c = cmdArgEvent.b(2);
        this.d = cmdArgEvent.b(3);
    }
    
    @Override
    public cq a() {
        return cq.POINT;
    }
    
    public int d() {
        return this.a;
    }
    
    public double e() {
        return this.b;
    }
    
    public double f() {
        return this.c;
    }
    
    public double g() {
        return this.d;
    }
}
