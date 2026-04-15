// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.deprecation;

import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;

public final class DeprecationKt
{
    @NotNull
    private static final CallableDescriptor.UserDataKey<Object> DEPRECATED_FUNCTION_KEY;
    
    @NotNull
    public static final CallableDescriptor.UserDataKey<Object> getDEPRECATED_FUNCTION_KEY() {
        return DeprecationKt.DEPRECATED_FUNCTION_KEY;
    }
    
    static {
        DEPRECATED_FUNCTION_KEY = (CallableDescriptor.UserDataKey)new DeprecationKt$DEPRECATED_FUNCTION_KEY.DeprecationKt$DEPRECATED_FUNCTION_KEY$1();
    }
}
