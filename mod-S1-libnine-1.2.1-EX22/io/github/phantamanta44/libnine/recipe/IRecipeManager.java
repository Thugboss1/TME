// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.recipe;

import io.github.phantamanta44.libnine.recipe.output.IRcpOut;
import io.github.phantamanta44.libnine.recipe.input.IRcpIn;

public interface IRecipeManager
{
     <T, I extends IRcpIn<T>, O extends IRcpOut<?>, R extends IRcp<T, I, O>> IRecipeList<T, I, O, R> getRecipeList(final Class<R> p0);
    
    void addType(final Class<? extends IRcp<?, ?, ?>> p0);
}
