// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public final class ReflectionTypesKt
{
    @NotNull
    private static final FqName KOTLIN_REFLECT_FQ_NAME;
    @NotNull
    private static final String K_PROPERTY_PREFIX = "KProperty";
    @NotNull
    private static final String K_MUTABLE_PROPERTY_PREFIX = "KMutableProperty";
    @NotNull
    private static final String K_FUNCTION_PREFIX = "KFunction";
    @NotNull
    private static final String K_SUSPEND_FUNCTION_PREFIX = "KSuspendFunction";
    @NotNull
    private static final List<String> PREFIXES;
    
    @NotNull
    public static final FqName getKOTLIN_REFLECT_FQ_NAME() {
        return ReflectionTypesKt.KOTLIN_REFLECT_FQ_NAME;
    }
    
    static {
        KOTLIN_REFLECT_FQ_NAME = new FqName("kotlin.reflect");
        PREFIXES = CollectionsKt__CollectionsKt.listOf(new String[] { ReflectionTypesKt.K_PROPERTY_PREFIX, ReflectionTypesKt.K_MUTABLE_PROPERTY_PREFIX, ReflectionTypesKt.K_FUNCTION_PREFIX, ReflectionTypesKt.K_SUSPEND_FUNCTION_PREFIX });
    }
}
