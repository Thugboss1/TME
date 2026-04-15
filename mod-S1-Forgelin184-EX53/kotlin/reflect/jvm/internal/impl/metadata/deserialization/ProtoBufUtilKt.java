// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import java.util.List;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;

public final class ProtoBufUtilKt
{
    @Nullable
    public static final <M extends GeneratedMessageLite.ExtendableMessage<M>, T> T getExtensionOrNull(@NotNull final GeneratedMessageLite.ExtendableMessage<M> $this$getExtensionOrNull, @NotNull final GeneratedMessageLite.GeneratedExtension<M, T> extension) {
        Intrinsics.checkParameterIsNotNull($this$getExtensionOrNull, "$this$getExtensionOrNull");
        Intrinsics.checkParameterIsNotNull(extension, "extension");
        return $this$getExtensionOrNull.hasExtension((GeneratedMessageLite.GeneratedExtension<M, Object>)extension) ? $this$getExtensionOrNull.getExtension((GeneratedMessageLite.GeneratedExtension<M, Type>)extension) : null;
    }
    
    @Nullable
    public static final <M extends GeneratedMessageLite.ExtendableMessage<M>, T> T getExtensionOrNull(@NotNull final GeneratedMessageLite.ExtendableMessage<M> $this$getExtensionOrNull, @NotNull final GeneratedMessageLite.GeneratedExtension<M, List<T>> extension, final int index) {
        Intrinsics.checkParameterIsNotNull($this$getExtensionOrNull, "$this$getExtensionOrNull");
        Intrinsics.checkParameterIsNotNull(extension, "extension");
        return (index < $this$getExtensionOrNull.getExtensionCount((GeneratedMessageLite.GeneratedExtension<M, List<Object>>)extension)) ? $this$getExtensionOrNull.getExtension((GeneratedMessageLite.GeneratedExtension<M, List<Type>>)extension, index) : null;
    }
}
