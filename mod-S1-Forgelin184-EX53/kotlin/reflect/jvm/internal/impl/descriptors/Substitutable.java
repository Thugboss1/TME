// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors;

import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;

public interface Substitutable<T extends DeclarationDescriptorNonRoot>
{
    @NotNull
    T substitute(@NotNull final TypeSubstitutor p0);
}
