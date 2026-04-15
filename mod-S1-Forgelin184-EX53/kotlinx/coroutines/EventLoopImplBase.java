// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines;

import kotlinx.coroutines.internal.ThreadSafeHeap;
import kotlin.jvm.JvmField;
import kotlinx.coroutines.internal.ThreadSafeHeapNode;
import org.jetbrains.annotations.Nullable;
import kotlin.coroutines.Continuation;
import kotlin.TypeCastException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Unit;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b \u0018\u00002\u00020\u00012\u00020\u0002:\u00044567B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\bH\u0002¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000e\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\n\u0010\r\u001a\u00060\u0007j\u0002`\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u00020\u00052\n\u0010\u0010\u001a\u00060\u0007j\u0002`\b¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0014\u001a\u00020\u00132\n\u0010\u0010\u001a\u00060\u0007j\u0002`\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0005H\u0004¢\u0006\u0004\b\u001a\u0010\u0004J\u001d\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b!\u0010\"J#\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\u00162\n\u0010\r\u001a\u00060\u0007j\u0002`\bH\u0004¢\u0006\u0004\b%\u0010&J%\u0010)\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00162\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050'H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u001cH\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0005H\u0014¢\u0006\u0004\b-\u0010\u0004R\u0016\u0010.\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00100\u001a\u00020\u00138T@\u0014X\u0094\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u0016\u00103\u001a\u00020\u00168T@\u0014X\u0094\u0004¢\u0006\u0006\u001a\u0004\b2\u0010\u0018¨\u00068" }, d2 = { "Lkotlinx/coroutines/EventLoopImplBase;", "Lkotlinx/coroutines/EventLoopImplPlatform;", "Lkotlinx/coroutines/Delay;", "<init>", "()V", "", "closeQueue", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "dequeue", "()Ljava/lang/Runnable;", "Lkotlin/coroutines/CoroutineContext;", "context", "block", "dispatch", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "task", "enqueue", "(Ljava/lang/Runnable;)V", "", "enqueueImpl", "(Ljava/lang/Runnable;)Z", "", "processNextEvent", "()J", "rescheduleAllDelayed", "resetAll", "now", "Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;", "delayedTask", "schedule", "(JLkotlinx/coroutines/EventLoopImplBase$DelayedTask;)V", "", "scheduleImpl", "(JLkotlinx/coroutines/EventLoopImplBase$DelayedTask;)I", "timeMillis", "Lkotlinx/coroutines/DisposableHandle;", "scheduleInvokeOnTimeout", "(JLjava/lang/Runnable;)Lkotlinx/coroutines/DisposableHandle;", "Lkotlinx/coroutines/CancellableContinuation;", "continuation", "scheduleResumeAfterDelay", "(JLkotlinx/coroutines/CancellableContinuation;)V", "shouldUnpark", "(Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;)Z", "shutdown", "isCompleted", "Z", "isEmpty", "()Z", "getNextTime", "nextTime", "DelayedResumeTask", "DelayedRunnableTask", "DelayedTask", "DelayedTaskQueue", "kotlinx-coroutines-core" })
public abstract class EventLoopImplBase extends EventLoopImplPlatform implements Delay
{
    private volatile Object _queue;
    private static final AtomicReferenceFieldUpdater _queue$FU;
    private volatile Object _delayed;
    private static final AtomicReferenceFieldUpdater _delayed$FU;
    private volatile boolean isCompleted;
    
    @Override
    protected boolean isEmpty() {
        if (!this.isUnconfinedQueueEmpty()) {
            return false;
        }
        final DelayedTaskQueue delayed = (DelayedTaskQueue)this._delayed;
        if (delayed != null && !delayed.isEmpty()) {
            return false;
        }
        final Object queue2;
        final Object queue = queue2 = this._queue;
        return queue2 == null || ((queue2 instanceof LockFreeTaskQueueCore) ? ((LockFreeTaskQueueCore)queue).isEmpty() : (queue == EventLoop_commonKt.access$getCLOSED_EMPTY$p()));
    }
    
