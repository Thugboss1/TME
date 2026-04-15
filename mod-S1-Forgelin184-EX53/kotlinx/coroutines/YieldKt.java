// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import org.jetbrains.annotations.NotNull;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0011\u0010\u0000\u001a\u00020\u0001H\u0086@\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0002\u001a\f\u0010\u0003\u001a\u00020\u0001*\u00020\u0004H\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0005" }, d2 = { "yield", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkCompletion", "Lkotlin/coroutines/CoroutineContext;", "kotlinx-coroutines-core" })
public final class YieldKt
{
    @Nullable
    public static final Object yield(@NotNull final Continuation<? super Unit> $completion) {
        final Continuation uCont = $completion;
        final int n = 0;
        final CoroutineContext context = uCont.getContext();
        checkCompletion(context);
        Continuation<Object> intercepted;
        if (!((intercepted = IntrinsicsKt__IntrinsicsJvmKt.intercepted(uCont)) instanceof DispatchedContinuation)) {
            intercepted = null;
        }
        final DispatchedContinuation dispatchedContinuation = (DispatchedContinuation)intercepted;
        Object o2;
        Object o;
        if (dispatchedContinuation != null) {
            final DispatchedContinuation cont = dispatchedContinuation;
            if (!cont.dispatcher.isDispatchNeeded(context)) {
                o = (o2 = (DispatchedKt.yieldUndispatched(cont) ? IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() : Unit.INSTANCE));
            }
            else {
                cont.dispatchYield$kotlinx_coroutines_core(Unit.INSTANCE);
                o = (o2 = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED());
            }
        }
        else {
            o = (o2 = Unit.INSTANCE);
        }
        if (o2 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended($completion);
        }
        return o;
    }
    
    public static final void checkCompletion(@NotNull final CoroutineContext $this$checkCompletion) {
        Intrinsics.checkParameterIsNotNull($this$checkCompletion, "$this$checkCompletion");
        final Job job = $this$checkCompletion.get((CoroutineContext.Key<Job>)Job.Key);
        if (job != null && !job.isActive()) {
            throw job.getCancellationException();
        }
    }
}
