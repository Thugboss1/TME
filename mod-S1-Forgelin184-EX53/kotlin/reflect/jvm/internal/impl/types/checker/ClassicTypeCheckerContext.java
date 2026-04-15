// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructorSubstitution;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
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
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.resolve.constants.IntegerLiteralTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeCheckerContext;

public class ClassicTypeCheckerContext extends AbstractTypeCheckerContext implements ClassicTypeSystemContext
{
    private final boolean errorTypeEqualsToAnything;
    private final boolean allowedTypeVariable;
    public static final Companion Companion;
    
    @NotNull
    @Override
    public KotlinTypeMarker prepareType(@NotNull final KotlinTypeMarker type) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        return NewKotlinTypeChecker.INSTANCE.transformToNewType(((KotlinType)type).unwrap());
    }
    
    @Override
    public boolean isErrorTypeEqualsToAnything() {
        return this.errorTypeEqualsToAnything;
    }
    
    @Override
    public boolean areEqualTypeConstructors(@NotNull final TypeConstructorMarker a, @NotNull final TypeConstructorMarker b) {
        Intrinsics.checkParameterIsNotNull(a, "a");
        Intrinsics.checkParameterIsNotNull(b, "b");
        if (!(a instanceof TypeConstructor)) {
            final int n = 0;
            throw new IllegalArgumentException(ClassicTypeCheckerContextKt.access$errorMessage(a).toString());
        }
        if (!(b instanceof TypeConstructor)) {
            final int n2 = 0;
            throw new IllegalArgumentException(ClassicTypeCheckerContextKt.access$errorMessage(b).toString());
        }
        return this.areEqualTypeConstructors((TypeConstructor)a, (TypeConstructor)b);
    }
    
    public boolean areEqualTypeConstructors(@NotNull final TypeConstructor a, @NotNull final TypeConstructor b) {
        Intrinsics.checkParameterIsNotNull(a, "a");
        Intrinsics.checkParameterIsNotNull(b, "b");
        return (a instanceof IntegerLiteralTypeConstructor) ? ((IntegerLiteralTypeConstructor)a).checkConstructor(b) : ((b instanceof IntegerLiteralTypeConstructor) ? ((IntegerLiteralTypeConstructor)b).checkConstructor(a) : Intrinsics.areEqual(a, b));
    }
    
    @NotNull
    @Override
    public SupertypesPolicy.DoCustomTransform substitutionSupertypePolicy(@NotNull final SimpleTypeMarker type) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        return ClassicTypeCheckerContext.Companion.classicSubstitutionSupertypePolicy(this, type);
    }
    
    @Override
    public boolean isAllowedTypeVariable(@NotNull final KotlinTypeMarker $this$isAllowedTypeVariable) {
        Intrinsics.checkParameterIsNotNull($this$isAllowedTypeVariable, "$this$isAllowedTypeVariable");
        return $this$isAllowedTypeVariable instanceof UnwrappedType && this.allowedTypeVariable && ((UnwrappedType)$this$isAllowedTypeVariable).getConstructor() instanceof NewTypeVariableConstructor;
    }
    
    public ClassicTypeCheckerContext(final boolean errorTypeEqualsToAnything, final boolean allowedTypeVariable) {
        this.errorTypeEqualsToAnything = errorTypeEqualsToAnything;
        this.allowedTypeVariable = allowedTypeVariable;
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Override
    public boolean isDenotable(@NotNull final TypeConstructorMarker $this$isDenotable) {
        Intrinsics.checkParameterIsNotNull($this$isDenotable, "$this$isDenotable");
        return ClassicTypeSystemContext.DefaultImpls.isDenotable(this, $this$isDenotable);
    }
    
    @Override
    public boolean isIntegerLiteralTypeConstructor(@NotNull final TypeConstructorMarker $this$isIntegerLiteralTypeConstructor) {
        Intrinsics.checkParameterIsNotNull($this$isIntegerLiteralTypeConstructor, "$this$isIntegerLiteralTypeConstructor");
        return ClassicTypeSystemContext.DefaultImpls.isIntegerLiteralTypeConstructor(this, $this$isIntegerLiteralTypeConstructor);
    }
    
    @NotNull
    @Override
    public Collection<KotlinTypeMarker> possibleIntegerTypes(@NotNull final SimpleTypeMarker $this$possibleIntegerTypes) {
        Intrinsics.checkParameterIsNotNull($this$possibleIntegerTypes, "$this$possibleIntegerTypes");
        return ClassicTypeSystemContext.DefaultImpls.possibleIntegerTypes(this, $this$possibleIntegerTypes);
    }
    
    @NotNull
    @Override
    public SimpleTypeMarker withNullability(@NotNull final SimpleTypeMarker $this$withNullability, final boolean nullable) {
        Intrinsics.checkParameterIsNotNull($this$withNullability, "$this$withNullability");
        return ClassicTypeSystemContext.DefaultImpls.withNullability(this, $this$withNullability, nullable);
    }
    
    @Override
    public boolean isError(@NotNull final KotlinTypeMarker $this$isError) {
        Intrinsics.checkParameterIsNotNull($this$isError, "$this$isError");
        return ClassicTypeSystemContext.DefaultImpls.isError(this, $this$isError);
    }
    
    @Override
    public boolean isStubType(@NotNull final SimpleTypeMarker $this$isStubType) {
        Intrinsics.checkParameterIsNotNull($this$isStubType, "$this$isStubType");
        return ClassicTypeSystemContext.DefaultImpls.isStubType(this, $this$isStubType);
    }
    
    @Nullable
    @Override
    public KotlinTypeMarker lowerType(@NotNull final CapturedTypeMarker $this$lowerType) {
        Intrinsics.checkParameterIsNotNull($this$lowerType, "$this$lowerType");
        return ClassicTypeSystemContext.DefaultImpls.lowerType(this, $this$lowerType);
    }
    
    @Override
    public boolean isIntersection(@NotNull final TypeConstructorMarker $this$isIntersection) {
        Intrinsics.checkParameterIsNotNull($this$isIntersection, "$this$isIntersection");
        return ClassicTypeSystemContext.DefaultImpls.isIntersection(this, $this$isIntersection);
    }
    
    @Override
    public boolean identicalArguments(@NotNull final SimpleTypeMarker a, @NotNull final SimpleTypeMarker b) {
        Intrinsics.checkParameterIsNotNull(a, "a");
        Intrinsics.checkParameterIsNotNull(b, "b");
        return ClassicTypeSystemContext.DefaultImpls.identicalArguments(this, a, b);
    }
    
    @Nullable
    @Override
    public SimpleTypeMarker asSimpleType(@NotNull final KotlinTypeMarker $this$asSimpleType) {
        Intrinsics.checkParameterIsNotNull($this$asSimpleType, "$this$asSimpleType");
        return ClassicTypeSystemContext.DefaultImpls.asSimpleType(this, $this$asSimpleType);
    }
    
    @Nullable
    @Override
    public FlexibleTypeMarker asFlexibleType(@NotNull final KotlinTypeMarker $this$asFlexibleType) {
        Intrinsics.checkParameterIsNotNull($this$asFlexibleType, "$this$asFlexibleType");
        return ClassicTypeSystemContext.DefaultImpls.asFlexibleType(this, $this$asFlexibleType);
    }
    
    @Nullable
    @Override
    public DynamicTypeMarker asDynamicType(@NotNull final FlexibleTypeMarker $this$asDynamicType) {
        Intrinsics.checkParameterIsNotNull($this$asDynamicType, "$this$asDynamicType");
        return ClassicTypeSystemContext.DefaultImpls.asDynamicType(this, $this$asDynamicType);
    }
    
    @NotNull
    @Override
    public SimpleTypeMarker upperBound(@NotNull final FlexibleTypeMarker $this$upperBound) {
        Intrinsics.checkParameterIsNotNull($this$upperBound, "$this$upperBound");
        return ClassicTypeSystemContext.DefaultImpls.upperBound(this, $this$upperBound);
    }
    
    @NotNull
    @Override
    public SimpleTypeMarker lowerBound(@NotNull final FlexibleTypeMarker $this$lowerBound) {
        Intrinsics.checkParameterIsNotNull($this$lowerBound, "$this$lowerBound");
        return ClassicTypeSystemContext.DefaultImpls.lowerBound(this, $this$lowerBound);
    }
    
    @Nullable
    @Override
    public CapturedTypeMarker asCapturedType(@NotNull final SimpleTypeMarker $this$asCapturedType) {
        Intrinsics.checkParameterIsNotNull($this$asCapturedType, "$this$asCapturedType");
        return ClassicTypeSystemContext.DefaultImpls.asCapturedType(this, $this$asCapturedType);
    }
    
    @Nullable
    @Override
    public DefinitelyNotNullTypeMarker asDefinitelyNotNullType(@NotNull final SimpleTypeMarker $this$asDefinitelyNotNullType) {
        Intrinsics.checkParameterIsNotNull($this$asDefinitelyNotNullType, "$this$asDefinitelyNotNullType");
        return ClassicTypeSystemContext.DefaultImpls.asDefinitelyNotNullType(this, $this$asDefinitelyNotNullType);
    }
    
    @Override
    public boolean isMarkedNullable(@NotNull final SimpleTypeMarker $this$isMarkedNullable) {
        Intrinsics.checkParameterIsNotNull($this$isMarkedNullable, "$this$isMarkedNullable");
        return ClassicTypeSystemContext.DefaultImpls.isMarkedNullable(this, $this$isMarkedNullable);
    }
    
    @NotNull
    @Override
    public TypeConstructorMarker typeConstructor(@NotNull final SimpleTypeMarker $this$typeConstructor) {
        Intrinsics.checkParameterIsNotNull($this$typeConstructor, "$this$typeConstructor");
        return ClassicTypeSystemContext.DefaultImpls.typeConstructor(this, $this$typeConstructor);
    }
    
    @NotNull
    @Override
    public TypeConstructorMarker typeConstructor(@NotNull final KotlinTypeMarker $this$typeConstructor) {
        Intrinsics.checkParameterIsNotNull($this$typeConstructor, "$this$typeConstructor");
        return ClassicTypeSystemContext.DefaultImpls.typeConstructor(this, $this$typeConstructor);
    }
    
    @Override
    public int argumentsCount(@NotNull final KotlinTypeMarker $this$argumentsCount) {
        Intrinsics.checkParameterIsNotNull($this$argumentsCount, "$this$argumentsCount");
        return ClassicTypeSystemContext.DefaultImpls.argumentsCount(this, $this$argumentsCount);
    }
    
    @NotNull
    @Override
    public TypeArgumentMarker getArgument(@NotNull final KotlinTypeMarker $this$getArgument, final int index) {
        Intrinsics.checkParameterIsNotNull($this$getArgument, "$this$getArgument");
        return ClassicTypeSystemContext.DefaultImpls.getArgument(this, $this$getArgument, index);
    }
    
    @Override
    public boolean isStarProjection(@NotNull final TypeArgumentMarker $this$isStarProjection) {
        Intrinsics.checkParameterIsNotNull($this$isStarProjection, "$this$isStarProjection");
        return ClassicTypeSystemContext.DefaultImpls.isStarProjection(this, $this$isStarProjection);
    }
    
    @NotNull
    @Override
    public TypeVariance getVariance(@NotNull final TypeArgumentMarker $this$getVariance) {
        Intrinsics.checkParameterIsNotNull($this$getVariance, "$this$getVariance");
        return ClassicTypeSystemContext.DefaultImpls.getVariance(this, $this$getVariance);
    }
    
    @NotNull
    @Override
    public TypeVariance getVariance(@NotNull final TypeParameterMarker $this$getVariance) {
        Intrinsics.checkParameterIsNotNull($this$getVariance, "$this$getVariance");
        return ClassicTypeSystemContext.DefaultImpls.getVariance(this, $this$getVariance);
    }
    
    @NotNull
    @Override
    public KotlinTypeMarker getType(@NotNull final TypeArgumentMarker $this$getType) {
        Intrinsics.checkParameterIsNotNull($this$getType, "$this$getType");
        return ClassicTypeSystemContext.DefaultImpls.getType(this, $this$getType);
    }
    
    @Override
    public int parametersCount(@NotNull final TypeConstructorMarker $this$parametersCount) {
        Intrinsics.checkParameterIsNotNull($this$parametersCount, "$this$parametersCount");
        return ClassicTypeSystemContext.DefaultImpls.parametersCount(this, $this$parametersCount);
    }
    
    @NotNull
    @Override
    public TypeParameterMarker getParameter(@NotNull final TypeConstructorMarker $this$getParameter, final int index) {
        Intrinsics.checkParameterIsNotNull($this$getParameter, "$this$getParameter");
        return ClassicTypeSystemContext.DefaultImpls.getParameter(this, $this$getParameter, index);
    }
    
    @NotNull
    @Override
    public Collection<KotlinTypeMarker> supertypes(@NotNull final TypeConstructorMarker $this$supertypes) {
        Intrinsics.checkParameterIsNotNull($this$supertypes, "$this$supertypes");
        return ClassicTypeSystemContext.DefaultImpls.supertypes(this, $this$supertypes);
    }
    
    @Override
    public boolean isEqualTypeConstructors(@NotNull final TypeConstructorMarker c1, @NotNull final TypeConstructorMarker c2) {
        Intrinsics.checkParameterIsNotNull(c1, "c1");
        Intrinsics.checkParameterIsNotNull(c2, "c2");
        return ClassicTypeSystemContext.DefaultImpls.isEqualTypeConstructors(this, c1, c2);
    }
    
    @Override
    public boolean isClassTypeConstructor(@NotNull final TypeConstructorMarker $this$isClassTypeConstructor) {
        Intrinsics.checkParameterIsNotNull($this$isClassTypeConstructor, "$this$isClassTypeConstructor");
        return ClassicTypeSystemContext.DefaultImpls.isClassTypeConstructor(this, $this$isClassTypeConstructor);
    }
    
    @Override
    public boolean isCommonFinalClassConstructor(@NotNull final TypeConstructorMarker $this$isCommonFinalClassConstructor) {
        Intrinsics.checkParameterIsNotNull($this$isCommonFinalClassConstructor, "$this$isCommonFinalClassConstructor");
        return ClassicTypeSystemContext.DefaultImpls.isCommonFinalClassConstructor(this, $this$isCommonFinalClassConstructor);
    }
    
    @NotNull
    @Override
    public TypeArgumentListMarker asArgumentList(@NotNull final SimpleTypeMarker $this$asArgumentList) {
        Intrinsics.checkParameterIsNotNull($this$asArgumentList, "$this$asArgumentList");
        return ClassicTypeSystemContext.DefaultImpls.asArgumentList(this, $this$asArgumentList);
    }
    
    @Nullable
    @Override
    public SimpleTypeMarker captureFromArguments(@NotNull final SimpleTypeMarker type, @NotNull final CaptureStatus status) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        Intrinsics.checkParameterIsNotNull(status, "status");
        return ClassicTypeSystemContext.DefaultImpls.captureFromArguments(this, type, status);
    }
    
    @Override
    public boolean isAnyConstructor(@NotNull final TypeConstructorMarker $this$isAnyConstructor) {
        Intrinsics.checkParameterIsNotNull($this$isAnyConstructor, "$this$isAnyConstructor");
        return ClassicTypeSystemContext.DefaultImpls.isAnyConstructor(this, $this$isAnyConstructor);
    }
    
    @Override
    public boolean isNothingConstructor(@NotNull final TypeConstructorMarker $this$isNothingConstructor) {
        Intrinsics.checkParameterIsNotNull($this$isNothingConstructor, "$this$isNothingConstructor");
        return ClassicTypeSystemContext.DefaultImpls.isNothingConstructor(this, $this$isNothingConstructor);
    }
    
    @NotNull
    @Override
    public TypeArgumentMarker asTypeArgument(@NotNull final KotlinTypeMarker $this$asTypeArgument) {
        Intrinsics.checkParameterIsNotNull($this$asTypeArgument, "$this$asTypeArgument");
        return ClassicTypeSystemContext.DefaultImpls.asTypeArgument(this, $this$asTypeArgument);
    }
    
    @Override
    public boolean isSingleClassifierType(@NotNull final SimpleTypeMarker $this$isSingleClassifierType) {
        Intrinsics.checkParameterIsNotNull($this$isSingleClassifierType, "$this$isSingleClassifierType");
        return ClassicTypeSystemContext.DefaultImpls.isSingleClassifierType(this, $this$isSingleClassifierType);
    }
    
    @NotNull
    @Override
    public KotlinTypeMarker intersectTypes(@NotNull final List<? extends KotlinTypeMarker> types) {
        Intrinsics.checkParameterIsNotNull(types, "types");
        return ClassicTypeSystemContext.DefaultImpls.intersectTypes(this, types);
    }
    
    @Override
    public boolean isNullableType(@NotNull final KotlinTypeMarker $this$isNullableType) {
        Intrinsics.checkParameterIsNotNull($this$isNullableType, "$this$isNullableType");
        return ClassicTypeSystemContext.DefaultImpls.isNullableType(this, $this$isNullableType);
    }
    
    @Nullable
    @Override
    public List<SimpleTypeMarker> fastCorrespondingSupertypes(@NotNull final SimpleTypeMarker $this$fastCorrespondingSupertypes, @NotNull final TypeConstructorMarker constructor) {
        Intrinsics.checkParameterIsNotNull($this$fastCorrespondingSupertypes, "$this$fastCorrespondingSupertypes");
        Intrinsics.checkParameterIsNotNull(constructor, "constructor");
        return ClassicTypeSystemContext.DefaultImpls.fastCorrespondingSupertypes(this, $this$fastCorrespondingSupertypes, constructor);
    }
    
    @NotNull
    @Override
    public TypeArgumentMarker get(@NotNull final TypeArgumentListMarker $this$get, final int index) {
        Intrinsics.checkParameterIsNotNull($this$get, "$this$get");
        return ClassicTypeSystemContext.DefaultImpls.get(this, $this$get, index);
    }
    
    @Nullable
    @Override
    public TypeArgumentMarker getArgumentOrNull(@NotNull final SimpleTypeMarker $this$getArgumentOrNull, final int index) {
        Intrinsics.checkParameterIsNotNull($this$getArgumentOrNull, "$this$getArgumentOrNull");
        return ClassicTypeSystemContext.DefaultImpls.getArgumentOrNull(this, $this$getArgumentOrNull, index);
    }
    
    @Override
    public boolean hasFlexibleNullability(@NotNull final KotlinTypeMarker $this$hasFlexibleNullability) {
        Intrinsics.checkParameterIsNotNull($this$hasFlexibleNullability, "$this$hasFlexibleNullability");
        return ClassicTypeSystemContext.DefaultImpls.hasFlexibleNullability(this, $this$hasFlexibleNullability);
    }
    
    @Override
    public boolean isClassType(@NotNull final SimpleTypeMarker $this$isClassType) {
        Intrinsics.checkParameterIsNotNull($this$isClassType, "$this$isClassType");
        return ClassicTypeSystemContext.DefaultImpls.isClassType(this, $this$isClassType);
    }
    
    @Override
    public boolean isDefinitelyNotNullType(@NotNull final KotlinTypeMarker $this$isDefinitelyNotNullType) {
        Intrinsics.checkParameterIsNotNull($this$isDefinitelyNotNullType, "$this$isDefinitelyNotNullType");
        return ClassicTypeSystemContext.DefaultImpls.isDefinitelyNotNullType(this, $this$isDefinitelyNotNullType);
    }
    
    @Override
    public boolean isDynamic(@NotNull final KotlinTypeMarker $this$isDynamic) {
        Intrinsics.checkParameterIsNotNull($this$isDynamic, "$this$isDynamic");
        return ClassicTypeSystemContext.DefaultImpls.isDynamic(this, $this$isDynamic);
    }
    
    @Override
    public boolean isIntegerLiteralType(@NotNull final SimpleTypeMarker $this$isIntegerLiteralType) {
        Intrinsics.checkParameterIsNotNull($this$isIntegerLiteralType, "$this$isIntegerLiteralType");
        return ClassicTypeSystemContext.DefaultImpls.isIntegerLiteralType(this, $this$isIntegerLiteralType);
    }
    
    @Override
    public boolean isNothing(@NotNull final KotlinTypeMarker $this$isNothing) {
        Intrinsics.checkParameterIsNotNull($this$isNothing, "$this$isNothing");
        return ClassicTypeSystemContext.DefaultImpls.isNothing(this, $this$isNothing);
    }
    
    @NotNull
    @Override
    public SimpleTypeMarker lowerBoundIfFlexible(@NotNull final KotlinTypeMarker $this$lowerBoundIfFlexible) {
        Intrinsics.checkParameterIsNotNull($this$lowerBoundIfFlexible, "$this$lowerBoundIfFlexible");
        return ClassicTypeSystemContext.DefaultImpls.lowerBoundIfFlexible(this, $this$lowerBoundIfFlexible);
    }
    
    @Override
    public int size(@NotNull final TypeArgumentListMarker $this$size) {
        Intrinsics.checkParameterIsNotNull($this$size, "$this$size");
        return ClassicTypeSystemContext.DefaultImpls.size(this, $this$size);
    }
    
    @NotNull
    @Override
    public SimpleTypeMarker upperBoundIfFlexible(@NotNull final KotlinTypeMarker $this$upperBoundIfFlexible) {
        Intrinsics.checkParameterIsNotNull($this$upperBoundIfFlexible, "$this$upperBoundIfFlexible");
        return ClassicTypeSystemContext.DefaultImpls.upperBoundIfFlexible(this, $this$upperBoundIfFlexible);
    }
    
    public static final class Companion
    {
        @NotNull
        public final SupertypesPolicy.DoCustomTransform classicSubstitutionSupertypePolicy(@NotNull final ClassicTypeSystemContext $this$classicSubstitutionSupertypePolicy, @NotNull final SimpleTypeMarker type) {
            Intrinsics.checkParameterIsNotNull($this$classicSubstitutionSupertypePolicy, "$this$classicSubstitutionSupertypePolicy");
            Intrinsics.checkParameterIsNotNull(type, "type");
            if (!(type instanceof SimpleType)) {
                final int n = 0;
                throw new IllegalArgumentException(ClassicTypeCheckerContextKt.access$errorMessage(type).toString());
            }
            final TypeSubstitutor substitutor = TypeConstructorSubstitution.Companion.create((KotlinType)type).buildSubstitutor();
            return (SupertypesPolicy.DoCustomTransform)new ClassicTypeCheckerContext$Companion$classicSubstitutionSupertypePolicy.ClassicTypeCheckerContext$Companion$classicSubstitutionSupertypePolicy$2($this$classicSubstitutionSupertypePolicy, substitutor);
        }
        
        private Companion() {
        }
    }
}
