// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve;

import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ReceiverParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ExtensionReceiver;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import java.util.Collections;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.SimpleFunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassConstructorDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyGetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertySetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;

public class DescriptorFactory
{
    @NotNull
    public static PropertySetterDescriptorImpl createDefaultSetter(@NotNull final PropertyDescriptor propertyDescriptor, @NotNull final Annotations annotations, @NotNull final Annotations parameterAnnotations) {
        if (propertyDescriptor == null) {
            $$$reportNull$$$0(0);
        }
        if (annotations == null) {
            $$$reportNull$$$0(1);
        }
        if (parameterAnnotations == null) {
            $$$reportNull$$$0(2);
        }
        return createSetter(propertyDescriptor, annotations, parameterAnnotations, true, false, false, propertyDescriptor.getSource());
    }
    
    @NotNull
    public static PropertySetterDescriptorImpl createSetter(@NotNull final PropertyDescriptor propertyDescriptor, @NotNull final Annotations annotations, @NotNull final Annotations parameterAnnotations, final boolean isDefault, final boolean isExternal, final boolean isInline, @NotNull final SourceElement sourceElement) {
        if (propertyDescriptor == null) {
            $$$reportNull$$$0(3);
        }
        if (annotations == null) {
            $$$reportNull$$$0(4);
        }
        if (parameterAnnotations == null) {
            $$$reportNull$$$0(5);
        }
        if (sourceElement == null) {
            $$$reportNull$$$0(6);
        }
        return createSetter(propertyDescriptor, annotations, parameterAnnotations, isDefault, isExternal, isInline, propertyDescriptor.getVisibility(), sourceElement);
    }
    
    @NotNull
    public static PropertySetterDescriptorImpl createSetter(@NotNull final PropertyDescriptor propertyDescriptor, @NotNull final Annotations annotations, @NotNull final Annotations parameterAnnotations, final boolean isDefault, final boolean isExternal, final boolean isInline, @NotNull final Visibility visibility, @NotNull final SourceElement sourceElement) {
        if (propertyDescriptor == null) {
            $$$reportNull$$$0(7);
        }
        if (annotations == null) {
            $$$reportNull$$$0(8);
        }
        if (parameterAnnotations == null) {
            $$$reportNull$$$0(9);
        }
        if (visibility == null) {
            $$$reportNull$$$0(10);
        }
        if (sourceElement == null) {
            $$$reportNull$$$0(11);
        }
        final PropertySetterDescriptorImpl setterDescriptor = new PropertySetterDescriptorImpl(propertyDescriptor, annotations, propertyDescriptor.getModality(), visibility, isDefault, isExternal, isInline, CallableMemberDescriptor.Kind.DECLARATION, null, sourceElement);
        final ValueParameterDescriptorImpl parameter = PropertySetterDescriptorImpl.createSetterParameter(setterDescriptor, propertyDescriptor.getType(), parameterAnnotations);
        setterDescriptor.initialize(parameter);
        final PropertySetterDescriptorImpl propertySetterDescriptorImpl = setterDescriptor;
        if (propertySetterDescriptorImpl == null) {
            $$$reportNull$$$0(12);
        }
        return propertySetterDescriptorImpl;
    }
    
    @NotNull
    public static PropertyGetterDescriptorImpl createDefaultGetter(@NotNull final PropertyDescriptor propertyDescriptor, @NotNull final Annotations annotations) {
        if (propertyDescriptor == null) {
            $$$reportNull$$$0(13);
        }
        if (annotations == null) {
            $$$reportNull$$$0(14);
        }
        return createGetter(propertyDescriptor, annotations, true, false, false);
    }
    
    @NotNull
    public static PropertyGetterDescriptorImpl createGetter(@NotNull final PropertyDescriptor propertyDescriptor, @NotNull final Annotations annotations, final boolean isDefault, final boolean isExternal, final boolean isInline) {
        if (propertyDescriptor == null) {
            $$$reportNull$$$0(15);
        }
        if (annotations == null) {
            $$$reportNull$$$0(16);
        }
        return createGetter(propertyDescriptor, annotations, isDefault, isExternal, isInline, propertyDescriptor.getSource());
    }
    
