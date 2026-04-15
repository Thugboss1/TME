// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeCheckerContext;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedType;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentListMarker;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ModalityKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker;
import kotlin.reflect.jvm.internal.impl.types.DefinitelyNotNullType;
import kotlin.reflect.jvm.internal.impl.types.model.DefinitelyNotNullTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.DynamicType;
import kotlin.reflect.jvm.internal.impl.types.model.DynamicTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.model.FlexibleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.StubType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.resolve.constants.IntegerLiteralTypeConstructor;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemInferenceExtensionContext;

public interface ClassicTypeSystemContext extends TypeSystemInferenceExtensionContext
{
    @Nullable
    SimpleTypeMarker asSimpleType(@NotNull final KotlinTypeMarker p0);
    
    @NotNull
    TypeConstructorMarker typeConstructor(@NotNull final SimpleTypeMarker p0);
    
    public static final class DefaultImpls
    {
        public static boolean isDenotable(final ClassicTypeSystemContext $this, @NotNull final TypeConstructorMarker $this$isDenotable) {
            Intrinsics.checkParameterIsNotNull($this$isDenotable, "$this$isDenotable");
            if (!($this$isDenotable instanceof TypeConstructor)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $this$isDenotable;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return ((TypeConstructor)$this$isDenotable).isDenotable();
        }
        
        public static boolean isIntegerLiteralTypeConstructor(final ClassicTypeSystemContext $this, @NotNull final TypeConstructorMarker $this$isIntegerLiteralTypeConstructor) {
            Intrinsics.checkParameterIsNotNull($this$isIntegerLiteralTypeConstructor, "$this$isIntegerLiteralTypeConstructor");
            if (!($this$isIntegerLiteralTypeConstructor instanceof TypeConstructor)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $this$isIntegerLiteralTypeConstructor;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return $this$isIntegerLiteralTypeConstructor instanceof IntegerLiteralTypeConstructor;
        }
        
        @NotNull
        public static Collection<KotlinTypeMarker> possibleIntegerTypes(final ClassicTypeSystemContext $this, @NotNull final SimpleTypeMarker $this$possibleIntegerTypes) {
            Intrinsics.checkParameterIsNotNull($this$possibleIntegerTypes, "$this$possibleIntegerTypes");
            final TypeConstructorMarker typeConstructor = $this.typeConstructor($this$possibleIntegerTypes);
            if (!(typeConstructor instanceof IntegerLiteralTypeConstructor)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $this$possibleIntegerTypes;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return (Collection)((IntegerLiteralTypeConstructor)typeConstructor).getPossibleTypes();
        }
        
        @NotNull
        public static SimpleTypeMarker withNullability(final ClassicTypeSystemContext $this, @NotNull final SimpleTypeMarker $this$withNullability, final boolean nullable) {
            Intrinsics.checkParameterIsNotNull($this$withNullability, "$this$withNullability");
            if (!($this$withNullability instanceof SimpleType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $this$withNullability;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return ((SimpleType)$this$withNullability).makeNullableAsSpecified(nullable);
        }
        
        public static boolean isError(final ClassicTypeSystemContext $this, @NotNull final KotlinTypeMarker $this$isError) {
            Intrinsics.checkParameterIsNotNull($this$isError, "$this$isError");
            if (!($this$isError instanceof KotlinType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $this$isError;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return KotlinTypeKt.isError((KotlinType)$this$isError);
        }
        
        public static boolean isStubType(final ClassicTypeSystemContext $this, @NotNull final SimpleTypeMarker $this$isStubType) {
            Intrinsics.checkParameterIsNotNull($this$isStubType, "$this$isStubType");
            if (!($this$isStubType instanceof SimpleType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $this$isStubType;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return $this$isStubType instanceof StubType;
        }
        
        @Nullable
        public static KotlinTypeMarker lowerType(final ClassicTypeSystemContext $this, @NotNull final CapturedTypeMarker $this$lowerType) {
            Intrinsics.checkParameterIsNotNull($this$lowerType, "$this$lowerType");
            if (!($this$lowerType instanceof NewCapturedType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $this$lowerType;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return ((NewCapturedType)$this$lowerType).getLowerType();
        }
        
        public static boolean isIntersection(final ClassicTypeSystemContext $this, @NotNull final TypeConstructorMarker $this$isIntersection) {
            Intrinsics.checkParameterIsNotNull($this$isIntersection, "$this$isIntersection");
            if (!($this$isIntersection instanceof TypeConstructor)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $this$isIntersection;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return $this$isIntersection instanceof IntersectionTypeConstructor;
        }
        
        public static boolean identicalArguments(final ClassicTypeSystemContext $this, @NotNull final SimpleTypeMarker a, @NotNull final SimpleTypeMarker b) {
            Intrinsics.checkParameterIsNotNull(a, "a");
            Intrinsics.checkParameterIsNotNull(b, "b");
            if (!(a instanceof SimpleType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = a;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            if (!(b instanceof SimpleType)) {
                final int n2 = 0;
                final Object $this$errorMessage$iv = b;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return ((SimpleType)a).getArguments() == ((SimpleType)b).getArguments();
        }
        
        @Nullable
        public static SimpleTypeMarker asSimpleType(final ClassicTypeSystemContext $this, @NotNull final KotlinTypeMarker $this$asSimpleType) {
            Intrinsics.checkParameterIsNotNull($this$asSimpleType, "$this$asSimpleType");
            if (!($this$asSimpleType instanceof KotlinType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $this$asSimpleType;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            UnwrappedType unwrap;
            if (!((unwrap = ((KotlinType)$this$asSimpleType).unwrap()) instanceof SimpleType)) {
                unwrap = null;
            }
            return (SimpleTypeMarker)unwrap;
        }
        
        @Nullable
        public static FlexibleTypeMarker asFlexibleType(final ClassicTypeSystemContext $this, @NotNull final KotlinTypeMarker $this$asFlexibleType) {
            Intrinsics.checkParameterIsNotNull($this$asFlexibleType, "$this$asFlexibleType");
            if (!($this$asFlexibleType instanceof KotlinType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $this$asFlexibleType;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            UnwrappedType unwrap;
            if (!((unwrap = ((KotlinType)$this$asFlexibleType).unwrap()) instanceof FlexibleType)) {
                unwrap = null;
            }
            return (FlexibleTypeMarker)unwrap;
        }
        
        @Nullable
        public static DynamicTypeMarker asDynamicType(final ClassicTypeSystemContext $this, @NotNull final FlexibleTypeMarker $this$asDynamicType) {
            Intrinsics.checkParameterIsNotNull($this$asDynamicType, "$this$asDynamicType");
            if (!($this$asDynamicType instanceof FlexibleType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $this$asDynamicType;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            FlexibleTypeMarker flexibleTypeMarker = $this$asDynamicType;
            if (!($this$asDynamicType instanceof DynamicType)) {
                flexibleTypeMarker = null;
            }
            return (DynamicTypeMarker)flexibleTypeMarker;
        }
        
        @NotNull
        public static SimpleTypeMarker upperBound(final ClassicTypeSystemContext $this, @NotNull final FlexibleTypeMarker $this$upperBound) {
            Intrinsics.checkParameterIsNotNull($this$upperBound, "$this$upperBound");
            if (!($this$upperBound instanceof FlexibleType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $this$upperBound;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return ((FlexibleType)$this$upperBound).getUpperBound();
        }
        
        @NotNull
        public static SimpleTypeMarker lowerBound(final ClassicTypeSystemContext $this, @NotNull final FlexibleTypeMarker $this$lowerBound) {
            Intrinsics.checkParameterIsNotNull($this$lowerBound, "$this$lowerBound");
            if (!($this$lowerBound instanceof FlexibleType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $this$lowerBound;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return ((FlexibleType)$this$lowerBound).getLowerBound();
        }
        
        @Nullable
        public static CapturedTypeMarker asCapturedType(final ClassicTypeSystemContext $this, @NotNull final SimpleTypeMarker $this$asCapturedType) {
            Intrinsics.checkParameterIsNotNull($this$asCapturedType, "$this$asCapturedType");
            if (!($this$asCapturedType instanceof SimpleType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $this$asCapturedType;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            SimpleTypeMarker simpleTypeMarker = $this$asCapturedType;
            if (!($this$asCapturedType instanceof NewCapturedType)) {
                simpleTypeMarker = null;
            }
            return (CapturedTypeMarker)simpleTypeMarker;
        }
        
        @Nullable
        public static DefinitelyNotNullTypeMarker asDefinitelyNotNullType(final ClassicTypeSystemContext $this, @NotNull final SimpleTypeMarker $this$asDefinitelyNotNullType) {
            Intrinsics.checkParameterIsNotNull($this$asDefinitelyNotNullType, "$this$asDefinitelyNotNullType");
            if (!($this$asDefinitelyNotNullType instanceof SimpleType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $this$asDefinitelyNotNullType;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            SimpleTypeMarker simpleTypeMarker = $this$asDefinitelyNotNullType;
            if (!($this$asDefinitelyNotNullType instanceof DefinitelyNotNullType)) {
                simpleTypeMarker = null;
            }
            return (DefinitelyNotNullTypeMarker)simpleTypeMarker;
        }
        
        public static boolean isMarkedNullable(final ClassicTypeSystemContext $this, @NotNull final SimpleTypeMarker $this$isMarkedNullable) {
            Intrinsics.checkParameterIsNotNull($this$isMarkedNullable, "$this$isMarkedNullable");
            if (!($this$isMarkedNullable instanceof SimpleType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $this$isMarkedNullable;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return ((SimpleType)$this$isMarkedNullable).isMarkedNullable();
        }
        
        @NotNull
        public static TypeConstructorMarker typeConstructor(final ClassicTypeSystemContext $this, @NotNull final SimpleTypeMarker $this$typeConstructor) {
            Intrinsics.checkParameterIsNotNull($this$typeConstructor, "$this$typeConstructor");
            if (!($this$typeConstructor instanceof SimpleType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $this$typeConstructor;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return ((SimpleType)$this$typeConstructor).getConstructor();
        }
        
        public static int argumentsCount(final ClassicTypeSystemContext $this, @NotNull final KotlinTypeMarker $this$argumentsCount) {
            Intrinsics.checkParameterIsNotNull($this$argumentsCount, "$this$argumentsCount");
            if (!($this$argumentsCount instanceof KotlinType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $this$argumentsCount;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return ((KotlinType)$this$argumentsCount).getArguments().size();
        }
        
        @NotNull
        public static TypeArgumentMarker getArgument(final ClassicTypeSystemContext $this, @NotNull final KotlinTypeMarker $this$getArgument, final int index) {
            Intrinsics.checkParameterIsNotNull($this$getArgument, "$this$getArgument");
            if (!($this$getArgument instanceof KotlinType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $this$getArgument;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return ((KotlinType)$this$getArgument).getArguments().get(index);
        }
        
        public static boolean isStarProjection(final ClassicTypeSystemContext $this, @NotNull final TypeArgumentMarker $this$isStarProjection) {
            Intrinsics.checkParameterIsNotNull($this$isStarProjection, "$this$isStarProjection");
            if (!($this$isStarProjection instanceof TypeProjection)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $this$isStarProjection;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return ((TypeProjection)$this$isStarProjection).isStarProjection();
        }
        
        @NotNull
        public static TypeVariance getVariance(final ClassicTypeSystemContext $this, @NotNull final TypeArgumentMarker $this$getVariance) {
            Intrinsics.checkParameterIsNotNull($this$getVariance, "$this$getVariance");
            if (!($this$getVariance instanceof TypeProjection)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $this$getVariance;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            final Variance projectionKind = ((TypeProjection)$this$getVariance).getProjectionKind();
            Intrinsics.checkExpressionValueIsNotNull(projectionKind, "this.projectionKind");
            return ClassicTypeSystemContextKt.convertVariance(projectionKind);
        }
        
        @NotNull
        public static KotlinTypeMarker getType(final ClassicTypeSystemContext $this, @NotNull final TypeArgumentMarker $this$getType) {
            Intrinsics.checkParameterIsNotNull($this$getType, "$this$getType");
            if (!($this$getType instanceof TypeProjection)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $this$getType;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return ((TypeProjection)$this$getType).getType().unwrap();
        }
        
        public static int parametersCount(final ClassicTypeSystemContext $this, @NotNull final TypeConstructorMarker $this$parametersCount) {
            Intrinsics.checkParameterIsNotNull($this$parametersCount, "$this$parametersCount");
            if (!($this$parametersCount instanceof TypeConstructor)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $this$parametersCount;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return ((TypeConstructor)$this$parametersCount).getParameters().size();
        }
        
        @NotNull
        public static TypeParameterMarker getParameter(final ClassicTypeSystemContext $this, @NotNull final TypeConstructorMarker $this$getParameter, final int index) {
            Intrinsics.checkParameterIsNotNull($this$getParameter, "$this$getParameter");
            if (!($this$getParameter instanceof TypeConstructor)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $this$getParameter;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            final TypeParameterDescriptor value = ((TypeConstructor)$this$getParameter).getParameters().get(index);
            Intrinsics.checkExpressionValueIsNotNull(value, "this.parameters[index]");
            return value;
        }
        
        @NotNull
        public static Collection<KotlinTypeMarker> supertypes(final ClassicTypeSystemContext $this, @NotNull final TypeConstructorMarker $this$supertypes) {
            Intrinsics.checkParameterIsNotNull($this$supertypes, "$this$supertypes");
            if (!($this$supertypes instanceof TypeConstructor)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $this$supertypes;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            final Collection<KotlinType> supertypes = ((TypeConstructor)$this$supertypes).getSupertypes();
            Intrinsics.checkExpressionValueIsNotNull(supertypes, "this.supertypes");
            return (Collection<KotlinTypeMarker>)supertypes;
        }
        
        @NotNull
        public static TypeVariance getVariance(final ClassicTypeSystemContext $this, @NotNull final TypeParameterMarker $this$getVariance) {
            Intrinsics.checkParameterIsNotNull($this$getVariance, "$this$getVariance");
            if (!($this$getVariance instanceof TypeParameterDescriptor)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $this$getVariance;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            final Variance variance = ((TypeParameterDescriptor)$this$getVariance).getVariance();
            Intrinsics.checkExpressionValueIsNotNull(variance, "this.variance");
            return ClassicTypeSystemContextKt.convertVariance(variance);
        }
        
        public static boolean isEqualTypeConstructors(final ClassicTypeSystemContext $this, @NotNull final TypeConstructorMarker c1, @NotNull final TypeConstructorMarker c2) {
            Intrinsics.checkParameterIsNotNull(c1, "c1");
            Intrinsics.checkParameterIsNotNull(c2, "c2");
            if (!(c1 instanceof TypeConstructor)) {
                final int n = 0;
                final Object $this$errorMessage$iv = c1;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            if (!(c2 instanceof TypeConstructor)) {
                final int n2 = 0;
                final Object $this$errorMessage$iv = c2;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return Intrinsics.areEqual(c1, c2);
        }
        
        public static boolean isClassTypeConstructor(final ClassicTypeSystemContext $this, @NotNull final TypeConstructorMarker $this$isClassTypeConstructor) {
            Intrinsics.checkParameterIsNotNull($this$isClassTypeConstructor, "$this$isClassTypeConstructor");
            if (!($this$isClassTypeConstructor instanceof TypeConstructor)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $this$isClassTypeConstructor;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return ((TypeConstructor)$this$isClassTypeConstructor).getDeclarationDescriptor() instanceof ClassDescriptor;
        }
        
        public static boolean isCommonFinalClassConstructor(final ClassicTypeSystemContext $this, @NotNull final TypeConstructorMarker $this$isCommonFinalClassConstructor) {
            Intrinsics.checkParameterIsNotNull($this$isCommonFinalClassConstructor, "$this$isCommonFinalClassConstructor");
            if (!($this$isCommonFinalClassConstructor instanceof TypeConstructor)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $this$isCommonFinalClassConstructor;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            ClassifierDescriptor declarationDescriptor;
            if (!((declarationDescriptor = ((TypeConstructor)$this$isCommonFinalClassConstructor).getDeclarationDescriptor()) instanceof ClassDescriptor)) {
                declarationDescriptor = null;
            }
            final ClassDescriptor classDescriptor2 = (ClassDescriptor)declarationDescriptor;
            if (classDescriptor2 != null) {
                final ClassDescriptor classDescriptor = classDescriptor2;
                return ModalityKt.isFinalClass(classDescriptor) && classDescriptor.getKind() != ClassKind.ENUM_ENTRY && classDescriptor.getKind() != ClassKind.ANNOTATION_CLASS;
            }
            return false;
        }
        
        @NotNull
        public static TypeArgumentListMarker asArgumentList(final ClassicTypeSystemContext $this, @NotNull final SimpleTypeMarker $this$asArgumentList) {
            Intrinsics.checkParameterIsNotNull($this$asArgumentList, "$this$asArgumentList");
            if (!($this$asArgumentList instanceof SimpleType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $this$asArgumentList;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return (TypeArgumentListMarker)$this$asArgumentList;
        }
        
        @Nullable
        public static SimpleTypeMarker captureFromArguments(final ClassicTypeSystemContext $this, @NotNull final SimpleTypeMarker type, @NotNull final CaptureStatus status) {
            Intrinsics.checkParameterIsNotNull(type, "type");
            Intrinsics.checkParameterIsNotNull(status, "status");
            if (!(type instanceof SimpleType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = type;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return NewCapturedTypeKt.captureFromArguments$default((SimpleType)type, status, null, 4, null);
        }
        
        public static boolean isAnyConstructor(final ClassicTypeSystemContext $this, @NotNull final TypeConstructorMarker $this$isAnyConstructor) {
            Intrinsics.checkParameterIsNotNull($this$isAnyConstructor, "$this$isAnyConstructor");
            if (!($this$isAnyConstructor instanceof TypeConstructor)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $this$isAnyConstructor;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return KotlinBuiltIns.isTypeConstructorForGivenClass((TypeConstructor)$this$isAnyConstructor, KotlinBuiltIns.FQ_NAMES.any);
        }
        
        public static boolean isNothingConstructor(final ClassicTypeSystemContext $this, @NotNull final TypeConstructorMarker $this$isNothingConstructor) {
            Intrinsics.checkParameterIsNotNull($this$isNothingConstructor, "$this$isNothingConstructor");
            if (!($this$isNothingConstructor instanceof TypeConstructor)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $this$isNothingConstructor;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return KotlinBuiltIns.isTypeConstructorForGivenClass((TypeConstructor)$this$isNothingConstructor, KotlinBuiltIns.FQ_NAMES.nothing);
        }
        
        @NotNull
        public static TypeArgumentMarker asTypeArgument(final ClassicTypeSystemContext $this, @NotNull final KotlinTypeMarker $this$asTypeArgument) {
            Intrinsics.checkParameterIsNotNull($this$asTypeArgument, "$this$asTypeArgument");
            if (!($this$asTypeArgument instanceof KotlinType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $this$asTypeArgument;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return TypeUtilsKt.asTypeProjection((KotlinType)$this$asTypeArgument);
        }
        
        public static boolean isSingleClassifierType(final ClassicTypeSystemContext $this, @NotNull final SimpleTypeMarker $this$isSingleClassifierType) {
            Intrinsics.checkParameterIsNotNull($this$isSingleClassifierType, "$this$isSingleClassifierType");
            if (!($this$isSingleClassifierType instanceof SimpleType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $this$isSingleClassifierType;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return !KotlinTypeKt.isError((KotlinType)$this$isSingleClassifierType) && !(((SimpleType)$this$isSingleClassifierType).getConstructor().getDeclarationDescriptor() instanceof TypeAliasDescriptor) && (((SimpleType)$this$isSingleClassifierType).getConstructor().getDeclarationDescriptor() != null || $this$isSingleClassifierType instanceof CapturedType || $this$isSingleClassifierType instanceof NewCapturedType || $this$isSingleClassifierType instanceof DefinitelyNotNullType || ((SimpleType)$this$isSingleClassifierType).getConstructor() instanceof IntegerLiteralTypeConstructor);
        }
        
        @NotNull
        public static KotlinTypeMarker intersectTypes(final ClassicTypeSystemContext $this, @NotNull final List<? extends KotlinTypeMarker> types) {
            Intrinsics.checkParameterIsNotNull(types, "types");
            return IntersectionTypeKt.intersectTypes((List<? extends UnwrappedType>)types);
        }
        
        @NotNull
        public static AbstractTypeCheckerContext newBaseTypeCheckerContext(final ClassicTypeSystemContext $this, final boolean errorTypesEqualToAnything) {
            return new ClassicTypeCheckerContext(errorTypesEqualToAnything, false, 2, null);
        }
        
        public static boolean isNullableType(final ClassicTypeSystemContext $this, @NotNull final KotlinTypeMarker $this$isNullableType) {
            Intrinsics.checkParameterIsNotNull($this$isNullableType, "$this$isNullableType");
            if (!($this$isNullableType instanceof KotlinType)) {
                final int n = 0;
                final Object $this$errorMessage$iv = $this$isNullableType;
                final int $i$f$errorMessage = 0;
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + $this$errorMessage$iv + ", " + Reflection.getOrCreateKotlinClass($this$errorMessage$iv.getClass())).toString());
            }
            return TypeUtils.isNullableType((KotlinType)$this$isNullableType);
        }
        
        @NotNull
        public static TypeConstructorMarker typeConstructor(final ClassicTypeSystemContext $this, @NotNull final KotlinTypeMarker $this$typeConstructor) {
            Intrinsics.checkParameterIsNotNull($this$typeConstructor, "$this$typeConstructor");
            return TypeSystemInferenceExtensionContext.DefaultImpls.typeConstructor($this, $this$typeConstructor);
        }
        
        @Nullable
        public static List<SimpleTypeMarker> fastCorrespondingSupertypes(final ClassicTypeSystemContext $this, @NotNull final SimpleTypeMarker $this$fastCorrespondingSupertypes, @NotNull final TypeConstructorMarker constructor) {
            Intrinsics.checkParameterIsNotNull($this$fastCorrespondingSupertypes, "$this$fastCorrespondingSupertypes");
            Intrinsics.checkParameterIsNotNull(constructor, "constructor");
            return TypeSystemInferenceExtensionContext.DefaultImpls.fastCorrespondingSupertypes($this, $this$fastCorrespondingSupertypes, constructor);
        }
        
        @NotNull
        public static TypeArgumentMarker get(final ClassicTypeSystemContext $this, @NotNull final TypeArgumentListMarker $this$get, final int index) {
            Intrinsics.checkParameterIsNotNull($this$get, "$this$get");
            return TypeSystemInferenceExtensionContext.DefaultImpls.get($this, $this$get, index);
        }
        
        @Nullable
        public static TypeArgumentMarker getArgumentOrNull(final ClassicTypeSystemContext $this, @NotNull final SimpleTypeMarker $this$getArgumentOrNull, final int index) {
            Intrinsics.checkParameterIsNotNull($this$getArgumentOrNull, "$this$getArgumentOrNull");
            return TypeSystemInferenceExtensionContext.DefaultImpls.getArgumentOrNull($this, $this$getArgumentOrNull, index);
        }
        
        public static boolean hasFlexibleNullability(final ClassicTypeSystemContext $this, @NotNull final KotlinTypeMarker $this$hasFlexibleNullability) {
            Intrinsics.checkParameterIsNotNull($this$hasFlexibleNullability, "$this$hasFlexibleNullability");
            return TypeSystemInferenceExtensionContext.DefaultImpls.hasFlexibleNullability($this, $this$hasFlexibleNullability);
        }
        
        public static boolean isClassType(final ClassicTypeSystemContext $this, @NotNull final SimpleTypeMarker $this$isClassType) {
            Intrinsics.checkParameterIsNotNull($this$isClassType, "$this$isClassType");
            return TypeSystemInferenceExtensionContext.DefaultImpls.isClassType($this, $this$isClassType);
        }
        
        public static boolean isDefinitelyNotNullType(final ClassicTypeSystemContext $this, @NotNull final KotlinTypeMarker $this$isDefinitelyNotNullType) {
            Intrinsics.checkParameterIsNotNull($this$isDefinitelyNotNullType, "$this$isDefinitelyNotNullType");
            return TypeSystemInferenceExtensionContext.DefaultImpls.isDefinitelyNotNullType($this, $this$isDefinitelyNotNullType);
        }
        
        public static boolean isDynamic(final ClassicTypeSystemContext $this, @NotNull final KotlinTypeMarker $this$isDynamic) {
            Intrinsics.checkParameterIsNotNull($this$isDynamic, "$this$isDynamic");
            return TypeSystemInferenceExtensionContext.DefaultImpls.isDynamic($this, $this$isDynamic);
        }
        
        public static boolean isIntegerLiteralType(final ClassicTypeSystemContext $this, @NotNull final SimpleTypeMarker $this$isIntegerLiteralType) {
            Intrinsics.checkParameterIsNotNull($this$isIntegerLiteralType, "$this$isIntegerLiteralType");
            return TypeSystemInferenceExtensionContext.DefaultImpls.isIntegerLiteralType($this, $this$isIntegerLiteralType);
        }
        
        public static boolean isNothing(final ClassicTypeSystemContext $this, @NotNull final KotlinTypeMarker $this$isNothing) {
            Intrinsics.checkParameterIsNotNull($this$isNothing, "$this$isNothing");
            return TypeSystemInferenceExtensionContext.DefaultImpls.isNothing($this, $this$isNothing);
        }
        
        @NotNull
        public static SimpleTypeMarker lowerBoundIfFlexible(final ClassicTypeSystemContext $this, @NotNull final KotlinTypeMarker $this$lowerBoundIfFlexible) {
            Intrinsics.checkParameterIsNotNull($this$lowerBoundIfFlexible, "$this$lowerBoundIfFlexible");
            return TypeSystemInferenceExtensionContext.DefaultImpls.lowerBoundIfFlexible($this, $this$lowerBoundIfFlexible);
        }
        
        public static int size(final ClassicTypeSystemContext $this, @NotNull final TypeArgumentListMarker $this$size) {
            Intrinsics.checkParameterIsNotNull($this$size, "$this$size");
            return TypeSystemInferenceExtensionContext.DefaultImpls.size($this, $this$size);
        }
        
        @NotNull
        public static SimpleTypeMarker upperBoundIfFlexible(final ClassicTypeSystemContext $this, @NotNull final KotlinTypeMarker $this$upperBoundIfFlexible) {
            Intrinsics.checkParameterIsNotNull($this$upperBoundIfFlexible, "$this$upperBoundIfFlexible");
            return TypeSystemInferenceExtensionContext.DefaultImpls.upperBoundIfFlexible($this, $this$upperBoundIfFlexible);
        }
    }
}
