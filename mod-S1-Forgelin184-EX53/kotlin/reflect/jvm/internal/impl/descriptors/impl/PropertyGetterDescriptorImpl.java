// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import java.util.Collections;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyAccessorDescriptor;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;

public class PropertyGetterDescriptorImpl extends PropertyAccessorDescriptorImpl implements PropertyGetterDescriptor
{
    private KotlinType returnType;
    @NotNull
    private final PropertyGetterDescriptor original;
    
    public PropertyGetterDescriptorImpl(@NotNull final PropertyDescriptor correspondingProperty, @NotNull final Annotations annotations, @NotNull final Modality modality, @NotNull final Visibility visibility, final boolean isDefault, final boolean isExternal, final boolean isInline, @NotNull final CallableMemberDescriptor.Kind kind, @Nullable final PropertyGetterDescriptor original, @NotNull final SourceElement source) {
        if (correspondingProperty == null) {
            $$$reportNull$$$0(0);
        }
        if (annotations == null) {
            $$$reportNull$$$0(1);
        }
        if (modality == null) {
            $$$reportNull$$$0(2);
        }
        if (visibility == null) {
            $$$reportNull$$$0(3);
        }
        if (kind == null) {
            $$$reportNull$$$0(4);
        }
        if (source == null) {
            $$$reportNull$$$0(5);
        }
        super(modality, visibility, correspondingProperty, annotations, Name.special("<get-" + correspondingProperty.getName() + ">"), isDefault, isExternal, isInline, kind, source);
        this.original = ((original != null) ? original : this);
    }
    
    public void initialize(final KotlinType returnType) {
        this.returnType = ((returnType == null) ? this.getCorrespondingProperty().getType() : returnType);
    }
    
    @NotNull
    @Override
    public Collection<? extends PropertyGetterDescriptor> getOverriddenDescriptors() {
        final Collection<PropertyAccessorDescriptor> overriddenDescriptors = super.getOverriddenDescriptors(true);
        if (overriddenDescriptors == null) {
            $$$reportNull$$$0(6);
        }
        return (Collection<? extends PropertyGetterDescriptor>)overriddenDescriptors;
    }
    
    @NotNull
    @Override
    public List<ValueParameterDescriptor> getValueParameters() {
        final List<Object> emptyList = (List<Object>)Collections.emptyList();
        if (emptyList == null) {
            $$$reportNull$$$0(7);
        }
        return (List<ValueParameterDescriptor>)emptyList;
    }
    
    @Override
    public KotlinType getReturnType() {
        return this.returnType;
    }
    
    @Override
    public <R, D> R accept(final DeclarationDescriptorVisitor<R, D> visitor, final D data) {
        return visitor.visitPropertyGetterDescriptor(this, data);
    }
    
    @NotNull
    @Override
    public PropertyGetterDescriptor getOriginal() {
        final PropertyGetterDescriptor original = this.original;
        if (original == null) {
            $$$reportNull$$$0(8);
        }
        return original;
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] array = new Object[switch (n) {
            default -> 3;
            case 6,  7,  8 -> 2;
        }];
        switch (n) {
            default: {
                array[0] = "correspondingProperty";
                break;
            }
            case 1: {
                array[0] = "annotations";
                break;
            }
            case 2: {
                array[0] = "modality";
                break;
            }
            case 3: {
                array[0] = "visibility";
                break;
            }
            case 4: {
                array[0] = "kind";
                break;
            }
            case 5: {
                array[0] = "source";
                break;
            }
            case 6:
            case 7:
            case 8: {
                array[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
                break;
            }
        }
        switch (n) {
            default: {
                array[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
                break;
            }
            case 6: {
                array[1] = "getOverriddenDescriptors";
                break;
            }
            case 7: {
                array[1] = "getValueParameters";
                break;
            }
            case 8: {
                array[1] = "getOriginal";
                break;
            }
        }
        switch (n) {
            default: {
                array[2] = "<init>";
                break;
            }
            case 6:
            case 7:
            case 8: {
                break;
            }
        }
        final String format = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 6,  7,  8 -> "@NotNull method %s.%s must not return null";
        }, array);
        throw switch (n) {
            default -> new IllegalArgumentException(format);
            case 6,  7,  8 -> new IllegalStateException(format);
        };
    }
}
