// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import java.util.Set;
import java.util.Collections;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;

public class ClassConstructorDescriptorImpl extends FunctionDescriptorImpl implements ClassConstructorDescriptor
{
    protected final boolean isPrimary;
    private static final Name NAME;
    
    protected ClassConstructorDescriptorImpl(@NotNull final ClassDescriptor containingDeclaration, @Nullable final ConstructorDescriptor original, @NotNull final Annotations annotations, final boolean isPrimary, @NotNull final CallableMemberDescriptor.Kind kind, @NotNull final SourceElement source) {
        if (containingDeclaration == null) {
            $$$reportNull$$$0(0);
        }
        if (annotations == null) {
            $$$reportNull$$$0(1);
        }
        if (kind == null) {
            $$$reportNull$$$0(2);
        }
        if (source == null) {
            $$$reportNull$$$0(3);
        }
        super(containingDeclaration, original, annotations, ClassConstructorDescriptorImpl.NAME, kind, source);
        this.isPrimary = isPrimary;
    }
    
    @NotNull
    public static ClassConstructorDescriptorImpl create(@NotNull final ClassDescriptor containingDeclaration, @NotNull final Annotations annotations, final boolean isPrimary, @NotNull final SourceElement source) {
        if (containingDeclaration == null) {
            $$$reportNull$$$0(4);
        }
        if (annotations == null) {
            $$$reportNull$$$0(5);
        }
        if (source == null) {
            $$$reportNull$$$0(6);
        }
        return new ClassConstructorDescriptorImpl(containingDeclaration, null, annotations, isPrimary, CallableMemberDescriptor.Kind.DECLARATION, source);
    }
    
    public ClassConstructorDescriptorImpl initialize(@NotNull final List<ValueParameterDescriptor> unsubstitutedValueParameters, @NotNull final Visibility visibility, @NotNull final List<TypeParameterDescriptor> typeParameterDescriptors) {
        if (unsubstitutedValueParameters == null) {
            $$$reportNull$$$0(10);
        }
        if (visibility == null) {
            $$$reportNull$$$0(11);
        }
        if (typeParameterDescriptors == null) {
            $$$reportNull$$$0(12);
        }
        super.initialize(null, this.calculateDispatchReceiverParameter(), typeParameterDescriptors, unsubstitutedValueParameters, null, Modality.FINAL, visibility);
        return this;
    }
    
    public ClassConstructorDescriptorImpl initialize(@NotNull final List<ValueParameterDescriptor> unsubstitutedValueParameters, @NotNull final Visibility visibility) {
        if (unsubstitutedValueParameters == null) {
            $$$reportNull$$$0(13);
        }
        if (visibility == null) {
            $$$reportNull$$$0(14);
        }
        this.initialize(unsubstitutedValueParameters, visibility, this.getContainingDeclaration().getDeclaredTypeParameters());
        return this;
    }
    
    @Nullable
    public ReceiverParameterDescriptor calculateDispatchReceiverParameter() {
        final ClassDescriptor classDescriptor = this.getContainingDeclaration();
        if (classDescriptor.isInner()) {
            final DeclarationDescriptor classContainer = classDescriptor.getContainingDeclaration();
            if (classContainer instanceof ClassDescriptor) {
                return ((ClassDescriptor)classContainer).getThisAsReceiverParameter();
            }
        }
        return null;
    }
    
    @NotNull
    @Override
    public ClassDescriptor getContainingDeclaration() {
        final ClassDescriptor classDescriptor = (ClassDescriptor)super.getContainingDeclaration();
        if (classDescriptor == null) {
            $$$reportNull$$$0(15);
        }
        return classDescriptor;
    }
    
    @NotNull
    @Override
    public ClassDescriptor getConstructedClass() {
        final ClassDescriptor containingDeclaration = this.getContainingDeclaration();
        if (containingDeclaration == null) {
            $$$reportNull$$$0(16);
        }
        return containingDeclaration;
    }
    
    @NotNull
    @Override
    public ClassConstructorDescriptor getOriginal() {
        final ClassConstructorDescriptor classConstructorDescriptor = (ClassConstructorDescriptor)super.getOriginal();
        if (classConstructorDescriptor == null) {
            $$$reportNull$$$0(17);
        }
        return classConstructorDescriptor;
    }
    
    @Nullable
    @Override
    public ClassConstructorDescriptor substitute(@NotNull final TypeSubstitutor originalSubstitutor) {
        if (originalSubstitutor == null) {
            $$$reportNull$$$0(18);
        }
        return (ClassConstructorDescriptor)super.substitute(originalSubstitutor);
    }
    
    @Override
    public <R, D> R accept(final DeclarationDescriptorVisitor<R, D> visitor, final D data) {
        return visitor.visitConstructorDescriptor(this, data);
    }
    
    @Override
    public boolean isPrimary() {
        return this.isPrimary;
    }
    
