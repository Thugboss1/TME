// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.types.TypeCapabilitiesKt;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public class TypeCheckingProcedure
{
    private final TypeCheckingProcedureCallbacks constraints;
    
    @Nullable
    public static KotlinType findCorrespondingSupertype(@NotNull final KotlinType subtype, @NotNull final KotlinType supertype) {
        if (subtype == null) {
            $$$reportNull$$$0(0);
        }
        if (supertype == null) {
            $$$reportNull$$$0(1);
        }
        return findCorrespondingSupertype(subtype, supertype, new TypeCheckerProcedureCallbacksImpl());
    }
    
    @Nullable
    public static KotlinType findCorrespondingSupertype(@NotNull final KotlinType subtype, @NotNull final KotlinType supertype, @NotNull final TypeCheckingProcedureCallbacks typeCheckingProcedureCallbacks) {
        if (subtype == null) {
            $$$reportNull$$$0(2);
        }
        if (supertype == null) {
            $$$reportNull$$$0(3);
        }
        if (typeCheckingProcedureCallbacks == null) {
            $$$reportNull$$$0(4);
        }
        return UtilsKt.findCorrespondingSupertype(subtype, supertype, typeCheckingProcedureCallbacks);
    }
    
    @NotNull
    private static KotlinType getOutType(@NotNull final TypeParameterDescriptor parameter, @NotNull final TypeProjection argument) {
        if (parameter == null) {
            $$$reportNull$$$0(5);
        }
        if (argument == null) {
            $$$reportNull$$$0(6);
        }
        final boolean isInProjected = argument.getProjectionKind() == Variance.IN_VARIANCE || parameter.getVariance() == Variance.IN_VARIANCE;
        final KotlinType kotlinType = isInProjected ? DescriptorUtilsKt.getBuiltIns(parameter).getNullableAnyType() : argument.getType();
        if (kotlinType == null) {
            $$$reportNull$$$0(7);
        }
        return kotlinType;
    }
    
    @NotNull
    private static KotlinType getInType(@NotNull final TypeParameterDescriptor parameter, @NotNull final TypeProjection argument) {
        if (parameter == null) {
            $$$reportNull$$$0(8);
        }
        if (argument == null) {
            $$$reportNull$$$0(9);
        }
        final boolean isOutProjected = argument.getProjectionKind() == Variance.OUT_VARIANCE || parameter.getVariance() == Variance.OUT_VARIANCE;
        final KotlinType kotlinType = isOutProjected ? DescriptorUtilsKt.getBuiltIns(parameter).getNothingType() : argument.getType();
        if (kotlinType == null) {
            $$$reportNull$$$0(10);
        }
        return kotlinType;
    }
    
    public TypeCheckingProcedure(final TypeCheckingProcedureCallbacks constraints) {
        this.constraints = constraints;
    }
    
    public boolean equalTypes(@NotNull final KotlinType type1, @NotNull final KotlinType type2) {
        if (type1 == null) {
            $$$reportNull$$$0(11);
        }
        if (type2 == null) {
            $$$reportNull$$$0(12);
        }
        if (type1 == type2) {
            return true;
        }
        if (FlexibleTypesKt.isFlexible(type1)) {
            if (FlexibleTypesKt.isFlexible(type2)) {
                return !KotlinTypeKt.isError(type1) && !KotlinTypeKt.isError(type2) && this.isSubtypeOf(type1, type2) && this.isSubtypeOf(type2, type1);
            }
            return this.heterogeneousEquivalence(type2, type1);
        }
        else {
            if (FlexibleTypesKt.isFlexible(type2)) {
                return this.heterogeneousEquivalence(type1, type2);
            }
            if (type1.isMarkedNullable() != type2.isMarkedNullable()) {
                return false;
            }
            if (type1.isMarkedNullable()) {
                return this.constraints.assertEqualTypes(TypeUtils.makeNotNullable(type1), TypeUtils.makeNotNullable(type2), this);
            }
            final TypeConstructor constructor1 = type1.getConstructor();
            final TypeConstructor constructor2 = type2.getConstructor();
            if (!this.constraints.assertEqualTypeConstructors(constructor1, constructor2)) {
                return false;
            }
            final List<TypeProjection> type1Arguments = type1.getArguments();
            final List<TypeProjection> type2Arguments = type2.getArguments();
            if (type1Arguments.size() != type2Arguments.size()) {
                return false;
            }
            for (int i = 0; i < type1Arguments.size(); ++i) {
                final TypeProjection typeProjection1 = type1Arguments.get(i);
                final TypeProjection typeProjection2 = type2Arguments.get(i);
                if (!typeProjection1.isStarProjection() || !typeProjection2.isStarProjection()) {
                    final TypeParameterDescriptor typeParameter1 = constructor1.getParameters().get(i);
                    final TypeParameterDescriptor typeParameter2 = constructor2.getParameters().get(i);
                    if (!this.capture(typeProjection1, typeProjection2, typeParameter1)) {
                        if (getEffectiveProjectionKind(typeParameter1, typeProjection1) != getEffectiveProjectionKind(typeParameter2, typeProjection2)) {
                            return false;
                        }
                        if (!this.constraints.assertEqualTypes(typeProjection1.getType(), typeProjection2.getType(), this)) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }
    }
    
    protected boolean heterogeneousEquivalence(final KotlinType inflexibleType, final KotlinType flexibleType) {
        assert !FlexibleTypesKt.isFlexible(inflexibleType) : "Only inflexible types are allowed here: " + inflexibleType;
        return this.isSubtypeOf(FlexibleTypesKt.asFlexibleType(flexibleType).getLowerBound(), inflexibleType) && this.isSubtypeOf(inflexibleType, FlexibleTypesKt.asFlexibleType(flexibleType).getUpperBound());
    }
    
    public static EnrichedProjectionKind getEffectiveProjectionKind(@NotNull final TypeParameterDescriptor typeParameter, @NotNull final TypeProjection typeArgument) {
        if (typeParameter == null) {
            $$$reportNull$$$0(13);
        }
        if (typeArgument == null) {
            $$$reportNull$$$0(14);
        }
        Variance a = typeParameter.getVariance();
        Variance b = typeArgument.getProjectionKind();
        if (b == Variance.INVARIANT) {
            final Variance t = a;
            a = b;
            b = t;
        }
        if (a == Variance.IN_VARIANCE && b == Variance.OUT_VARIANCE) {
            return EnrichedProjectionKind.STAR;
        }
        if (a == Variance.OUT_VARIANCE && b == Variance.IN_VARIANCE) {
            return EnrichedProjectionKind.STAR;
        }
        return EnrichedProjectionKind.fromVariance(b);
    }
    
    public boolean isSubtypeOf(@NotNull final KotlinType subtype, @NotNull final KotlinType supertype) {
        if (subtype == null) {
            $$$reportNull$$$0(15);
        }
        if (supertype == null) {
            $$$reportNull$$$0(16);
        }
        if (TypeCapabilitiesKt.sameTypeConstructors(subtype, supertype)) {
            return !subtype.isMarkedNullable() || supertype.isMarkedNullable();
        }
        final KotlinType subtypeRepresentative = TypeCapabilitiesKt.getSubtypeRepresentative(subtype);
        final KotlinType supertypeRepresentative = TypeCapabilitiesKt.getSupertypeRepresentative(supertype);
        if (subtypeRepresentative != subtype || supertypeRepresentative != supertype) {
            return this.isSubtypeOf(subtypeRepresentative, supertypeRepresentative);
        }
        return this.isSubtypeOfForRepresentatives(subtype, supertype);
    }
    
    private boolean isSubtypeOfForRepresentatives(final KotlinType subtype, final KotlinType supertype) {
        if (KotlinTypeKt.isError(subtype) || KotlinTypeKt.isError(supertype)) {
            return true;
        }
        if (!supertype.isMarkedNullable() && subtype.isMarkedNullable()) {
            return false;
        }
        if (KotlinBuiltIns.isNothingOrNullableNothing(subtype)) {
            return true;
        }
        final KotlinType closestSupertype = findCorrespondingSupertype(subtype, supertype, this.constraints);
        if (closestSupertype == null) {
            return this.constraints.noCorrespondingSupertype(subtype, supertype);
        }
        return (supertype.isMarkedNullable() || !closestSupertype.isMarkedNullable()) && this.checkSubtypeForTheSameConstructor(closestSupertype, supertype);
    }
    
    private boolean checkSubtypeForTheSameConstructor(@NotNull final KotlinType subtype, @NotNull final KotlinType supertype) {
        if (subtype == null) {
            $$$reportNull$$$0(17);
        }
        if (supertype == null) {
            $$$reportNull$$$0(18);
        }
        final TypeConstructor constructor = subtype.getConstructor();
        final List<TypeProjection> subArguments = subtype.getArguments();
        final List<TypeProjection> superArguments = supertype.getArguments();
        if (subArguments.size() != superArguments.size()) {
            return false;
        }
        final List<TypeParameterDescriptor> parameters = constructor.getParameters();
        for (int i = 0; i < parameters.size(); ++i) {
            final TypeParameterDescriptor parameter = parameters.get(i);
            final TypeProjection superArgument = superArguments.get(i);
            final TypeProjection subArgument = subArguments.get(i);
            if (!superArgument.isStarProjection()) {
                if (!this.capture(subArgument, superArgument, parameter)) {
                    final boolean argumentIsErrorType = KotlinTypeKt.isError(subArgument.getType()) || KotlinTypeKt.isError(superArgument.getType());
                    if (!argumentIsErrorType && parameter.getVariance() == Variance.INVARIANT && subArgument.getProjectionKind() == Variance.INVARIANT && superArgument.getProjectionKind() == Variance.INVARIANT) {
                        if (!this.constraints.assertEqualTypes(subArgument.getType(), superArgument.getType(), this)) {
                            return false;
                        }
                    }
                    else {
                        final KotlinType superOut = getOutType(parameter, superArgument);
                        final KotlinType subOut = getOutType(parameter, subArgument);
                        if (!this.constraints.assertSubtype(subOut, superOut, this)) {
                            return false;
                        }
                        final KotlinType superIn = getInType(parameter, superArgument);
                        final KotlinType subIn = getInType(parameter, subArgument);
                        if (superArgument.getProjectionKind() != Variance.OUT_VARIANCE) {
                            if (!this.constraints.assertSubtype(superIn, subIn, this)) {
                                return false;
                            }
                        }
                        else {
                            assert KotlinBuiltIns.isNothing(superIn) : "In component must be Nothing for out-projection";
                        }
                    }
                }
            }
        }
        return true;
    }
    
    private boolean capture(@NotNull final TypeProjection subtypeArgumentProjection, @NotNull final TypeProjection supertypeArgumentProjection, @NotNull final TypeParameterDescriptor parameter) {
        if (subtypeArgumentProjection == null) {
            $$$reportNull$$$0(19);
        }
        if (supertypeArgumentProjection == null) {
            $$$reportNull$$$0(20);
        }
        if (parameter == null) {
            $$$reportNull$$$0(21);
        }
        return parameter.getVariance() == Variance.INVARIANT && (subtypeArgumentProjection.getProjectionKind() != Variance.INVARIANT && supertypeArgumentProjection.getProjectionKind() == Variance.INVARIANT) && this.constraints.capture(supertypeArgumentProjection.getType(), subtypeArgumentProjection);
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] array = new Object[switch (n) {
            default -> 3;
            case 7,  10 -> 2;
        }];
        switch (n) {
            default: {
                array[0] = "subtype";
                break;
            }
            case 1:
            case 3:
            case 16:
            case 18: {
                array[0] = "supertype";
                break;
            }
            case 4: {
                array[0] = "typeCheckingProcedureCallbacks";
                break;
            }
            case 5:
            case 8:
            case 21: {
                array[0] = "parameter";
                break;
            }
            case 6:
            case 9: {
                array[0] = "argument";
                break;
            }
            case 7:
            case 10: {
                array[0] = "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckingProcedure";
                break;
            }
            case 11: {
                array[0] = "type1";
                break;
            }
            case 12: {
                array[0] = "type2";
                break;
            }
            case 13: {
                array[0] = "typeParameter";
                break;
            }
            case 14: {
                array[0] = "typeArgument";
                break;
            }
            case 19: {
                array[0] = "subtypeArgumentProjection";
                break;
            }
            case 20: {
                array[0] = "supertypeArgumentProjection";
                break;
            }
        }
        switch (n) {
            default: {
                array[1] = "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckingProcedure";
                break;
            }
            case 7: {
                array[1] = "getOutType";
                break;
            }
            case 10: {
                array[1] = "getInType";
                break;
            }
        }
        switch (n) {
            default: {
                array[2] = "findCorrespondingSupertype";
                break;
            }
            case 5:
            case 6: {
                array[2] = "getOutType";
                break;
            }
            case 7:
            case 10: {
                break;
            }
            case 8:
            case 9: {
                array[2] = "getInType";
                break;
            }
            case 11:
            case 12: {
                array[2] = "equalTypes";
                break;
            }
            case 13:
            case 14: {
                array[2] = "getEffectiveProjectionKind";
                break;
            }
            case 15:
            case 16: {
                array[2] = "isSubtypeOf";
                break;
            }
            case 17:
            case 18: {
                array[2] = "checkSubtypeForTheSameConstructor";
                break;
            }
            case 19:
            case 20:
            case 21: {
                array[2] = "capture";
                break;
            }
        }
        final String format = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 7,  10 -> "@NotNull method %s.%s must not return null";
        }, array);
        throw switch (n) {
            default -> new IllegalArgumentException(format);
            case 7,  10 -> new IllegalStateException(format);
        };
    }
    
    public enum EnrichedProjectionKind
    {
        IN, 
        OUT, 
        INV, 
        STAR;
        
        @NotNull
        public static EnrichedProjectionKind fromVariance(@NotNull final Variance variance) {
            if (variance == null) {
                $$$reportNull$$$0(0);
            }
            switch (variance) {
                case INVARIANT: {
                    final EnrichedProjectionKind inv = EnrichedProjectionKind.INV;
                    if (inv == null) {
                        $$$reportNull$$$0(1);
                    }
                    return inv;
                }
                case IN_VARIANCE: {
                    final EnrichedProjectionKind in = EnrichedProjectionKind.IN;
                    if (in == null) {
                        $$$reportNull$$$0(2);
                    }
                    return in;
                }
                case OUT_VARIANCE: {
                    final EnrichedProjectionKind out = EnrichedProjectionKind.OUT;
                    if (out == null) {
                        $$$reportNull$$$0(3);
                    }
                    return out;
                }
                default: {
                    throw new IllegalStateException("Unknown variance");
                }
            }
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            final Object[] array = new Object[switch (n) {
                default -> 3;
                case 1,  2,  3 -> 2;
            }];
            switch (n) {
                default: {
                    array[0] = "variance";
                    break;
                }
                case 1:
                case 2:
                case 3: {
                    array[0] = "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckingProcedure$EnrichedProjectionKind";
                    break;
                }
            }
            switch (n) {
                default: {
                    array[1] = "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckingProcedure$EnrichedProjectionKind";
                    break;
                }
                case 1:
                case 2:
                case 3: {
                    array[1] = "fromVariance";
                    break;
                }
            }
            switch (n) {
                default: {
                    array[2] = "fromVariance";
                    break;
                }
                case 1:
                case 2:
                case 3: {
                    break;
                }
            }
            final String format = String.format(switch (n) {
                default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                case 1,  2,  3 -> "@NotNull method %s.%s must not return null";
            }, array);
            throw switch (n) {
                default -> new IllegalArgumentException(format);
                case 1,  2,  3 -> new IllegalStateException(format);
            };
        }
    }
}
