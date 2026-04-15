// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class TypeCapabilitiesKt
{
    public static final boolean isCustomTypeVariable(@NotNull final KotlinType $this$isCustomTypeVariable) {
        Intrinsics.checkParameterIsNotNull($this$isCustomTypeVariable, "$this$isCustomTypeVariable");
        Object unwrap;
        if (!((unwrap = $this$isCustomTypeVariable.unwrap()) instanceof CustomTypeVariable)) {
            unwrap = null;
        }
        final CustomTypeVariable customTypeVariable = (CustomTypeVariable)unwrap;
        return customTypeVariable != null && customTypeVariable.isTypeVariable();
    }
    
    @Nullable
    public static final CustomTypeVariable getCustomTypeVariable(@NotNull final KotlinType $this$getCustomTypeVariable) {
        Intrinsics.checkParameterIsNotNull($this$getCustomTypeVariable, "$this$getCustomTypeVariable");
        Object unwrap;
        if (!((unwrap = $this$getCustomTypeVariable.unwrap()) instanceof CustomTypeVariable)) {
            unwrap = null;
        }
        final CustomTypeVariable customTypeVariable = (CustomTypeVariable)unwrap;
        CustomTypeVariable customTypeVariable2;
        if (customTypeVariable != null) {
            final CustomTypeVariable it = customTypeVariable;
            final int n = 0;
            customTypeVariable2 = (it.isTypeVariable() ? it : null);
        }
        else {
            customTypeVariable2 = null;
        }
        return customTypeVariable2;
    }
    
    @NotNull
    public static final KotlinType getSubtypeRepresentative(@NotNull final KotlinType $this$getSubtypeRepresentative) {
        Intrinsics.checkParameterIsNotNull($this$getSubtypeRepresentative, "$this$getSubtypeRepresentative");
        UnwrappedType unwrap;
        if (!((unwrap = $this$getSubtypeRepresentative.unwrap()) instanceof SubtypingRepresentatives)) {
            unwrap = null;
        }
        final SubtypingRepresentatives subtypingRepresentatives = (SubtypingRepresentatives)unwrap;
        KotlinType subTypeRepresentative;
        if (subtypingRepresentatives == null || (subTypeRepresentative = subtypingRepresentatives.getSubTypeRepresentative()) == null) {
            subTypeRepresentative = $this$getSubtypeRepresentative;
        }
        return subTypeRepresentative;
    }
    
    @NotNull
    public static final KotlinType getSupertypeRepresentative(@NotNull final KotlinType $this$getSupertypeRepresentative) {
        Intrinsics.checkParameterIsNotNull($this$getSupertypeRepresentative, "$this$getSupertypeRepresentative");
        UnwrappedType unwrap;
        if (!((unwrap = $this$getSupertypeRepresentative.unwrap()) instanceof SubtypingRepresentatives)) {
            unwrap = null;
        }
        final SubtypingRepresentatives subtypingRepresentatives = (SubtypingRepresentatives)unwrap;
        KotlinType superTypeRepresentative;
        if (subtypingRepresentatives == null || (superTypeRepresentative = subtypingRepresentatives.getSuperTypeRepresentative()) == null) {
            superTypeRepresentative = $this$getSupertypeRepresentative;
        }
        return superTypeRepresentative;
    }
    
    public static final boolean sameTypeConstructors(@NotNull final KotlinType first, @NotNull final KotlinType second) {
        Intrinsics.checkParameterIsNotNull(first, "first");
        Intrinsics.checkParameterIsNotNull(second, "second");
        Object unwrap;
        if (!((unwrap = first.unwrap()) instanceof SubtypingRepresentatives)) {
            unwrap = null;
        }
        final SubtypingRepresentatives subtypingRepresentatives = (SubtypingRepresentatives)unwrap;
        if (subtypingRepresentatives == null || !subtypingRepresentatives.sameTypeConstructor(second)) {
            Object unwrap2;
            if (!((unwrap2 = second.unwrap()) instanceof SubtypingRepresentatives)) {
                unwrap2 = null;
            }
            final SubtypingRepresentatives subtypingRepresentatives2 = (SubtypingRepresentatives)unwrap2;
            if (subtypingRepresentatives2 == null || !subtypingRepresentatives2.sameTypeConstructor(first)) {
                return false;
            }
        }
        return true;
    }
}