    @NotNull
    @Override
    public Collection<? extends FunctionDescriptor> getOverriddenDescriptors() {
        final Set<Object> emptySet = Collections.emptySet();
        if (emptySet == null) {
            $$$reportNull$$$0(19);
        }
        return (Collection<? extends FunctionDescriptor>)emptySet;
    }
    
    @Override
    public void setOverriddenDescriptors(@NotNull final Collection<? extends CallableMemberDescriptor> overriddenDescriptors) {
        if (overriddenDescriptors == null) {
            $$$reportNull$$$0(20);
        }
        assert overriddenDescriptors.isEmpty() : "Constructors cannot override anything";
    }
    
    @NotNull
    @Override
    protected ClassConstructorDescriptorImpl createSubstitutedCopy(@NotNull final DeclarationDescriptor newOwner, @Nullable final FunctionDescriptor original, @NotNull final CallableMemberDescriptor.Kind kind, @Nullable final Name newName, @NotNull final Annotations annotations, @NotNull final SourceElement source) {
        if (newOwner == null) {
            $$$reportNull$$$0(21);
        }
        if (kind == null) {
            $$$reportNull$$$0(22);
        }
        if (annotations == null) {
            $$$reportNull$$$0(23);
        }
        if (source == null) {
            $$$reportNull$$$0(24);
        }
        if (kind != CallableMemberDescriptor.Kind.DECLARATION && kind != CallableMemberDescriptor.Kind.SYNTHESIZED) {
            throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\n" + "newOwner: " + newOwner + "\n" + "kind: " + kind);
        }
        assert newName == null : "Attempt to rename constructor: " + this;
        return new ClassConstructorDescriptorImpl((ClassDescriptor)newOwner, this, annotations, this.isPrimary, CallableMemberDescriptor.Kind.DECLARATION, source);
    }
    
    @NotNull
    @Override
    public ClassConstructorDescriptor copy(final DeclarationDescriptor newOwner, final Modality modality, final Visibility visibility, final CallableMemberDescriptor.Kind kind, final boolean copyOverrides) {
        final ClassConstructorDescriptor classConstructorDescriptor = (ClassConstructorDescriptor)super.copy(newOwner, modality, visibility, kind, copyOverrides);
        if (classConstructorDescriptor == null) {
            $$$reportNull$$$0(25);
        }
        return classConstructorDescriptor;
    }
    
    static {
        NAME = Name.special("<init>");
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] array = new Object[switch (n) {
            default -> 3;
            case 15,  16,  17,  19,  25 -> 2;
        }];
        switch (n) {
            default: {
                array[0] = "containingDeclaration";
                break;
            }
            case 1:
            case 5:
            case 8:
            case 23: {
                array[0] = "annotations";
                break;
            }
            case 2:
            case 22: {
                array[0] = "kind";
                break;
            }
            case 3:
            case 6:
            case 9:
            case 24: {
                array[0] = "source";
                break;
            }
            case 10:
            case 13: {
                array[0] = "unsubstitutedValueParameters";
                break;
            }
            case 11:
            case 14: {
                array[0] = "visibility";
                break;
            }
            case 12: {
                array[0] = "typeParameterDescriptors";
                break;
            }
            case 15:
            case 16:
            case 17:
            case 19:
            case 25: {
                array[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl";
                break;
            }
            case 18: {
                array[0] = "originalSubstitutor";
                break;
            }
            case 20: {
                array[0] = "overriddenDescriptors";
                break;
            }
            case 21: {
                array[0] = "newOwner";
                break;
            }
        }
        switch (n) {
            default: {
                array[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl";
                break;
            }
            case 15: {
                array[1] = "getContainingDeclaration";
                break;
            }
            case 16: {
                array[1] = "getConstructedClass";
                break;
            }
            case 17: {
                array[1] = "getOriginal";
                break;
            }
            case 19: {
                array[1] = "getOverriddenDescriptors";
                break;
            }
            case 25: {
                array[1] = "copy";
                break;
            }
        }
        switch (n) {
            default: {
                array[2] = "<init>";
                break;
            }
            case 4:
            case 5:
            case 6: {
                array[2] = "create";
                break;
            }
            case 7:
            case 8:
            case 9: {
                array[2] = "createSynthesized";
                break;
            }
            case 10:
            case 11:
            case 12:
            case 13:
            case 14: {
                array[2] = "initialize";
                break;
            }
            case 15:
            case 16:
            case 17:
            case 19:
            case 25: {
                break;
            }
            case 18: {
                array[2] = "substitute";
                break;
            }
            case 20: {
                array[2] = "setOverriddenDescriptors";
                break;
            }
            case 21:
            case 22:
            case 23:
            case 24: {
                array[2] = "createSubstitutedCopy";
                break;
            }
        }
        final String format = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 15,  16,  17,  19,  25 -> "@NotNull method %s.%s must not return null";
        }, array);
        throw switch (n) {
            default -> new IllegalArgumentException(format);
            case 15,  16,  17,  19,  25 -> new IllegalStateException(format);
        };
    }
}
