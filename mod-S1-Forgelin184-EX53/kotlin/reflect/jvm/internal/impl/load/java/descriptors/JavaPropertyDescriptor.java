// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.TypeEnhancementKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstUtil;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertySetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyGetterDescriptorImpl;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.Pair;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl;

public class JavaPropertyDescriptor extends PropertyDescriptorImpl implements JavaCallableMemberDescriptor
{
    private final boolean isStaticFinal;
    @Nullable
    private final Pair<CallableDescriptor.UserDataKey<?>, ?> singleUserData;
    
    protected JavaPropertyDescriptor(@NotNull final DeclarationDescriptor containingDeclaration, @NotNull final Annotations annotations, @NotNull final Modality modality, @NotNull final Visibility visibility, final boolean isVar, @NotNull final Name name, @NotNull final SourceElement source, @Nullable final PropertyDescriptor original, @NotNull final CallableMemberDescriptor.Kind kind, final boolean isStaticFinal, @Nullable final Pair<CallableDescriptor.UserDataKey<?>, ?> singleUserData) {
        if (containingDeclaration == null) {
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
        if (name == null) {
            $$$reportNull$$$0(4);
        }
        if (source == null) {
            $$$reportNull$$$0(5);
        }
        if (kind == null) {
            $$$reportNull$$$0(6);
        }
        super(containingDeclaration, original, annotations, modality, visibility, isVar, name, kind, source, false, false, false, false, false, false);
        this.isStaticFinal = isStaticFinal;
        this.singleUserData = singleUserData;
    }
    
    @NotNull
    public static JavaPropertyDescriptor create(@NotNull final DeclarationDescriptor containingDeclaration, @NotNull final Annotations annotations, @NotNull final Modality modality, @NotNull final Visibility visibility, final boolean isVar, @NotNull final Name name, @NotNull final SourceElement source, final boolean isStaticFinal) {
        if (containingDeclaration == null) {
            $$$reportNull$$$0(7);
        }
        if (annotations == null) {
            $$$reportNull$$$0(8);
        }
        if (modality == null) {
            $$$reportNull$$$0(9);
        }
        if (visibility == null) {
            $$$reportNull$$$0(10);
        }
        if (name == null) {
            $$$reportNull$$$0(11);
        }
        if (source == null) {
            $$$reportNull$$$0(12);
        }
        return new JavaPropertyDescriptor(containingDeclaration, annotations, modality, visibility, isVar, name, source, null, CallableMemberDescriptor.Kind.DECLARATION, isStaticFinal, null);
    }
    
    @NotNull
    @Override
    protected PropertyDescriptorImpl createSubstitutedCopy(@NotNull final DeclarationDescriptor newOwner, @NotNull final Modality newModality, @NotNull final Visibility newVisibility, @Nullable final PropertyDescriptor original, @NotNull final CallableMemberDescriptor.Kind kind, @NotNull final Name newName) {
        if (newOwner == null) {
            $$$reportNull$$$0(13);
        }
        if (newModality == null) {
            $$$reportNull$$$0(14);
        }
        if (newVisibility == null) {
            $$$reportNull$$$0(15);
        }
        if (kind == null) {
            $$$reportNull$$$0(16);
        }
        if (newName == null) {
            $$$reportNull$$$0(17);
        }
        return new JavaPropertyDescriptor(newOwner, this.getAnnotations(), newModality, newVisibility, this.isVar(), newName, SourceElement.NO_SOURCE, original, kind, this.isStaticFinal, this.singleUserData);
    }
    
    @Override
    public boolean hasSynthesizedParameterNames() {
        return false;
    }
    
    @NotNull
    @Override
    public JavaCallableMemberDescriptor enhance(@Nullable final KotlinType enhancedReceiverType, @NotNull final List<ValueParameterData> enhancedValueParametersData, @NotNull final KotlinType enhancedReturnType, @Nullable final Pair<CallableDescriptor.UserDataKey<?>, ?> additionalUserData) {
        if (enhancedValueParametersData == null) {
            $$$reportNull$$$0(18);
        }
        if (enhancedReturnType == null) {
            $$$reportNull$$$0(19);
        }
        final PropertyDescriptor enhancedOriginal = (this.getOriginal() == this) ? null : this.getOriginal();
        final JavaPropertyDescriptor enhanced = new JavaPropertyDescriptor(this.getContainingDeclaration(), this.getAnnotations(), this.getModality(), this.getVisibility(), this.isVar(), this.getName(), this.getSource(), enhancedOriginal, this.getKind(), this.isStaticFinal, additionalUserData);
        PropertyGetterDescriptorImpl newGetter = null;
        final PropertyGetterDescriptorImpl getter = this.getGetter();
        if (getter != null) {
            newGetter = new PropertyGetterDescriptorImpl(enhanced, getter.getAnnotations(), getter.getModality(), getter.getVisibility(), getter.isDefault(), getter.isExternal(), getter.isInline(), this.getKind(), (enhancedOriginal == null) ? null : enhancedOriginal.getGetter(), getter.getSource());
            newGetter.setInitialSignatureDescriptor(getter.getInitialSignatureDescriptor());
            newGetter.initialize(enhancedReturnType);
        }
        PropertySetterDescriptorImpl newSetter = null;
        final PropertySetterDescriptor setter = this.getSetter();
        if (setter != null) {
            newSetter = new PropertySetterDescriptorImpl(enhanced, setter.getAnnotations(), setter.getModality(), setter.getVisibility(), setter.isDefault(), setter.isExternal(), setter.isInline(), this.getKind(), (enhancedOriginal == null) ? null : enhancedOriginal.getSetter(), setter.getSource());
            newSetter.setInitialSignatureDescriptor(newSetter.getInitialSignatureDescriptor());
            newSetter.initialize(setter.getValueParameters().get(0));
        }
        enhanced.initialize(newGetter, newSetter, this.getBackingField(), this.getDelegateField());
        enhanced.setSetterProjectedOut(this.isSetterProjectedOut());
        if (this.compileTimeInitializer != null) {
            enhanced.setCompileTimeInitializer(this.compileTimeInitializer);
        }
        enhanced.setOverriddenDescriptors(this.getOverriddenDescriptors());
        final ReceiverParameterDescriptor enhancedReceiver = (enhancedReceiverType == null) ? null : DescriptorFactory.createExtensionReceiverParameterForCallable(this, enhancedReceiverType, Annotations.Companion.getEMPTY());
        enhanced.setType(enhancedReturnType, this.getTypeParameters(), this.getDispatchReceiverParameter(), enhancedReceiver);
        final JavaPropertyDescriptor javaPropertyDescriptor = enhanced;
        if (javaPropertyDescriptor == null) {
            $$$reportNull$$$0(20);
        }
        return javaPropertyDescriptor;
    }
    
    @Override
    public boolean isConst() {
        final KotlinType type = this.getType();
        return this.isStaticFinal && ConstUtil.canBeUsedForConstVal(type) && (!TypeEnhancementKt.hasEnhancedNullability(type) || KotlinBuiltIns.isString(type));
    }
    
    @Nullable
    @Override
    public <V> V getUserData(final CallableDescriptor.UserDataKey<V> key) {
        if (this.singleUserData != null && this.singleUserData.getFirst().equals(key)) {
            return (V)this.singleUserData.getSecond();
        }
        return null;
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] array = new Object[switch (n) {
            default -> 3;
            case 20 -> 2;
        }];
        switch (n) {
            default: {
                array[0] = "containingDeclaration";
                break;
            }
            case 1:
            case 8: {
                array[0] = "annotations";
                break;
            }
            case 2:
            case 9: {
                array[0] = "modality";
                break;
            }
            case 3:
            case 10: {
                array[0] = "visibility";
                break;
            }
            case 4:
            case 11: {
                array[0] = "name";
                break;
            }
            case 5:
            case 12: {
                array[0] = "source";
                break;
            }
            case 6:
            case 16: {
                array[0] = "kind";
                break;
            }
            case 13: {
                array[0] = "newOwner";
                break;
            }
            case 14: {
                array[0] = "newModality";
                break;
            }
            case 15: {
                array[0] = "newVisibility";
                break;
            }
            case 17: {
                array[0] = "newName";
                break;
            }
            case 18: {
                array[0] = "enhancedValueParametersData";
                break;
            }
            case 19: {
                array[0] = "enhancedReturnType";
                break;
            }
            case 20: {
                array[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
                break;
            }
        }
        switch (n) {
            default: {
                array[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
                break;
            }
            case 20: {
                array[1] = "enhance";
                break;
            }
        }
        switch (n) {
            default: {
                array[2] = "<init>";
                break;
            }
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12: {
                array[2] = "create";
                break;
            }
            case 13:
            case 14:
            case 15:
            case 16:
            case 17: {
                array[2] = "createSubstitutedCopy";
                break;
            }
            case 18:
            case 19: {
                array[2] = "enhance";
                break;
            }
            case 20: {
                break;
            }
        }
        final String format = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 20 -> "@NotNull method %s.%s must not return null";
        }, array);
        throw switch (n) {
            default -> new IllegalArgumentException(format);
            case 20 -> new IllegalStateException(format);
        };
    }
}