    @NotNull
    public static PropertyGetterDescriptorImpl createGetter(@NotNull final PropertyDescriptor propertyDescriptor, @NotNull final Annotations annotations, final boolean isDefault, final boolean isExternal, final boolean isInline, @NotNull final SourceElement sourceElement) {
        if (propertyDescriptor == null) {
            $$$reportNull$$$0(17);
        }
        if (annotations == null) {
            $$$reportNull$$$0(18);
        }
        if (sourceElement == null) {
            $$$reportNull$$$0(19);
        }
        return new PropertyGetterDescriptorImpl(propertyDescriptor, annotations, propertyDescriptor.getModality(), propertyDescriptor.getVisibility(), isDefault, isExternal, isInline, CallableMemberDescriptor.Kind.DECLARATION, null, sourceElement);
    }
    
    @NotNull
    public static ClassConstructorDescriptorImpl createPrimaryConstructorForObject(@NotNull final ClassDescriptor containingClass, @NotNull final SourceElement source) {
        if (containingClass == null) {
            $$$reportNull$$$0(20);
        }
        if (source == null) {
            $$$reportNull$$$0(21);
        }
        return new DefaultClassConstructorDescriptor(containingClass, source);
    }
    
    @NotNull
    public static SimpleFunctionDescriptor createEnumValuesMethod(@NotNull final ClassDescriptor enumClass) {
        if (enumClass == null) {
            $$$reportNull$$$0(22);
        }
        final SimpleFunctionDescriptorImpl values = SimpleFunctionDescriptorImpl.create(enumClass, Annotations.Companion.getEMPTY(), DescriptorUtils.ENUM_VALUES, CallableMemberDescriptor.Kind.SYNTHESIZED, enumClass.getSource());
        final SimpleFunctionDescriptorImpl initialize = values.initialize(null, null, Collections.emptyList(), Collections.emptyList(), DescriptorUtilsKt.getBuiltIns(enumClass).getArrayType(Variance.INVARIANT, enumClass.getDefaultType()), Modality.FINAL, Visibilities.PUBLIC);
        if (initialize == null) {
            $$$reportNull$$$0(23);
        }
        return initialize;
    }
    
    @NotNull
    public static SimpleFunctionDescriptor createEnumValueOfMethod(@NotNull final ClassDescriptor enumClass) {
        if (enumClass == null) {
            $$$reportNull$$$0(24);
        }
        final SimpleFunctionDescriptorImpl valueOf = SimpleFunctionDescriptorImpl.create(enumClass, Annotations.Companion.getEMPTY(), DescriptorUtils.ENUM_VALUE_OF, CallableMemberDescriptor.Kind.SYNTHESIZED, enumClass.getSource());
        final ValueParameterDescriptor parameterDescriptor = new ValueParameterDescriptorImpl(valueOf, null, 0, Annotations.Companion.getEMPTY(), Name.identifier("value"), DescriptorUtilsKt.getBuiltIns(enumClass).getStringType(), false, false, false, null, enumClass.getSource());
        final SimpleFunctionDescriptorImpl initialize = valueOf.initialize(null, null, Collections.emptyList(), Collections.singletonList(parameterDescriptor), enumClass.getDefaultType(), Modality.FINAL, Visibilities.PUBLIC);
        if (initialize == null) {
            $$$reportNull$$$0(25);
        }
        return initialize;
    }
    
