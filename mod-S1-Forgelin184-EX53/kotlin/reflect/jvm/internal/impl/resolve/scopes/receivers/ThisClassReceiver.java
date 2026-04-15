// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers;

import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;

public interface ThisClassReceiver extends ReceiverValue
{
    @NotNull
    ClassDescriptor getClassDescriptor();
}
