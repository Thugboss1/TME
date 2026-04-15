// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors;

import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue;

public interface ReceiverParameterDescriptor extends ParameterDescriptor
{
    @NotNull
    ReceiverValue getValue();
    
    @Nullable
    ReceiverParameterDescriptor substitute(@NotNull final TypeSubstitutor p0);
}
