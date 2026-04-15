// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.types.checker.NewTypeVariableConstructor;
import java.util.HashSet;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import java.util.Collection;
import java.util.Iterator;
import java.util.ArrayList;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;

public class TypeUtils
{
    public static final SimpleType DONT_CARE;
    public static final SimpleType CANT_INFER_FUNCTION_PARAM_TYPE;
    @NotNull
    public static final SimpleType NO_EXPECTED_TYPE;
    public static final SimpleType UNIT_EXPECTED_TYPE;
    
    public static boolean noExpectedType(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(0);
        }
        return type == TypeUtils.NO_EXPECTED_TYPE || type == TypeUtils.UNIT_EXPECTED_TYPE;
    }
    
    public static boolean isDontCarePlaceholder(@Nullable final KotlinType type) {
        return type != null && type.getConstructor() == TypeUtils.DONT_CARE.getConstructor();
    }
    
    @NotNull
    public static KotlinType makeNullable(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(1);
        }
        return makeNullableAsSpecified(type, true);
    }
    
    @NotNull
    public static KotlinType makeNotNullable(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(2);
        }
        return makeNullableAsSpecified(type, false);
    }
    
    @NotNull
    public static KotlinType makeNullableAsSpecified(@NotNull final KotlinType type, final boolean nullable) {
        if (type == null) {
            $$$reportNull$$$0(3);
        }
        final UnwrappedType nullableAsSpecified = type.unwrap().makeNullableAsSpecified(nullable);
        if (nullableAsSpecified == null) {
            $$$reportNull$$$0(4);
        }
        return nullableAsSpecified;
    }
    
    @NotNull
    public static KotlinType makeNullableIfNeeded(@NotNull final KotlinType type, final boolean nullable) {
        if (type == null) {
            $$$reportNull$$$0(8);
        }
        if (nullable) {
            return makeNullable(type);
        }
        if (type == null) {
            $$$reportNull$$$0(9);
        }
        return type;
    }
    
    @NotNull
    public static SimpleType makeUnsubstitutedType(final ClassifierDescriptor classifierDescriptor, final MemberScope unsubstitutedMemberScope) {
        if (ErrorUtils.isError(classifierDescriptor)) {
            final SimpleType errorType = ErrorUtils.createErrorType("Unsubstituted type for " + classifierDescriptor);
            if (errorType == null) {
                $$$reportNull$$$0(11);
            }
            return errorType;
        }
        final TypeConstructor typeConstructor = classifierDescriptor.getTypeConstructor();
        final List<TypeProjection> arguments = getDefaultTypeProjections(typeConstructor.getParameters());
        final SimpleType simpleTypeWithNonTrivialMemberScope = KotlinTypeFactory.simpleTypeWithNonTrivialMemberScope(Annotations.Companion.getEMPTY(), typeConstructor, arguments, false, unsubstitutedMemberScope);
        if (simpleTypeWithNonTrivialMemberScope == null) {
            $$$reportNull$$$0(12);
        }
        return simpleTypeWithNonTrivialMemberScope;
    }
    
    @NotNull
    public static List<TypeProjection> getDefaultTypeProjections(@NotNull final List<TypeParameterDescriptor> parameters) {
        if (parameters == null) {
            $$$reportNull$$$0(13);
        }
        final List<TypeProjection> result = new ArrayList<TypeProjection>(parameters.size());
        for (final TypeParameterDescriptor parameterDescriptor : parameters) {
            result.add(new TypeProjectionImpl(parameterDescriptor.getDefaultType()));
        }
        final List<Object> list = (List<Object>)CollectionsKt___CollectionsKt.toList((Iterable<? extends TypeProjection>)result);
        if (list == null) {
            $$$reportNull$$$0(14);
        }
        return (List<TypeProjection>)list;
    }
    
    @NotNull
    public static List<KotlinType> getImmediateSupertypes(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(15);
        }
        final TypeSubstitutor substitutor = TypeSubstitutor.create(type);
        final Collection<KotlinType> originalSupertypes = type.getConstructor().getSupertypes();
        final List<KotlinType> result = new ArrayList<KotlinType>(originalSupertypes.size());
        for (final KotlinType supertype : originalSupertypes) {
            final KotlinType substitutedType = createSubstitutedSupertype(type, supertype, substitutor);
            if (substitutedType != null) {
                result.add(substitutedType);
            }
        }
        final List<KotlinType> list = result;
        if (list == null) {
            $$$reportNull$$$0(16);
        }
        return list;
    }
    
    @Nullable
    public static KotlinType createSubstitutedSupertype(@NotNull final KotlinType subType, @NotNull final KotlinType superType, @NotNull final TypeSubstitutor substitutor) {
        if (subType == null) {
            $$$reportNull$$$0(17);
        }
        if (superType == null) {
            $$$reportNull$$$0(18);
        }
        if (substitutor == null) {
            $$$reportNull$$$0(19);
        }
        final KotlinType substitutedType = substitutor.substitute(superType, Variance.INVARIANT);
        if (substitutedType != null) {
            return makeNullableIfNeeded(substitutedType, subType.isMarkedNullable());
        }
        return null;
    }
    
    public static boolean isNullableType(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(24);
        }
        if (type.isMarkedNullable()) {
            return true;
        }
        if (FlexibleTypesKt.isFlexible(type) && isNullableType(FlexibleTypesKt.asFlexibleType(type).getUpperBound())) {
            return true;
        }
        if (isTypeParameter(type)) {
            return hasNullableSuperType(type);
        }
        final TypeConstructor constructor = type.getConstructor();
        if (constructor instanceof IntersectionTypeConstructor) {
            for (final KotlinType supertype : constructor.getSupertypes()) {
                if (isNullableType(supertype)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public static boolean acceptsNullable(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(25);
        }
        return type.isMarkedNullable() || (FlexibleTypesKt.isFlexible(type) && acceptsNullable(FlexibleTypesKt.asFlexibleType(type).getUpperBound()));
    }
    
    public static boolean hasNullableSuperType(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(26);
        }
        if (type.getConstructor().getDeclarationDescriptor() instanceof ClassDescriptor) {
            return false;
        }
        for (final KotlinType supertype : getImmediateSupertypes(type)) {
            if (isNullableType(supertype)) {
                return true;
            }
        }
        return false;
    }
    
    @Nullable
    public static ClassDescriptor getClassDescriptor(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(27);
        }
        final DeclarationDescriptor declarationDescriptor = type.getConstructor().getDeclarationDescriptor();
        if (declarationDescriptor instanceof ClassDescriptor) {
            return (ClassDescriptor)declarationDescriptor;
        }
        return null;
    }
    
    public static boolean contains(@Nullable final KotlinType type, @NotNull final Function1<UnwrappedType, Boolean> isSpecialType) {
        if (isSpecialType == null) {
            $$$reportNull$$$0(40);
        }
        return contains(type, isSpecialType, new HashSet<KotlinType>());
    }
    
    private static boolean contains(@Nullable final KotlinType type, @NotNull final Function1<UnwrappedType, Boolean> isSpecialType, final HashSet<KotlinType> visited) {
        if (isSpecialType == null) {
            $$$reportNull$$$0(41);
        }
        if (type == null) {
            return false;
        }
        if (visited.contains(type)) {
            return false;
        }
        visited.add(type);
        final UnwrappedType unwrappedType = type.unwrap();
        if (isSpecialType.invoke(unwrappedType)) {
            return true;
        }
        final FlexibleType flexibleType = (unwrappedType instanceof FlexibleType) ? ((FlexibleType)unwrappedType) : null;
        if (flexibleType != null && (contains(flexibleType.getLowerBound(), isSpecialType, visited) || contains(flexibleType.getUpperBound(), isSpecialType, visited))) {
            return true;
        }
        if (unwrappedType instanceof DefinitelyNotNullType && contains(((DefinitelyNotNullType)unwrappedType).getOriginal(), isSpecialType, visited)) {
            return true;
        }
        final TypeConstructor typeConstructor = type.getConstructor();
        if (typeConstructor instanceof IntersectionTypeConstructor) {
            final IntersectionTypeConstructor intersectionTypeConstructor = (IntersectionTypeConstructor)typeConstructor;
            for (final KotlinType supertype : intersectionTypeConstructor.getSupertypes()) {
                if (contains(supertype, isSpecialType, visited)) {
                    return true;
                }
            }
            return false;
        }
        for (final TypeProjection projection : type.getArguments()) {
            if (!projection.isStarProjection() && contains(projection.getType(), isSpecialType, visited)) {
                return true;
            }
        }
        return false;
    }
    
    @NotNull
    public static TypeProjection makeStarProjection(@NotNull final TypeParameterDescriptor parameterDescriptor) {
        if (parameterDescriptor == null) {
            $$$reportNull$$$0(42);
        }
        return new StarProjectionImpl(parameterDescriptor);
    }
    
    public static boolean isTypeParameter(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(56);
        }
        return getTypeParameterDescriptorOrNull(type) != null || type.getConstructor() instanceof NewTypeVariableConstructor;
    }
    
    @Nullable
    public static TypeParameterDescriptor getTypeParameterDescriptorOrNull(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(59);
        }
        if (type.getConstructor().getDeclarationDescriptor() instanceof TypeParameterDescriptor) {
            return (TypeParameterDescriptor)type.getConstructor().getDeclarationDescriptor();
        }
        return null;
    }
    
    static {
        DONT_CARE = ErrorUtils.createErrorTypeWithCustomDebugName("DONT_CARE");
        CANT_INFER_FUNCTION_PARAM_TYPE = ErrorUtils.createErrorType("Cannot be inferred");
        NO_EXPECTED_TYPE = new SpecialType("NO_EXPECTED_TYPE");
        UNIT_EXPECTED_TYPE = new SpecialType("UNIT_EXPECTED_TYPE");
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] array = new Object[switch (n) {
            default -> 3;
            case 4,  6,  7,  9,  11,  12,  14,  16,  23,  
                 32,  44,  49,  52,  53,  54,  55 -> 2;
        }];
        switch (n) {
            default: {
                array[0] = "type";
                break;
            }
            case 4:
            case 6:
            case 7:
            case 9:
            case 11:
            case 12:
            case 14:
            case 16:
            case 23:
            case 32:
            case 44:
            case 49:
            case 52:
            case 53:
            case 54:
            case 55: {
                array[0] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils";
                break;
            }
            case 13: {
                array[0] = "parameters";
                break;
            }
            case 17: {
                array[0] = "subType";
                break;
            }
            case 18: {
                array[0] = "superType";
                break;
            }
            case 19: {
                array[0] = "substitutor";
                break;
            }
            case 21: {
                array[0] = "result";
                break;
            }
            case 28:
            case 30: {
                array[0] = "clazz";
                break;
            }
            case 29: {
                array[0] = "typeArguments";
                break;
            }
            case 31: {
                array[0] = "projections";
                break;
            }
            case 33: {
                array[0] = "a";
                break;
            }
            case 34: {
                array[0] = "b";
                break;
            }
            case 36: {
                array[0] = "typeParameters";
                break;
            }
            case 38: {
                array[0] = "typeParameterConstructors";
                break;
            }
            case 39: {
                array[0] = "specialType";
                break;
            }
            case 40:
            case 41: {
                array[0] = "isSpecialType";
                break;
            }
            case 42: {
                array[0] = "parameterDescriptor";
                break;
            }
            case 43:
            case 47: {
                array[0] = "numberValueTypeConstructor";
                break;
            }
            case 45:
            case 46: {
                array[0] = "supertypes";
                break;
            }
            case 48:
            case 51: {
                array[0] = "expectedType";
                break;
            }
            case 50: {
                array[0] = "literalTypeConstructor";
                break;
            }
        }
        switch (n) {
            default: {
                array[1] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils";
                break;
            }
            case 4: {
                array[1] = "makeNullableAsSpecified";
                break;
            }
            case 6:
            case 7:
            case 9: {
                array[1] = "makeNullableIfNeeded";
                break;
            }
            case 11:
            case 12: {
                array[1] = "makeUnsubstitutedType";
                break;
            }
            case 14: {
                array[1] = "getDefaultTypeProjections";
                break;
            }
            case 16: {
                array[1] = "getImmediateSupertypes";
                break;
            }
            case 23: {
                array[1] = "getAllSupertypes";
                break;
            }
            case 32: {
                array[1] = "substituteProjectionsForParameters";
                break;
            }
            case 44: {
                array[1] = "getDefaultPrimitiveNumberType";
                break;
            }
            case 49:
            case 52:
            case 53:
            case 54:
            case 55: {
                array[1] = "getPrimitiveNumberType";
                break;
            }
        }
        switch (n) {
            default: {
                array[2] = "noExpectedType";
                break;
            }
            case 1: {
                array[2] = "makeNullable";
                break;
            }
            case 2: {
                array[2] = "makeNotNullable";
                break;
            }
            case 3: {
                array[2] = "makeNullableAsSpecified";
                break;
            }
            case 4:
            case 6:
            case 7:
            case 9:
            case 11:
            case 12:
            case 14:
            case 16:
            case 23:
            case 32:
            case 44:
            case 49:
            case 52:
            case 53:
            case 54:
            case 55: {
                break;
            }
            case 5:
            case 8: {
                array[2] = "makeNullableIfNeeded";
                break;
            }
            case 10: {
                array[2] = "canHaveSubtypes";
                break;
            }
            case 13: {
                array[2] = "getDefaultTypeProjections";
                break;
            }
            case 15: {
                array[2] = "getImmediateSupertypes";
                break;
            }
            case 17:
            case 18:
            case 19: {
                array[2] = "createSubstitutedSupertype";
                break;
            }
            case 20:
            case 21: {
                array[2] = "collectAllSupertypes";
                break;
            }
            case 22: {
                array[2] = "getAllSupertypes";
                break;
            }
            case 24: {
                array[2] = "isNullableType";
                break;
            }
            case 25: {
                array[2] = "acceptsNullable";
                break;
            }
            case 26: {
                array[2] = "hasNullableSuperType";
                break;
            }
            case 27: {
                array[2] = "getClassDescriptor";
                break;
            }
            case 28:
            case 29: {
                array[2] = "substituteParameters";
                break;
            }
            case 30:
            case 31: {
                array[2] = "substituteProjectionsForParameters";
                break;
            }
            case 33:
            case 34: {
                array[2] = "equalTypes";
                break;
            }
            case 35:
            case 36: {
                array[2] = "dependsOnTypeParameters";
                break;
            }
            case 37:
            case 38: {
                array[2] = "dependsOnTypeConstructors";
                break;
            }
            case 39:
            case 40:
            case 41: {
                array[2] = "contains";
                break;
            }
            case 42: {
                array[2] = "makeStarProjection";
                break;
            }
            case 43:
            case 45: {
                array[2] = "getDefaultPrimitiveNumberType";
                break;
            }
            case 46: {
                array[2] = "findByFqName";
                break;
            }
            case 47:
            case 48:
            case 50:
            case 51: {
                array[2] = "getPrimitiveNumberType";
                break;
            }
            case 56: {
                array[2] = "isTypeParameter";
                break;
            }
            case 57: {
                array[2] = "isReifiedTypeParameter";
                break;
            }
            case 58: {
                array[2] = "isNonReifiedTypeParameter";
                break;
            }
            case 59: {
                array[2] = "getTypeParameterDescriptorOrNull";
                break;
            }
        }
        final String format = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 4,  6,  7,  9,  11,  12,  14,  16,  23,  
                 32,  44,  49,  52,  53,  54,  55 -> "@NotNull method %s.%s must not return null";
        }, array);
        throw switch (n) {
            default -> new IllegalArgumentException(format);
            case 4,  6,  7,  9,  11,  12,  14,  16,  23,  
                 32,  44,  49,  52,  53,  54,  55 -> new IllegalStateException(format);
        };
    }
    
    public static class SpecialType extends DelegatingSimpleType
    {
        private final String name;
        
        public SpecialType(final String name) {
            this.name = name;
        }
        
        @NotNull
        @Override
        protected SimpleType getDelegate() {
            throw new IllegalStateException(this.name);
        }
        
        @NotNull
        @Override
        public SimpleType replaceAnnotations(@NotNull final Annotations newAnnotations) {
            if (newAnnotations == null) {
                $$$reportNull$$$0(0);
            }
            throw new IllegalStateException(this.name);
        }
        
        @NotNull
        @Override
        public SimpleType makeNullableAsSpecified(final boolean newNullability) {
            throw new IllegalStateException(this.name);
        }
        
        @NotNull
        @Override
        public String toString() {
            final String name = this.name;
            if (name == null) {
                $$$reportNull$$$0(1);
            }
            return name;
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            final Object[] array = new Object[switch (n) {
                default -> 3;
                case 1 -> 2;
            }];
            switch (n) {
                default: {
                    array[0] = "newAnnotations";
                    break;
                }
                case 1: {
                    array[0] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType";
                    break;
                }
            }
            switch (n) {
                default: {
                    array[1] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType";
                    break;
                }
                case 1: {
                    array[1] = "toString";
                    break;
                }
            }
            switch (n) {
                default: {
                    array[2] = "replaceAnnotations";
                    break;
                }
                case 1: {
                    break;
                }
            }
            final String format = String.format(switch (n) {
                default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                case 1 -> "@NotNull method %s.%s must not return null";
            }, array);
            throw switch (n) {
                default -> new IllegalArgumentException(format);
                case 1 -> new IllegalStateException(format);
            };
        }
    }
}
