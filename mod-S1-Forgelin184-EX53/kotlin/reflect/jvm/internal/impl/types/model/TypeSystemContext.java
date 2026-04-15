// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types.model;

import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.Intrinsics;
import java.util.List;
import java.util.Collection;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;

public interface TypeSystemContext extends TypeSystemOptimizationContext
{
    @Nullable
    SimpleTypeMarker asSimpleType(@NotNull final KotlinTypeMarker p0);
    
    @Nullable
    FlexibleTypeMarker asFlexibleType(@NotNull final KotlinTypeMarker p0);
    
    boolean isError(@NotNull final KotlinTypeMarker p0);
    
    @Nullable
    DynamicTypeMarker asDynamicType(@NotNull final FlexibleTypeMarker p0);
    
    @NotNull
    SimpleTypeMarker upperBound(@NotNull final FlexibleTypeMarker p0);
    
    @NotNull
    SimpleTypeMarker lowerBound(@NotNull final FlexibleTypeMarker p0);
    
    @Nullable
    CapturedTypeMarker asCapturedType(@NotNull final SimpleTypeMarker p0);
    
    @Nullable
    DefinitelyNotNullTypeMarker asDefinitelyNotNullType(@NotNull final SimpleTypeMarker p0);
    
    boolean isMarkedNullable(@NotNull final SimpleTypeMarker p0);
    
    @NotNull
    SimpleTypeMarker withNullability(@NotNull final SimpleTypeMarker p0, final boolean p1);
    
    @NotNull
    TypeConstructorMarker typeConstructor(@NotNull final SimpleTypeMarker p0);
    
    int argumentsCount(@NotNull final KotlinTypeMarker p0);
    
    @NotNull
    TypeArgumentMarker getArgument(@NotNull final KotlinTypeMarker p0, final int p1);
    
    boolean isStubType(@NotNull final SimpleTypeMarker p0);
    
    @NotNull
    TypeArgumentMarker asTypeArgument(@NotNull final KotlinTypeMarker p0);
    
    @Nullable
    KotlinTypeMarker lowerType(@NotNull final CapturedTypeMarker p0);
    
    boolean isStarProjection(@NotNull final TypeArgumentMarker p0);
    
    @NotNull
    TypeVariance getVariance(@NotNull final TypeArgumentMarker p0);
    
    @NotNull
    KotlinTypeMarker getType(@NotNull final TypeArgumentMarker p0);
    
    int parametersCount(@NotNull final TypeConstructorMarker p0);
    
    @NotNull
    TypeParameterMarker getParameter(@NotNull final TypeConstructorMarker p0, final int p1);
    
    @NotNull
    Collection<KotlinTypeMarker> supertypes(@NotNull final TypeConstructorMarker p0);
    
    boolean isIntersection(@NotNull final TypeConstructorMarker p0);
    
    boolean isClassTypeConstructor(@NotNull final TypeConstructorMarker p0);
    
    boolean isIntegerLiteralTypeConstructor(@NotNull final TypeConstructorMarker p0);
    
    @NotNull
    TypeVariance getVariance(@NotNull final TypeParameterMarker p0);
    
    boolean isEqualTypeConstructors(@NotNull final TypeConstructorMarker p0, @NotNull final TypeConstructorMarker p1);
    
    boolean isDenotable(@NotNull final TypeConstructorMarker p0);
    
    @NotNull
    SimpleTypeMarker lowerBoundIfFlexible(@NotNull final KotlinTypeMarker p0);
    
    @NotNull
    SimpleTypeMarker upperBoundIfFlexible(@NotNull final KotlinTypeMarker p0);
    
    @NotNull
    TypeConstructorMarker typeConstructor(@NotNull final KotlinTypeMarker p0);
    
    boolean isNullableType(@NotNull final KotlinTypeMarker p0);
    
    @NotNull
    Collection<KotlinTypeMarker> possibleIntegerTypes(@NotNull final SimpleTypeMarker p0);
    
    boolean isCommonFinalClassConstructor(@NotNull final TypeConstructorMarker p0);
    
    @Nullable
    SimpleTypeMarker captureFromArguments(@NotNull final SimpleTypeMarker p0, @NotNull final CaptureStatus p1);
    
