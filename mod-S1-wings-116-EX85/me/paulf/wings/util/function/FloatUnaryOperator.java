// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.util.function;

@FunctionalInterface
public interface FloatUnaryOperator
{
    float applyAsFloat(final float p0);
    
    default FloatUnaryOperator identity() {
        return t -> t;
    }
}
