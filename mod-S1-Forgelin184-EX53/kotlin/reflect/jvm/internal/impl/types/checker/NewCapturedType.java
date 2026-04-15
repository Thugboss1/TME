// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

public final class NewCapturedType extends SimpleType implements CapturedTypeMarker
{
    @NotNull
    private final CaptureStatus captureStatus;
    @NotNull
    private final NewCapturedTypeConstructor constructor;
    @Nullable
    private final UnwrappedType lowerType;
    @NotNull
    private final Annotations annotations;
    private final boolean isMarkedNullable;
    
    @NotNull
    @Override
    public List<TypeProjection> getArguments() {
        return CollectionsKt__CollectionsKt.emptyList();
    }
    
    @NotNull
    @Override
    public MemberScope getMemberScope() {
        final MemberScope errorScope = ErrorUtils.createErrorScope("No member resolution should be done on captured type!", true);
        Intrinsics.checkExpressionValueIsNotNull(errorScope, "ErrorUtils.createErrorSc\u2026on captured type!\", true)");
        return errorScope;
    }
    
    @NotNull
    @Override
    public NewCapturedType replaceAnnotations(@NotNull final Annotations newAnnotations) {
        Intrinsics.checkParameterIsNotNull(newAnnotations, "newAnnotations");
        return new NewCapturedType(this.captureStatus, this.getConstructor(), this.lowerType, newAnnotations, this.isMarkedNullable());
    }
    
    @NotNull
    @Override
    public NewCapturedType makeNullableAsSpecified(final boolean newNullability) {
        return new NewCapturedType(this.captureStatus, this.getConstructor(), this.lowerType, this.getAnnotations(), newNullability);
    }
    
    @NotNull
    @Override
    public NewCapturedTypeConstructor getConstructor() {
        return this.constructor;
    }
    
    @Nullable
    public final UnwrappedType getLowerType() {
        return this.lowerType;
    }
    
    @NotNull
    @Override
    public Annotations getAnnotations() {
        return this.annotations;
    }
    
    @Override
    public boolean isMarkedNullable() {
        return this.isMarkedNullable;
    }
    
    public NewCapturedType(@NotNull final CaptureStatus captureStatus, @NotNull final NewCapturedTypeConstructor constructor, @Nullable final UnwrappedType lowerType, @NotNull final Annotations annotations, final boolean isMarkedNullable) {
        Intrinsics.checkParameterIsNotNull(captureStatus, "captureStatus");
        Intrinsics.checkParameterIsNotNull(constructor, "constructor");
        Intrinsics.checkParameterIsNotNull(annotations, "annotations");
        this.captureStatus = captureStatus;
        this.constructor = constructor;
        this.lowerType = lowerType;
        this.annotations = annotations;
        this.isMarkedNullable = isMarkedNullable;
    }
    
    public NewCapturedType(@NotNull final CaptureStatus captureStatus, @Nullable final UnwrappedType lowerType, @NotNull final TypeProjection projection) {
        Intrinsics.checkParameterIsNotNull(captureStatus, "captureStatus");
        Intrinsics.checkParameterIsNotNull(projection, "projection");
        this(captureStatus, new NewCapturedTypeConstructor(projection, null, 2, null), lowerType, null, false, 24, null);
    }
}
