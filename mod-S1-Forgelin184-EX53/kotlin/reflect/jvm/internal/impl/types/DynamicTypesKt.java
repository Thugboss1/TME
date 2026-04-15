// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class DynamicTypesKt
{
    public static final boolean isDynamic(@NotNull final KotlinType $this$isDynamic) {
        Intrinsics.checkParameterIsNotNull($this$isDynamic, "$this$isDynamic");
        return $this$isDynamic.unwrap() instanceof DynamicType;
    }
}
