// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util;

import javax.annotation.Nullable;
import java.util.function.Supplier;

public class LazyConstant<T> implements Supplier<T>
{
    private final Supplier<T> factory;
    @Nullable
    private T value;
    
    public LazyConstant(final Supplier<T> factory) {
        this.factory = factory;
    }
    
    @Override
    public T get() {
        return (this.value != null) ? this.value : (this.value = this.factory.get());
    }
}
