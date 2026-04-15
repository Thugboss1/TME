// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

public class co extends ci
{
    private int[] a;
    
    public co(final cs cmdArgEvent) {
        super(cmdArgEvent);
        this.a = new int[cmdArgEvent.b().length];
        for (int i = 0; i < cmdArgEvent.b().length; ++i) {
            this.a[i] = cmdArgEvent.a(i);
        }
    }
    
    @Override
    public cq a() {
        return cq.POINT;
    }
    
    public int d() {
        return this.a.length;
    }
    
    public int a(final int index) {
        return this.a[index];
    }
}
