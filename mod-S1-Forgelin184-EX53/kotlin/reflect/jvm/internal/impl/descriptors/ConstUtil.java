// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public final class ConstUtil
{
    public static final ConstUtil INSTANCE;
    
    @JvmStatic
    public static final boolean canBeUsedForConstVal(@NotNull final KotlinType type) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        return ConstUtilKt.canBeUsedForConstVal(type);
    }
    
    private ConstUtil() {
    }
    
    static {
        INSTANCE = new ConstUtil();
    }
}