    @Override
    protected long getNextTime() {
        if (super.getNextTime() == 0L) {
            return 0L;
        }
        final Object queue = this._queue;
        if (queue != null) {
            if (queue instanceof LockFreeTaskQueueCore) {
                if (!((LockFreeTaskQueueCore)queue).isEmpty()) {
                    return 0L;
                }
            }
            else {
                if (queue == EventLoop_commonKt.access$getCLOSED_EMPTY$p()) {
                    return Long.MAX_VALUE;
                }
                return 0L;
            }
        }
        final DelayedTaskQueue delayedTaskQueue = (DelayedTaskQueue)this._delayed;
        if (delayedTaskQueue != null) {
            final DelayedTask delayedTask = delayedTaskQueue.peek();
            if (delayedTask != null) {
                final DelayedTask nextDelayedTask = delayedTask;
                final long nanoTime = nextDelayedTask.nanoTime;
                final TimeSource timeSource = TimeSourceKt.getTimeSource();
                return RangesKt___RangesKt.coerceAtLeast(nanoTime - ((timeSource != null) ? timeSource.nanoTime() : System.nanoTime()), 0L);
            }
        }
        return Long.MAX_VALUE;
    }
    
    @Override
    protected void shutdown() {
        ThreadLocalEventLoop.INSTANCE.resetEventLoop$kotlinx_coroutines_core();
        this.isCompleted = true;
        this.closeQueue();
        while (this.processNextEvent() <= 0L) {}
        this.rescheduleAllDelayed();
    }
    
    @Override
    public void scheduleResumeAfterDelay(final long timeMillis, @NotNull final CancellableContinuation<? super Unit> continuation) {
        Intrinsics.checkParameterIsNotNull(continuation, "continuation");
        final long timeNanos = EventLoop_commonKt.delayToNanos(timeMillis);
        if (timeNanos < 4611686018427387903L) {
            final TimeSource timeSource = TimeSourceKt.getTimeSource();
            final long now = (timeSource != null) ? timeSource.nanoTime() : System.nanoTime();
            final DelayedResumeTask task = new DelayedResumeTask(now + timeNanos, continuation);
            final int n = 0;
            CancellableContinuationKt.disposeOnCancellation(continuation, task);
            this.schedule(now, (DelayedTask)task);
        }
    }
    
    @NotNull
    protected final DisposableHandle scheduleInvokeOnTimeout(final long timeMillis, @NotNull final Runnable block) {
        Intrinsics.checkParameterIsNotNull(block, "block");
        final long timeNanos = EventLoop_commonKt.delayToNanos(timeMillis);
        DisposableHandle disposableHandle;
        if (timeNanos < 4611686018427387903L) {
            final TimeSource timeSource = TimeSourceKt.getTimeSource();
            final long now = (timeSource != null) ? timeSource.nanoTime() : System.nanoTime();
            final DelayedRunnableTask task = new DelayedRunnableTask(now + timeNanos, block);
            final int n = 0;
            this.schedule(now, (DelayedTask)task);
            disposableHandle = task;
        }
        else {
            disposableHandle = NonDisposableHandle.INSTANCE;
        }
        return disposableHandle;
    }
    
