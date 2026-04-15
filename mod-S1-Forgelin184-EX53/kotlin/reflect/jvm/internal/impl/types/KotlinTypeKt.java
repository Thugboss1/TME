// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class KotlinTypeKt
{
    public static final boolean isNullable(@NotNull final KotlinType $this$isNullable) {
        Intrinsics.checkParameterIsNotNull($this$isNullable, "$this$isNullable");
        return TypeUtils.isNullableType($this$isNullable);
    }
    
    public static final boolean isError(@NotNull final KotlinType $this$isError) {
        Intrinsics.checkParameterIsNotNull($this$isError, "$this$isError");
        final UnwrappedType unwrapped = $this$isError.unwrap();
        final int n = 0;
        return unwrapped instanceof ErrorType || (unwrapped instanceof FlexibleType && ((FlexibleType)unwrapped).getDelegate() instanceof ErrorType);
    }
}
