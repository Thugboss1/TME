// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.JvmOverloads;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public final class TypeSubstitutionKt
{
    @JvmOverloads
    @NotNull
    public static final KotlinType replace(@NotNull final KotlinType $this$replace, @NotNull final List<? extends TypeProjection> newArguments, @NotNull final Annotations newAnnotations) {
        Intrinsics.checkParameterIsNotNull($this$replace, "$this$replace");
        Intrinsics.checkParameterIsNotNull(newArguments, "newArguments");
        Intrinsics.checkParameterIsNotNull(newAnnotations, "newAnnotations");
        if ((newArguments.isEmpty() || newArguments == $this$replace.getArguments()) && newAnnotations == $this$replace.getAnnotations()) {
            return $this$replace;
        }
        final UnwrappedType unwrap;
        final UnwrappedType unwrapped = unwrap = $this$replace.unwrap();
        KotlinType kotlinType;
        if (unwrap instanceof FlexibleType) {
            kotlinType = KotlinTypeFactory.flexibleType(replace(((FlexibleType)unwrapped).getLowerBound(), newArguments, newAnnotations), replace(((FlexibleType)unwrapped).getUpperBound(), newArguments, newAnnotations));
        }
        else {
            if (!(unwrap instanceof SimpleType)) {
                throw new NoWhenBranchMatchedException();
            }
            kotlinType = replace((SimpleType)unwrapped, newArguments, newAnnotations);
        }
        return kotlinType;
    }
    
    @JvmOverloads
    @NotNull
    public static final SimpleType replace(@NotNull final SimpleType $this$replace, @NotNull final List<? extends TypeProjection> newArguments, @NotNull final Annotations newAnnotations) {
        Intrinsics.checkParameterIsNotNull($this$replace, "$this$replace");
        Intrinsics.checkParameterIsNotNull(newArguments, "newArguments");
        Intrinsics.checkParameterIsNotNull(newAnnotations, "newAnnotations");
        if (newArguments.isEmpty() && newAnnotations == $this$replace.getAnnotations()) {
            return $this$replace;
        }
        if (newArguments.isEmpty()) {
            return $this$replace.replaceAnnotations(newAnnotations);
        }
        return KotlinTypeFactory.simpleType(newAnnotations, $this$replace.getConstructor(), newArguments, $this$replace.isMarkedNullable());
    }
    
    @NotNull
    public static final SimpleType asSimpleType(@NotNull final KotlinType $this$asSimpleType) {
        Intrinsics.checkParameterIsNotNull($this$asSimpleType, "$this$asSimpleType");
        UnwrappedType unwrap;
        if (!((unwrap = $this$asSimpleType.unwrap()) instanceof SimpleType)) {
            unwrap = null;
        }
        final SimpleType simpleType = (SimpleType)unwrap;
        if (simpleType != null) {
            return simpleType;
        }
        throw new IllegalStateException(("This is should be simple type: " + $this$asSimpleType).toString());
    }
}