    @NotNull
    TypeArgumentListMarker asArgumentList(@NotNull final SimpleTypeMarker p0);
    
    @NotNull
    TypeArgumentMarker get(@NotNull final TypeArgumentListMarker p0, final int p1);
    
    int size(@NotNull final TypeArgumentListMarker p0);
    
    boolean isAnyConstructor(@NotNull final TypeConstructorMarker p0);
    
    boolean isNothingConstructor(@NotNull final TypeConstructorMarker p0);
    
    boolean isSingleClassifierType(@NotNull final SimpleTypeMarker p0);
    
    @NotNull
    KotlinTypeMarker intersectTypes(@NotNull final List<? extends KotlinTypeMarker> p0);
    
    public static final class DefaultImpls
    {
        @Nullable
        public static TypeArgumentMarker getArgumentOrNull(final TypeSystemContext $this, @NotNull final SimpleTypeMarker $this$getArgumentOrNull, final int index) {
            Intrinsics.checkParameterIsNotNull($this$getArgumentOrNull, "$this$getArgumentOrNull");
            final int argumentsCount = $this.argumentsCount($this$getArgumentOrNull);
            if (0 <= index) {
                if (argumentsCount > index) {
                    return $this.getArgument($this$getArgumentOrNull, index);
                }
            }
            return null;
        }
        
        @NotNull
        public static SimpleTypeMarker lowerBoundIfFlexible(final TypeSystemContext $this, @NotNull final KotlinTypeMarker $this$lowerBoundIfFlexible) {
            Intrinsics.checkParameterIsNotNull($this$lowerBoundIfFlexible, "$this$lowerBoundIfFlexible");
            final FlexibleTypeMarker flexibleType = $this.asFlexibleType($this$lowerBoundIfFlexible);
            SimpleTypeMarker simpleTypeMarker;
            if (flexibleType == null || (simpleTypeMarker = $this.lowerBound(flexibleType)) == null) {
                if ((simpleTypeMarker = $this.asSimpleType($this$lowerBoundIfFlexible)) == null) {
                    Intrinsics.throwNpe();
                }
            }
            return simpleTypeMarker;
        }
        
        @NotNull
        public static SimpleTypeMarker upperBoundIfFlexible(final TypeSystemContext $this, @NotNull final KotlinTypeMarker $this$upperBoundIfFlexible) {
            Intrinsics.checkParameterIsNotNull($this$upperBoundIfFlexible, "$this$upperBoundIfFlexible");
            final FlexibleTypeMarker flexibleType = $this.asFlexibleType($this$upperBoundIfFlexible);
            SimpleTypeMarker simpleTypeMarker;
            if (flexibleType == null || (simpleTypeMarker = $this.upperBound(flexibleType)) == null) {
                if ((simpleTypeMarker = $this.asSimpleType($this$upperBoundIfFlexible)) == null) {
                    Intrinsics.throwNpe();
                }
            }
            return simpleTypeMarker;
        }
        
        public static boolean isDynamic(final TypeSystemContext $this, @NotNull final KotlinTypeMarker $this$isDynamic) {
            Intrinsics.checkParameterIsNotNull($this$isDynamic, "$this$isDynamic");
            final FlexibleTypeMarker flexibleType = $this.asFlexibleType($this$isDynamic);
            return ((flexibleType != null) ? $this.asDynamicType(flexibleType) : null) != null;
        }
        
        public static boolean isDefinitelyNotNullType(final TypeSystemContext $this, @NotNull final KotlinTypeMarker $this$isDefinitelyNotNullType) {
            Intrinsics.checkParameterIsNotNull($this$isDefinitelyNotNullType, "$this$isDefinitelyNotNullType");
            final SimpleTypeMarker simpleType = $this.asSimpleType($this$isDefinitelyNotNullType);
            return ((simpleType != null) ? $this.asDefinitelyNotNullType(simpleType) : null) != null;
        }
        
        public static boolean hasFlexibleNullability(final TypeSystemContext $this, @NotNull final KotlinTypeMarker $this$hasFlexibleNullability) {
            Intrinsics.checkParameterIsNotNull($this$hasFlexibleNullability, "$this$hasFlexibleNullability");
            return $this.isMarkedNullable($this.lowerBoundIfFlexible($this$hasFlexibleNullability)) != $this.isMarkedNullable($this.upperBoundIfFlexible($this$hasFlexibleNullability));
        }
        
