// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines;

import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.Nullable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.internal.ConcurrentKt;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b \u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u001c\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\n\u0010\u000b\u001a\u00060\fj\u0002`\rH\u0016J\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\r\u0010\u0013\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\u0014J\u001c\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\n\u0010\u000b\u001a\u00060\fj\u0002`\rH\u0016J*\u0010\u0019\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001a2\n\u0010\u000b\u001a\u00060\fj\u0002`\r2\u0006\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u001e\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00182\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00070 H\u0016J\b\u0010!\u001a\u00020\"H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#" }, d2 = { "Lkotlinx/coroutines/ExecutorCoroutineDispatcherBase;", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "Lkotlinx/coroutines/Delay;", "()V", "removesFutureOnCancellation", "", "close", "", "dispatch", "context", "Lkotlin/coroutines/CoroutineContext;", "block", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "equals", "other", "", "hashCode", "", "initFutureCancellation", "initFutureCancellation$kotlinx_coroutines_core", "invokeOnTimeout", "Lkotlinx/coroutines/DisposableHandle;", "timeMillis", "", "scheduleBlock", "Ljava/util/concurrent/ScheduledFuture;", "time", "unit", "Ljava/util/concurrent/TimeUnit;", "scheduleResumeAfterDelay", "continuation", "Lkotlinx/coroutines/CancellableContinuation;", "toString", "", "kotlinx-coroutines-core" })
public abstract class ExecutorCoroutineDispatcherBase extends ExecutorCoroutineDispatcher implements Delay
{
    private boolean removesFutureOnCancellation;
    
    public final void initFutureCancellation$kotlinx_coroutines_core() {
        this.removesFutureOnCancellation = ConcurrentKt.removeFutureOnCancel(this.getExecutor());
    }
    
    @Override
    public void dispatch(@NotNull final CoroutineContext context, @NotNull final Runnable block) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(block, "block");
        try {
            final Executor executor = this.getExecutor();
            final TimeSource timeSource = TimeSourceKt.getTimeSource();
            Runnable wrapTask;
            if (timeSource == null || (wrapTask = timeSource.wrapTask(block)) == null) {
                wrapTask = block;
            }
            executor.execute(wrapTask);
        }
        catch (final RejectedExecutionException e) {
            final TimeSource timeSource2 = TimeSourceKt.getTimeSource();
            if (timeSource2 != null) {
                timeSource2.unTrackTask();
            }
            DefaultExecutor.INSTANCE.enqueue(block);
        }
    }
    
    @Override
    public void scheduleResumeAfterDelay(final long timeMillis, @NotNull final CancellableContinuation<? super Unit> continuation) {
        Intrinsics.checkParameterIsNotNull(continuation, "continuation");
        final ScheduledFuture future = this.removesFutureOnCancellation ? this.scheduleBlock(new ResumeUndispatchedRunnable(this, continuation), timeMillis, TimeUnit.MILLISECONDS) : null;
        if (future != null) {
            JobKt.cancelFutureOnCancellation(continuation, future);
            return;
        }
        DefaultExecutor.INSTANCE.scheduleResumeAfterDelay(timeMillis, continuation);
    }
    
    @NotNull
    @Override
    public DisposableHandle invokeOnTimeout(final long timeMillis, @NotNull final Runnable block) {
        Intrinsics.checkParameterIsNotNull(block, "block");
        final ScheduledFuture future = this.removesFutureOnCancellation ? this.scheduleBlock(block, timeMillis, TimeUnit.MILLISECONDS) : null;
        return (future != null) ? new DisposableFutureHandle(future) : DefaultExecutor.INSTANCE.invokeOnTimeout(timeMillis, block);
    }
    
    private final ScheduledFuture<?> scheduleBlock(final Runnable block, final long time, final TimeUnit unit) {
        ScheduledFuture<?> scheduledFuture;
        try {
            Executor executor;
            if (!((executor = this.getExecutor()) instanceof ScheduledExecutorService)) {
                executor = null;
            }
            final ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService)executor;
            scheduledFuture = ((scheduledExecutorService != null) ? scheduledExecutorService.schedule(block, time, unit) : null);
        }
        catch (final RejectedExecutionException e) {
            scheduledFuture = null;
        }
        return scheduledFuture;
    }
    
    @Override
    public void close() {
        Executor executor;
        if (!((executor = this.getExecutor()) instanceof ExecutorService)) {
            executor = null;
        }
        final ExecutorService executorService = (ExecutorService)executor;
        if (executorService != null) {
            executorService.shutdown();
        }
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.getExecutor().toString();
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return other instanceof ExecutorCoroutineDispatcherBase && ((ExecutorCoroutineDispatcherBase)other).getExecutor() == this.getExecutor();
    }
    
    @Override
    public int hashCode() {
        return System.identityHashCode(this.getExecutor());
    }
    
    @Nullable
    @Override
    public Object delay(final long time, @NotNull final Continuation<? super Unit> $completion) {
        return Delay.DefaultImpls.delay(this, time, $completion);
    }
}
