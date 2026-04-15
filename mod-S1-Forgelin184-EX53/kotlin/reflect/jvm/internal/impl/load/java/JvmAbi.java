// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.reflect.jvm.internal.impl.descriptors.FieldDescriptor;
import kotlin.reflect.jvm.internal.impl.builtins.CompanionObjectMapping;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.util.capitalizeDecapitalize.CapitalizeDecapitalizeKt;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public final class JvmAbi
{
    public static final FqName JVM_FIELD_ANNOTATION_FQ_NAME;
    public static final ClassId REFLECTION_FACTORY_IMPL;
    
    public static boolean isGetterName(@NotNull final String name) {
        if (name == null) {
            $$$reportNull$$$0(4);
        }
        return name.startsWith("get") || name.startsWith("is");
    }
    
    public static boolean isSetterName(@NotNull final String name) {
        if (name == null) {
            $$$reportNull$$$0(5);
        }
        return name.startsWith("set");
    }
    
    @NotNull
    public static String getterName(@NotNull final String propertyName) {
        if (propertyName == null) {
            $$$reportNull$$$0(6);
        }
        String s;
        String string;
        if (startsWithIsPrefix(propertyName)) {
            s = propertyName;
            string = propertyName;
        }
        else {
            s = (string = "get" + CapitalizeDecapitalizeKt.capitalizeAsciiOnly(propertyName));
        }
        if (string == null) {
            $$$reportNull$$$0(7);
        }
        return s;
    }
    
    @NotNull
    public static String setterName(@NotNull final String propertyName) {
        if (propertyName == null) {
            $$$reportNull$$$0(8);
        }
        final String string = "set" + (startsWithIsPrefix(propertyName) ? propertyName.substring("is".length()) : CapitalizeDecapitalizeKt.capitalizeAsciiOnly(propertyName));
        if (string == null) {
            $$$reportNull$$$0(9);
        }
        return string;
    }
    
    public static boolean startsWithIsPrefix(final String name) {
        if (!name.startsWith("is")) {
            return false;
        }
        if (name.length() == "is".length()) {
            return false;
        }
        final char c = name.charAt("is".length());
        return 'a' > c || c > 'z';
    }
    
    public static boolean isPropertyWithBackingFieldInOuterClass(@NotNull final PropertyDescriptor propertyDescriptor) {
        if (propertyDescriptor == null) {
            $$$reportNull$$$0(10);
        }
        return propertyDescriptor.getKind() != CallableMemberDescriptor.Kind.FAKE_OVERRIDE && (isClassCompanionObjectWithBackingFieldsInOuter(propertyDescriptor.getContainingDeclaration()) || (DescriptorUtils.isCompanionObject(propertyDescriptor.getContainingDeclaration()) && hasJvmFieldAnnotation(propertyDescriptor)));
    }
    
    public static boolean isClassCompanionObjectWithBackingFieldsInOuter(@NotNull final DeclarationDescriptor companionObject) {
        if (companionObject == null) {
            $$$reportNull$$$0(11);
        }
        return DescriptorUtils.isCompanionObject(companionObject) && DescriptorUtils.isClassOrEnumClass(companionObject.getContainingDeclaration()) && !isMappedIntrinsicCompanionObject((ClassDescriptor)companionObject);
    }
    
    public static boolean isMappedIntrinsicCompanionObject(@NotNull final ClassDescriptor companionObject) {
        if (companionObject == null) {
            $$$reportNull$$$0(12);
        }
        return CompanionObjectMapping.INSTANCE.isMappedIntrinsicCompanionObject(companionObject);
    }
    
    public static boolean hasJvmFieldAnnotation(@NotNull final CallableMemberDescriptor memberDescriptor) {
        if (memberDescriptor == null) {
            $$$reportNull$$$0(13);
        }
        if (memberDescriptor instanceof PropertyDescriptor) {
            final FieldDescriptor field = ((PropertyDescriptor)memberDescriptor).getBackingField();
            if (field != null && field.getAnnotations().hasAnnotation(JvmAbi.JVM_FIELD_ANNOTATION_FQ_NAME)) {
                return true;
            }
        }
        return memberDescriptor.getAnnotations().hasAnnotation(JvmAbi.JVM_FIELD_ANNOTATION_FQ_NAME);
    }
    
    static {
        JVM_FIELD_ANNOTATION_FQ_NAME = new FqName("kotlin.jvm.JvmField");
        REFLECTION_FACTORY_IMPL = ClassId.topLevel(new FqName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl"));
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] array = new Object[switch (n) {
            default -> 3;
            case 1,  3,  7,  9 -> 2;
        }];
        switch (n) {
            default: {
                array[0] = "propertyName";
                break;
            }
            case 1:
            case 3:
            case 7:
            case 9: {
                array[0] = "kotlin/reflect/jvm/internal/impl/load/java/JvmAbi";
                break;
            }
            case 2: {
                array[0] = "typeAliasName";
                break;
            }
            case 4:
            case 5: {
                array[0] = "name";
                break;
            }
            case 10: {
                array[0] = "propertyDescriptor";
                break;
            }
            case 11:
            case 12: {
                array[0] = "companionObject";
                break;
            }
            case 13: {
                array[0] = "memberDescriptor";
                break;
            }
        }
        switch (n) {
            default: {
                array[1] = "kotlin/reflect/jvm/internal/impl/load/java/JvmAbi";
                break;
            }
            case 1: {
                array[1] = "getSyntheticMethodNameForAnnotatedProperty";
                break;
            }
            case 3: {
                array[1] = "getSyntheticMethodNameForAnnotatedTypeAlias";
                break;
            }
            case 7: {
                array[1] = "getterName";
                break;
            }
            case 9: {
                array[1] = "setterName";
                break;
            }
        }
        switch (n) {
            default: {
                array[2] = "getSyntheticMethodNameForAnnotatedProperty";
                break;
            }
            case 1:
            case 3:
            case 7:
            case 9: {
                break;
            }
            case 2: {
                array[2] = "getSyntheticMethodNameForAnnotatedTypeAlias";
                break;
            }
            case 4: {
                array[2] = "isGetterName";
                break;
            }
            case 5: {
                array[2] = "isSetterName";
                break;
            }
            case 6: {
                array[2] = "getterName";
                break;
            }
            case 8: {
                array[2] = "setterName";
                break;
            }
            case 10: {
                array[2] = "isPropertyWithBackingFieldInOuterClass";
                break;
            }
            case 11: {
                array[2] = "isClassCompanionObjectWithBackingFieldsInOuter";
                break;
            }
            case 12: {
                array[2] = "isMappedIntrinsicCompanionObject";
                break;
            }
            case 13: {
                array[2] = "hasJvmFieldAnnotation";
                break;
            }
        }
        final String format = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 1,  3,  7,  9 -> "@NotNull method %s.%s must not return null";
        }, array);
        throw switch (n) {
            default -> new IllegalArgumentException(format);
            case 1,  3,  7,  9 -> new IllegalStateException(format);
        };
    }
}
