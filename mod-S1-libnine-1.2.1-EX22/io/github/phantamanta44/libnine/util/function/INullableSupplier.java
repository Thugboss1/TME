// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.function;

import javax.annotation.Nullable;

@FunctionalInterface
public interface INullableSupplier<T>
{
    @Nullable
    T get();
}
