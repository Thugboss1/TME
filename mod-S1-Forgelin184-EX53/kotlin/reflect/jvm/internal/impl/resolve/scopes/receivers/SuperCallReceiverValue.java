// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers;

import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public interface SuperCallReceiverValue extends ReceiverValue
{
    @NotNull
    KotlinType getThisType();
}
