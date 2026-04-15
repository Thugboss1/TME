// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import org.jetbrains.annotations.Nullable;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.intrinsics.UndispatchedKt;
import kotlinx.coroutines.internal.ScopeCoroutine;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.internal.ContextScope;
import kotlin.jvm.internal.Intrinsics;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000F\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000e\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\b\u001a\u0006\u0010\t\u001a\u00020\u0002\u001a@\u0010\n\u001a\u0002H\u000b\"\u0004\b\u0000\u0010\u000b2'\u0010\f\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000b0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\r¢\u0006\u0002\b\u0010H\u0086@\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0011\u001a\u001e\u0010\u0012\u001a\u00020\u0013*\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u001a\u001c\u0010\u0012\u001a\u00020\u0013*\u00020\u00022\u0010\b\u0002\u0010\u0016\u001a\n\u0018\u00010\u0018j\u0004\u0018\u0001`\u0019\u001a\n\u0010\u001a\u001a\u00020\u0013*\u00020\u0002\u001a\u0015\u0010\u001b\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0086\u0002\"\u001b\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\f\u0012\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0000\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001c" }, d2 = { "isActive", "", "Lkotlinx/coroutines/CoroutineScope;", "isActive$annotations", "(Lkotlinx/coroutines/CoroutineScope;)V", "(Lkotlinx/coroutines/CoroutineScope;)Z", "CoroutineScope", "context", "Lkotlin/coroutines/CoroutineContext;", "MainScope", "coroutineScope", "R", "block", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancel", "", "message", "", "cause", "", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "ensureActive", "plus", "kotlinx-coroutines-core" })
public final class CoroutineScopeKt
{
    @NotNull
    public static final CoroutineScope plus(@NotNull final CoroutineScope $this$plus, @NotNull final CoroutineContext context) {
        Intrinsics.checkParameterIsNotNull($this$plus, "$this$plus");
        Intrinsics.checkParameterIsNotNull(context, "context");
        return new ContextScope($this$plus.getCoroutineContext().plus(context));
    }
    
    @NotNull
    public static final CoroutineScope MainScope() {
        return new ContextScope(SupervisorKt.SupervisorJob$default((Job)null, 1, (Object)null).plus(Dispatchers.getMain()));
    }
    
    public static final boolean isActive(@NotNull final CoroutineScope $this$isActive) {
        Intrinsics.checkParameterIsNotNull($this$isActive, "$this$isActive");
        final Job job = $this$isActive.getCoroutineContext().get((CoroutineContext.Key<Job>)Job.Key);
        return job == null || job.isActive();
    }
    
    @Nullable
    public static final <R> Object coroutineScope(@NotNull final Function2<? super CoroutineScope, ? super Continuation<? super R>, ?> block, @NotNull final Continuation<? super R> $completion) {
        final Continuation uCont = $completion;
        final int n = 0;
        final ScopeCoroutine coroutine = new ScopeCoroutine(uCont.getContext(), uCont);
        final Object startUndispatchedOrReturn = UndispatchedKt.startUndispatchedOrReturn((AbstractCoroutine<? super Object>)coroutine, coroutine, (Function2<? super ScopeCoroutine, ? super Continuation<? super Object>, ?>)block);
        if (startUndispatchedOrReturn == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended($completion);
        }
        return startUndispatchedOrReturn;
    }
    
    @NotNull
    public static final CoroutineScope CoroutineScope(@NotNull final CoroutineContext context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        return new ContextScope((context.get((CoroutineContext.Key<CoroutineContext.Element>)Job.Key) != null) ? context : context.plus(JobKt.Job$default((Job)null, 1, (Object)null)));
    }
    
    public static final void cancel(@NotNull final CoroutineScope $this$cancel, @Nullable final CancellationException cause) {
        Intrinsics.checkParameterIsNotNull($this$cancel, "$this$cancel");
        final Job job2 = $this$cancel.getCoroutineContext().get((CoroutineContext.Key<Job>)Job.Key);
        if (job2 != null) {
            final Job job = job2;
            job.cancel(cause);
            return;
        }
        throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + $this$cancel).toString());
    }
    
    public static final void cancel(@NotNull final CoroutineScope $this$cancel, @NotNull final String message, @Nullable final Throwable cause) {
        Intrinsics.checkParameterIsNotNull($this$cancel, "$this$cancel");
        Intrinsics.checkParameterIsNotNull(message, "message");
        cancel($this$cancel, ExceptionsKt.CancellationException(message, cause));
    }
    
    public static final void ensureActive(@NotNull final CoroutineScope $this$ensureActive) {
        Intrinsics.checkParameterIsNotNull($this$ensureActive, "$this$ensureActive");
        JobKt.ensureActive($this$ensureActive.getCoroutineContext());
    }
}
