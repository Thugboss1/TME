// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import java.util.Collections;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyAccessorDescriptor;

public abstract class PropertyAccessorDescriptorImpl extends DeclarationDescriptorNonRootImpl implements PropertyAccessorDescriptor
{
    private boolean isDefault;
    private final boolean isExternal;
    private final Modality modality;
    private final PropertyDescriptor correspondingProperty;
    private final boolean isInline;
    private final CallableMemberDescriptor.Kind kind;
    private Visibility visibility;
    @Nullable
    private FunctionDescriptor initialSignatureDescriptor;
    
    public PropertyAccessorDescriptorImpl(@NotNull final Modality modality, @NotNull final Visibility visibility, @NotNull final PropertyDescriptor correspondingProperty, @NotNull final Annotations annotations, @NotNull final Name name, final boolean isDefault, final boolean isExternal, final boolean isInline, final CallableMemberDescriptor.Kind kind, @NotNull final SourceElement source) {
        if (modality == null) {
            $$$reportNull$$$0(0);
        }
        if (visibility == null) {
            $$$reportNull$$$0(1);
        }
        if (correspondingProperty == null) {
            $$$reportNull$$$0(2);
        }
        if (annotations == null) {
            $$$reportNull$$$0(3);
        }
        if (name == null) {
            $$$reportNull$$$0(4);
        }
        if (source == null) {
            $$$reportNull$$$0(5);
        }
        super(correspondingProperty.getContainingDeclaration(), annotations, name, source);
        this.initialSignatureDescriptor = null;
        this.modality = modality;
        this.visibility = visibility;
        this.correspondingProperty = correspondingProperty;
        this.isDefault = isDefault;
        this.isExternal = isExternal;
        this.isInline = isInline;
        this.kind = kind;
    }
    
    @Override
    public boolean isDefault() {
        return this.isDefault;
    }
    
    public void setDefault(final boolean aDefault) {
        this.isDefault = aDefault;
    }
    
    @NotNull
    @Override
    public CallableMemberDescriptor.Kind getKind() {
        final CallableMemberDescriptor.Kind kind = this.kind;
        if (kind == null) {
            $$$reportNull$$$0(6);
        }
        return kind;
    }
    
    @Override
    public boolean isOperator() {
        return false;
    }
    
    @Override
    public boolean isInfix() {
        return false;
    }
    
    @Override
    public boolean isExternal() {
        return this.isExternal;
    }
    
    @Override
    public boolean isInline() {
        return this.isInline;
    }
    
    @Override
    public boolean isTailrec() {
        return false;
    }
    
    @Override
    public boolean isSuspend() {
        return false;
    }
    
    @Override
    public boolean isExpect() {
        return false;
    }
    
    @Override
    public boolean isActual() {
        return false;
    }
    
    @NotNull
    @Override
    public FunctionDescriptor substitute(@NotNull final TypeSubstitutor substitutor) {
        if (substitutor == null) {
            $$$reportNull$$$0(7);
        }
        throw new UnsupportedOperationException();
    }
    
    @NotNull
    @Override
    public List<TypeParameterDescriptor> getTypeParameters() {
        final List<Object> emptyList = (List<Object>)Collections.emptyList();
        if (emptyList == null) {
            $$$reportNull$$$0(8);
        }
        return (List<TypeParameterDescriptor>)emptyList;
    }
    
    @Override
    public boolean hasSynthesizedParameterNames() {
        return false;
    }
    
    @NotNull
    @Override
    public Modality getModality() {
        final Modality modality = this.modality;
        if (modality == null) {
            $$$reportNull$$$0(9);
        }
        return modality;
    }
    
    @NotNull
    @Override
    public Visibility getVisibility() {
        final Visibility visibility = this.visibility;
        if (visibility == null) {
            $$$reportNull$$$0(10);
        }
        return visibility;
    }
    
    public void setVisibility(final Visibility visibility) {
        this.visibility = visibility;
    }
    
    @NotNull
    @Override
    public PropertyDescriptor getCorrespondingProperty() {
        final PropertyDescriptor correspondingProperty = this.correspondingProperty;
        if (correspondingProperty == null) {
            $$$reportNull$$$0(12);
        }
        return correspondingProperty;
    }
    
    @Nullable
    @Override
    public ReceiverParameterDescriptor getExtensionReceiverParameter() {
        return this.getCorrespondingProperty().getExtensionReceiverParameter();
    }
    
    @Nullable
    @Override
    public ReceiverParameterDescriptor getDispatchReceiverParameter() {
        return this.getCorrespondingProperty().getDispatchReceiverParameter();
    }
    
