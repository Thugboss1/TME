// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ImplicitClassReceiver;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;

public class LazyClassReceiverParameterDescriptor extends AbstractReceiverParameterDescriptor
{
    private final ClassDescriptor descriptor;
    private final ImplicitClassReceiver receiverValue;
    
    public LazyClassReceiverParameterDescriptor(@NotNull final ClassDescriptor descriptor) {
        if (descriptor == null) {
            $$$reportNull$$$0(0);
        }
        super(Annotations.Companion.getEMPTY());
        this.descriptor = descriptor;
        this.receiverValue = new ImplicitClassReceiver(descriptor, null);
    }
    
    @NotNull
    @Override
    public ReceiverValue getValue() {
        final ImplicitClassReceiver receiverValue = this.receiverValue;
        if (receiverValue == null) {
            $$$reportNull$$$0(1);
        }
        return receiverValue;
    }
    
    @NotNull
    @Override
    public DeclarationDescriptor getContainingDeclaration() {
        final ClassDescriptor descriptor = this.descriptor;
        if (descriptor == null) {
            $$$reportNull$$$0(2);
        }
        return descriptor;
    }
    
    @Override
    public String toString() {
        return "class " + this.descriptor.getName() + "::this";
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] array = new Object[switch (n) {
            default -> 3;
            case 1,  2 -> 2;
        }];
        switch (n) {
            default: {
                array[0] = "descriptor";
                break;
            }
            case 1:
            case 2: {
                array[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
                break;
            }
            case 3: {
                array[0] = "newOwner";
                break;
            }
        }
        switch (n) {
            default: {
                array[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
                break;
            }
            case 1: {
                array[1] = "getValue";
                break;
            }
            case 2: {
                array[1] = "getContainingDeclaration";
                break;
            }
        }
        switch (n) {
            default: {
                array[2] = "<init>";
                break;
            }
            case 1:
            case 2: {
                break;
            }
            case 3: {
                array[2] = "copy";
                break;
            }
        }
        final String format = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 1,  2 -> "@NotNull method %s.%s must not return null";
        }, array);
        throw switch (n) {
            default -> new IllegalArgumentException(format);
            case 1,  2 -> new IllegalStateException(format);
        };
    }
}
