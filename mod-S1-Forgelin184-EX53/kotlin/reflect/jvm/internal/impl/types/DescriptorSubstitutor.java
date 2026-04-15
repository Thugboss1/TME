// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import java.util.Iterator;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.TypeParameterDescriptorImpl;
import java.util.HashMap;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.List;

public class DescriptorSubstitutor
{
    @NotNull
    public static TypeSubstitutor substituteTypeParameters(@NotNull final List<TypeParameterDescriptor> typeParameters, @NotNull final TypeSubstitution originalSubstitution, @NotNull final DeclarationDescriptor newContainingDeclaration, @NotNull final List<TypeParameterDescriptor> result) {
        if (typeParameters == null) {
            $$$reportNull$$$0(0);
        }
        if (originalSubstitution == null) {
            $$$reportNull$$$0(1);
        }
        if (newContainingDeclaration == null) {
            $$$reportNull$$$0(2);
        }
        if (result == null) {
            $$$reportNull$$$0(3);
        }
        final TypeSubstitutor substitutor = substituteTypeParameters(typeParameters, originalSubstitution, newContainingDeclaration, result, null);
        if (substitutor == null) {
            throw new AssertionError((Object)"Substitution failed");
        }
        final TypeSubstitutor typeSubstitutor = substitutor;
        if (typeSubstitutor == null) {
            $$$reportNull$$$0(4);
        }
        return typeSubstitutor;
    }
    
    @Nullable
    public static TypeSubstitutor substituteTypeParameters(@NotNull final List<TypeParameterDescriptor> typeParameters, @NotNull final TypeSubstitution originalSubstitution, @NotNull final DeclarationDescriptor newContainingDeclaration, @NotNull final List<TypeParameterDescriptor> result, @Nullable final boolean[] wereChanges) {
        if (typeParameters == null) {
            $$$reportNull$$$0(5);
        }
        if (originalSubstitution == null) {
            $$$reportNull$$$0(6);
        }
        if (newContainingDeclaration == null) {
            $$$reportNull$$$0(7);
        }
        if (result == null) {
            $$$reportNull$$$0(8);
        }
        final Map<TypeConstructor, TypeProjection> mutableSubstitution = new HashMap<TypeConstructor, TypeProjection>();
        final Map<TypeParameterDescriptor, TypeParameterDescriptorImpl> substitutedMap = new HashMap<TypeParameterDescriptor, TypeParameterDescriptorImpl>();
        int index = 0;
        for (final TypeParameterDescriptor descriptor : typeParameters) {
            final TypeParameterDescriptorImpl substituted = TypeParameterDescriptorImpl.createForFurtherModification(newContainingDeclaration, descriptor.getAnnotations(), descriptor.isReified(), descriptor.getVariance(), descriptor.getName(), index++, SourceElement.NO_SOURCE);
            mutableSubstitution.put(descriptor.getTypeConstructor(), new TypeProjectionImpl(substituted.getDefaultType()));
            substitutedMap.put(descriptor, substituted);
            result.add(substituted);
        }
        final TypeSubstitutor substitutor = TypeSubstitutor.createChainedSubstitutor(originalSubstitution, TypeConstructorSubstitution.createByConstructorsMap(mutableSubstitution));
        for (final TypeParameterDescriptor descriptor2 : typeParameters) {
            final TypeParameterDescriptorImpl substituted2 = substitutedMap.get(descriptor2);
            for (final KotlinType upperBound : descriptor2.getUpperBounds()) {
                final KotlinType substitutedBound = substitutor.substitute(upperBound, Variance.IN_VARIANCE);
                if (substitutedBound == null) {
                    return null;
                }
                if (substitutedBound != upperBound && wereChanges != null) {
                    wereChanges[0] = true;
                }
                substituted2.addUpperBound(substitutedBound);
            }
            substituted2.setInitialized();
        }
        return substitutor;
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] array = new Object[switch (n) {
            default -> 3;
            case 4 -> 2;
        }];
        switch (n) {
            default: {
                array[0] = "typeParameters";
                break;
            }
            case 1:
            case 6: {
                array[0] = "originalSubstitution";
                break;
            }
            case 2:
            case 7: {
                array[0] = "newContainingDeclaration";
                break;
            }
            case 3:
            case 8: {
                array[0] = "result";
                break;
            }
            case 4: {
                array[0] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
                break;
            }
        }
        switch (n) {
            default: {
                array[1] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
                break;
            }
            case 4: {
                array[1] = "substituteTypeParameters";
                break;
            }
        }
        switch (n) {
            default: {
                array[2] = "substituteTypeParameters";
                break;
            }
            case 4: {
                break;
            }
        }
        final String format = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 4 -> "@NotNull method %s.%s must not return null";
        }, array);
        throw switch (n) {
            default -> new IllegalArgumentException(format);
            case 4 -> new IllegalStateException(format);
        };
    }
}
