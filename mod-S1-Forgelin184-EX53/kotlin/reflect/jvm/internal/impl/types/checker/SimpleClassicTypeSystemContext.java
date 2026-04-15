// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.reflect.jvm.internal.impl.types.AbstractTypeCheckerContext;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentListMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker;
import kotlin.reflect.jvm.internal.impl.types.model.DefinitelyNotNullTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.DynamicTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.FlexibleTypeMarker;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;

public final class SimpleClassicTypeSystemContext implements ClassicTypeSystemContext
{
    public static final SimpleClassicTypeSystemContext INSTANCE;
    
    private SimpleClassicTypeSystemContext() {
    }
    
    static {
        INSTANCE = new SimpleClassicTypeSystemContext();
    }
    
    @Override
    public boolean isDenotable(@NotNull final TypeConstructorMarker $this$isDenotable) {
        Intrinsics.checkParameterIsNotNull($this$isDenotable, "$this$isDenotable");
        return DefaultImpls.isDenotable(this, $this$isDenotable);
    }
    
    @Override
    public boolean isIntegerLiteralTypeConstructor(@NotNull final TypeConstructorMarker $this$isIntegerLiteralTypeConstructor) {
        Intrinsics.checkParameterIsNotNull($this$isIntegerLiteralTypeConstructor, "$this$isIntegerLiteralTypeConstructor");
        return DefaultImpls.isIntegerLiteralTypeConstructor(this, $this$isIntegerLiteralTypeConstructor);
    }
    
    @NotNull
    @Override
    public Collection<KotlinTypeMarker> possibleIntegerTypes(@NotNull final SimpleTypeMarker $this$possibleIntegerTypes) {
        Intrinsics.checkParameterIsNotNull($this$possibleIntegerTypes, "$this$possibleIntegerTypes");
        return DefaultImpls.possibleIntegerTypes(this, $this$possibleIntegerTypes);
    }
    
    @NotNull
    @Override
    public SimpleTypeMarker withNullability(@NotNull final SimpleTypeMarker $this$withNullability, final boolean nullable) {
        Intrinsics.checkParameterIsNotNull($this$withNullability, "$this$withNullability");
        return DefaultImpls.withNullability(this, $this$withNullability, nullable);
    }
    
    @Override
    public boolean isError(@NotNull final KotlinTypeMarker $this$isError) {
        Intrinsics.checkParameterIsNotNull($this$isError, "$this$isError");
        return DefaultImpls.isError(this, $this$isError);
    }
    
    @Override
    public boolean isStubType(@NotNull final SimpleTypeMarker $this$isStubType) {
        Intrinsics.checkParameterIsNotNull($this$isStubType, "$this$isStubType");
        return DefaultImpls.isStubType(this, $this$isStubType);
    }
    
    @Nullable
    @Override
    public KotlinTypeMarker lowerType(@NotNull final CapturedTypeMarker $this$lowerType) {
        Intrinsics.checkParameterIsNotNull($this$lowerType, "$this$lowerType");
        return DefaultImpls.lowerType(this, $this$lowerType);
    }
    
    @Override
    public boolean isIntersection(@NotNull final TypeConstructorMarker $this$isIntersection) {
        Intrinsics.checkParameterIsNotNull($this$isIntersection, "$this$isIntersection");
        return DefaultImpls.isIntersection(this, $this$isIntersection);
    }
    
    @Override
    public boolean identicalArguments(@NotNull final SimpleTypeMarker a, @NotNull final SimpleTypeMarker b) {
        Intrinsics.checkParameterIsNotNull(a, "a");
        Intrinsics.checkParameterIsNotNull(b, "b");
        return DefaultImpls.identicalArguments(this, a, b);
    }
    
    @Nullable
    @Override
    public SimpleTypeMarker asSimpleType(@NotNull final KotlinTypeMarker $this$asSimpleType) {
        Intrinsics.checkParameterIsNotNull($this$asSimpleType, "$this$asSimpleType");
        return DefaultImpls.asSimpleType(this, $this$asSimpleType);
    }
    
    @Nullable
    @Override
    public FlexibleTypeMarker asFlexibleType(@NotNull final KotlinTypeMarker $this$asFlexibleType) {
        Intrinsics.checkParameterIsNotNull($this$asFlexibleType, "$this$asFlexibleType");
        return DefaultImpls.asFlexibleType(this, $this$asFlexibleType);
    }
    
    @Nullable
    @Override
    public DynamicTypeMarker asDynamicType(@NotNull final FlexibleTypeMarker $this$asDynamicType) {
        Intrinsics.checkParameterIsNotNull($this$asDynamicType, "$this$asDynamicType");
        return DefaultImpls.asDynamicType(this, $this$asDynamicType);
    }
    
    @NotNull
    @Override
    public SimpleTypeMarker upperBound(@NotNull final FlexibleTypeMarker $this$upperBound) {
        Intrinsics.checkParameterIsNotNull($this$upperBound, "$this$upperBound");
        return DefaultImpls.upperBound(this, $this$upperBound);
    }
    
