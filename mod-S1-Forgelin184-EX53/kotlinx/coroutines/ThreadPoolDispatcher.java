// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import kotlin.jvm.internal.Intrinsics;
import java.util.concurrent.ExecutorService;
import kotlin.TypeCastException;
import org.jetbrains.annotations.NotNull;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0005H\u0016R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010" }, d2 = { "Lkotlinx/coroutines/ThreadPoolDispatcher;", "Lkotlinx/coroutines/ExecutorCoroutineDispatcherBase;", "nThreads", "", "name", "", "(ILjava/lang/String;)V", "executor", "Ljava/util/concurrent/Executor;", "getExecutor", "()Ljava/util/concurrent/Executor;", "threadNo", "Ljava/util/concurrent/atomic/AtomicInteger;", "close", "", "toString", "kotlinx-coroutines-core" })
public final class ThreadPoolDispatcher extends ExecutorCoroutineDispatcherBase
{
    private final AtomicInteger threadNo;
    @NotNull
    private final Executor executor;
    private final int nThreads;
    private final String name;
    
    @NotNull
    @Override
    public Executor getExecutor() {
        return this.executor;
    }
    
    @Override
    public void close() {
        final Executor executor = this.getExecutor();
        if (executor == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.util.concurrent.ExecutorService");
        }
        ((ExecutorService)executor).shutdown();
    }
    
    @NotNull
    @Override
    public String toString() {
        return "ThreadPoolDispatcher[" + this.nThreads + ", " + this.name + ']';
    }
    
    public ThreadPoolDispatcher(final int nThreads, @NotNull final String name) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        this.nThreads = nThreads;
        this.name = name;
        this.threadNo = new AtomicInteger();
        final ScheduledExecutorService scheduledThreadPool = Executors.newScheduledThreadPool(this.nThreads, (ThreadFactory)new ThreadPoolDispatcher$executor.ThreadPoolDispatcher$executor$1(this));
        Intrinsics.checkExpressionValueIsNotNull(scheduledThreadPool, "Executors.newScheduledTh\u2026.incrementAndGet())\n    }");
        this.executor = scheduledThreadPool;
        this.initFutureCancellation$kotlinx_coroutines_core();
    }
}
