// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers;

import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public abstract class AbstractReceiverValue implements ReceiverValue
{
    protected final KotlinType receiverType;
    private final ReceiverValue original;
    
    public AbstractReceiverValue(@NotNull final KotlinType receiverType, @Nullable final ReceiverValue original) {
        if (receiverType == null) {
            $$$reportNull$$$0(0);
        }
        this.receiverType = receiverType;
        this.original = ((original != null) ? original : this);
    }
    
    @NotNull
    @Override
    public KotlinType getType() {
        final KotlinType receiverType = this.receiverType;
        if (receiverType == null) {
            $$$reportNull$$$0(1);
        }
        return receiverType;
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] array = new Object[switch (n) {
            default -> 3;
            case 1,  2 -> 2;
        }];
        switch (n) {
            default: {
                array[0] = "receiverType";
                break;
            }
            case 1:
            case 2: {
                array[0] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue";
                break;
            }
        }
        switch (n) {
            default: {
                array[1] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue";
                break;
            }
            case 1: {
                array[1] = "getType";
                break;
            }
            case 2: {
                array[1] = "getOriginal";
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
