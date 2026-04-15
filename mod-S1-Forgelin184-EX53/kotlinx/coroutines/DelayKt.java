// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines;

import kotlin.coroutines.ContinuationInterceptor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.Nullable;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import org.jetbrains.annotations.NotNull;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u001a\u0019\u0010\u0000\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086@\u00f8\u0001\u0000¢\u0006\u0002\u0010\b\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\t" }, d2 = { "delay", "Lkotlinx/coroutines/Delay;", "Lkotlin/coroutines/CoroutineContext;", "getDelay", "(Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/Delay;", "", "timeMillis", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core" })
public final class DelayKt
{
    @Nullable
    public static final Object delay(final long timeMillis, @NotNull final Continuation<? super Unit> $completion) {
        if (timeMillis <= 0L) {
            return Unit.INSTANCE;
        }
        final int $i$f$suspendCancellableCoroutine = 0;
        final Continuation uCont$iv = $completion;
        final int n = 0;
        final CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted((Continuation<? super T>)uCont$iv), 1);
        final CancellableContinuation cont = cancellable$iv;
        final int n2 = 0;
        getDelay(cont.getContext()).scheduleResumeAfterDelay(timeMillis, cont);
        final Object result = cancellable$iv.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended($completion);
        }
        return result;
    }
    
    @NotNull
    public static final Delay getDelay(@NotNull final CoroutineContext $this$delay) {
        Intrinsics.checkParameterIsNotNull($this$delay, "$this$delay");
        Object value;
        if (!((value = $this$delay.get((CoroutineContext.Key<CoroutineContext.Element>)ContinuationInterceptor.Key)) instanceof Delay)) {
            value = null;
        }
        Delay defaultDelay;
        if ((defaultDelay = (Delay)value) == null) {
            defaultDelay = DefaultExecutorKt.getDefaultDelay();
        }
        return defaultDelay;
    }
}
