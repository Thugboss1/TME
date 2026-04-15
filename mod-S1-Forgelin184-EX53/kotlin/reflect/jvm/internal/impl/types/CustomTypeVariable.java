// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;

public interface CustomTypeVariable
{
    boolean isTypeVariable();
    
    @NotNull
    KotlinType substitutionResult(@NotNull final KotlinType p0);
}
