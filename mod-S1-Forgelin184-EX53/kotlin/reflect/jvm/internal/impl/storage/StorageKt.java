// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.storage;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;

public final class StorageKt
{
    @NotNull
    public static final <T> T getValue(@NotNull final NotNullLazyValue<? extends T> $this$getValue, @Nullable final Object _this, @NotNull final KProperty<?> p) {
        Intrinsics.checkParameterIsNotNull($this$getValue, "$this$getValue");
        Intrinsics.checkParameterIsNotNull(p, "p");
        return $this$getValue.invoke();
    }
    
    @Nullable
    public static final <T> T getValue(@NotNull final NullableLazyValue<? extends T> $this$getValue, @Nullable final Object _this, @NotNull final KProperty<?> p) {
        Intrinsics.checkParameterIsNotNull($this$getValue, "$this$getValue");
        Intrinsics.checkParameterIsNotNull(p, "p");
        return $this$getValue.invoke();
    }
}
