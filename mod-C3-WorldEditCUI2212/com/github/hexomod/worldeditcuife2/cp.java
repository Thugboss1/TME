// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

public class cp extends ci
{
    cz a;
    
    public cp(final cs cmdArgEvent) {
        super(cmdArgEvent);
        this.a = cz.a(cmdArgEvent.c(0));
    }
    
    @Override
    public cq a() {
        return cq.SELECTION;
    }
    
    public cz d() {
        return this.a;
    }
}