    @NotNull
    @Override
    public SimpleTypeMarker lowerBound(@NotNull final FlexibleTypeMarker $this$lowerBound) {
        Intrinsics.checkParameterIsNotNull($this$lowerBound, "$this$lowerBound");
        return DefaultImpls.lowerBound(this, $this$lowerBound);
    }
    
    @Nullable
    @Override
    public CapturedTypeMarker asCapturedType(@NotNull final SimpleTypeMarker $this$asCapturedType) {
        Intrinsics.checkParameterIsNotNull($this$asCapturedType, "$this$asCapturedType");
        return DefaultImpls.asCapturedType(this, $this$asCapturedType);
    }
    
    @Nullable
    @Override
    public DefinitelyNotNullTypeMarker asDefinitelyNotNullType(@NotNull final SimpleTypeMarker $this$asDefinitelyNotNullType) {
        Intrinsics.checkParameterIsNotNull($this$asDefinitelyNotNullType, "$this$asDefinitelyNotNullType");
        return DefaultImpls.asDefinitelyNotNullType(this, $this$asDefinitelyNotNullType);
    }
    
    @Override
    public boolean isMarkedNullable(@NotNull final SimpleTypeMarker $this$isMarkedNullable) {
        Intrinsics.checkParameterIsNotNull($this$isMarkedNullable, "$this$isMarkedNullable");
        return DefaultImpls.isMarkedNullable(this, $this$isMarkedNullable);
    }
    
    @NotNull
    @Override
    public TypeConstructorMarker typeConstructor(@NotNull final SimpleTypeMarker $this$typeConstructor) {
        Intrinsics.checkParameterIsNotNull($this$typeConstructor, "$this$typeConstructor");
        return DefaultImpls.typeConstructor(this, $this$typeConstructor);
    }
    
    @NotNull
    @Override
    public TypeConstructorMarker typeConstructor(@NotNull final KotlinTypeMarker $this$typeConstructor) {
        Intrinsics.checkParameterIsNotNull($this$typeConstructor, "$this$typeConstructor");
        return DefaultImpls.typeConstructor(this, $this$typeConstructor);
    }
    
    @Override
    public int argumentsCount(@NotNull final KotlinTypeMarker $this$argumentsCount) {
        Intrinsics.checkParameterIsNotNull($this$argumentsCount, "$this$argumentsCount");
        return DefaultImpls.argumentsCount(this, $this$argumentsCount);
    }
    
    @NotNull
    @Override
    public TypeArgumentMarker getArgument(@NotNull final KotlinTypeMarker $this$getArgument, final int index) {
        Intrinsics.checkParameterIsNotNull($this$getArgument, "$this$getArgument");
        return DefaultImpls.getArgument(this, $this$getArgument, index);
    }
    
    @Override
    public boolean isStarProjection(@NotNull final TypeArgumentMarker $this$isStarProjection) {
        Intrinsics.checkParameterIsNotNull($this$isStarProjection, "$this$isStarProjection");
        return DefaultImpls.isStarProjection(this, $this$isStarProjection);
    }
    
    @NotNull
    @Override
    public TypeVariance getVariance(@NotNull final TypeArgumentMarker $this$getVariance) {
        Intrinsics.checkParameterIsNotNull($this$getVariance, "$this$getVariance");
        return DefaultImpls.getVariance(this, $this$getVariance);
    }
    
    @NotNull
    @Override
    public TypeVariance getVariance(@NotNull final TypeParameterMarker $this$getVariance) {
        Intrinsics.checkParameterIsNotNull($this$getVariance, "$this$getVariance");
        return DefaultImpls.getVariance(this, $this$getVariance);
    }
    
    @NotNull
    @Override
    public KotlinTypeMarker getType(@NotNull final TypeArgumentMarker $this$getType) {
        Intrinsics.checkParameterIsNotNull($this$getType, "$this$getType");
        return DefaultImpls.getType(this, $this$getType);
    }
    
    @Override
    public int parametersCount(@NotNull final TypeConstructorMarker $this$parametersCount) {
        Intrinsics.checkParameterIsNotNull($this$parametersCount, "$this$parametersCount");
        return DefaultImpls.parametersCount(this, $this$parametersCount);
    }
    
    @NotNull
    @Override
    public TypeParameterMarker getParameter(@NotNull final TypeConstructorMarker $this$getParameter, final int index) {
        Intrinsics.checkParameterIsNotNull($this$getParameter, "$this$getParameter");
        return DefaultImpls.getParameter(this, $this$getParameter, index);
    }
    
    @NotNull
    @Override
    public Collection<KotlinTypeMarker> supertypes(@NotNull final TypeConstructorMarker $this$supertypes) {
        Intrinsics.checkParameterIsNotNull($this$supertypes, "$this$supertypes");
        return DefaultImpls.supertypes(this, $this$supertypes);
    }
    
    @Override
    public boolean isEqualTypeConstructors(@NotNull final TypeConstructorMarker c1, @NotNull final TypeConstructorMarker c2) {
        Intrinsics.checkParameterIsNotNull(c1, "c1");
        Intrinsics.checkParameterIsNotNull(c2, "c2");
        return DefaultImpls.isEqualTypeConstructors(this, c1, c2);
    }
    
