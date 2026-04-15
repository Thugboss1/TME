// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import org.jetbrains.annotations.NotNull;

public interface NameResolver
{
    @NotNull
    String getString(final int p0);
    
    @NotNull
    String getQualifiedClassName(final int p0);
    
    boolean isLocalClassName(final int p0);
}
