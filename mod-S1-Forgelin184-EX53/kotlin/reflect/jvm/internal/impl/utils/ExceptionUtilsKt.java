// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.utils;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class ExceptionUtilsKt
{
    @NotNull
    public static final RuntimeException rethrow(@NotNull final Throwable e) {
        Intrinsics.checkParameterIsNotNull(e, "e");
        throw e;
    }
    
    public static final boolean isProcessCanceledException(@NotNull final Throwable $this$isProcessCanceledException) {
        Intrinsics.checkParameterIsNotNull($this$isProcessCanceledException, "$this$isProcessCanceledException");
        Class superclass;
        for (Class klass = $this$isProcessCanceledException.getClass(); !Intrinsics.areEqual(klass.getCanonicalName(), "com.intellij.openapi.progress.ProcessCanceledException"); klass = superclass) {
            superclass = klass.getSuperclass();
            if (superclass == null) {
                return false;
            }
        }
        return true;
    }
}
