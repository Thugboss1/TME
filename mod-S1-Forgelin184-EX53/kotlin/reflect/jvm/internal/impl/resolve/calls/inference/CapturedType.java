// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.calls.inference;

import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.SubtypingRepresentatives;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

public final class CapturedType extends SimpleType implements SubtypingRepresentatives, CapturedTypeMarker
{
    @NotNull
    private final TypeProjection typeProjection;
    @NotNull
    private final CapturedTypeConstructor constructor;
    private final boolean isMarkedNullable;
    @NotNull
    private final Annotations annotations;
    
    @NotNull
    @Override
    public List<TypeProjection> getArguments() {
        return CollectionsKt__CollectionsKt.emptyList();
    }
    
    @NotNull
    @Override
    public MemberScope getMemberScope() {
        final MemberScope errorScope = ErrorUtils.createErrorScope("No member resolution should be done on captured type, it used only during constraint system resolution", true);
        Intrinsics.checkExpressionValueIsNotNull(errorScope, "ErrorUtils.createErrorSc\u2026solution\", true\n        )");
        return errorScope;
    }
    
    @NotNull
    @Override
    public KotlinType getSubTypeRepresentative() {
        final Variance out_VARIANCE = Variance.OUT_VARIANCE;
        final SimpleType nullableAnyType = TypeUtilsKt.getBuiltIns(this).getNullableAnyType();
        Intrinsics.checkExpressionValueIsNotNull(nullableAnyType, "builtIns.nullableAnyType");
        return this.representative(out_VARIANCE, nullableAnyType);
    }
    
    @NotNull
    @Override
    public KotlinType getSuperTypeRepresentative() {
        final Variance in_VARIANCE = Variance.IN_VARIANCE;
        final SimpleType nothingType = TypeUtilsKt.getBuiltIns(this).getNothingType();
        Intrinsics.checkExpressionValueIsNotNull(nothingType, "builtIns.nothingType");
        return this.representative(in_VARIANCE, nothingType);
    }
    
    private final KotlinType representative(final Variance variance, final KotlinType default) {
        KotlinType type;
        KotlinType kotlinType;
        if (this.typeProjection.getProjectionKind() == variance) {
            kotlinType = (type = this.typeProjection.getType());
        }
        else {
            kotlinType = default;
            type = default;
        }
        Intrinsics.checkExpressionValueIsNotNull(type, "if (typeProjection.proje\u2026jection.type else default");
        return kotlinType;
    }
    
    @Override
    public boolean sameTypeConstructor(@NotNull final KotlinType type) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        return this.getConstructor() == type.getConstructor();
    }
    
    @NotNull
    @Override
    public String toString() {
        return "Captured(" + this.typeProjection + ')' + (this.isMarkedNullable() ? "?" : "");
    }
    
    @NotNull
    @Override
    public CapturedType makeNullableAsSpecified(final boolean newNullability) {
        if (newNullability == this.isMarkedNullable()) {
            return this;
        }
        return new CapturedType(this.typeProjection, this.getConstructor(), newNullability, this.getAnnotations());
    }
    
    @NotNull
    @Override
    public CapturedType replaceAnnotations(@NotNull final Annotations newAnnotations) {
        Intrinsics.checkParameterIsNotNull(newAnnotations, "newAnnotations");
        return new CapturedType(this.typeProjection, this.getConstructor(), this.isMarkedNullable(), newAnnotations);
    }
    
    @NotNull
    @Override
    public CapturedTypeConstructor getConstructor() {
        return this.constructor;
    }
    
    @Override
    public boolean isMarkedNullable() {
        return this.isMarkedNullable;
    }
    
    @NotNull
    @Override
    public Annotations getAnnotations() {
        return this.annotations;
    }
    
    public CapturedType(@NotNull final TypeProjection typeProjection, @NotNull final CapturedTypeConstructor constructor, final boolean isMarkedNullable, @NotNull final Annotations annotations) {
        Intrinsics.checkParameterIsNotNull(typeProjection, "typeProjection");
        Intrinsics.checkParameterIsNotNull(constructor, "constructor");
        Intrinsics.checkParameterIsNotNull(annotations, "annotations");
        this.typeProjection = typeProjection;
        this.constructor = constructor;
        this.isMarkedNullable = isMarkedNullable;
        this.annotations = annotations;
    }
}
