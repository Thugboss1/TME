// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines;

import kotlin.ResultKt;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0007\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\bH\u0000\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0018\u0010\u0005\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004¨\u0006\t" }, d2 = { "classSimpleName", "", "", "getClassSimpleName", "(Ljava/lang/Object;)Ljava/lang/String;", "hexAddress", "getHexAddress", "toDebugString", "Lkotlin/coroutines/Continuation;", "kotlinx-coroutines-core" })
public final class DebugStringsKt
{
    @NotNull
    public static final String getHexAddress(@NotNull final Object $this$hexAddress) {
        Intrinsics.checkParameterIsNotNull($this$hexAddress, "$this$hexAddress");
        final String hexString = Integer.toHexString(System.identityHashCode($this$hexAddress));
        Intrinsics.checkExpressionValueIsNotNull(hexString, "Integer.toHexString(System.identityHashCode(this))");
        return hexString;
    }
    
    @NotNull
    public static final String toDebugString(@NotNull final Continuation<?> $this$toDebugString) {
        Intrinsics.checkParameterIsNotNull($this$toDebugString, "$this$toDebugString");
        String string;
        if ($this$toDebugString instanceof DispatchedContinuation) {
            string = $this$toDebugString.toString();
        }
        else {
            Object o;
            try {
                final Result.Companion companion = Result.Companion;
                final Continuation $this$runCatching = $this$toDebugString;
                final int n = 0;
                o = Result.constructor-impl(new StringBuilder().append($this$runCatching).append('@').append(getHexAddress($this$runCatching)).toString());
            }
            catch (final Throwable exception) {
                final Result.Companion companion2 = Result.Companion;
                o = Result.constructor-impl(ResultKt.createFailure(exception));
            }
            final Object $this = o;
            final Throwable exceptionOrNull-impl = Result.exceptionOrNull-impl($this);
            Object string2;
            if (exceptionOrNull-impl == null) {
                string2 = $this;
            }
            else {
                final Throwable it = exceptionOrNull-impl;
                final int n2 = 0;
                string2 = $this$toDebugString.getClass().getName() + '@' + getHexAddress($this$toDebugString);
            }
            string = (String)string2;
        }
        return string;
    }
    
    @NotNull
    public static final String getClassSimpleName(@NotNull final Object $this$classSimpleName) {
        Intrinsics.checkParameterIsNotNull($this$classSimpleName, "$this$classSimpleName");
        final String simpleName = $this$classSimpleName.getClass().getSimpleName();
        Intrinsics.checkExpressionValueIsNotNull(simpleName, "this::class.java.simpleName");
        return simpleName;
    }
}