    @Override
    public boolean isClassTypeConstructor(@NotNull final TypeConstructorMarker $this$isClassTypeConstructor) {
        Intrinsics.checkParameterIsNotNull($this$isClassTypeConstructor, "$this$isClassTypeConstructor");
        return DefaultImpls.isClassTypeConstructor(this, $this$isClassTypeConstructor);
    }
    
    @Override
    public boolean isCommonFinalClassConstructor(@NotNull final TypeConstructorMarker $this$isCommonFinalClassConstructor) {
        Intrinsics.checkParameterIsNotNull($this$isCommonFinalClassConstructor, "$this$isCommonFinalClassConstructor");
        return DefaultImpls.isCommonFinalClassConstructor(this, $this$isCommonFinalClassConstructor);
    }
    
    @NotNull
    @Override
    public TypeArgumentListMarker asArgumentList(@NotNull final SimpleTypeMarker $this$asArgumentList) {
        Intrinsics.checkParameterIsNotNull($this$asArgumentList, "$this$asArgumentList");
        return DefaultImpls.asArgumentList(this, $this$asArgumentList);
    }
    
    @Nullable
    @Override
    public SimpleTypeMarker captureFromArguments(@NotNull final SimpleTypeMarker type, @NotNull final CaptureStatus status) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        Intrinsics.checkParameterIsNotNull(status, "status");
        return DefaultImpls.captureFromArguments(this, type, status);
    }
    
    @Override
    public boolean isAnyConstructor(@NotNull final TypeConstructorMarker $this$isAnyConstructor) {
        Intrinsics.checkParameterIsNotNull($this$isAnyConstructor, "$this$isAnyConstructor");
        return DefaultImpls.isAnyConstructor(this, $this$isAnyConstructor);
    }
    
    @Override
    public boolean isNothingConstructor(@NotNull final TypeConstructorMarker $this$isNothingConstructor) {
        Intrinsics.checkParameterIsNotNull($this$isNothingConstructor, "$this$isNothingConstructor");
        return DefaultImpls.isNothingConstructor(this, $this$isNothingConstructor);
    }
    
    @NotNull
    @Override
    public TypeArgumentMarker asTypeArgument(@NotNull final KotlinTypeMarker $this$asTypeArgument) {
        Intrinsics.checkParameterIsNotNull($this$asTypeArgument, "$this$asTypeArgument");
        return DefaultImpls.asTypeArgument(this, $this$asTypeArgument);
    }
    
    @Override
    public boolean isSingleClassifierType(@NotNull final SimpleTypeMarker $this$isSingleClassifierType) {
        Intrinsics.checkParameterIsNotNull($this$isSingleClassifierType, "$this$isSingleClassifierType");
        return DefaultImpls.isSingleClassifierType(this, $this$isSingleClassifierType);
    }
    
    @NotNull
    @Override
    public KotlinTypeMarker intersectTypes(@NotNull final List<? extends KotlinTypeMarker> types) {
        Intrinsics.checkParameterIsNotNull(types, "types");
        return DefaultImpls.intersectTypes(this, types);
    }
    
    @NotNull
    public AbstractTypeCheckerContext newBaseTypeCheckerContext(final boolean errorTypesEqualToAnything) {
        return DefaultImpls.newBaseTypeCheckerContext(this, errorTypesEqualToAnything);
    }
    
    @Override
    public boolean isNullableType(@NotNull final KotlinTypeMarker $this$isNullableType) {
        Intrinsics.checkParameterIsNotNull($this$isNullableType, "$this$isNullableType");
        return DefaultImpls.isNullableType(this, $this$isNullableType);
    }
    
    @NotNull
    @Override
    public TypeArgumentMarker get(@NotNull final TypeArgumentListMarker $this$get, final int index) {
        Intrinsics.checkParameterIsNotNull($this$get, "$this$get");
        return DefaultImpls.get(this, $this$get, index);
    }
    
    @NotNull
    @Override
    public SimpleTypeMarker lowerBoundIfFlexible(@NotNull final KotlinTypeMarker $this$lowerBoundIfFlexible) {
        Intrinsics.checkParameterIsNotNull($this$lowerBoundIfFlexible, "$this$lowerBoundIfFlexible");
        return DefaultImpls.lowerBoundIfFlexible(this, $this$lowerBoundIfFlexible);
    }
    
    @Override
    public int size(@NotNull final TypeArgumentListMarker $this$size) {
        Intrinsics.checkParameterIsNotNull($this$size, "$this$size");
        return DefaultImpls.size(this, $this$size);
    }
    
    @NotNull
    @Override
    public SimpleTypeMarker upperBoundIfFlexible(@NotNull final KotlinTypeMarker $this$upperBoundIfFlexible) {
        Intrinsics.checkParameterIsNotNull($this$upperBoundIfFlexible, "$this$upperBoundIfFlexible");
        return DefaultImpls.upperBoundIfFlexible(this, $this$upperBoundIfFlexible);
    }
}
