// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.ParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import java.util.Collections;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.TransientReceiver;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;

public abstract class AbstractReceiverParameterDescriptor extends DeclarationDescriptorImpl implements ReceiverParameterDescriptor
{
    private static final Name RECEIVER_PARAMETER_NAME;
    
    public AbstractReceiverParameterDescriptor(@NotNull final Annotations annotations) {
        if (annotations == null) {
            $$$reportNull$$$0(0);
        }
        super(annotations, AbstractReceiverParameterDescriptor.RECEIVER_PARAMETER_NAME);
    }
    
    @Nullable
    @Override
    public ReceiverParameterDescriptor substitute(@NotNull final TypeSubstitutor substitutor) {
        if (substitutor == null) {
            $$$reportNull$$$0(1);
        }
        if (substitutor.isEmpty()) {
            return this;
        }
        KotlinType substitutedType;
        if (this.getContainingDeclaration() instanceof ClassDescriptor) {
            substitutedType = substitutor.substitute(this.getType(), Variance.OUT_VARIANCE);
        }
        else {
            substitutedType = substitutor.substitute(this.getType(), Variance.INVARIANT);
        }
        if (substitutedType == null) {
            return null;
        }
        if (substitutedType == this.getType()) {
            return this;
        }
        return new ReceiverParameterDescriptorImpl(this.getContainingDeclaration(), new TransientReceiver(substitutedType), this.getAnnotations());
    }
    
    @Override
    public <R, D> R accept(final DeclarationDescriptorVisitor<R, D> visitor, final D data) {
        return visitor.visitReceiverParameterDescriptor(this, data);
    }
    
    @Nullable
    @Override
    public ReceiverParameterDescriptor getExtensionReceiverParameter() {
        return null;
    }
    
    @Nullable
    @Override
    public ReceiverParameterDescriptor getDispatchReceiverParameter() {
        return null;
    }
    
    @NotNull
    @Override
    public List<TypeParameterDescriptor> getTypeParameters() {
        final List<Object> emptyList = (List<Object>)Collections.emptyList();
        if (emptyList == null) {
            $$$reportNull$$$0(2);
        }
        return (List<TypeParameterDescriptor>)emptyList;
    }
    
    @Nullable
    @Override
    public KotlinType getReturnType() {
        return this.getType();
    }
    
    @NotNull
    @Override
    public KotlinType getType() {
        final KotlinType type = this.getValue().getType();
        if (type == null) {
            $$$reportNull$$$0(3);
        }
        return type;
    }
    
    @NotNull
    @Override
    public List<ValueParameterDescriptor> getValueParameters() {
        final List<Object> emptyList = (List<Object>)Collections.emptyList();
        if (emptyList == null) {
            $$$reportNull$$$0(4);
        }
        return (List<ValueParameterDescriptor>)emptyList;
    }
    
    @Override
    public boolean hasSynthesizedParameterNames() {
        return false;
    }
    
    @NotNull
    @Override
    public Collection<? extends CallableDescriptor> getOverriddenDescriptors() {
        final Set<Object> emptySet = Collections.emptySet();
        if (emptySet == null) {
            $$$reportNull$$$0(5);
        }
        return (Collection<? extends CallableDescriptor>)emptySet;
    }
    
    @NotNull
    @Override
    public Visibility getVisibility() {
        final Visibility local = Visibilities.LOCAL;
        if (local == null) {
            $$$reportNull$$$0(6);
        }
        return local;
    }
    
    @NotNull
    @Override
    public ParameterDescriptor getOriginal() {
        if (this == null) {
            $$$reportNull$$$0(7);
        }
        return this;
    }
    
    @NotNull
    @Override
    public SourceElement getSource() {
        final SourceElement no_SOURCE = SourceElement.NO_SOURCE;
        if (no_SOURCE == null) {
            $$$reportNull$$$0(8);
        }
        return no_SOURCE;
    }
    
    @Nullable
    @Override
    public <V> V getUserData(final CallableDescriptor.UserDataKey<V> key) {
        return null;
    }
    
    static {
        RECEIVER_PARAMETER_NAME = Name.special("<this>");
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] array = new Object[switch (n) {
            default -> 3;
            case 2,  3,  4,  5,  6,  7,  8 -> 2;
        }];
        switch (n) {
            default: {
                array[0] = "annotations";
                break;
            }
            case 1: {
                array[0] = "substitutor";
                break;
            }
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8: {
                array[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
            }
        }
        switch (n) {
            default: {
                array[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                break;
            }
            case 2: {
                array[1] = "getTypeParameters";
                break;
            }
            case 3: {
                array[1] = "getType";
                break;
            }
            case 4: {
                array[1] = "getValueParameters";
                break;
            }
            case 5: {
                array[1] = "getOverriddenDescriptors";
                break;
            }
            case 6: {
                array[1] = "getVisibility";
                break;
            }
            case 7: {
                array[1] = "getOriginal";
                break;
            }
            case 8: {
                array[1] = "getSource";
                break;
            }
        }
        switch (n) {
            default: {
                array[2] = "<init>";
                break;
            }
            case 1: {
                array[2] = "substitute";
                break;
            }
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8: {
                break;
            }
        }
        final String format = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 2,  3,  4,  5,  6,  7,  8 -> "@NotNull method %s.%s must not return null";
        }, array);
        throw switch (n) {
            default -> new IllegalArgumentException(format);
            case 2,  3,  4,  5,  6,  7,  8 -> new IllegalStateException(format);
        };
    }
}
