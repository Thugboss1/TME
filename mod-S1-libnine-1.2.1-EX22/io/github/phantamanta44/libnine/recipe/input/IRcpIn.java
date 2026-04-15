// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.recipe.input;

public interface IRcpIn<T>
{
    boolean matches(final T p0);
    
    T consume(final T p0);
}
