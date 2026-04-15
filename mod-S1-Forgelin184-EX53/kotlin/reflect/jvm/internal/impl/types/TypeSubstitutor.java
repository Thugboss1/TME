// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.utils.ExceptionUtilsKt;
import java.util.ArrayList;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.FilteredAnnotations;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.CompositeAnnotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructorKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.types.typesApproximation.CapturedTypeApproximationKt;
import org.jetbrains.annotations.Nullable;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public class TypeSubstitutor
{
    public static final TypeSubstitutor EMPTY;
    @NotNull
    private final TypeSubstitution substitution;
    
    @NotNull
    public static TypeSubstitutor create(@NotNull final TypeSubstitution substitution) {
        if (substitution == null) {
            $$$reportNull$$$0(0);
        }
        return new TypeSubstitutor(substitution);
    }
    
    @NotNull
    public static TypeSubstitutor createChainedSubstitutor(@NotNull final TypeSubstitution first, @NotNull final TypeSubstitution second) {
        if (first == null) {
            $$$reportNull$$$0(1);
        }
        if (second == null) {
            $$$reportNull$$$0(2);
        }
        return create(DisjointKeysUnionTypeSubstitution.create(first, second));
    }
    
    @NotNull
    public static TypeSubstitutor create(@NotNull final KotlinType context) {
        if (context == null) {
            $$$reportNull$$$0(4);
        }
        return create(TypeConstructorSubstitution.create(context.getConstructor(), context.getArguments()));
    }
    
    protected TypeSubstitutor(@NotNull final TypeSubstitution substitution) {
        if (substitution == null) {
            $$$reportNull$$$0(5);
        }
        this.substitution = substitution;
    }
    
    public boolean isEmpty() {
        return this.substitution.isEmpty();
    }
    
    @NotNull
    public TypeSubstitution getSubstitution() {
        final TypeSubstitution substitution = this.substitution;
        if (substitution == null) {
            $$$reportNull$$$0(6);
        }
        return substitution;
    }
    
    @NotNull
    public KotlinType safeSubstitute(@NotNull final KotlinType type, @NotNull final Variance howThisTypeIsUsed) {
        if (type == null) {
            $$$reportNull$$$0(7);
        }
        if (howThisTypeIsUsed == null) {
            $$$reportNull$$$0(8);
        }
        if (this.isEmpty()) {
            if (type == null) {
                $$$reportNull$$$0(9);
            }
            return type;
        }
        try {
            final KotlinType type2 = this.unsafeSubstitute(new TypeProjectionImpl(howThisTypeIsUsed, type), 0).getType();
            if (type2 == null) {
                $$$reportNull$$$0(10);
            }
            return type2;
        }
        catch (final SubstitutionException e) {
            final SimpleType errorType = ErrorUtils.createErrorType(e.getMessage());
            if (errorType == null) {
                $$$reportNull$$$0(11);
            }
            return errorType;
        }
    }
    
    @Nullable
    public KotlinType substitute(@NotNull final KotlinType type, @NotNull final Variance howThisTypeIsUsed) {
        if (type == null) {
            $$$reportNull$$$0(12);
        }
        if (howThisTypeIsUsed == null) {
            $$$reportNull$$$0(13);
        }
        final TypeProjection projection = this.substitute(new TypeProjectionImpl(howThisTypeIsUsed, this.getSubstitution().prepareTopLevelType(type, howThisTypeIsUsed)));
        return (projection == null) ? null : projection.getType();
    }
    
    @Nullable
    public TypeProjection substitute(@NotNull final TypeProjection typeProjection) {
        if (typeProjection == null) {
            $$$reportNull$$$0(14);
        }
        final TypeProjection substitutedTypeProjection = this.substituteWithoutApproximation(typeProjection);
        if (!this.substitution.approximateCapturedTypes() && !this.substitution.approximateContravariantCapturedTypes()) {
            return substitutedTypeProjection;
        }
        return CapturedTypeApproximationKt.approximateCapturedTypesIfNecessary(substitutedTypeProjection, this.substitution.approximateContravariantCapturedTypes());
    }
    
    @Nullable
    public TypeProjection substituteWithoutApproximation(@NotNull final TypeProjection typeProjection) {
        if (typeProjection == null) {
            $$$reportNull$$$0(15);
        }
        if (this.isEmpty()) {
            return typeProjection;
        }
        try {
            return this.unsafeSubstitute(typeProjection, 0);
        }
        catch (final SubstitutionException e) {
            return null;
        }
    }
    
    @NotNull
    private TypeProjection unsafeSubstitute(@NotNull final TypeProjection originalProjection, final int recursionDepth) throws SubstitutionException {
        if (originalProjection == null) {
            $$$reportNull$$$0(16);
        }
        assertRecursionDepth(recursionDepth, originalProjection, this.substitution);
        if (originalProjection.isStarProjection()) {
            if (originalProjection == null) {
                $$$reportNull$$$0(17);
            }
            return originalProjection;
        }
        final KotlinType type = originalProjection.getType();
        if (type instanceof TypeWithEnhancement) {
            final KotlinType origin = ((TypeWithEnhancement)type).getOrigin();
            final KotlinType enhancement = ((TypeWithEnhancement)type).getEnhancement();
            final TypeProjection substitution = this.unsafeSubstitute(new TypeProjectionImpl(originalProjection.getProjectionKind(), origin), recursionDepth + 1);
            final KotlinType substitutedEnhancement = this.substitute(enhancement, originalProjection.getProjectionKind());
            final KotlinType resultingType = TypeWithEnhancementKt.wrapEnhancement(substitution.getType().unwrap(), substitutedEnhancement);
            return new TypeProjectionImpl(substitution.getProjectionKind(), resultingType);
        }
        if (DynamicTypesKt.isDynamic(type) || type.unwrap() instanceof RawType) {
            if (originalProjection == null) {
                $$$reportNull$$$0(18);
            }
            return originalProjection;
        }
        final TypeProjection replacement = this.substitution.get(type);
        final Variance originalProjectionKind = originalProjection.getProjectionKind();
        if (replacement == null && FlexibleTypesKt.isFlexible(type) && !TypeCapabilitiesKt.isCustomTypeVariable(type)) {
            final FlexibleType flexibleType = FlexibleTypesKt.asFlexibleType(type);
            final TypeProjection substitutedLower = this.unsafeSubstitute(new TypeProjectionImpl(originalProjectionKind, flexibleType.getLowerBound()), recursionDepth + 1);
            final TypeProjection substitutedUpper = this.unsafeSubstitute(new TypeProjectionImpl(originalProjectionKind, flexibleType.getUpperBound()), recursionDepth + 1);
            final Variance substitutedProjectionKind = substitutedLower.getProjectionKind();
            assert originalProjectionKind == substitutedProjectionKind : "Unexpected substituted projection kind: " + substitutedProjectionKind + "; original: " + originalProjectionKind;
            if (substitutedLower.getType() == flexibleType.getLowerBound() && substitutedUpper.getType() == flexibleType.getUpperBound()) {
                if (originalProjection == null) {
                    $$$reportNull$$$0(19);
                }
                return originalProjection;
            }
            final KotlinType substitutedFlexibleType = KotlinTypeFactory.flexibleType(TypeSubstitutionKt.asSimpleType(substitutedLower.getType()), TypeSubstitutionKt.asSimpleType(substitutedUpper.getType()));
            return new TypeProjectionImpl(substitutedProjectionKind, substitutedFlexibleType);
        }
        else {
            if (KotlinBuiltIns.isNothing(type) || KotlinTypeKt.isError(type)) {
                if (originalProjection == null) {
                    $$$reportNull$$$0(20);
                }
                return originalProjection;
            }
            if (replacement == null) {
                final TypeProjection substituteCompoundType = this.substituteCompoundType(originalProjection, recursionDepth);
                if (substituteCompoundType == null) {
                    $$$reportNull$$$0(22);
                }
                return substituteCompoundType;
            }
            final VarianceConflictType varianceConflict = conflictType(originalProjectionKind, replacement.getProjectionKind());
            final boolean allowVarianceConflict = CapturedTypeConstructorKt.isCaptured(type);
            if (!allowVarianceConflict) {
                switch (varianceConflict) {
                    case OUT_IN_IN_POSITION: {
                        throw new SubstitutionException("Out-projection in in-position");
                    }
                    case IN_IN_OUT_POSITION: {
                        return new TypeProjectionImpl(Variance.OUT_VARIANCE, type.getConstructor().getBuiltIns().getNullableAnyType());
                    }
                }
            }
            final CustomTypeVariable typeVariable = TypeCapabilitiesKt.getCustomTypeVariable(type);
            if (replacement.isStarProjection()) {
                final TypeProjection typeProjection = replacement;
                if (typeProjection == null) {
                    $$$reportNull$$$0(21);
                }
                return typeProjection;
            }
            KotlinType substitutedType;
            if (typeVariable != null) {
                substitutedType = typeVariable.substitutionResult(replacement.getType());
            }
            else {
                substitutedType = TypeUtils.makeNullableIfNeeded(replacement.getType(), type.isMarkedNullable());
            }
            if (!type.getAnnotations().isEmpty()) {
                final Annotations typeAnnotations = filterOutUnsafeVariance(this.substitution.filterAnnotations(type.getAnnotations()));
                substitutedType = TypeUtilsKt.replaceAnnotations(substitutedType, new CompositeAnnotations(new Annotations[] { substitutedType.getAnnotations(), typeAnnotations }));
            }
            final Variance resultingProjectionKind = (varianceConflict == VarianceConflictType.NO_CONFLICT) ? combine(originalProjectionKind, replacement.getProjectionKind()) : originalProjectionKind;
            return new TypeProjectionImpl(resultingProjectionKind, substitutedType);
        }
    }
    
    @NotNull
    private static Annotations filterOutUnsafeVariance(@NotNull final Annotations annotations) {
        if (annotations == null) {
            $$$reportNull$$$0(23);
        }
        if (!annotations.hasAnnotation(KotlinBuiltIns.FQ_NAMES.unsafeVariance)) {
            if (annotations == null) {
                $$$reportNull$$$0(24);
            }
            return annotations;
        }
        return new FilteredAnnotations(annotations, new Function1<FqName, Boolean>() {
            @Override
            public Boolean invoke(@NotNull final FqName name) {
                if (name == null) {
                    $$$reportNull$$$0(0);
                }
                return !name.equals(KotlinBuiltIns.FQ_NAMES.unsafeVariance);
            }
            
            private static /* synthetic */ void $$$reportNull$$$0(final int n) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "name", "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor$1", "invoke"));
            }
        });
    }
    
    private TypeProjection substituteCompoundType(final TypeProjection originalProjection, final int recursionDepth) throws SubstitutionException {
        final KotlinType type = originalProjection.getType();
        final Variance projectionKind = originalProjection.getProjectionKind();
        if (type.getConstructor().getDeclarationDescriptor() instanceof TypeParameterDescriptor) {
            return originalProjection;
        }
        KotlinType substitutedAbbreviation = null;
        final SimpleType abbreviation = SpecialTypesKt.getAbbreviation(type);
        if (abbreviation != null) {
            substitutedAbbreviation = this.substitute(abbreviation, Variance.INVARIANT);
        }
        final List<TypeProjection> substitutedArguments = this.substituteTypeArguments(type.getConstructor().getParameters(), type.getArguments(), recursionDepth);
        KotlinType substitutedType = TypeSubstitutionKt.replace(type, substitutedArguments, this.substitution.filterAnnotations(type.getAnnotations()));
        if (substitutedType instanceof SimpleType && substitutedAbbreviation instanceof SimpleType) {
            substitutedType = SpecialTypesKt.withAbbreviation((SimpleType)substitutedType, (SimpleType)substitutedAbbreviation);
        }
        return new TypeProjectionImpl(projectionKind, substitutedType);
    }
    
    private List<TypeProjection> substituteTypeArguments(final List<TypeParameterDescriptor> typeParameters, final List<TypeProjection> typeArguments, final int recursionDepth) throws SubstitutionException {
        final List<TypeProjection> substitutedArguments = new ArrayList<TypeProjection>(typeParameters.size());
        boolean wereChanges = false;
        for (int i = 0; i < typeParameters.size(); ++i) {
            final TypeParameterDescriptor typeParameter = typeParameters.get(i);
            final TypeProjection typeArgument = typeArguments.get(i);
            TypeProjection substitutedTypeArgument = this.unsafeSubstitute(typeArgument, recursionDepth + 1);
            switch (conflictType(typeParameter.getVariance(), substitutedTypeArgument.getProjectionKind())) {
                case NO_CONFLICT: {
                    if (typeParameter.getVariance() != Variance.INVARIANT && !substitutedTypeArgument.isStarProjection()) {
                        substitutedTypeArgument = new TypeProjectionImpl(Variance.INVARIANT, substitutedTypeArgument.getType());
                        break;
                    }
                    break;
                }
                case OUT_IN_IN_POSITION:
                case IN_IN_OUT_POSITION: {
                    substitutedTypeArgument = TypeUtils.makeStarProjection(typeParameter);
                    break;
                }
            }
            if (substitutedTypeArgument != typeArgument) {
                wereChanges = true;
            }
            substitutedArguments.add(substitutedTypeArgument);
        }
        if (!wereChanges) {
            return typeArguments;
        }
        return substitutedArguments;
    }
    
    @NotNull
    public static Variance combine(@NotNull final Variance typeParameterVariance, @NotNull final TypeProjection typeProjection) {
        if (typeParameterVariance == null) {
            $$$reportNull$$$0(25);
        }
        if (typeProjection == null) {
            $$$reportNull$$$0(26);
        }
        if (typeProjection.isStarProjection()) {
            final Variance out_VARIANCE = Variance.OUT_VARIANCE;
            if (out_VARIANCE == null) {
                $$$reportNull$$$0(27);
            }
            return out_VARIANCE;
        }
        return combine(typeParameterVariance, typeProjection.getProjectionKind());
    }
    
    @NotNull
    public static Variance combine(@NotNull final Variance typeParameterVariance, @NotNull final Variance projectionKind) {
        if (typeParameterVariance == null) {
            $$$reportNull$$$0(28);
        }
        if (projectionKind == null) {
            $$$reportNull$$$0(29);
        }
        if (typeParameterVariance == Variance.INVARIANT) {
            if (projectionKind == null) {
                $$$reportNull$$$0(30);
            }
            return projectionKind;
        }
        if (projectionKind == Variance.INVARIANT) {
            if (typeParameterVariance == null) {
                $$$reportNull$$$0(31);
            }
            return typeParameterVariance;
        }
        if (typeParameterVariance == projectionKind) {
            if (projectionKind == null) {
                $$$reportNull$$$0(32);
            }
            return projectionKind;
        }
        throw new AssertionError((Object)("Variance conflict: type parameter variance '" + typeParameterVariance + "' and " + "projection kind '" + projectionKind + "' cannot be combined"));
    }
    
    private static VarianceConflictType conflictType(final Variance position, final Variance argument) {
        if (position == Variance.IN_VARIANCE && argument == Variance.OUT_VARIANCE) {
            return VarianceConflictType.OUT_IN_IN_POSITION;
        }
        if (position == Variance.OUT_VARIANCE && argument == Variance.IN_VARIANCE) {
            return VarianceConflictType.IN_IN_OUT_POSITION;
        }
        return VarianceConflictType.NO_CONFLICT;
    }
    
    private static void assertRecursionDepth(final int recursionDepth, final TypeProjection projection, final TypeSubstitution substitution) {
        if (recursionDepth > 100) {
            throw new IllegalStateException("Recursion too deep. Most likely infinite loop while substituting " + safeToString(projection) + "; substitution: " + safeToString(substitution));
        }
    }
    
    private static String safeToString(final Object o) {
        try {
            return o.toString();
        }
        catch (final Throwable e) {
            if (ExceptionUtilsKt.isProcessCanceledException(e)) {
                throw (RuntimeException)e;
            }
            return "[Exception while computing toString(): " + e + "]";
        }
    }
    
    static {
        EMPTY = create(TypeSubstitution.EMPTY);
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] array = new Object[switch (n) {
            default -> 3;
            case 6,  9,  10,  11,  17,  18,  19,  20,  21,  
                 22,  24,  27,  30,  31,  32 -> 2;
        }];
        switch (n) {
            default: {
                array[0] = "substitution";
                break;
            }
            case 1: {
                array[0] = "first";
                break;
            }
            case 2: {
                array[0] = "second";
                break;
            }
            case 3: {
                array[0] = "substitutionContext";
                break;
            }
            case 4: {
                array[0] = "context";
                break;
            }
            case 6:
            case 9:
            case 10:
            case 11:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 24:
            case 27:
            case 30:
            case 31:
            case 32: {
                array[0] = "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor";
                break;
            }
            case 7:
            case 12: {
                array[0] = "type";
                break;
            }
            case 8:
            case 13: {
                array[0] = "howThisTypeIsUsed";
                break;
            }
            case 14:
            case 15:
            case 26: {
                array[0] = "typeProjection";
                break;
            }
            case 16: {
                array[0] = "originalProjection";
                break;
            }
            case 23: {
                array[0] = "annotations";
                break;
            }
            case 25:
            case 28: {
                array[0] = "typeParameterVariance";
                break;
            }
            case 29: {
                array[0] = "projectionKind";
                break;
            }
        }
        switch (n) {
            default: {
                array[1] = "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor";
                break;
            }
            case 6: {
                array[1] = "getSubstitution";
                break;
            }
            case 9:
            case 10:
            case 11: {
                array[1] = "safeSubstitute";
                break;
            }
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22: {
                array[1] = "unsafeSubstitute";
                break;
            }
            case 24: {
                array[1] = "filterOutUnsafeVariance";
                break;
            }
            case 27:
            case 30:
            case 31:
            case 32: {
                array[1] = "combine";
                break;
            }
        }
        switch (n) {
            default: {
                array[2] = "create";
                break;
            }
            case 1:
            case 2: {
                array[2] = "createChainedSubstitutor";
                break;
            }
            case 5: {
                array[2] = "<init>";
                break;
            }
            case 6:
            case 9:
            case 10:
            case 11:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 24:
            case 27:
            case 30:
            case 31:
            case 32: {
                break;
            }
            case 7:
            case 8: {
                array[2] = "safeSubstitute";
                break;
            }
            case 12:
            case 13:
            case 14: {
                array[2] = "substitute";
                break;
            }
            case 15: {
                array[2] = "substituteWithoutApproximation";
                break;
            }
            case 16: {
                array[2] = "unsafeSubstitute";
                break;
            }
            case 23: {
                array[2] = "filterOutUnsafeVariance";
                break;
            }
            case 25:
            case 26:
            case 28:
            case 29: {
                array[2] = "combine";
                break;
            }
        }
        final String format = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 6,  9,  10,  11,  17,  18,  19,  20,  21,  
                 22,  24,  27,  30,  31,  32 -> "@NotNull method %s.%s must not return null";
        }, array);
        throw switch (n) {
            default -> new IllegalArgumentException(format);
            case 6,  9,  10,  11,  17,  18,  19,  20,  21,  
                 22,  24,  27,  30,  31,  32 -> new IllegalStateException(format);
        };
    }
    
    private static final class SubstitutionException extends Exception
    {
        public SubstitutionException(final String message) {
            super(message);
        }
    }
    
    private enum VarianceConflictType
    {
        NO_CONFLICT, 
        IN_IN_OUT_POSITION, 
        OUT_IN_IN_POSITION;
    }
}
