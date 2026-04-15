// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource;
import java.util.LinkedHashMap;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;

public class SimpleFunctionDescriptorImpl extends FunctionDescriptorImpl implements SimpleFunctionDescriptor
{
    protected SimpleFunctionDescriptorImpl(@NotNull final DeclarationDescriptor containingDeclaration, @Nullable final SimpleFunctionDescriptor original, @NotNull final Annotations annotations, @NotNull final Name name, @NotNull final CallableMemberDescriptor.Kind kind, @NotNull final SourceElement source) {
        if (containingDeclaration == null) {
            $$$reportNull$$$0(0);
        }
        if (annotations == null) {
            $$$reportNull$$$0(1);
        }
        if (name == null) {
            $$$reportNull$$$0(2);
        }
        if (kind == null) {
            $$$reportNull$$$0(3);
        }
        if (source == null) {
            $$$reportNull$$$0(4);
        }
        super(containingDeclaration, original, annotations, name, kind, source);
    }
    
    @NotNull
    public static SimpleFunctionDescriptorImpl create(@NotNull final DeclarationDescriptor containingDeclaration, @NotNull final Annotations annotations, @NotNull final Name name, @NotNull final CallableMemberDescriptor.Kind kind, @NotNull final SourceElement source) {
        if (containingDeclaration == null) {
            $$$reportNull$$$0(5);
        }
        if (annotations == null) {
            $$$reportNull$$$0(6);
        }
        if (name == null) {
            $$$reportNull$$$0(7);
        }
        if (kind == null) {
            $$$reportNull$$$0(8);
        }
        if (source == null) {
            $$$reportNull$$$0(9);
        }
        return new SimpleFunctionDescriptorImpl(containingDeclaration, null, annotations, name, kind, source);
    }
    
    @NotNull
    @Override
    public SimpleFunctionDescriptorImpl initialize(@Nullable final ReceiverParameterDescriptor extensionReceiverParameter, @Nullable final ReceiverParameterDescriptor dispatchReceiverParameter, @NotNull final List<? extends TypeParameterDescriptor> typeParameters, @NotNull final List<ValueParameterDescriptor> unsubstitutedValueParameters, @Nullable final KotlinType unsubstitutedReturnType, @Nullable final Modality modality, @NotNull final Visibility visibility) {
        if (typeParameters == null) {
            $$$reportNull$$$0(10);
        }
        if (unsubstitutedValueParameters == null) {
            $$$reportNull$$$0(11);
        }
        if (visibility == null) {
            $$$reportNull$$$0(12);
        }
        final SimpleFunctionDescriptorImpl initialize = this.initialize(extensionReceiverParameter, dispatchReceiverParameter, typeParameters, unsubstitutedValueParameters, unsubstitutedReturnType, modality, visibility, null);
        if (initialize == null) {
            $$$reportNull$$$0(13);
        }
        return initialize;
    }
    
    @NotNull
    public SimpleFunctionDescriptorImpl initialize(@Nullable final ReceiverParameterDescriptor extensionReceiverParameter, @Nullable final ReceiverParameterDescriptor dispatchReceiverParameter, @NotNull final List<? extends TypeParameterDescriptor> typeParameters, @NotNull final List<ValueParameterDescriptor> unsubstitutedValueParameters, @Nullable final KotlinType unsubstitutedReturnType, @Nullable final Modality modality, @NotNull final Visibility visibility, @Nullable final Map<? extends CallableDescriptor.UserDataKey<?>, ?> userData) {
        if (typeParameters == null) {
            $$$reportNull$$$0(14);
        }
        if (unsubstitutedValueParameters == null) {
            $$$reportNull$$$0(15);
        }
        if (visibility == null) {
            $$$reportNull$$$0(16);
        }
        super.initialize(extensionReceiverParameter, dispatchReceiverParameter, typeParameters, unsubstitutedValueParameters, unsubstitutedReturnType, modality, visibility);
        if (userData != null && !userData.isEmpty()) {
            this.userDataMap = new LinkedHashMap<CallableDescriptor.UserDataKey<?>, Object>(userData);
        }
        if (this == null) {
            $$$reportNull$$$0(17);
        }
        return this;
    }
    
