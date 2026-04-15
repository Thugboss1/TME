// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.recipe;

import io.github.phantamanta44.libnine.recipe.output.IRcpOut;
import io.github.phantamanta44.libnine.recipe.input.IRcpIn;

public interface IRcp<T, I extends IRcpIn<T>, O extends IRcpOut<?>>
{
    I input();
    
    O mapToOutput(final T p0);
}
