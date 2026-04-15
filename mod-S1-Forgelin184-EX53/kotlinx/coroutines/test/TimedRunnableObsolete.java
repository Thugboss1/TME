// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.test;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;
import kotlinx.coroutines.internal.ThreadSafeHeap;
import kotlin.Metadata;
import kotlinx.coroutines.internal.ThreadSafeHeapNode;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00060\u0002j\u0002`\u00032\u00020\u0004B%\u0012\n\u0010\u0005\u001a\u00060\u0002j\u0002`\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\tJ\u0011\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0000H\u0096\u0002J\b\u0010\u0005\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\n\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0012\u0010\u0005\u001a\u00060\u0002j\u0002`\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u00020\u00078\u0000X\u0081\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b" }, d2 = { "Lkotlinx/coroutines/test/TimedRunnableObsolete;", "", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "run", "count", "", "time", "(Ljava/lang/Runnable;JJ)V", "heap", "Lkotlinx/coroutines/internal/ThreadSafeHeap;", "getHeap", "()Lkotlinx/coroutines/internal/ThreadSafeHeap;", "setHeap", "(Lkotlinx/coroutines/internal/ThreadSafeHeap;)V", "index", "", "getIndex", "()I", "setIndex", "(I)V", "compareTo", "other", "", "toString", "", "kotlinx-coroutines-core" })
final class TimedRunnableObsolete implements Comparable<TimedRunnableObsolete>, Runnable, ThreadSafeHeapNode
{
    @Nullable
    private ThreadSafeHeap<?> heap;
    private int index;
    private final Runnable run;
    private final long count;
    @JvmField
    public final long time;
    
    @Nullable
    @Override
    public ThreadSafeHeap<?> getHeap() {
        return this.heap;
    }
    
    @Override
    public void setHeap(@Nullable final ThreadSafeHeap<?> <set-?>) {
        this.heap = <set-?>;
    }
    
    @Override
    public int getIndex() {
        return this.index;
    }
    
    @Override
    public void setIndex(final int <set-?>) {
        this.index = <set-?>;
    }
    
    @Override
    public void run() {
        this.run.run();
    }
    
    @Override
    public int compareTo(@NotNull final TimedRunnableObsolete other) {
        Intrinsics.checkParameterIsNotNull(other, "other");
        return (this.time == other.time) ? lcmp(this.count, other.count) : lcmp(this.time, other.time);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "TimedRunnable(time=" + this.time + ", run=" + this.run + ')';
    }
    
    public TimedRunnableObsolete(@NotNull final Runnable run, final long count, final long time) {
        Intrinsics.checkParameterIsNotNull(run, "run");
        this.run = run;
        this.count = count;
        this.time = time;
    }
}
