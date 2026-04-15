// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines;

import java.util.concurrent.locks.LockSupport;
import kotlin.internal.InlineOnly;
import org.jetbrains.annotations.Nullable;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u00004\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\t\u0010\u0006\u001a\u00020\u0007H\u0081\b\u001a\t\u0010\b\u001a\u00020\u0007H\u0081\b\u001a\u0019\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0007H\u0081\b\u001a\t\u0010\u000e\u001a\u00020\nH\u0081\b\u001a\t\u0010\u000f\u001a\u00020\nH\u0081\b\u001a\t\u0010\u0010\u001a\u00020\nH\u0081\b\u001a\u0011\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0013H\u0081\b\u001a\t\u0010\u0014\u001a\u00020\nH\u0081\b\u001a\u0019\u0010\u0015\u001a\u00060\u0016j\u0002`\u00172\n\u0010\u0018\u001a\u00060\u0016j\u0002`\u0017H\u0081\b\"\u001c\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0004\b\u0004\u0010\u0005¨\u0006\u0019" }, d2 = { "timeSource", "Lkotlinx/coroutines/TimeSource;", "getTimeSource", "()Lkotlinx/coroutines/TimeSource;", "setTimeSource", "(Lkotlinx/coroutines/TimeSource;)V", "currentTimeMillis", "", "nanoTime", "parkNanos", "", "blocker", "", "nanos", "registerTimeLoopThread", "trackTask", "unTrackTask", "unpark", "thread", "Ljava/lang/Thread;", "unregisterTimeLoopThread", "wrapTask", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "kotlinx-coroutines-core" })
public final class TimeSourceKt
{
    @Nullable
    private static TimeSource timeSource;
    
    @Nullable
    public static final TimeSource getTimeSource() {
        return TimeSourceKt.timeSource;
    }
    
    public static final void setTimeSource(@Nullable final TimeSource <set-?>) {
        TimeSourceKt.timeSource = <set-?>;
    }
    
    @InlineOnly
    private static final long currentTimeMillis() {
        final int $i$f$currentTimeMillis = 0;
        final TimeSource timeSource = getTimeSource();
        return (timeSource != null) ? timeSource.currentTimeMillis() : System.currentTimeMillis();
    }
    
    @InlineOnly
    private static final long nanoTime() {
        final int $i$f$nanoTime = 0;
        final TimeSource timeSource = getTimeSource();
        return (timeSource != null) ? timeSource.nanoTime() : System.nanoTime();
    }
    
    @InlineOnly
    private static final Runnable wrapTask(final Runnable block) {
        final int $i$f$wrapTask = 0;
        final TimeSource timeSource = getTimeSource();
        Runnable wrapTask;
        if (timeSource == null || (wrapTask = timeSource.wrapTask(block)) == null) {
            wrapTask = block;
        }
        return wrapTask;
    }
    
    @InlineOnly
    private static final void trackTask() {
        final int $i$f$trackTask = 0;
        final TimeSource timeSource = getTimeSource();
        if (timeSource != null) {
            timeSource.trackTask();
        }
    }
    
    @InlineOnly
    private static final void unTrackTask() {
        final int $i$f$unTrackTask = 0;
        final TimeSource timeSource = getTimeSource();
        if (timeSource != null) {
            timeSource.unTrackTask();
        }
    }
    
    @InlineOnly
    private static final void registerTimeLoopThread() {
        final int $i$f$registerTimeLoopThread = 0;
        final TimeSource timeSource = getTimeSource();
        if (timeSource != null) {
            timeSource.registerTimeLoopThread();
        }
    }
    
    @InlineOnly
    private static final void unregisterTimeLoopThread() {
        final int $i$f$unregisterTimeLoopThread = 0;
        final TimeSource timeSource = getTimeSource();
        if (timeSource != null) {
            timeSource.unregisterTimeLoopThread();
        }
    }
    
    @InlineOnly
    private static final void parkNanos(final Object blocker, final long nanos) {
        final int $i$f$parkNanos = 0;
        final TimeSource timeSource = getTimeSource();
        if (timeSource != null) {
            timeSource.parkNanos(blocker, nanos);
        }
        else {
            LockSupport.parkNanos(blocker, nanos);
        }
    }
    
    @InlineOnly
    private static final void unpark(final Thread thread) {
        final int $i$f$unpark = 0;
        final TimeSource timeSource = getTimeSource();
        if (timeSource != null) {
            timeSource.unpark(thread);
        }
        else {
            LockSupport.unpark(thread);
        }
    }
}
