// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers;

import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public class TransientReceiver extends AbstractReceiverValue
{
    public TransientReceiver(@NotNull final KotlinType type) {
        if (type == null) {
            $$$reportNull$$$0(0);
        }
        this(type, null);
    }
    
    private TransientReceiver(@NotNull final KotlinType type, @Nullable final ReceiverValue original) {
        if (type == null) {
            $$$reportNull$$$0(1);
        }
        super(type, original);
    }
    
    @Override
    public String toString() {
        return "{Transient} : " + this.getType();
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final String s = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        final Object[] array = new Object[3];
        switch (n) {
            default: {
                array[0] = "type";
                break;
            }
            case 2: {
                array[0] = "newType";
                break;
            }
        }
        array[1] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/TransientReceiver";
        switch (n) {
            default: {
                array[2] = "<init>";
                break;
            }
            case 2: {
                array[2] = "replaceType";
                break;
            }
        }
        throw new IllegalArgumentException(String.format(s, array));
    }
}
