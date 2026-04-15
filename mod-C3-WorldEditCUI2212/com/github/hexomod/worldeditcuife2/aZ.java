// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

public class aZ extends aY<Integer>
{
    public aZ(final int minValue, final int maxValue, final ay.b<Integer> textFormatter, final int value) {
        super(minValue, maxValue, textFormatter, value);
    }
    
    protected Integer b(final float degree) {
        return Math.round(degree * (this.c() - this.b()) + this.b());
    }
    
    protected float a(final Integer value) {
        return (value - this.b()) / (float)(this.c() - this.b());
    }
}
