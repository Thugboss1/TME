// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines;

import java.util.concurrent.TimeUnit;
import kotlin.TypeCastException;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u00c0\u0002\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0004J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010\u001b\u001a\u00020\u0010H\u0002J\r\u0010\u001c\u001a\u00020\u001aH\u0000¢\u0006\u0002\b\u001dJ\u001c\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\b2\n\u0010!\u001a\u00060\u0002j\u0002`\u0003H\u0016J\b\u0010\"\u001a\u00020\u0014H\u0002J\b\u0010#\u001a\u00020\u001aH\u0016J\u000e\u0010$\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\bR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u0011\u0010\u0004R\u000e\u0010\u0012\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00108TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006&" }, d2 = { "Lkotlinx/coroutines/DefaultExecutor;", "Lkotlinx/coroutines/EventLoopImplBase;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "()V", "ACTIVE", "", "DEFAULT_KEEP_ALIVE", "", "FRESH", "KEEP_ALIVE_NANOS", "SHUTDOWN_ACK", "SHUTDOWN_REQ", "THREAD_NAME", "", "_thread", "Ljava/lang/Thread;", "_thread$annotations", "debugStatus", "isShutdownRequested", "", "()Z", "thread", "getThread", "()Ljava/lang/Thread;", "acknowledgeShutdownIfNeeded", "", "createThreadSync", "ensureStarted", "ensureStarted$kotlinx_coroutines_core", "invokeOnTimeout", "Lkotlinx/coroutines/DisposableHandle;", "timeMillis", "block", "notifyStartup", "run", "shutdown", "timeout", "kotlinx-coroutines-core" })
public final class DefaultExecutor extends EventLoopImplBase implements Runnable
{
    @NotNull
    public static final String THREAD_NAME = "kotlinx.coroutines.DefaultExecutor";
    private static final long DEFAULT_KEEP_ALIVE = 1000L;
    private static final long KEEP_ALIVE_NANOS;
    private static volatile Thread _thread;
    private static final int FRESH = 0;
    private static final int ACTIVE = 1;
    private static final int SHUTDOWN_REQ = 2;
    private static final int SHUTDOWN_ACK = 3;
    private static volatile int debugStatus;
    public static final DefaultExecutor INSTANCE;
    
    @NotNull
    @Override
    protected Thread getThread() {
        Thread thread;
        if ((thread = DefaultExecutor._thread) == null) {
            thread = this.createThreadSync();
        }
        return thread;
    }
    
    private final boolean isShutdownRequested() {
        final int debugStatus = DefaultExecutor.debugStatus;
        return debugStatus == 2 || debugStatus == 3;
    }
    
    @NotNull
    @Override
    public DisposableHandle invokeOnTimeout(final long timeMillis, @NotNull final Runnable block) {
        Intrinsics.checkParameterIsNotNull(block, "block");
        return this.scheduleInvokeOnTimeout(timeMillis, block);
    }
    
    @Override
    public void run() {
        ThreadLocalEventLoop.INSTANCE.setEventLoop$kotlinx_coroutines_core(this);
        final TimeSource timeSource = TimeSourceKt.getTimeSource();
        if (timeSource != null) {
            timeSource.registerTimeLoopThread();
        }
        try {
            long shutdownNanos = Long.MAX_VALUE;
            if (!this.notifyStartup()) {
                return;
            }
            while (true) {
                Thread.interrupted();
                long parkNanos = this.processNextEvent();
                if (parkNanos == Long.MAX_VALUE) {
                    if (shutdownNanos == Long.MAX_VALUE) {
                        final TimeSource timeSource2 = TimeSourceKt.getTimeSource();
                        final long now = (timeSource2 != null) ? timeSource2.nanoTime() : System.nanoTime();
                        if (shutdownNanos == Long.MAX_VALUE) {
                            shutdownNanos = now + DefaultExecutor.KEEP_ALIVE_NANOS;
                        }
                        final long tillShutdown = shutdownNanos - now;
                        if (tillShutdown <= 0L) {
                            return;
                        }
                        parkNanos = RangesKt___RangesKt.coerceAtMost(parkNanos, tillShutdown);
                    }
                    else {
                        parkNanos = RangesKt___RangesKt.coerceAtMost(parkNanos, DefaultExecutor.KEEP_ALIVE_NANOS);
                    }
                }
                if (parkNanos > 0L) {
                    if (this.isShutdownRequested()) {
                        return;
                    }
                    final TimeSource timeSource3 = TimeSourceKt.getTimeSource();
                    if (timeSource3 != null) {
                        timeSource3.parkNanos(this, parkNanos);
                    }
                    else {
                        LockSupport.parkNanos(this, parkNanos);
                    }
                }
            }
        }
        finally {
            DefaultExecutor._thread = null;
            this.acknowledgeShutdownIfNeeded();
            final TimeSource timeSource4 = TimeSourceKt.getTimeSource();
            if (timeSource4 != null) {
                timeSource4.unregisterTimeLoopThread();
            }
            if (!this.isEmpty()) {
                this.getThread();
            }
        }
    }
    
    private final synchronized Thread createThreadSync() {
        Thread thread;
        if ((thread = DefaultExecutor._thread) == null) {
            final Thread $this$apply;
            final Thread thread2 = $this$apply = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
            final int n = 0;
            (DefaultExecutor._thread = $this$apply).setDaemon(true);
            $this$apply.start();
            thread = thread2;
        }
        return thread;
    }
    
    public final synchronized void ensureStarted$kotlinx_coroutines_core() {
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n = 0;
            if (DefaultExecutor._thread != null) {
                throw new AssertionError();
            }
        }
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n2 = 0;
            if (DefaultExecutor.debugStatus != 0 && DefaultExecutor.debugStatus != 3) {
                throw new AssertionError();
            }
        }
        DefaultExecutor.debugStatus = 0;
        this.createThreadSync();
        while (DefaultExecutor.debugStatus == 0) {
            if (this == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.Object");
            }
            this.wait();
        }
    }
    
    private final synchronized boolean notifyStartup() {
        if (this.isShutdownRequested()) {
            return false;
        }
        DefaultExecutor.debugStatus = 1;
        if (this == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.Object");
        }
        this.notifyAll();
        return true;
    }
    
    public final synchronized void shutdown(final long timeout) {
        final long deadline = System.currentTimeMillis() + timeout;
        if (!this.isShutdownRequested()) {
            DefaultExecutor.debugStatus = 2;
        }
        while (DefaultExecutor.debugStatus != 3 && DefaultExecutor._thread != null) {
            final Thread thread = DefaultExecutor._thread;
            if (thread != null) {
                final Thread it = thread;
                final int n = 0;
                final TimeSource timeSource = TimeSourceKt.getTimeSource();
                if (timeSource != null) {
                    timeSource.unpark(it);
                }
                else {
                    LockSupport.unpark(it);
                }
            }
            final long remaining = deadline - System.currentTimeMillis();
            if (remaining <= 0L) {
                break;
            }
            if (this == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.Object");
            }
            this.wait(timeout);
        }
        DefaultExecutor.debugStatus = 0;
    }
    
    private final synchronized void acknowledgeShutdownIfNeeded() {
        if (!this.isShutdownRequested()) {
            return;
        }
        DefaultExecutor.debugStatus = 3;
        this.resetAll();
        if (this == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.Object");
        }
        this.notifyAll();
    }
    
    private DefaultExecutor() {
    }
    
    static {
        EventLoop.incrementUseCount$default(INSTANCE = new DefaultExecutor(), false, 1, null);
        final TimeUnit milliseconds = TimeUnit.MILLISECONDS;
        TimeUnit timeUnit;
        Long n;
        try {
            timeUnit = milliseconds;
            n = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        }
        catch (final SecurityException ex) {
            timeUnit = milliseconds;
            n = 1000L;
        }
        final Long value = n;
        Intrinsics.checkExpressionValueIsNotNull(value, "try {\n            java.l\u2026AULT_KEEP_ALIVE\n        }");
        KEEP_ALIVE_NANOS = timeUnit.toNanos(value);
    }
}
