// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

public abstract class ci
{
    private cs a;
    
    public ci(final cs cmdArgEvent) {
        this.a = cmdArgEvent;
    }
    
    public abstract cq a();
    
    public cs b() {
        return this.a;
    }
    
    public boolean c() throws IllegalStateException, IllegalArgumentException {
        if (this.a.a() == null || this.a.a().isEmpty()) {
            throw new IllegalStateException("Command not definded");
        }
        if (this.a.b().length < cq.a(this.a.a()).c()) {
            throw new IllegalArgumentException("Invalid number of parameters. " + this.a.a() + " require at least " + cq.a(this.a.a()).c() + " parameters.");
        }
        if (this.a.b().length > cq.a(this.a.a()).b()) {
            throw new IllegalArgumentException("Invalid number of parameters. " + this.a.a() + " require a maximum of " + cq.a(this.a.a()).b() + " parameters.");
        }
        return true;
    }
}
