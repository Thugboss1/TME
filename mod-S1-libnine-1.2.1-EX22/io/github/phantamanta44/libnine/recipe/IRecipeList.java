// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.recipe;

import java.util.Collection;
import javax.annotation.Nullable;
import io.github.phantamanta44.libnine.recipe.output.IRcpOut;
import io.github.phantamanta44.libnine.recipe.input.IRcpIn;

public interface IRecipeList<T, I extends IRcpIn<T>, O extends IRcpOut<?>, R extends IRcp<T, I, O>>
{
    @Nullable
    R findRecipe(final T p0);
    
    Collection<R> recipes();
    
    void add(final R p0);
}