        @NotNull
        public static TypeConstructorMarker typeConstructor(final TypeSystemContext $this, @NotNull final KotlinTypeMarker $this$typeConstructor) {
            Intrinsics.checkParameterIsNotNull($this$typeConstructor, "$this$typeConstructor");
            SimpleTypeMarker simpleTypeMarker;
            if ((simpleTypeMarker = $this.asSimpleType($this$typeConstructor)) == null) {
                simpleTypeMarker = $this.lowerBoundIfFlexible($this$typeConstructor);
            }
            return $this.typeConstructor(simpleTypeMarker);
        }
        
        public static boolean isNothing(final TypeSystemContext $this, @NotNull final KotlinTypeMarker $this$isNothing) {
            Intrinsics.checkParameterIsNotNull($this$isNothing, "$this$isNothing");
            return $this.isNothingConstructor($this.typeConstructor($this$isNothing)) && !$this.isNullableType($this$isNothing);
        }
        
        public static boolean isClassType(final TypeSystemContext $this, @NotNull final SimpleTypeMarker $this$isClassType) {
            Intrinsics.checkParameterIsNotNull($this$isClassType, "$this$isClassType");
            return $this.isClassTypeConstructor($this.typeConstructor($this$isClassType));
        }
        
        @Nullable
        public static List<SimpleTypeMarker> fastCorrespondingSupertypes(final TypeSystemContext $this, @NotNull final SimpleTypeMarker $this$fastCorrespondingSupertypes, @NotNull final TypeConstructorMarker constructor) {
            Intrinsics.checkParameterIsNotNull($this$fastCorrespondingSupertypes, "$this$fastCorrespondingSupertypes");
            Intrinsics.checkParameterIsNotNull(constructor, "constructor");
            return null;
        }
        
        public static boolean isIntegerLiteralType(final TypeSystemContext $this, @NotNull final SimpleTypeMarker $this$isIntegerLiteralType) {
            Intrinsics.checkParameterIsNotNull($this$isIntegerLiteralType, "$this$isIntegerLiteralType");
            return $this.isIntegerLiteralTypeConstructor($this.typeConstructor($this$isIntegerLiteralType));
        }
        
        @NotNull
        public static TypeArgumentMarker get(final TypeSystemContext $this, @NotNull final TypeArgumentListMarker $this$get, final int index) {
            Intrinsics.checkParameterIsNotNull($this$get, "$this$get");
            TypeArgumentMarker argument;
            if ($this$get instanceof SimpleTypeMarker) {
                argument = $this.getArgument((KotlinTypeMarker)$this$get, index);
            }
            else {
                if (!($this$get instanceof ArgumentList)) {
                    throw new IllegalStateException(("unknown type argument list type: " + $this$get + ", " + Reflection.getOrCreateKotlinClass($this$get.getClass())).toString());
                }
                final TypeArgumentMarker value = ((ArgumentList)$this$get).get(index);
                Intrinsics.checkExpressionValueIsNotNull(value, "get(index)");
                argument = value;
            }
            return argument;
        }
        
        public static int size(final TypeSystemContext $this, @NotNull final TypeArgumentListMarker $this$size) {
            Intrinsics.checkParameterIsNotNull($this$size, "$this$size");
            int n;
            if ($this$size instanceof SimpleTypeMarker) {
                n = $this.argumentsCount((KotlinTypeMarker)$this$size);
            }
            else {
                if (!($this$size instanceof ArgumentList)) {
                    throw new IllegalStateException(("unknown type argument list type: " + $this$size + ", " + Reflection.getOrCreateKotlinClass($this$size.getClass())).toString());
                }
                n = ((ArgumentList)$this$size).size();
            }
            return n;
        }
        
        public static boolean identicalArguments(final TypeSystemContext $this, @NotNull final SimpleTypeMarker a, @NotNull final SimpleTypeMarker b) {
            Intrinsics.checkParameterIsNotNull(a, "a");
            Intrinsics.checkParameterIsNotNull(b, "b");
            return TypeSystemOptimizationContext.DefaultImpls.identicalArguments($this, a, b);
        }
    }
}
