// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.kotlin;

import org.jetbrains.annotations.NotNull;

public interface JvmTypeFactory<T>
{
    @NotNull
    T boxType(@NotNull final T p0);
    
    @NotNull
    T createFromString(@NotNull final String p0);
    
    @NotNull
    T createObjectType(@NotNull final String p0);
    
    @NotNull
    String toString(@NotNull final T p0);
    
    @NotNull
    T getJavaLangClassType();
}
