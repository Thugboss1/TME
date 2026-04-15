// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

public class aX extends aY<Float>
{
    public aX(final ay.b<Float> textFormatter, final float value) {
        this(0.0f, 1.0f, textFormatter, value);
    }
    
    public aX(final float minValue, final float maxValue, final ay.b<Float> textFormatter, final float value) {
        super(minValue, maxValue, textFormatter, value);
    }
    
    protected Float b(final float degree) {
        return degree * (this.c() - this.b()) + this.b();
    }
    
    protected float a(final Float value) {
        return (value - this.b()) / (this.c() - this.b());
    }
}
