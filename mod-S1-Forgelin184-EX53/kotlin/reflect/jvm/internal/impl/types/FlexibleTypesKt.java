// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.NoWhenBranchMatchedException;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class FlexibleTypesKt
{
    public static final boolean isFlexible(@NotNull final KotlinType $this$isFlexible) {
        Intrinsics.checkParameterIsNotNull($this$isFlexible, "$this$isFlexible");
        return $this$isFlexible.unwrap() instanceof FlexibleType;
    }
    
    @NotNull
    public static final FlexibleType asFlexibleType(@NotNull final KotlinType $this$asFlexibleType) {
        Intrinsics.checkParameterIsNotNull($this$asFlexibleType, "$this$asFlexibleType");
        final UnwrappedType unwrap = $this$asFlexibleType.unwrap();
        if (unwrap == null) {
            throw new TypeCastException("null cannot be cast to non-null type org.jetbrains.kotlin.types.FlexibleType");
        }
        return (FlexibleType)unwrap;
    }
    
    @NotNull
    public static final SimpleType lowerIfFlexible(@NotNull final KotlinType $this$lowerIfFlexible) {
        Intrinsics.checkParameterIsNotNull($this$lowerIfFlexible, "$this$lowerIfFlexible");
        final UnwrappedType $this$with = $this$lowerIfFlexible.unwrap();
        final int n = 0;
        final UnwrappedType unwrappedType = $this$with;
        SimpleType lowerBound;
        if (unwrappedType instanceof FlexibleType) {
            lowerBound = ((FlexibleType)$this$with).getLowerBound();
        }
        else {
            if (!(unwrappedType instanceof SimpleType)) {
                throw new NoWhenBranchMatchedException();
            }
            lowerBound = (SimpleType)$this$with;
        }
        return lowerBound;
    }
    
    @NotNull
    public static final SimpleType upperIfFlexible(@NotNull final KotlinType $this$upperIfFlexible) {
        Intrinsics.checkParameterIsNotNull($this$upperIfFlexible, "$this$upperIfFlexible");
        final UnwrappedType $this$with = $this$upperIfFlexible.unwrap();
        final int n = 0;
        final UnwrappedType unwrappedType = $this$with;
        SimpleType upperBound;
        if (unwrappedType instanceof FlexibleType) {
            upperBound = ((FlexibleType)$this$with).getUpperBound();
        }
        else {
            if (!(unwrappedType instanceof SimpleType)) {
                throw new NoWhenBranchMatchedException();
            }
            upperBound = (SimpleType)$this$with;
        }
        return upperBound;
    }
}
