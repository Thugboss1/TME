// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.internal;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlinx.coroutines.AbstractCoroutine;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0018\u0010\u0000\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0003\u001a\u00020\u0001H\u0000¨\u0006\u0004" }, d2 = { "tryRecover", "", "Lkotlinx/coroutines/AbstractCoroutine;", "exception", "kotlinx-coroutines-core" })
public final class ScopesKt
{
    @NotNull
    public static final Throwable tryRecover(@NotNull final AbstractCoroutine<?> $this$tryRecover, @NotNull final Throwable exception) {
        Intrinsics.checkParameterIsNotNull($this$tryRecover, "$this$tryRecover");
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        ScopeCoroutine scopeCoroutine = (ScopeCoroutine)$this$tryRecover;
        if (!($this$tryRecover instanceof ScopeCoroutine)) {
            scopeCoroutine = null;
        }
        final ScopeCoroutine scopeCoroutine2 = scopeCoroutine;
        if (scopeCoroutine2 != null) {
            final Object uCont = scopeCoroutine2.uCont;
            if (uCont != null) {
                final Continuation cont = (Continuation)uCont;
                return StackTraceRecoveryKt.recoverStackTrace(exception, cont);
            }
        }
        return exception;
    }
}