    @NotNull
    @Override
    public FunctionDescriptor.CopyBuilder<? extends FunctionDescriptor> newCopyBuilder() {
        throw new UnsupportedOperationException("Accessors must be copied by the corresponding property");
    }
    
    @NotNull
    @Override
    public PropertyAccessorDescriptor copy(final DeclarationDescriptor newOwner, final Modality modality, final Visibility visibility, final CallableMemberDescriptor.Kind kind, final boolean copyOverrides) {
        throw new UnsupportedOperationException("Accessors must be copied by the corresponding property");
    }
    
    @NotNull
    protected Collection<PropertyAccessorDescriptor> getOverriddenDescriptors(final boolean isGetter) {
        final Collection<PropertyAccessorDescriptor> result = new ArrayList<PropertyAccessorDescriptor>(0);
        for (final PropertyDescriptor overriddenProperty : this.getCorrespondingProperty().getOverriddenDescriptors()) {
            final PropertyAccessorDescriptor accessorDescriptor = (PropertyAccessorDescriptor)(isGetter ? overriddenProperty.getGetter() : overriddenProperty.getSetter());
            if (accessorDescriptor != null) {
                result.add(accessorDescriptor);
            }
        }
        final Collection<PropertyAccessorDescriptor> collection = result;
        if (collection == null) {
            $$$reportNull$$$0(13);
        }
        return collection;
    }
    
    @Override
    public void setOverriddenDescriptors(@NotNull final Collection<? extends CallableMemberDescriptor> overriddenDescriptors) {
        if (overriddenDescriptors == null) {
            $$$reportNull$$$0(14);
        }
        assert overriddenDescriptors.isEmpty() : "Overridden accessors should be empty";
    }
    
    @NotNull
    @Override
    public abstract PropertyAccessorDescriptor getOriginal();
    
    @Nullable
    @Override
    public FunctionDescriptor getInitialSignatureDescriptor() {
        return this.initialSignatureDescriptor;
    }
    
    public void setInitialSignatureDescriptor(@Nullable final FunctionDescriptor initialSignatureDescriptor) {
        this.initialSignatureDescriptor = initialSignatureDescriptor;
    }
    
    @Override
    public boolean isHiddenToOvercomeSignatureClash() {
        return false;
    }
    
    @Override
    public boolean isHiddenForResolutionEverywhereBesideSupercalls() {
        return false;
    }
    
    @Nullable
    @Override
    public <V> V getUserData(final CallableDescriptor.UserDataKey<V> key) {
        return null;
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] array = new Object[switch (n) {
            default -> 3;
            case 6,  8,  9,  10,  11,  12,  13 -> 2;
        }];
        switch (n) {
            default: {
                array[0] = "modality";
                break;
            }
            case 1: {
                array[0] = "visibility";
                break;
            }
            case 2: {
                array[0] = "correspondingProperty";
                break;
            }
            case 3: {
                array[0] = "annotations";
                break;
            }
            case 4: {
                array[0] = "name";
                break;
            }
            case 5: {
                array[0] = "source";
                break;
            }
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13: {
                array[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                break;
            }
            case 7: {
                array[0] = "substitutor";
                break;
            }
            case 14: {
                array[0] = "overriddenDescriptors";
                break;
            }
        }
        switch (n) {
            default: {
                array[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyAccessorDescriptorImpl";
                break;
            }
            case 6: {
                array[1] = "getKind";
                break;
            }
            case 8: {
                array[1] = "getTypeParameters";
                break;
            }
            case 9: {
                array[1] = "getModality";
                break;
            }
            case 10: {
                array[1] = "getVisibility";
                break;
            }
            case 11: {
                array[1] = "getCorrespondingVariable";
                break;
            }
            case 12: {
                array[1] = "getCorrespondingProperty";
                break;
            }
            case 13: {
                array[1] = "getOverriddenDescriptors";
                break;
            }
        }
        switch (n) {
            default: {
                array[2] = "<init>";
                break;
            }
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13: {
                break;
            }
            case 7: {
                array[2] = "substitute";
                break;
            }
            case 14: {
                array[2] = "setOverriddenDescriptors";
                break;
            }
        }
        final String format = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 6,  8,  9,  10,  11,  12,  13 -> "@NotNull method %s.%s must not return null";
        }, array);
        throw switch (n) {
            default -> new IllegalArgumentException(format);
            case 6,  8,  9,  10,  11,  12,  13 -> new IllegalStateException(format);
        };
    }
}