    public static boolean isEnumValuesMethod(@NotNull final FunctionDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(26);
        }
        return descriptor.getName().equals(DescriptorUtils.ENUM_VALUES) && isEnumSpecialMethod(descriptor);
    }
    
    public static boolean isEnumValueOfMethod(@NotNull final FunctionDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(27);
        }
        return descriptor.getName().equals(DescriptorUtils.ENUM_VALUE_OF) && isEnumSpecialMethod(descriptor);
    }
    
    private static boolean isEnumSpecialMethod(@NotNull final FunctionDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(28);
        }
        return descriptor.getKind() == CallableMemberDescriptor.Kind.SYNTHESIZED && DescriptorUtils.isEnumClass(descriptor.getContainingDeclaration());
    }
    
    @Nullable
    public static ReceiverParameterDescriptor createExtensionReceiverParameterForCallable(@NotNull final CallableDescriptor owner, @Nullable final KotlinType receiverParameterType, @NotNull final Annotations annotations) {
        if (owner == null) {
            $$$reportNull$$$0(29);
        }
        if (annotations == null) {
            $$$reportNull$$$0(30);
        }
        return (receiverParameterType == null) ? null : new ReceiverParameterDescriptorImpl(owner, new ExtensionReceiver(owner, receiverParameterType, null), annotations);
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] array = new Object[switch (n) {
            default -> 3;
            case 12,  23,  25 -> 2;
        }];
        switch (n) {
            default: {
                array[0] = "propertyDescriptor";
                break;
            }
            case 1:
            case 4:
            case 8:
            case 14:
            case 16:
            case 18:
            case 30: {
                array[0] = "annotations";
                break;
            }
            case 2:
            case 5:
            case 9: {
                array[0] = "parameterAnnotations";
                break;
            }
            case 6:
            case 11:
            case 19: {
                array[0] = "sourceElement";
                break;
            }
            case 10: {
                array[0] = "visibility";
                break;
            }
            case 12:
            case 23:
            case 25: {
                array[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
                break;
            }
            case 20: {
                array[0] = "containingClass";
                break;
            }
            case 21: {
                array[0] = "source";
                break;
            }
            case 22:
            case 24: {
                array[0] = "enumClass";
                break;
            }
            case 26:
            case 27:
            case 28: {
                array[0] = "descriptor";
                break;
            }
            case 29: {
                array[0] = "owner";
                break;
            }
        }
        switch (n) {
            default: {
                array[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
                break;
            }
            case 12: {
                array[1] = "createSetter";
                break;
            }
            case 23: {
                array[1] = "createEnumValuesMethod";
                break;
            }
            case 25: {
                array[1] = "createEnumValueOfMethod";
                break;
            }
        }
        switch (n) {
            default: {
                array[2] = "createDefaultSetter";
                break;
            }
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11: {
                array[2] = "createSetter";
                break;
            }
            case 12:
            case 23:
            case 25: {
                break;
            }
            case 13:
            case 14: {
                array[2] = "createDefaultGetter";
                break;
            }
            case 15:
            case 16:
            case 17:
            case 18:
            case 19: {
                array[2] = "createGetter";
                break;
            }
            case 20:
            case 21: {
                array[2] = "createPrimaryConstructorForObject";
                break;
            }
            case 22: {
                array[2] = "createEnumValuesMethod";
                break;
            }
            case 24: {
                array[2] = "createEnumValueOfMethod";
                break;
            }
            case 26: {
                array[2] = "isEnumValuesMethod";
                break;
            }
            case 27: {
                array[2] = "isEnumValueOfMethod";
                break;
            }
            case 28: {
                array[2] = "isEnumSpecialMethod";
                break;
            }
            case 29:
            case 30: {
                array[2] = "createExtensionReceiverParameterForCallable";
                break;
            }
        }
        final String format = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 12,  23,  25 -> "@NotNull method %s.%s must not return null";
        }, array);
        throw switch (n) {
            default -> new IllegalArgumentException(format);
            case 12,  23,  25 -> new IllegalStateException(format);
        };
    }
    
    private static class DefaultClassConstructorDescriptor extends ClassConstructorDescriptorImpl
    {
        public DefaultClassConstructorDescriptor(@NotNull final ClassDescriptor containingClass, @NotNull final SourceElement source) {
            if (containingClass == null) {
                $$$reportNull$$$0(0);
            }
            if (source == null) {
                $$$reportNull$$$0(1);
            }
            super(containingClass, null, Annotations.Companion.getEMPTY(), true, CallableMemberDescriptor.Kind.DECLARATION, source);
            this.initialize(Collections.emptyList(), DescriptorUtils.getDefaultConstructorVisibility(containingClass));
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            final String s = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            final Object[] array = new Object[3];
            switch (n) {
                default: {
                    array[0] = "containingClass";
                    break;
                }
                case 1: {
                    array[0] = "source";
                    break;
                }
            }
            array[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory$DefaultClassConstructorDescriptor";
            array[2] = "<init>";
            throw new IllegalArgumentException(String.format(s, array));
        }
    }
}
