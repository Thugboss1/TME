// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;
import kotlin.coroutines.CoroutineContext;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u001a\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0014J\u000b\u0010\u0013\u001a\u00028\u0000¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\f¨\u0006\u0015" }, d2 = { "Lkotlinx/coroutines/BlockingCoroutine;", "T", "Lkotlinx/coroutines/AbstractCoroutine;", "parentContext", "Lkotlin/coroutines/CoroutineContext;", "blockedThread", "Ljava/lang/Thread;", "eventLoop", "Lkotlinx/coroutines/EventLoop;", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Thread;Lkotlinx/coroutines/EventLoop;)V", "isScopedCoroutine", "", "()Z", "afterCompletionInternal", "", "state", "", "mode", "", "joinBlocking", "()Ljava/lang/Object;", "kotlinx-coroutines-core" })
final class BlockingCoroutine<T> extends AbstractCoroutine<T>
{
    private final Thread blockedThread;
    private final EventLoop eventLoop;
    
    @Override
    protected boolean isScopedCoroutine() {
        return true;
    }
    
    @Override
    protected void afterCompletionInternal(@Nullable final Object state, final int mode) {
        if (Intrinsics.areEqual(Thread.currentThread(), this.blockedThread) ^ true) {
            LockSupport.unpark(this.blockedThread);
        }
    }
    
    public final T joinBlocking() {
        final TimeSource timeSource = TimeSourceKt.getTimeSource();
        if (timeSource != null) {
            timeSource.registerTimeLoopThread();
        }
        try {
            final EventLoop eventLoop = this.eventLoop;
            if (eventLoop != null) {
                EventLoop.incrementUseCount$default(eventLoop, false, 1, null);
            }
            Label_0181: {
                try {
                    while (!Thread.interrupted()) {
                        final EventLoop eventLoop2 = this.eventLoop;
                        final long parkNanos = (eventLoop2 != null) ? eventLoop2.processNextEvent() : Long.MAX_VALUE;
                        if (this.isCompleted()) {
                            break Label_0181;
                        }
                        final TimeSource timeSource2 = TimeSourceKt.getTimeSource();
                        if (timeSource2 != null) {
                            timeSource2.parkNanos(this, parkNanos);
                        }
                        else {
                            LockSupport.parkNanos(this, parkNanos);
                        }
                    }
                    final InterruptedException it = new InterruptedException();
                    final int n = 0;
                    this.cancelCoroutine(it);
                    throw it;
                }
                finally {
                    final EventLoop eventLoop3 = this.eventLoop;
                    if (eventLoop3 != null) {
                        EventLoop.decrementUseCount$default(eventLoop3, false, 1, null);
                    }
                }
            }
        }
        finally {
            final TimeSource timeSource3 = TimeSourceKt.getTimeSource();
            if (timeSource3 != null) {
                timeSource3.unregisterTimeLoopThread();
            }
        }
        final Object state = JobSupportKt.unboxState(this.getState$kotlinx_coroutines_core());
        Object o;
        if (!((o = state) instanceof CompletedExceptionally)) {
            o = null;
        }
        final CompletedExceptionally completedExceptionally = (CompletedExceptionally)o;
        if (completedExceptionally != null) {
            final CompletedExceptionally it2 = completedExceptionally;
            final int n2 = 0;
            throw it2.cause;
        }
        return (T)state;
    }
    
    public BlockingCoroutine(@NotNull final CoroutineContext parentContext, @NotNull final Thread blockedThread, @Nullable final EventLoop eventLoop) {
        Intrinsics.checkParameterIsNotNull(parentContext, "parentContext");
        Intrinsics.checkParameterIsNotNull(blockedThread, "blockedThread");
        super(parentContext, true);
        this.blockedThread = blockedThread;
        this.eventLoop = eventLoop;
    }
}
