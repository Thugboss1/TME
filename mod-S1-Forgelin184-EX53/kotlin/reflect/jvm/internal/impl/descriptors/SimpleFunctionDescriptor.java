// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors;

import org.jetbrains.annotations.NotNull;

public interface SimpleFunctionDescriptor extends FunctionDescriptor
{
    @NotNull
    CopyBuilder<? extends SimpleFunctionDescriptor> newCopyBuilder();
}
