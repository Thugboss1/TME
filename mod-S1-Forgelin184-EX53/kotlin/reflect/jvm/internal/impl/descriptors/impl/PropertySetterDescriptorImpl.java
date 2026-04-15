// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyAccessorDescriptor;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;

public class PropertySetterDescriptorImpl extends PropertyAccessorDescriptorImpl implements PropertySetterDescriptor
{
    private ValueParameterDescriptor parameter;
    @NotNull
    private final PropertySetterDescriptor original;
    
    public PropertySetterDescriptorImpl(@NotNull final PropertyDescriptor correspondingProperty, @NotNull final Annotations annotations, @NotNull final Modality modality, @NotNull final Visibility visibility, final boolean isDefault, final boolean isExternal, final boolean isInline, @NotNull final CallableMemberDescriptor.Kind kind, @Nullable final PropertySetterDescriptor original, @NotNull final SourceElement source) {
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
        super(modality, visibility, correspondingProperty, annotations, Name.special("<set-" + correspondingProperty.getName() + ">"), isDefault, isExternal, isInline, kind, source);
        this.original = ((original != null) ? original : this);
    }
    
    public void initialize(@NotNull final ValueParameterDescriptor parameter) {
        if (parameter == null) {
            $$$reportNull$$$0(6);
        }
        assert this.parameter == null;
        this.parameter = parameter;
    }
    
    public static ValueParameterDescriptorImpl createSetterParameter(@NotNull final PropertySetterDescriptor setterDescriptor, @NotNull final KotlinType type, @NotNull final Annotations annotations) {
        if (setterDescriptor == null) {
            $$$reportNull$$$0(7);
        }
        if (type == null) {
            $$$reportNull$$$0(8);
        }
        if (annotations == null) {
            $$$reportNull$$$0(9);
        }
        return new ValueParameterDescriptorImpl(setterDescriptor, null, 0, annotations, Name.special("<set-?>"), type, false, false, false, null, SourceElement.NO_SOURCE);
    }
    
    @NotNull
    @Override
    public Collection<? extends PropertySetterDescriptor> getOverriddenDescriptors() {
        final Collection<PropertyAccessorDescriptor> overriddenDescriptors = super.getOverriddenDescriptors(false);
        if (overriddenDescriptors == null) {
            $$$reportNull$$$0(10);
        }
        return (Collection<? extends PropertySetterDescriptor>)overriddenDescriptors;
    }
    
    @NotNull
    @Override
    public List<ValueParameterDescriptor> getValueParameters() {
        if (this.parameter == null) {
            throw new IllegalStateException();
        }
        final List<ValueParameterDescriptor> singletonList = Collections.singletonList(this.parameter);
        if (singletonList == null) {
            $$$reportNull$$$0(11);
        }
        return singletonList;
    }
    
    @NotNull
    @Override
    public KotlinType getReturnType() {
        final SimpleType unitType = DescriptorUtilsKt.getBuiltIns(this).getUnitType();
        if (unitType == null) {
            $$$reportNull$$$0(12);
        }
        return unitType;
    }
    
    @Override
    public <R, D> R accept(final DeclarationDescriptorVisitor<R, D> visitor, final D data) {
        return visitor.visitPropertySetterDescriptor(this, data);
    }
    
    @NotNull
    @Override
    public PropertySetterDescriptor getOriginal() {
        final PropertySetterDescriptor original = this.original;
        if (original == null) {
            $$$reportNull$$$0(13);
        }
        return original;
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] array = new Object[switch (n) {
            default -> 3;
            case 10,  11,  12,  13 -> 2;
        }];
        switch (n) {
            default: {
                array[0] = "correspondingProperty";
                break;
            }
            case 1:
            case 9: {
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
            case 6: {
                array[0] = "parameter";
                break;
            }
            case 7: {
                array[0] = "setterDescriptor";
                break;
            }
            case 8: {
                array[0] = "type";
                break;
            }
            case 10:
            case 11:
            case 12:
            case 13: {
                array[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
                break;
            }
        }
        switch (n) {
            default: {
                array[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
                break;
            }
            case 10: {
                array[1] = "getOverriddenDescriptors";
                break;
            }
            case 11: {
                array[1] = "getValueParameters";
                break;
            }
            case 12: {
                array[1] = "getReturnType";
                break;
            }
            case 13: {
                array[1] = "getOriginal";
                break;
            }
        }
        switch (n) {
            default: {
                array[2] = "<init>";
                break;
            }
            case 6: {
                array[2] = "initialize";
                break;
            }
            case 7:
            case 8:
            case 9: {
                array[2] = "createSetterParameter";
                break;
            }
            case 10:
            case 11:
            case 12:
            case 13: {
                break;
            }
        }
        final String format = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 10,  11,  12,  13 -> "@NotNull method %s.%s must not return null";
        }, array);
        throw switch (n) {
            default -> new IllegalArgumentException(format);
            case 10,  11,  12,  13 -> new IllegalStateException(format);
        };
    }
}
