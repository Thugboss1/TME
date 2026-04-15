// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class InvalidModuleException extends IllegalStateException
{
    public InvalidModuleException(@NotNull final String message) {
        Intrinsics.checkParameterIsNotNull(message, "message");
        super(message);
    }
}
