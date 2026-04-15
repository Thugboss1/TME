// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;

public class ReceiverParameterDescriptorImpl extends AbstractReceiverParameterDescriptor
{
    private final DeclarationDescriptor containingDeclaration;
    private final ReceiverValue value;
    
    public ReceiverParameterDescriptorImpl(@NotNull final DeclarationDescriptor containingDeclaration, @NotNull final ReceiverValue value, @NotNull final Annotations annotations) {
        if (containingDeclaration == null) {
            $$$reportNull$$$0(0);
        }
        if (value == null) {
            $$$reportNull$$$0(1);
        }
        if (annotations == null) {
            $$$reportNull$$$0(2);
        }
        super(annotations);
        this.containingDeclaration = containingDeclaration;
        this.value = value;
    }
    
    @NotNull
    @Override
    public ReceiverValue getValue() {
        final ReceiverValue value = this.value;
        if (value == null) {
            $$$reportNull$$$0(3);
        }
        return value;
    }
    
    @NotNull
    @Override
    public DeclarationDescriptor getContainingDeclaration() {
        final DeclarationDescriptor containingDeclaration = this.containingDeclaration;
        if (containingDeclaration == null) {
            $$$reportNull$$$0(4);
        }
        return containingDeclaration;
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] array = new Object[switch (n) {
            default -> 3;
            case 3,  4 -> 2;
        }];
        switch (n) {
            default: {
                array[0] = "containingDeclaration";
                break;
            }
            case 1: {
                array[0] = "value";
                break;
            }
            case 2: {
                array[0] = "annotations";
                break;
            }
            case 3:
            case 4: {
                array[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
                break;
            }
            case 5: {
                array[0] = "newOwner";
                break;
            }
        }
        switch (n) {
            default: {
                array[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
                break;
            }
            case 3: {
                array[1] = "getValue";
                break;
            }
            case 4: {
                array[1] = "getContainingDeclaration";
                break;
            }
        }
        switch (n) {
            default: {
                array[2] = "<init>";
                break;
            }
            case 3:
            case 4: {
                break;
            }
            case 5: {
                array[2] = "copy";
                break;
            }
        }
        final String format = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 3,  4 -> "@NotNull method %s.%s must not return null";
        }, array);
        throw switch (n) {
            default -> new IllegalArgumentException(format);
            case 3,  4 -> new IllegalStateException(format);
        };
    }
}
