// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class TypeWithEnhancementKt
{
    @Nullable
    public static final KotlinType getEnhancement(@NotNull final KotlinType $this$getEnhancement) {
        Intrinsics.checkParameterIsNotNull($this$getEnhancement, "$this$getEnhancement");
        return ($this$getEnhancement instanceof TypeWithEnhancement) ? ((TypeWithEnhancement)$this$getEnhancement).getEnhancement() : null;
    }
    
    @NotNull
    public static final KotlinType unwrapEnhancement(@NotNull final KotlinType $this$unwrapEnhancement) {
        Intrinsics.checkParameterIsNotNull($this$unwrapEnhancement, "$this$unwrapEnhancement");
        KotlinType enhancement;
        if ((enhancement = getEnhancement($this$unwrapEnhancement)) == null) {
            enhancement = $this$unwrapEnhancement;
        }
        return enhancement;
    }
    
    @NotNull
    public static final UnwrappedType inheritEnhancement(@NotNull final UnwrappedType $this$inheritEnhancement, @NotNull final KotlinType origin) {
        Intrinsics.checkParameterIsNotNull($this$inheritEnhancement, "$this$inheritEnhancement");
        Intrinsics.checkParameterIsNotNull(origin, "origin");
        return wrapEnhancement($this$inheritEnhancement, getEnhancement(origin));
    }
    
    @NotNull
    public static final UnwrappedType wrapEnhancement(@NotNull final UnwrappedType $this$wrapEnhancement, @Nullable final KotlinType enhancement) {
        Intrinsics.checkParameterIsNotNull($this$wrapEnhancement, "$this$wrapEnhancement");
        if (enhancement == null) {
            return $this$wrapEnhancement;
        }
        UnwrappedType unwrappedType;
        if ($this$wrapEnhancement instanceof SimpleType) {
            unwrappedType = new SimpleTypeWithEnhancement((SimpleType)$this$wrapEnhancement, enhancement);
        }
        else {
            if (!($this$wrapEnhancement instanceof FlexibleType)) {
                throw new NoWhenBranchMatchedException();
            }
            unwrappedType = new FlexibleTypeWithEnhancement((FlexibleType)$this$wrapEnhancement, enhancement);
        }
        return unwrappedType;
    }
}
