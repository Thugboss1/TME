// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend;

import javax.annotation.Nullable;
import java.util.function.Supplier;

public interface ClientSupplier<T> extends Supplier<T>
{
    @Nullable
    default T get() {
        return null;
    }
}
