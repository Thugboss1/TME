// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal;

import kotlin.reflect.jvm.internal.structure.ReflectClassUtilKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.lang.reflect.Method;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005" }, d2 = { "signature", "", "Ljava/lang/reflect/Method;", "getSignature", "(Ljava/lang/reflect/Method;)Ljava/lang/String;", "kotlin-reflection" })
public final class RuntimeTypeMapperKt
{
    private static final String getSignature(@NotNull final Method $this$signature) {
        final StringBuilder append = new StringBuilder().append($this$signature.getName());
        final Class<?>[] parameterTypes = $this$signature.getParameterTypes();
        Intrinsics.checkExpressionValueIsNotNull(parameterTypes, "parameterTypes");
        final StringBuilder append2 = append.append(ArraysKt___ArraysKt.joinToString$default(parameterTypes, "", "(", ")", 0, null, (Function1)RuntimeTypeMapperKt$signature.RuntimeTypeMapperKt$signature$1.INSTANCE, 24, null));
        final Class<?> returnType = $this$signature.getReturnType();
        Intrinsics.checkExpressionValueIsNotNull(returnType, "returnType");
        return append2.append(ReflectClassUtilKt.getDesc(returnType)).toString();
    }
}
