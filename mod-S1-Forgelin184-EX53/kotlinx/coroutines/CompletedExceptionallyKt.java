// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ResultKt;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000\u0010\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\"\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u0000\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0004\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0005" }, d2 = { "toState", "", "T", "Lkotlin/Result;", "(Ljava/lang/Object;)Ljava/lang/Object;", "kotlinx-coroutines-core" })
public final class CompletedExceptionallyKt
{
    @Nullable
    public static final <T> Object toState(@NotNull final Object $this$toState) {
        Object o;
        if (Result.isSuccess-impl($this$toState)) {
            ResultKt.throwOnFailure($this$toState);
            o = $this$toState;
        }
        else {
            final CompletedExceptionally completedExceptionally;
            o = completedExceptionally;
            final Throwable exceptionOrNull-impl = Result.exceptionOrNull-impl($this$toState);
            if (exceptionOrNull-impl == null) {
                Intrinsics.throwNpe();
            }
            completedExceptionally = new CompletedExceptionally(exceptionOrNull-impl, false, 2, null);
        }
        return o;
    }
}
