// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

public class cn extends ci
{
    private int a;
    private int b;
    private int c;
    
    public cn(final cs cmdArgEvent) {
        super(cmdArgEvent);
        this.a = cmdArgEvent.a(0);
        this.b = cmdArgEvent.a(1);
        this.c = cmdArgEvent.a(2);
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
    
    public int f() {
        return this.c;
    }
}