    @Override
    public long processNextEvent() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   kotlinx/coroutines/EventLoopImplBase.processUnconfinedEvent:()Z
        //     4: ifeq            12
        //     7: aload_0         /* this */
        //     8: invokevirtual   kotlinx/coroutines/EventLoopImplBase.getNextTime:()J
        //    11: lreturn        
        //    12: aload_0         /* this */
        //    13: getfield        kotlinx/coroutines/EventLoopImplBase._delayed:Ljava/lang/Object;
        //    16: checkcast       Lkotlinx/coroutines/EventLoopImplBase$DelayedTaskQueue;
        //    19: astore_1        /* delayed */
        //    20: aload_1         /* delayed */
        //    21: ifnull          191
        //    24: aload_1         /* delayed */
        //    25: invokevirtual   kotlinx/coroutines/EventLoopImplBase$DelayedTaskQueue.isEmpty:()Z
        //    28: ifne            191
        //    31: iconst_0       
        //    32: istore          4
        //    34: invokestatic    kotlinx/coroutines/TimeSourceKt.getTimeSource:()Lkotlinx/coroutines/TimeSource;
        //    37: dup            
        //    38: ifnull          49
        //    41: invokeinterface kotlinx/coroutines/TimeSource.nanoTime:()J
        //    46: goto            53
        //    49: pop            
        //    50: invokestatic    java/lang/System.nanoTime:()J
        //    53: lstore_2        /* now */
        //    54: nop            
        //    55: aload_1         /* delayed */
        //    56: astore          this_$iv
        //    58: iconst_0       
        //    59: istore          $i$f$removeFirstIf
        //    61: aload           this_$iv
        //    63: astore          lock$iv$iv
        //    65: iconst_0       
        //    66: istore          $i$f$synchronized
        //    68: iconst_0       
        //    69: istore          8
        //    71: iconst_0       
        //    72: istore          9
        //    74: aload           lock$iv$iv
        //    76: monitorenter   
        //    77: nop            
        //    78: iconst_0       
        //    79: istore          $i$a$-synchronized-ThreadSafeHeap$removeFirstIf$1$iv
        //    81: aload           this_$iv
        //    83: invokevirtual   kotlinx/coroutines/internal/ThreadSafeHeap.firstImpl:()Lkotlinx/coroutines/internal/ThreadSafeHeapNode;
        //    86: dup            
        //    87: ifnull          93
        //    90: goto            105
        //    93: pop            
        //    94: aconst_null    
        //    95: astore          11
        //    97: aload           6
        //    99: monitorexit    
        //   100: aload           11
        //   102: goto            173
        //   105: astore          first$iv
        //   107: aload           first$iv
        //   109: checkcast       Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;
        //   112: astore          it
        //   114: iconst_0       
        //   115: istore          $i$a$-removeFirstIf-EventLoopImplBase$processNextEvent$1
        //   117: aload           it
        //   119: lload_2         /* now */
        //   120: invokevirtual   kotlinx/coroutines/EventLoopImplBase$DelayedTask.timeToExecute:(J)Z
        //   123: ifeq            138
        //   126: aload_0         /* this */
        //   127: aload           it
        //   129: checkcast       Ljava/lang/Runnable;
        //   132: invokespecial   kotlinx/coroutines/EventLoopImplBase.enqueueImpl:(Ljava/lang/Runnable;)Z
        //   135: goto            139
        //   138: iconst_0       
        //   139: ifeq            151
        //   142: aload           this_$iv
        //   144: iconst_0       
        //   145: invokevirtual   kotlinx/coroutines/internal/ThreadSafeHeap.removeAtImpl:(I)Lkotlinx/coroutines/internal/ThreadSafeHeapNode;
        //   148: goto            152
        //   151: aconst_null    
        //   152: nop            
        //   153: astore          9
        //   155: aload           lock$iv$iv
        //   157: monitorexit    
        //   158: aload           9
        //   160: goto            171
        //   163: astore          9
        //   165: aload           lock$iv$iv
        //   167: monitorexit    
        //   168: aload           9
        //   170: athrow         
        //   171: nop            
        //   172: nop            
        //   173: checkcast       Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;
        //   176: dup            
        //   177: ifnull          183
        //   180: goto            187
        //   183: pop            
        //   184: goto            191
        //   187: pop            
        //   188: goto            54
        //   191: aload_0         /* this */
        //   192: invokespecial   kotlinx/coroutines/EventLoopImplBase.dequeue:()Ljava/lang/Runnable;
        //   195: dup            
        //   196: ifnull          207
        //   199: invokeinterface java/lang/Runnable.run:()V
        //   204: goto            208
        //   207: pop            
        //   208: aload_0         /* this */
        //   209: invokevirtual   kotlinx/coroutines/EventLoopImplBase.getNextTime:()J
        //   212: lreturn        
        //    StackMapTable: 00 12 0C FF 00 24 00 05 07 00 02 07 00 50 00 00 01 00 01 07 00 82 43 04 FF 00 00 00 03 07 00 02 07 00 50 04 00 00 FF 00 26 00 0A 07 00 02 07 00 50 04 07 00 50 01 07 00 50 01 01 01 01 00 01 07 00 D8 4B 07 00 D8 FF 00 20 00 0E 07 00 02 07 00 50 04 07 00 50 01 07 00 50 01 01 01 01 00 07 00 D8 07 00 4A 01 00 00 40 01 0B 40 07 00 D8 FF 00 0A 00 08 07 00 02 07 00 50 04 07 00 50 01 07 00 50 01 01 00 01 07 00 E4 FF 00 07 00 0E 07 00 02 07 00 50 04 07 00 50 01 07 00 50 01 01 07 00 D8 01 00 07 00 D8 07 00 4A 01 00 01 07 00 D8 FF 00 01 00 0A 07 00 02 07 00 50 04 07 00 50 01 07 00 50 01 01 00 01 00 01 07 00 D8 49 07 00 4A 43 07 00 4A FF 00 03 00 02 07 00 02 07 00 50 00 00 4F 07 00 C3 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  77     97     163    171    Any
        //  105    155    163    171    Any
        //  163    165    163    171    Any
        // 
        // The error that occurred was:
        // 
        // java.lang.ArrayIndexOutOfBoundsException: -1
        //     at java.util.ArrayList.elementData(ArrayList.java:424)
        //     at java.util.ArrayList.remove(ArrayList.java:501)
        //     at com.strobel.assembler.ir.StackMappingVisitor.pop(StackMappingVisitor.java:267)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.execute(StackMappingVisitor.java:599)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:398)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2086)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public final void dispatch(@NotNull final CoroutineContext context, @NotNull final Runnable block) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(block, "block");
        this.enqueue(block);
    }
    
    public final void enqueue(@NotNull final Runnable task) {
        Intrinsics.checkParameterIsNotNull(task, "task");
        if (this.enqueueImpl(task)) {
            this.unpark();
        }
        else {
            DefaultExecutor.INSTANCE.enqueue(task);
        }
    }
    
    private final boolean enqueueImpl(final Runnable task) {
        final EventLoopImplBase $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final Object queue = $this$loop$iv._queue;
            final int n = 0;
            if (this.isCompleted) {
                return false;
            }
            final Object o = queue;
            if (o == null) {
                if (EventLoopImplBase._queue$FU.compareAndSet(this, null, task)) {
                    return true;
                }
                continue;
            }
            else if (o instanceof LockFreeTaskQueueCore) {
                final Object o2 = queue;
                if (o2 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.Queue<kotlinx.coroutines.Runnable /* = java.lang.Runnable */> /* = kotlinx.coroutines.internal.LockFreeTaskQueueCore<kotlinx.coroutines.Runnable /* = java.lang.Runnable */> */");
                }
                switch (((LockFreeTaskQueueCore<Runnable>)o2).addLast(task)) {
                    case 0: {
                        return true;
                    }
                    case 2: {
                        return false;
                    }
                    case 1: {
                        EventLoopImplBase._queue$FU.compareAndSet(this, queue, ((LockFreeTaskQueueCore)queue).next());
                        continue;
                    }
                }
            }
            else {
                if (queue == EventLoop_commonKt.access$getCLOSED_EMPTY$p()) {
                    return false;
                }
                final LockFreeTaskQueueCore<Runnable> lockFreeTaskQueueCore;
                final LockFreeTaskQueueCore newQueue = lockFreeTaskQueueCore = new LockFreeTaskQueueCore<Runnable>(8, true);
                final Object o3 = queue;
                if (o3 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.Runnable /* = java.lang.Runnable */");
                }
                lockFreeTaskQueueCore.addLast((Runnable)o3);
                newQueue.addLast(task);
                if (EventLoopImplBase._queue$FU.compareAndSet(this, queue, newQueue)) {
                    return true;
                }
                continue;
            }
        }
    }
    
    private final Runnable dequeue() {
        final EventLoopImplBase $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final Object queue = $this$loop$iv._queue;
            final int n = 0;
            final Object o = queue;
            if (o == null) {
                return null;
            }
            if (o instanceof LockFreeTaskQueueCore) {
                final Object o2 = queue;
                if (o2 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.Queue<kotlinx.coroutines.Runnable /* = java.lang.Runnable */> /* = kotlinx.coroutines.internal.LockFreeTaskQueueCore<kotlinx.coroutines.Runnable /* = java.lang.Runnable */> */");
                }
                final Object result = ((LockFreeTaskQueueCore)o2).removeFirstOrNull();
                if (result != LockFreeTaskQueueCore.REMOVE_FROZEN) {
                    return (Runnable)result;
                }
                EventLoopImplBase._queue$FU.compareAndSet(this, queue, ((LockFreeTaskQueueCore)queue).next());
            }
            else {
                if (queue == EventLoop_commonKt.access$getCLOSED_EMPTY$p()) {
                    return null;
                }
                if (!EventLoopImplBase._queue$FU.compareAndSet(this, queue, null)) {
                    continue;
                }
                final Object o3 = queue;
                if (o3 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.Runnable /* = java.lang.Runnable */");
                }
                return (Runnable)o3;
            }
        }
    }
    
    private final void closeQueue() {
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n = 0;
            if (!this.isCompleted) {
                throw new AssertionError();
            }
        }
        final EventLoopImplBase $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final Object queue = $this$loop$iv._queue;
            final int n2 = 0;
            final Object o = queue;
            if (o == null) {
                if (EventLoopImplBase._queue$FU.compareAndSet(this, null, EventLoop_commonKt.access$getCLOSED_EMPTY$p())) {
                    return;
                }
                continue;
            }
            else {
                if (o instanceof LockFreeTaskQueueCore) {
                    ((LockFreeTaskQueueCore)queue).close();
                    return;
                }
                if (queue == EventLoop_commonKt.access$getCLOSED_EMPTY$p()) {
                    return;
                }
                final LockFreeTaskQueueCore<Runnable> lockFreeTaskQueueCore;
                final LockFreeTaskQueueCore newQueue = lockFreeTaskQueueCore = new LockFreeTaskQueueCore<Runnable>(8, true);
                final Object o2 = queue;
                if (o2 == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.Runnable /* = java.lang.Runnable */");
                }
                lockFreeTaskQueueCore.addLast((Runnable)o2);
                if (EventLoopImplBase._queue$FU.compareAndSet(this, queue, newQueue)) {
                    return;
                }
                continue;
            }
        }
    }
    
    public final void schedule(final long now, @NotNull final DelayedTask delayedTask) {
        Intrinsics.checkParameterIsNotNull(delayedTask, "delayedTask");
        switch (this.scheduleImpl(now, delayedTask)) {
            case 0: {
                if (this.shouldUnpark(delayedTask)) {
                    this.unpark();
                    break;
                }
                break;
            }
            case 1: {
                this.reschedule(now, delayedTask);
                break;
            }
            case 2: {
                break;
            }
            default: {
                throw new IllegalStateException("unexpected result".toString());
            }
        }
    }
    
    private final boolean shouldUnpark(final DelayedTask task) {
        final DelayedTaskQueue delayedTaskQueue = (DelayedTaskQueue)this._delayed;
        return ((delayedTaskQueue != null) ? delayedTaskQueue.peek() : null) == task;
    }
    
    private final int scheduleImpl(final long now, final DelayedTask delayedTask) {
        if (this.isCompleted) {
            return 1;
        }
        DelayedTaskQueue delayedTaskQueue;
        if ((delayedTaskQueue = (DelayedTaskQueue)this._delayed) == null) {
            final EventLoopImplBase $this$run = this;
            final int n = 0;
            EventLoopImplBase._delayed$FU.compareAndSet($this$run, null, new DelayedTaskQueue(now));
            final Object delayed = $this$run._delayed;
            if (delayed == null) {
                Intrinsics.throwNpe();
            }
            delayedTaskQueue = (DelayedTaskQueue)delayed;
        }
        final DelayedTaskQueue delayedQueue = delayedTaskQueue;
        return delayedTask.scheduleTask(now, delayedQueue, this);
    }
    
    protected final void resetAll() {
        this._queue = null;
        this._delayed = null;
    }
    
    private final void rescheduleAllDelayed() {
        final TimeSource timeSource = TimeSourceKt.getTimeSource();
        final long now = (timeSource != null) ? timeSource.nanoTime() : System.nanoTime();
        while (true) {
            final DelayedTaskQueue delayedTaskQueue = (DelayedTaskQueue)this._delayed;
            if (delayedTaskQueue == null) {
                break;
            }
            final DelayedTask delayedTask2 = delayedTaskQueue.removeFirstOrNull();
            if (delayedTask2 == null) {
                break;
            }
            final DelayedTask delayedTask = delayedTask2;
            this.reschedule(now, delayedTask);
        }
    }
    
    public EventLoopImplBase() {
        this._queue = null;
        this._delayed = null;
    }
    
    @Nullable
    @Override
    public Object delay(final long time, @NotNull final Continuation<? super Unit> $completion) {
        return Delay.DefaultImpls.delay(this, time, $completion);
    }
    
    @NotNull
    @Override
    public DisposableHandle invokeOnTimeout(final long timeMillis, @NotNull final Runnable block) {
        Intrinsics.checkParameterIsNotNull(block, "block");
        return Delay.DefaultImpls.invokeOnTimeout(this, timeMillis, block);
    }
    
    static {
        _queue$FU = AtomicReferenceFieldUpdater.newUpdater(EventLoopImplBase.class, Object.class, "_queue");
        _delayed$FU = AtomicReferenceFieldUpdater.newUpdater(EventLoopImplBase.class, Object.class, "_delayed");
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b \u0018\u00002\u00060\u0001j\u0002`\u00022\b\u0012\u0004\u0012\u00020\u00000\u00032\u00020\u00042\u00020\u0005B\r\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0011\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0000H\u0096\u0002J\u0006\u0010\u001a\u001a\u00020\u001bJ\u001e\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!J\u000e\u0010\"\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020\u0007J\b\u0010$\u001a\u00020%H\u0016R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R0\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\f2\f\u0010\u000b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0012\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006&" }, d2 = { "Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "", "Lkotlinx/coroutines/DisposableHandle;", "Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "nanoTime", "", "(J)V", "_heap", "", "value", "Lkotlinx/coroutines/internal/ThreadSafeHeap;", "heap", "getHeap", "()Lkotlinx/coroutines/internal/ThreadSafeHeap;", "setHeap", "(Lkotlinx/coroutines/internal/ThreadSafeHeap;)V", "index", "", "getIndex", "()I", "setIndex", "(I)V", "compareTo", "other", "dispose", "", "scheduleTask", "now", "delayed", "Lkotlinx/coroutines/EventLoopImplBase$DelayedTaskQueue;", "eventLoop", "Lkotlinx/coroutines/EventLoopImplBase;", "timeToExecute", "", "toString", "", "kotlinx-coroutines-core" })
    public abstract static class DelayedTask implements Runnable, Comparable<DelayedTask>, DisposableHandle, ThreadSafeHeapNode
    {
        private Object _heap;
        private int index;
        @JvmField
        public long nanoTime;
        
        @Nullable
        @Override
        public ThreadSafeHeap<?> getHeap() {
            Object heap;
            if (!((heap = this._heap) instanceof ThreadSafeHeap)) {
                heap = null;
            }
            return (ThreadSafeHeap<?>)heap;
        }
        
        @Override
        public void setHeap(@Nullable final ThreadSafeHeap<?> value) {
            if (this._heap == EventLoop_commonKt.access$getDISPOSED_TASK$p()) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            this._heap = value;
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
        public int compareTo(@NotNull final DelayedTask other) {
            Intrinsics.checkParameterIsNotNull(other, "other");
            final long dTime = this.nanoTime - other.nanoTime;
            return (dTime > 0L) ? 1 : ((dTime < 0L) ? -1 : 0);
        }
        
        public final boolean timeToExecute(final long now) {
            return now - this.nanoTime >= 0L;
        }
        
        public final synchronized int scheduleTask(final long now, @NotNull final DelayedTaskQueue delayed, @NotNull final EventLoopImplBase eventLoop) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc             "delayed"
            //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //     6: aload           eventLoop
            //     8: ldc             "eventLoop"
            //    10: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //    13: aload_0         /* this */
            //    14: getfield        kotlinx/coroutines/EventLoopImplBase$DelayedTask._heap:Ljava/lang/Object;
            //    17: invokestatic    kotlinx/coroutines/EventLoop_commonKt.access$getDISPOSED_TASK$p:()Lkotlinx/coroutines/internal/Symbol;
            //    20: if_acmpne       25
            //    23: iconst_2       
            //    24: ireturn        
            //    25: aload_3         /* delayed */
            //    26: astore          5
            //    28: aload_0         /* this */
            //    29: checkcast       Lkotlinx/coroutines/internal/ThreadSafeHeapNode;
            //    32: astore          node$iv
            //    34: iconst_0       
            //    35: istore          $i$f$addLastIf
            //    37: aload           this_$iv
            //    39: astore          lock$iv$iv
            //    41: iconst_0       
            //    42: istore          $i$f$synchronized
            //    44: iconst_0       
            //    45: istore          10
            //    47: iconst_0       
            //    48: istore          11
            //    50: aload           lock$iv$iv
            //    52: monitorenter   
            //    53: nop            
            //    54: iconst_0       
            //    55: istore          $i$a$-synchronized-ThreadSafeHeap$addLastIf$1$iv
            //    57: aload           this_$iv
            //    59: invokevirtual   kotlinx/coroutines/internal/ThreadSafeHeap.firstImpl:()Lkotlinx/coroutines/internal/ThreadSafeHeapNode;
            //    62: checkcast       Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;
            //    65: astore          firstTask
            //    67: iconst_0       
            //    68: istore          $i$a$-addLastIf-EventLoopImplBase$DelayedTask$scheduleTask$1
            //    70: aload           eventLoop
            //    72: invokestatic    kotlinx/coroutines/EventLoopImplBase.access$isCompleted$p:(Lkotlinx/coroutines/EventLoopImplBase;)Z
            //    75: ifeq            87
            //    78: iconst_1       
            //    79: istore          19
            //    81: aload           8
            //    83: monitorexit    
            //    84: iload           19
            //    86: ireturn        
            //    87: aload           firstTask
            //    89: ifnonnull       100
            //    92: aload_3         /* delayed */
            //    93: lload_1         /* now */
            //    94: putfield        kotlinx/coroutines/EventLoopImplBase$DelayedTaskQueue.timeNow:J
            //    97: goto            142
            //   100: aload           firstTask
            //   102: getfield        kotlinx/coroutines/EventLoopImplBase$DelayedTask.nanoTime:J
            //   105: lstore          firstTime
            //   107: lload           firstTime
            //   109: lload_1         /* now */
            //   110: lsub           
            //   111: lconst_0       
            //   112: lcmp           
            //   113: iflt            120
            //   116: lload_1         /* now */
            //   117: goto            122
            //   120: lload           firstTime
            //   122: lstore          minTime
            //   124: lload           minTime
            //   126: aload_3         /* delayed */
            //   127: getfield        kotlinx/coroutines/EventLoopImplBase$DelayedTaskQueue.timeNow:J
            //   130: lsub           
            //   131: lconst_0       
            //   132: lcmp           
            //   133: ifle            142
            //   136: aload_3         /* delayed */
            //   137: lload           minTime
            //   139: putfield        kotlinx/coroutines/EventLoopImplBase$DelayedTaskQueue.timeNow:J
            //   142: aload_0         /* this */
            //   143: getfield        kotlinx/coroutines/EventLoopImplBase$DelayedTask.nanoTime:J
            //   146: aload_3         /* delayed */
            //   147: getfield        kotlinx/coroutines/EventLoopImplBase$DelayedTaskQueue.timeNow:J
            //   150: lsub           
            //   151: lconst_0       
            //   152: lcmp           
            //   153: ifge            164
            //   156: aload_0         /* this */
            //   157: aload_3         /* delayed */
            //   158: getfield        kotlinx/coroutines/EventLoopImplBase$DelayedTaskQueue.timeNow:J
            //   161: putfield        kotlinx/coroutines/EventLoopImplBase$DelayedTask.nanoTime:J
            //   164: iconst_1       
            //   165: ifeq            179
            //   168: aload           this_$iv
            //   170: aload           node$iv
            //   172: invokevirtual   kotlinx/coroutines/internal/ThreadSafeHeap.addImpl:(Lkotlinx/coroutines/internal/ThreadSafeHeapNode;)V
            //   175: iconst_1       
            //   176: goto            180
            //   179: iconst_0       
            //   180: istore          11
            //   182: aload           lock$iv$iv
            //   184: monitorexit    
            //   185: goto            196
            //   188: astore          11
            //   190: aload           lock$iv$iv
            //   192: monitorexit    
            //   193: aload           11
            //   195: athrow         
            //   196: nop            
            //   197: nop            
            //   198: nop            
            //   199: iconst_0       
            //   200: ireturn        
            //    StackMapTable: 00 0B 19 FF 00 3D 00 0E 07 00 02 04 07 00 7A 07 00 3C 07 00 7A 07 00 0D 01 07 00 7A 01 01 01 01 07 00 02 01 00 00 0C FC 00 13 04 41 04 FA 00 13 15 0E 40 01 FF 00 07 00 0A 07 00 02 04 07 00 7A 07 00 3C 07 00 7A 07 00 0D 01 07 00 7A 01 01 00 01 07 00 5A FF 00 07 00 0E 07 00 02 04 07 00 7A 07 00 3C 07 00 7A 07 00 0D 01 07 00 7A 01 01 01 01 07 00 02 01 00 00
            //    Exceptions:
            //  Try           Handler
            //  Start  End    Start  End    Type
            //  -----  -----  -----  -----  ----
            //  53     81     188    196    Any
            //  87     182    188    196    Any
            //  188    190    188    196    Any
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
            //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
            //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:662)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
            //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
            //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
            //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
            //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
            //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        @Override
        public final synchronized void dispose() {
            final Object heap = this._heap;
            if (heap == EventLoop_commonKt.access$getDISPOSED_TASK$p()) {
                return;
            }
            Object o;
            if (!((o = heap) instanceof DelayedTaskQueue)) {
                o = null;
            }
            final DelayedTaskQueue delayedTaskQueue = (DelayedTaskQueue)o;
            if (delayedTaskQueue != null) {
                delayedTaskQueue.remove(this);
            }
            this._heap = EventLoop_commonKt.access$getDISPOSED_TASK$p();
        }
        
        @NotNull
        @Override
        public String toString() {
            return "Delayed[nanos=" + this.nanoTime + ']';
        }
        
        public DelayedTask(final long nanoTime) {
            this.nanoTime = nanoTime;
            this.index = -1;
        }
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u00020\u0006H\u0016J\b\u0010\t\u001a\u00020\nH\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b" }, d2 = { "Lkotlinx/coroutines/EventLoopImplBase$DelayedResumeTask;", "Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;", "nanoTime", "", "cont", "Lkotlinx/coroutines/CancellableContinuation;", "", "(Lkotlinx/coroutines/EventLoopImplBase;JLkotlinx/coroutines/CancellableContinuation;)V", "run", "toString", "", "kotlinx-coroutines-core" })
    private final class DelayedResumeTask extends DelayedTask
    {
        private final CancellableContinuation<Unit> cont;
        
        @Override
        public void run() {
            final CancellableContinuation $this$with = this.cont;
            final int n = 0;
            $this$with.resumeUndispatched(EventLoopImplBase.this, Unit.INSTANCE);
        }
        
        @NotNull
        @Override
        public String toString() {
            return super.toString() + this.cont.toString();
        }
        
        public DelayedResumeTask(@NotNull final long nanoTime, final CancellableContinuation<? super Unit> cont) {
            Intrinsics.checkParameterIsNotNull(cont, "cont");
            super(nanoTime);
            this.cont = (CancellableContinuation<Unit>)cont;
        }
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016R\u0012\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f" }, d2 = { "Lkotlinx/coroutines/EventLoopImplBase$DelayedRunnableTask;", "Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;", "nanoTime", "", "block", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "(JLjava/lang/Runnable;)V", "run", "", "toString", "", "kotlinx-coroutines-core" })
    private static final class DelayedRunnableTask extends DelayedTask
    {
        private final Runnable block;
        
        @Override
        public void run() {
            this.block.run();
        }
        
        @NotNull
        @Override
        public String toString() {
            return super.toString() + this.block.toString();
        }
        
        public DelayedRunnableTask(final long nanoTime, @NotNull final Runnable block) {
            Intrinsics.checkParameterIsNotNull(block, "block");
            super(nanoTime);
            this.block = block;
        }
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005R\u0012\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0006" }, d2 = { "Lkotlinx/coroutines/EventLoopImplBase$DelayedTaskQueue;", "Lkotlinx/coroutines/internal/ThreadSafeHeap;", "Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;", "timeNow", "", "(J)V", "kotlinx-coroutines-core" })
    public static final class DelayedTaskQueue extends ThreadSafeHeap<DelayedTask>
    {
        @JvmField
        public long timeNow;
        
        public DelayedTaskQueue(final long timeNow) {
            this.timeNow = timeNow;
        }
    }
}