    @NotNull
    @Override
    public SimpleFunctionDescriptor getOriginal() {
        final SimpleFunctionDescriptor simpleFunctionDescriptor = (SimpleFunctionDescriptor)super.getOriginal();
        if (simpleFunctionDescriptor == null) {
            $$$reportNull$$$0(18);
        }
        return simpleFunctionDescriptor;
    }
    
    @NotNull
    @Override
    protected FunctionDescriptorImpl createSubstitutedCopy(@NotNull final DeclarationDescriptor newOwner, @Nullable final FunctionDescriptor original, @NotNull final CallableMemberDescriptor.Kind kind, @Nullable final Name newName, @NotNull final Annotations annotations, @NotNull final SourceElement source) {
        if (newOwner == null) {
            $$$reportNull$$$0(19);
        }
        if (kind == null) {
            $$$reportNull$$$0(20);
        }
        if (annotations == null) {
            $$$reportNull$$$0(21);
        }
        if (source == null) {
            $$$reportNull$$$0(22);
        }
        return new SimpleFunctionDescriptorImpl(newOwner, (SimpleFunctionDescriptor)original, annotations, (newName != null) ? newName : this.getName(), kind, source);
    }
    
    @NotNull
    @Override
    public SimpleFunctionDescriptor copy(final DeclarationDescriptor newOwner, final Modality modality, final Visibility visibility, final CallableMemberDescriptor.Kind kind, final boolean copyOverrides) {
        final SimpleFunctionDescriptor simpleFunctionDescriptor = (SimpleFunctionDescriptor)super.copy(newOwner, modality, visibility, kind, copyOverrides);
        if (simpleFunctionDescriptor == null) {
            $$$reportNull$$$0(23);
        }
        return simpleFunctionDescriptor;
    }
    
    @NotNull
    @Override
    public FunctionDescriptor.CopyBuilder<? extends SimpleFunctionDescriptor> newCopyBuilder() {
        final FunctionDescriptor.CopyBuilder<? extends FunctionDescriptor> copyBuilder = super.newCopyBuilder();
        if (copyBuilder == null) {
            $$$reportNull$$$0(24);
        }
        return (FunctionDescriptor.CopyBuilder<? extends SimpleFunctionDescriptor>)copyBuilder;
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] array = new Object[switch (n) {
            default -> 3;
            case 13,  17,  18,  23,  24 -> 2;
        }];
        switch (n) {
            default: {
                array[0] = "containingDeclaration";
                break;
            }
            case 1:
            case 6:
            case 21: {
                array[0] = "annotations";
                break;
            }
            case 2:
            case 7: {
                array[0] = "name";
                break;
            }
            case 3:
            case 8:
            case 20: {
                array[0] = "kind";
                break;
            }
            case 4:
            case 9:
            case 22: {
                array[0] = "source";
                break;
            }
            case 10:
            case 14: {
                array[0] = "typeParameters";
                break;
            }
            case 11:
            case 15: {
                array[0] = "unsubstitutedValueParameters";
                break;
            }
            case 12:
            case 16: {
                array[0] = "visibility";
                break;
            }
            case 13:
            case 17:
            case 18:
            case 23:
            case 24: {
                array[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
                break;
            }
            case 19: {
                array[0] = "newOwner";
                break;
            }
        }
        switch (n) {
            default: {
                array[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
                break;
            }
            case 13:
            case 17: {
                array[1] = "initialize";
                break;
            }
            case 18: {
                array[1] = "getOriginal";
                break;
            }
            case 23: {
                array[1] = "copy";
                break;
            }
            case 24: {
                array[1] = "newCopyBuilder";
                break;
            }
        }
        switch (n) {
            default: {
                array[2] = "<init>";
                break;
            }
            case 5:
            case 6:
            case 7:
            case 8:
            case 9: {
                array[2] = "create";
                break;
            }
            case 10:
            case 11:
            case 12:
            case 14:
            case 15:
            case 16: {
                array[2] = "initialize";
                break;
            }
            case 13:
            case 17:
            case 18:
            case 23:
            case 24: {
                break;
            }
            case 19:
            case 20:
            case 21:
            case 22: {
                array[2] = "createSubstitutedCopy";
                break;
            }
        }
        final String format = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 13,  17,  18,  23,  24 -> "@NotNull method %s.%s must not return null";
        }, array);
        throw switch (n) {
            default -> new IllegalArgumentException(format);
            case 13,  17,  18,  23,  24 -> new IllegalStateException(format);
        };
    }
}
