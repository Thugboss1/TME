// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.scheduling;

import kotlin.Unit;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.JvmStatic;
import java.util.concurrent.TimeUnit;
import kotlinx.coroutines.internal.SystemPropsKt;
import kotlinx.coroutines.DebugStringsKt;
import java.util.Collection;
import java.util.ArrayList;
import java.util.concurrent.locks.LockSupport;
import kotlinx.coroutines.TimeSource;
import java.util.concurrent.RejectedExecutionException;
import kotlinx.coroutines.TimeSourceKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.internal.Symbol;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.Semaphore;
import kotlin.Metadata;
import java.io.Closeable;
import java.util.concurrent.Executor;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0006\b\u0000\u0018\u0000 U2\u00020\u00012\u00020\u0002:\u0003UVWB+\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0006H\u0082\b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u001c\u001a\u00020\u00192\n\u0010\u0016\u001a\u00060\u0014j\u0002`\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001d\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0006H\u0082\b¢\u0006\u0004\b\u001d\u0010\u000eJ\u0015\u0010\u001f\u001a\b\u0018\u00010\u001eR\u00020\u0000H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u000fH\u0082\b¢\u0006\u0004\b!\u0010\u0011J\u0010\u0010\"\u001a\u00020\u0003H\u0082\b¢\u0006\u0004\b\"\u0010\u0013J-\u0010%\u001a\u00020\u000f2\n\u0010\u0016\u001a\u00060\u0014j\u0002`\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u001b\u0010(\u001a\u00020\u000f2\n\u0010'\u001a\u00060\u0014j\u0002`\u0015H\u0016¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u000fH\u0082\b¢\u0006\u0004\b*\u0010\u0011J\u0010\u0010+\u001a\u00020\u0003H\u0082\b¢\u0006\u0004\b+\u0010\u0013J\u001b\u0010-\u001a\u00020\u00032\n\u0010,\u001a\u00060\u001eR\u00020\u0000H\u0002¢\u0006\u0004\b-\u0010.J\u0015\u0010/\u001a\b\u0018\u00010\u001eR\u00020\u0000H\u0002¢\u0006\u0004\b/\u0010 J\u001b\u00100\u001a\u00020\u000f2\n\u0010,\u001a\u00060\u001eR\u00020\u0000H\u0002¢\u0006\u0004\b0\u00101J+\u00104\u001a\u00020\u000f2\n\u0010,\u001a\u00060\u001eR\u00020\u00002\u0006\u00102\u001a\u00020\u00032\u0006\u00103\u001a\u00020\u0003H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u000fH\u0002¢\u0006\u0004\b6\u0010\u0011J\u0017\u00108\u001a\u00020\u000f2\u0006\u00107\u001a\u00020\u0019H\u0002¢\u0006\u0004\b8\u00109J\u0015\u0010;\u001a\u00020\u000f2\u0006\u0010:\u001a\u00020\u0006¢\u0006\u0004\b;\u0010<J\u001f\u0010=\u001a\u00020\u00032\u0006\u00107\u001a\u00020\u00192\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\bH\u0016¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020#H\u0002¢\u0006\u0004\bA\u0010BR\u0017\u0010\r\u001a\u00020\u00038\u00c2\u0002@\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\bC\u0010\u0013R\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010DR\u0016\u0010F\u001a\u00020E8\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0017\u0010\u001d\u001a\u00020\u00038\u00c2\u0002@\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\bH\u0010\u0013R\u0016\u0010J\u001a\u00020I8\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010LR\u0016\u0010M\u001a\u00020#8B@\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\bM\u0010BR\u0016\u0010\u0005\u001a\u00020\u00038\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010DR\u0016\u0010O\u001a\u00020N8\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010QR\"\u0010S\u001a\u000e\u0012\n\u0012\b\u0018\u00010\u001eR\u00020\u00000R8\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010T¨\u0006X" }, d2 = { "Lkotlinx/coroutines/scheduling/CoroutineScheduler;", "Ljava/util/concurrent/Executor;", "Ljava/io/Closeable;", "", "corePoolSize", "maxPoolSize", "", "idleWorkerKeepAliveNs", "", "schedulerName", "<init>", "(IIJLjava/lang/String;)V", "state", "blockingWorkers", "(J)I", "", "close", "()V", "createNewWorker", "()I", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "Lkotlinx/coroutines/scheduling/TaskContext;", "taskContext", "Lkotlinx/coroutines/scheduling/Task;", "createTask$kotlinx_coroutines_core", "(Ljava/lang/Runnable;Lkotlinx/coroutines/scheduling/TaskContext;)Lkotlinx/coroutines/scheduling/Task;", "createTask", "createdWorkers", "Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;", "currentWorker", "()Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;", "decrementBlockingWorkers", "decrementCreatedWorkers", "", "fair", "dispatch", "(Ljava/lang/Runnable;Lkotlinx/coroutines/scheduling/TaskContext;Z)V", "command", "execute", "(Ljava/lang/Runnable;)V", "incrementBlockingWorkers", "incrementCreatedWorkers", "worker", "parkedWorkersStackNextIndex", "(Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;)I", "parkedWorkersStackPop", "parkedWorkersStackPush", "(Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;)V", "oldIndex", "newIndex", "parkedWorkersStackTopUpdate", "(Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;II)V", "requestCpuWorker", "task", "runSafely", "(Lkotlinx/coroutines/scheduling/Task;)V", "timeout", "shutdown", "(J)V", "submitToLocalQueue", "(Lkotlinx/coroutines/scheduling/Task;Z)I", "toString", "()Ljava/lang/String;", "tryUnpark", "()Z", "getBlockingWorkers", "I", "Ljava/util/concurrent/Semaphore;", "cpuPermits", "Ljava/util/concurrent/Semaphore;", "getCreatedWorkers", "Lkotlinx/coroutines/scheduling/GlobalQueue;", "globalQueue", "Lkotlinx/coroutines/scheduling/GlobalQueue;", "J", "isTerminated", "Ljava/util/Random;", "random", "Ljava/util/Random;", "Ljava/lang/String;", "", "workers", "[Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;", "Companion", "Worker", "WorkerState", "kotlinx-coroutines-core" })
public final class CoroutineScheduler implements Executor, Closeable
{
    private final GlobalQueue globalQueue;
    private final Semaphore cpuPermits;
    private volatile long parkedWorkersStack;
    private static final AtomicLongFieldUpdater parkedWorkersStack$FU;
    private final Worker[] workers;
    volatile long controlState;
    static final AtomicLongFieldUpdater controlState$FU;
    private final Random random;
    private volatile int _isTerminated;
    private static final AtomicIntegerFieldUpdater _isTerminated$FU;
    private final int corePoolSize;
    private final int maxPoolSize;
    private final long idleWorkerKeepAliveNs;
    private final String schedulerName;
    private static final int MAX_SPINS;
    private static final int MAX_YIELDS;
    private static final int MAX_PARK_TIME_NS;
    private static final int MIN_PARK_TIME_NS;
    private static final Symbol NOT_IN_STACK;
    private static final int ADDED = -1;
    private static final int ADDED_REQUIRES_HELP = 0;
    private static final int NOT_ADDED = 1;
    private static final int FORBIDDEN = -1;
    private static final int ALLOWED = 0;
    private static final int TERMINATED = 1;
    private static final int BLOCKING_SHIFT = 21;
    private static final long CREATED_MASK = 2097151L;
    private static final long BLOCKING_MASK = 4398044413952L;
    public static final int MIN_SUPPORTED_POOL_SIZE = 1;
    public static final int MAX_SUPPORTED_POOL_SIZE = 2097150;
    private static final long PARKED_INDEX_MASK = 2097151L;
    private static final long PARKED_VERSION_MASK = -2097152L;
    private static final long PARKED_VERSION_INC = 2097152L;
    public static final Companion Companion;
    
    private final void parkedWorkersStackTopUpdate(final Worker worker, final int oldIndex, final int newIndex) {
        final CoroutineScheduler $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final long top = $this$loop$iv.parkedWorkersStack;
            final int n = 0;
            final int index = (int)(top & 0x1FFFFFL);
            final long updVersion = top + 2097152L & 0xFFFFFFFFFFE00000L;
            final int updIndex = (index == oldIndex) ? ((newIndex == 0) ? this.parkedWorkersStackNextIndex(worker) : newIndex) : index;
            if (updIndex < 0) {
                continue;
            }
            if (CoroutineScheduler.parkedWorkersStack$FU.compareAndSet(this, top, updVersion | (long)updIndex)) {
                break;
            }
        }
    }
    
    private final void parkedWorkersStackPush(final Worker worker) {
        if (worker.getNextParkedWorker() != CoroutineScheduler.NOT_IN_STACK) {
            return;
        }
        final CoroutineScheduler $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final long top = $this$loop$iv.parkedWorkersStack;
            final int n = 0;
            final int index = (int)(top & 0x1FFFFFL);
            final long updVersion = top + 2097152L & 0xFFFFFFFFFFE00000L;
            final int updIndex = worker.getIndexInArray();
            if (DebugKt.getASSERTIONS_ENABLED()) {
                final int n2 = 0;
                if (updIndex == 0) {
                    throw new AssertionError();
                }
            }
            worker.setNextParkedWorker(this.workers[index]);
            if (CoroutineScheduler.parkedWorkersStack$FU.compareAndSet(this, top, updVersion | (long)updIndex)) {
                return;
            }
        }
    }
    
    private final Worker parkedWorkersStackPop() {
        final CoroutineScheduler $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final long top = $this$loop$iv.parkedWorkersStack;
            final int n = 0;
            final int index = (int)(top & 0x1FFFFFL);
            final Worker worker2 = this.workers[index];
            if (worker2 == null) {
                return null;
            }
            final Worker worker = worker2;
            final long updVersion = top + 2097152L & 0xFFFFFFFFFFE00000L;
            final int updIndex = this.parkedWorkersStackNextIndex(worker);
            if (updIndex < 0) {
                continue;
            }
            if (CoroutineScheduler.parkedWorkersStack$FU.compareAndSet(this, top, updVersion | (long)updIndex)) {
                worker.setNextParkedWorker(CoroutineScheduler.NOT_IN_STACK);
                return worker;
            }
        }
    }
    
    private final int parkedWorkersStackNextIndex(final Worker worker) {
        Worker nextWorker;
        for (Object next = worker.getNextParkedWorker(); next != CoroutineScheduler.NOT_IN_STACK; next = nextWorker.getNextParkedWorker()) {
            if (next == null) {
                return 0;
            }
            nextWorker = (Worker)next;
            final int updIndex = nextWorker.getIndexInArray();
            if (updIndex != 0) {
                return updIndex;
            }
        }
        return -1;
    }
    
    private final int getCreatedWorkers() {
        final int $i$f$getCreatedWorkers = 0;
        return (int)(this.controlState & 0x1FFFFFL);
    }
    
    private final int getBlockingWorkers() {
        final int $i$f$getBlockingWorkers = 0;
        return (int)((this.controlState & 0x3FFFFE00000L) >> 21);
    }
    
    private final int createdWorkers(final long state) {
        final int $i$f$createdWorkers = 0;
        return (int)(state & 0x1FFFFFL);
    }
    
    private final int blockingWorkers(final long state) {
        final int $i$f$blockingWorkers = 0;
        return (int)((state & 0x3FFFFE00000L) >> 21);
    }
    
    private final int incrementCreatedWorkers() {
        final int $i$f$incrementCreatedWorkers = 0;
        final long state$iv = CoroutineScheduler.controlState$FU.incrementAndGet(this);
        final int $i$f$createdWorkers = 0;
        return (int)(state$iv & 0x1FFFFFL);
    }
    
    private final int decrementCreatedWorkers() {
        final int $i$f$decrementCreatedWorkers = 0;
        final long state$iv = CoroutineScheduler.controlState$FU.getAndDecrement(this);
        final int $i$f$createdWorkers = 0;
        return (int)(state$iv & 0x1FFFFFL);
    }
    
    private final void incrementBlockingWorkers() {
        final int $i$f$incrementBlockingWorkers = 0;
        CoroutineScheduler.controlState$FU.addAndGet(this, 2097152L);
    }
    
    private final void decrementBlockingWorkers() {
        final int $i$f$decrementBlockingWorkers = 0;
        CoroutineScheduler.controlState$FU.addAndGet(this, -2097152L);
    }
    
    private final boolean isTerminated() {
        return this._isTerminated != 0;
    }
    
    @Override
    public void execute(@NotNull final Runnable command) {
        Intrinsics.checkParameterIsNotNull(command, "command");
        dispatch$default(this, command, null, false, 6, null);
    }
    
    @Override
    public void close() {
        this.shutdown(10000L);
    }
    
    public final void shutdown(final long timeout) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getstatic       kotlinx/coroutines/scheduling/CoroutineScheduler._isTerminated$FU:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;
        //     4: swap           
        //     5: iconst_0       
        //     6: iconst_1       
        //     7: invokevirtual   java/util/concurrent/atomic/AtomicIntegerFieldUpdater.compareAndSet:(Ljava/lang/Object;II)Z
        //    10: ifne            14
        //    13: return         
        //    14: aload_0         /* this */
        //    15: invokespecial   kotlinx/coroutines/scheduling/CoroutineScheduler.currentWorker:()Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;
        //    18: astore_3        /* currentWorker */
        //    19: aload_0         /* this */
        //    20: getfield        kotlinx/coroutines/scheduling/CoroutineScheduler.workers:[Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;
        //    23: astore          lock$iv
        //    25: iconst_0       
        //    26: istore          $i$f$synchronized
        //    28: iconst_0       
        //    29: istore          7
        //    31: iconst_0       
        //    32: istore          8
        //    34: aload           lock$iv
        //    36: monitorenter   
        //    37: nop            
        //    38: iconst_0       
        //    39: istore          $i$a$-synchronized-CoroutineScheduler$shutdown$created$1
        //    41: aload_0         /* this */
        //    42: astore          this_$iv
        //    44: iconst_0       
        //    45: istore          $i$f$getCreatedWorkers
        //    47: aload           this_$iv
        //    49: getfield        kotlinx/coroutines/scheduling/CoroutineScheduler.controlState:J
        //    52: ldc2_w          2097151
        //    55: land           
        //    56: l2i            
        //    57: nop            
        //    58: istore          8
        //    60: aload           lock$iv
        //    62: monitorexit    
        //    63: iload           8
        //    65: goto            76
        //    68: astore          8
        //    70: aload           lock$iv
        //    72: monitorexit    
        //    73: aload           8
        //    75: athrow         
        //    76: nop            
        //    77: istore          created
        //    79: iconst_1       
        //    80: istore          5
        //    82: iload           created
        //    84: istore          6
        //    86: iload           5
        //    88: iload           6
        //    90: if_icmpgt       211
        //    93: aload_0         /* this */
        //    94: getfield        kotlinx/coroutines/scheduling/CoroutineScheduler.workers:[Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;
        //    97: iload           i
        //    99: aaload         
        //   100: dup            
        //   101: ifnonnull       107
        //   104: invokestatic    kotlin/jvm/internal/Intrinsics.throwNpe:()V
        //   107: astore          worker
        //   109: aload           worker
        //   111: aload_3         /* currentWorker */
        //   112: if_acmpeq       198
        //   115: aload           worker
        //   117: invokevirtual   kotlinx/coroutines/scheduling/CoroutineScheduler$Worker.isAlive:()Z
        //   120: ifeq            140
        //   123: aload           worker
        //   125: checkcast       Ljava/lang/Thread;
        //   128: invokestatic    java/util/concurrent/locks/LockSupport.unpark:(Ljava/lang/Thread;)V
        //   131: aload           worker
        //   133: lload_1         /* timeout */
        //   134: invokevirtual   kotlinx/coroutines/scheduling/CoroutineScheduler$Worker.join:(J)V
        //   137: goto            115
        //   140: aload           worker
        //   142: invokevirtual   kotlinx/coroutines/scheduling/CoroutineScheduler$Worker.getState:()Lkotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState;
        //   145: astore          state
        //   147: iconst_0       
        //   148: istore          9
        //   150: invokestatic    kotlinx/coroutines/DebugKt.getASSERTIONS_ENABLED:()Z
        //   153: ifeq            186
        //   156: iconst_0       
        //   157: istore          $i$a$-assert-CoroutineScheduler$shutdown$1
        //   159: aload           state
        //   161: getstatic       kotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState.TERMINATED:Lkotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState;
        //   164: if_acmpne       171
        //   167: iconst_1       
        //   168: goto            172
        //   171: iconst_0       
        //   172: ifne            186
        //   175: new             Ljava/lang/AssertionError;
        //   178: dup            
        //   179: invokespecial   java/lang/AssertionError.<init>:()V
        //   182: checkcast       Ljava/lang/Throwable;
        //   185: athrow         
        //   186: aload           worker
        //   188: invokevirtual   kotlinx/coroutines/scheduling/CoroutineScheduler$Worker.getLocalQueue:()Lkotlinx/coroutines/scheduling/WorkQueue;
        //   191: aload_0         /* this */
        //   192: getfield        kotlinx/coroutines/scheduling/CoroutineScheduler.globalQueue:Lkotlinx/coroutines/scheduling/GlobalQueue;
        //   195: invokevirtual   kotlinx/coroutines/scheduling/WorkQueue.offloadAllWork$kotlinx_coroutines_core:(Lkotlinx/coroutines/scheduling/GlobalQueue;)V
        //   198: iload           i
        //   200: iload           6
        //   202: if_icmpeq       211
        //   205: iinc            i, 1
        //   208: goto            93
        //   211: aload_0         /* this */
        //   212: getfield        kotlinx/coroutines/scheduling/CoroutineScheduler.globalQueue:Lkotlinx/coroutines/scheduling/GlobalQueue;
        //   215: invokevirtual   kotlinx/coroutines/scheduling/GlobalQueue.close:()V
        //   218: nop            
        //   219: aload_3         /* currentWorker */
        //   220: dup            
        //   221: ifnull          234
        //   224: invokevirtual   kotlinx/coroutines/scheduling/CoroutineScheduler$Worker.findTask$kotlinx_coroutines_core:()Lkotlinx/coroutines/scheduling/Task;
        //   227: dup            
        //   228: ifnull          234
        //   231: goto            245
        //   234: pop            
        //   235: aload_0         /* this */
        //   236: getfield        kotlinx/coroutines/scheduling/CoroutineScheduler.globalQueue:Lkotlinx/coroutines/scheduling/GlobalQueue;
        //   239: invokevirtual   kotlinx/coroutines/scheduling/GlobalQueue.removeFirstOrNull:()Ljava/lang/Object;
        //   242: checkcast       Lkotlinx/coroutines/scheduling/Task;
        //   245: dup            
        //   246: ifnull          252
        //   249: goto            256
        //   252: pop            
        //   253: goto            267
        //   256: astore          task
        //   258: aload_0         /* this */
        //   259: aload           task
        //   261: invokespecial   kotlinx/coroutines/scheduling/CoroutineScheduler.runSafely:(Lkotlinx/coroutines/scheduling/Task;)V
        //   264: goto            218
        //   267: aload_3         /* currentWorker */
        //   268: dup            
        //   269: ifnull          282
        //   272: getstatic       kotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState.TERMINATED:Lkotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState;
        //   275: invokevirtual   kotlinx/coroutines/scheduling/CoroutineScheduler$Worker.tryReleaseCpu$kotlinx_coroutines_core:(Lkotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState;)Z
        //   278: pop            
        //   279: goto            283
        //   282: pop            
        //   283: iconst_0       
        //   284: istore          5
        //   286: invokestatic    kotlinx/coroutines/DebugKt.getASSERTIONS_ENABLED:()Z
        //   289: ifeq            328
        //   292: iconst_0       
        //   293: istore          $i$a$-assert-CoroutineScheduler$shutdown$2
        //   295: aload_0         /* this */
        //   296: getfield        kotlinx/coroutines/scheduling/CoroutineScheduler.cpuPermits:Ljava/util/concurrent/Semaphore;
        //   299: invokevirtual   java/util/concurrent/Semaphore.availablePermits:()I
        //   302: aload_0         /* this */
        //   303: getfield        kotlinx/coroutines/scheduling/CoroutineScheduler.corePoolSize:I
        //   306: if_icmpne       313
        //   309: iconst_1       
        //   310: goto            314
        //   313: iconst_0       
        //   314: ifne            328
        //   317: new             Ljava/lang/AssertionError;
        //   320: dup            
        //   321: invokespecial   java/lang/AssertionError.<init>:()V
        //   324: checkcast       Ljava/lang/Throwable;
        //   327: athrow         
        //   328: aload_0         /* this */
        //   329: lconst_0       
        //   330: putfield        kotlinx/coroutines/scheduling/CoroutineScheduler.parkedWorkersStack:J
        //   333: aload_0         /* this */
        //   334: lconst_0       
        //   335: putfield        kotlinx/coroutines/scheduling/CoroutineScheduler.controlState:J
        //   338: return         
        //    StackMapTable: 00 17 0E FF 00 35 00 07 07 00 02 04 07 00 67 00 07 00 FC 01 01 00 01 07 00 BB FF 00 07 00 0B 07 00 02 04 07 00 67 00 07 00 FC 01 01 01 01 07 00 02 01 00 01 01 FF 00 10 00 0B 07 00 02 04 07 00 67 01 01 01 00 00 01 00 01 00 00 4D 07 00 67 FF 00 07 00 0B 07 00 02 04 07 00 67 01 01 01 07 00 67 00 01 00 01 00 00 18 FF 00 1E 00 0B 07 00 02 04 07 00 67 01 01 01 07 00 67 07 00 69 01 01 01 00 00 40 01 FF 00 0D 00 0B 07 00 02 04 07 00 67 01 01 01 07 00 67 07 00 69 01 00 01 00 00 FF 00 0B 00 0B 07 00 02 04 07 00 67 01 01 01 07 00 67 00 01 00 01 00 00 FF 00 0C 00 0B 07 00 02 04 07 00 67 01 01 01 00 00 01 00 01 00 00 FF 00 06 00 0B 07 00 02 04 07 00 67 01 00 01 00 00 01 00 01 00 00 4F 07 00 04 4A 07 01 2D 46 07 01 2D 43 07 01 2D 0A 4E 07 00 67 00 FF 00 1D 00 0B 07 00 02 04 07 00 67 01 01 01 00 00 01 00 01 00 00 40 01 0D
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  37     60     68     76     Any
        //  68     70     68     76     Any
        // 
        // The error that occurred was:
        // 
        // java.lang.ArrayIndexOutOfBoundsException: -1
        //     at java.util.ArrayList.elementData(ArrayList.java:424)
        //     at java.util.ArrayList.remove(ArrayList.java:501)
        //     at com.strobel.assembler.ir.StackMappingVisitor.pop(StackMappingVisitor.java:267)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visitVariable(StackMappingVisitor.java:474)
        //     at com.strobel.assembler.ir.Instruction.accept(Instruction.java:553)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:403)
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
    
    public final void dispatch(@NotNull final Runnable block, @NotNull final TaskContext taskContext, final boolean fair) {
        Intrinsics.checkParameterIsNotNull(block, "block");
        Intrinsics.checkParameterIsNotNull(taskContext, "taskContext");
        final TimeSource timeSource = TimeSourceKt.getTimeSource();
        if (timeSource != null) {
            timeSource.trackTask();
        }
        final Task task = this.createTask$kotlinx_coroutines_core(block, taskContext);
        switch (this.submitToLocalQueue(task, fair)) {
            case -1: {
                return;
            }
            case 1: {
                if (!this.globalQueue.addLast(task)) {
                    throw new RejectedExecutionException(this.schedulerName + " was terminated");
                }
                this.requestCpuWorker();
                break;
            }
            default: {
                this.requestCpuWorker();
                break;
            }
        }
    }
    
    public static /* synthetic */ void dispatch$default(final CoroutineScheduler coroutineScheduler, final Runnable block, TaskContext taskContext, boolean fair, final int n, final Object o) {
        if ((n & 0x2) != 0x0) {
            taskContext = NonBlockingContext.INSTANCE;
        }
        if ((n & 0x4) != 0x0) {
            fair = false;
        }
        coroutineScheduler.dispatch(block, taskContext, fair);
    }
    
    @NotNull
    public final Task createTask$kotlinx_coroutines_core(@NotNull final Runnable block, @NotNull final TaskContext taskContext) {
        Intrinsics.checkParameterIsNotNull(block, "block");
        Intrinsics.checkParameterIsNotNull(taskContext, "taskContext");
        final long nanoTime = TasksKt.schedulerTimeSource.nanoTime();
        if (block instanceof Task) {
            ((Task)block).submissionTime = nanoTime;
            ((Task)block).taskContext = taskContext;
            return (Task)block;
        }
        return new TaskImpl(block, nanoTime, taskContext);
    }
    
    private final void requestCpuWorker() {
        if (this.cpuPermits.availablePermits() == 0) {
            this.tryUnpark();
            return;
        }
        if (this.tryUnpark()) {
            return;
        }
        final long state = this.controlState;
        final CoroutineScheduler this_$iv = this;
        final int $i$f$createdWorkers = 0;
        final int created = (int)(state & 0x1FFFFFL);
        final CoroutineScheduler this_$iv2 = this;
        final int $i$f$blockingWorkers = 0;
        final int blocking = (int)((state & 0x3FFFFE00000L) >> 21);
        final int cpuWorkers = created - blocking;
        if (cpuWorkers < this.corePoolSize) {
            final int newCpuWorkers = this.createNewWorker();
            if (newCpuWorkers == 1 && this.corePoolSize > 1) {
                this.createNewWorker();
            }
            if (newCpuWorkers > 0) {
                return;
            }
        }
        this.tryUnpark();
    }
    
    private final boolean tryUnpark() {
        while (true) {
            final Worker parkedWorkersStackPop = this.parkedWorkersStackPop();
            if (parkedWorkersStackPop == null) {
                return false;
            }
            final Worker worker = parkedWorkersStackPop;
            worker.idleResetBeforeUnpark();
            final boolean wasParking = worker.isParking();
            LockSupport.unpark(worker);
            if (!wasParking) {
                continue;
            }
            if (!worker.tryForbidTermination()) {
                continue;
            }
            return true;
        }
    }
    
    private final int createNewWorker() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        kotlinx/coroutines/scheduling/CoroutineScheduler.workers:[Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;
        //     4: astore_1        /* lock$iv */
        //     5: iconst_0       
        //     6: istore_2        /* $i$f$synchronized */
        //     7: iconst_0       
        //     8: istore_3       
        //     9: iconst_0       
        //    10: istore          4
        //    12: aload_1         /* lock$iv */
        //    13: monitorenter   
        //    14: nop            
        //    15: iconst_0       
        //    16: istore          $i$a$-synchronized-CoroutineScheduler$createNewWorker$1
        //    18: aload_0         /* this */
        //    19: invokespecial   kotlinx/coroutines/scheduling/CoroutineScheduler.isTerminated:()Z
        //    22: ifeq            33
        //    25: iconst_m1      
        //    26: istore          26
        //    28: aload_1        
        //    29: monitorexit    
        //    30: iload           26
        //    32: ireturn        
        //    33: aload_0         /* this */
        //    34: getfield        kotlinx/coroutines/scheduling/CoroutineScheduler.controlState:J
        //    37: lstore          state
        //    39: aload_0         /* this */
        //    40: astore          this_$iv
        //    42: iconst_0       
        //    43: istore          $i$f$createdWorkers
        //    45: lload           state
        //    47: ldc2_w          2097151
        //    50: land           
        //    51: l2i            
        //    52: istore          created
        //    54: aload_0         /* this */
        //    55: astore          this_$iv
        //    57: iconst_0       
        //    58: istore          $i$f$blockingWorkers
        //    60: lload           state
        //    62: ldc2_w          4398044413952
        //    65: land           
        //    66: bipush          21
        //    68: lshr           
        //    69: l2i            
        //    70: istore          blocking
        //    72: iload           created
        //    74: iload           blocking
        //    76: isub           
        //    77: istore          cpuWorkers
        //    79: iload           cpuWorkers
        //    81: aload_0         /* this */
        //    82: getfield        kotlinx/coroutines/scheduling/CoroutineScheduler.corePoolSize:I
        //    85: if_icmplt       96
        //    88: iconst_0       
        //    89: istore          25
        //    91: aload_1        
        //    92: monitorexit    
        //    93: iload           25
        //    95: ireturn        
        //    96: iload           created
        //    98: aload_0         /* this */
        //    99: getfield        kotlinx/coroutines/scheduling/CoroutineScheduler.maxPoolSize:I
        //   102: if_icmpge       115
        //   105: aload_0         /* this */
        //   106: getfield        kotlinx/coroutines/scheduling/CoroutineScheduler.cpuPermits:Ljava/util/concurrent/Semaphore;
        //   109: invokevirtual   java/util/concurrent/Semaphore.availablePermits:()I
        //   112: ifne            123
        //   115: iconst_0       
        //   116: istore          24
        //   118: aload_1        
        //   119: monitorexit    
        //   120: iload           24
        //   122: ireturn        
        //   123: aload_0         /* this */
        //   124: astore          this_$iv
        //   126: iconst_0       
        //   127: istore          $i$f$getCreatedWorkers
        //   129: aload           this_$iv
        //   131: getfield        kotlinx/coroutines/scheduling/CoroutineScheduler.controlState:J
        //   134: ldc2_w          2097151
        //   137: land           
        //   138: l2i            
        //   139: iconst_1       
        //   140: iadd           
        //   141: istore          newIndex
        //   143: iload           newIndex
        //   145: ifle            162
        //   148: aload_0         /* this */
        //   149: getfield        kotlinx/coroutines/scheduling/CoroutineScheduler.workers:[Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;
        //   152: iload           newIndex
        //   154: aaload         
        //   155: ifnonnull       162
        //   158: iconst_1       
        //   159: goto            163
        //   162: iconst_0       
        //   163: istore          12
        //   165: iconst_0       
        //   166: istore          13
        //   168: iconst_0       
        //   169: istore          14
        //   171: iconst_0       
        //   172: istore          14
        //   174: iconst_0       
        //   175: istore          15
        //   177: iload           12
        //   179: ifne            206
        //   182: iconst_0       
        //   183: istore          16
        //   185: ldc_w           "Failed requirement."
        //   188: astore          15
        //   190: new             Ljava/lang/IllegalArgumentException;
        //   193: dup            
        //   194: aload           15
        //   196: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   199: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   202: checkcast       Ljava/lang/Throwable;
        //   205: athrow         
        //   206: new             Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;
        //   209: dup            
        //   210: aload_0         /* this */
        //   211: iload           newIndex
        //   213: invokespecial   kotlinx/coroutines/scheduling/CoroutineScheduler$Worker.<init>:(Lkotlinx/coroutines/scheduling/CoroutineScheduler;I)V
        //   216: astore          13
        //   218: iconst_0       
        //   219: istore          14
        //   221: iconst_0       
        //   222: istore          15
        //   224: aload           13
        //   226: astore          $this$apply
        //   228: iconst_0       
        //   229: istore          $i$a$-apply-CoroutineScheduler$createNewWorker$1$worker$1
        //   231: aload           $this$apply
        //   233: invokevirtual   kotlinx/coroutines/scheduling/CoroutineScheduler$Worker.start:()V
        //   236: aload           13
        //   238: astore          worker
        //   240: iload           newIndex
        //   242: aload_0         /* this */
        //   243: astore          13
        //   245: istore          18
        //   247: iconst_0       
        //   248: istore          $i$f$incrementCreatedWorkers
        //   250: aload           this_$iv
        //   252: astore          15
        //   254: aload           this_$iv
        //   256: getstatic       kotlinx/coroutines/scheduling/CoroutineScheduler.controlState$FU:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;
        //   259: swap           
        //   260: invokevirtual   java/util/concurrent/atomic/AtomicLongFieldUpdater.incrementAndGet:(Ljava/lang/Object;)J
        //   263: lstore          state$iv$iv
        //   265: iconst_0       
        //   266: istore          $i$f$createdWorkers
        //   268: lload           state$iv$iv
        //   270: ldc2_w          2097151
        //   273: land           
        //   274: l2i            
        //   275: nop            
        //   276: istore          22
        //   278: iload           18
        //   280: iload           22
        //   282: if_icmpne       289
        //   285: iconst_1       
        //   286: goto            290
        //   289: iconst_0       
        //   290: istore          13
        //   292: iconst_0       
        //   293: istore          14
        //   295: iconst_0       
        //   296: istore          15
        //   298: iconst_0       
        //   299: istore          15
        //   301: iconst_0       
        //   302: istore          16
        //   304: iload           13
        //   306: ifne            333
        //   309: iconst_0       
        //   310: istore          17
        //   312: ldc_w           "Failed requirement."
        //   315: astore          16
        //   317: new             Ljava/lang/IllegalArgumentException;
        //   320: dup            
        //   321: aload           16
        //   323: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   326: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   329: checkcast       Ljava/lang/Throwable;
        //   332: athrow         
        //   333: aload_0         /* this */
        //   334: getfield        kotlinx/coroutines/scheduling/CoroutineScheduler.workers:[Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;
        //   337: iload           newIndex
        //   339: aload           worker
        //   341: aastore        
        //   342: iload           cpuWorkers
        //   344: iconst_1       
        //   345: iadd           
        //   346: istore          23
        //   348: aload_1        
        //   349: monitorexit    
        //   350: iload           23
        //   352: ireturn        
        //   353: astore          4
        //   355: aload_1         /* lock$iv */
        //   356: monitorexit    
        //   357: aload           4
        //   359: athrow         
        //    StackMapTable: 00 0B FF 00 21 00 06 07 00 02 07 00 FC 01 01 01 01 00 00 FF 00 3E 00 0B 07 00 02 07 00 FC 01 01 01 01 04 01 01 01 01 00 00 12 07 FD 00 26 07 00 02 01 40 01 FF 00 2A 00 0F 07 00 02 07 00 FC 01 01 01 01 04 01 01 01 01 01 01 01 01 00 00 FF 00 52 00 15 07 00 02 07 00 FC 01 01 01 01 04 01 01 01 01 07 00 67 07 00 02 01 07 00 02 07 00 67 01 01 04 01 01 00 00 40 01 FF 00 2A 00 15 07 00 02 07 00 FC 01 01 01 01 04 01 01 01 01 07 00 67 01 01 01 01 01 01 04 01 01 00 00 FF 00 13 00 04 07 00 02 07 00 FC 01 01 00 01 07 00 BB
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  14     28     353    360    Any
        //  33     91     353    360    Any
        //  96     118    353    360    Any
        //  123    348    353    360    Any
        //  353    355    353    360    Any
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
    
    private final int submitToLocalQueue(final Task task, final boolean fair) {
        final Worker currentWorker = this.currentWorker();
        if (currentWorker == null) {
            return 1;
        }
        final Worker worker = currentWorker;
        if (worker.getState() == WorkerState.TERMINATED) {
            return 1;
        }
        int result = -1;
        if (task.getMode() == TaskMode.NON_BLOCKING) {
            if (worker.isBlocking()) {
                result = 0;
            }
            else {
                final boolean hasPermit = worker.tryAcquireCpuPermit();
                if (!hasPermit) {
                    return 1;
                }
            }
        }
        final boolean noOffloadingHappened = fair ? worker.getLocalQueue().addLast(task, this.globalQueue) : worker.getLocalQueue().add(task, this.globalQueue);
        if (!noOffloadingHappened) {
            return 0;
        }
        if (worker.getLocalQueue().getBufferSize$kotlinx_coroutines_core() > TasksKt.QUEUE_SIZE_OFFLOAD_THRESHOLD) {
            return 0;
        }
        return result;
    }
    
    private final Worker currentWorker() {
        Thread currentThread;
        if (!((currentThread = Thread.currentThread()) instanceof Worker)) {
            currentThread = null;
        }
        final Worker worker = (Worker)currentThread;
        Worker worker2;
        if (worker != null) {
            final Worker it = worker;
            final int n = 0;
            worker2 = (Intrinsics.areEqual(it.getScheduler(), this) ? it : null);
        }
        else {
            worker2 = null;
        }
        return worker2;
    }
    
    @NotNull
    @Override
    public String toString() {
        int parkedWorkers = 0;
        int blockingWorkers = 0;
        int cpuWorkers = 0;
        int retired = 0;
        int terminated = 0;
        final ArrayList queueSizes = new ArrayList();
        for (final Worker worker : this.workers) {
            if (worker != null) {
                final int queueSize = worker.getLocalQueue().size$kotlinx_coroutines_core();
                switch (CoroutineScheduler$WhenMappings.$EnumSwitchMapping$0[worker.getState().ordinal()]) {
                    case 1: {
                        ++parkedWorkers;
                        break;
                    }
                    case 2: {
                        ++blockingWorkers;
                        queueSizes.add(String.valueOf(queueSize) + "b");
                        break;
                    }
                    case 3: {
                        ++cpuWorkers;
                        queueSizes.add(String.valueOf(queueSize) + "c");
                        break;
                    }
                    case 4: {
                        ++retired;
                        if (queueSize > 0) {
                            queueSizes.add(String.valueOf(queueSize) + "r");
                            break;
                        }
                        break;
                    }
                    case 5: {
                        ++terminated;
                        break;
                    }
                }
            }
        }
        final long state = this.controlState;
        final StringBuilder append = new StringBuilder().append(this.schedulerName).append('@').append(DebugStringsKt.getHexAddress(this)).append('[').append("Pool Size {").append("core = ").append(this.corePoolSize).append(", ").append("max = ").append(this.maxPoolSize).append("}, ").append("Worker States {").append("CPU = ").append(cpuWorkers).append(", ").append("blocking = ").append(blockingWorkers).append(", ").append("parked = ").append(parkedWorkers).append(", ").append("retired = ").append(retired).append(", ").append("terminated = ").append(terminated).append("}, ").append("running workers queues = ").append(queueSizes).append(", ").append("global queue size = ").append(this.globalQueue.getSize()).append(", ").append("Control State Workers {").append("created = ");
        final int $i$f$createdWorkers = 0;
        final StringBuilder append2 = append.append((int)(state & 0x1FFFFFL)).append(", ").append("blocking = ");
        final int $i$f$blockingWorkers = 0;
        return append2.append((int)((state & 0x3FFFFE00000L) >> 21)).append('}').append("]").toString();
    }
    
    private final void runSafely(final Task task) {
        try {
            task.run();
        }
        catch (final Throwable e) {
            final Thread currentThread;
            final Thread thread = currentThread = Thread.currentThread();
            Intrinsics.checkExpressionValueIsNotNull(currentThread, "thread");
            currentThread.getUncaughtExceptionHandler().uncaughtException(thread, e);
        }
        finally {
            final TimeSource timeSource = TimeSourceKt.getTimeSource();
            if (timeSource != null) {
                timeSource.unTrackTask();
            }
        }
    }
    
    public CoroutineScheduler(final int corePoolSize, final int maxPoolSize, final long idleWorkerKeepAliveNs, @NotNull final String schedulerName) {
        Intrinsics.checkParameterIsNotNull(schedulerName, "schedulerName");
        this.corePoolSize = corePoolSize;
        this.maxPoolSize = maxPoolSize;
        this.idleWorkerKeepAliveNs = idleWorkerKeepAliveNs;
        this.schedulerName = schedulerName;
        if (this.corePoolSize < 1) {
            final int n = 0;
            throw new IllegalArgumentException(("Core pool size " + this.corePoolSize + " should be at least 1").toString());
        }
        if (this.maxPoolSize < this.corePoolSize) {
            final int n2 = 0;
            throw new IllegalArgumentException(("Max pool size " + this.maxPoolSize + " should be greater than or equals to core pool size " + this.corePoolSize).toString());
        }
        if (this.maxPoolSize > 2097150) {
            final int n3 = 0;
            throw new IllegalArgumentException(("Max pool size " + this.maxPoolSize + " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (this.idleWorkerKeepAliveNs <= 0L) {
            final int n4 = 0;
            throw new IllegalArgumentException(("Idle worker keep alive time " + this.idleWorkerKeepAliveNs + " must be positive").toString());
        }
        this.globalQueue = new GlobalQueue();
        this.cpuPermits = new Semaphore(this.corePoolSize, false);
        this.parkedWorkersStack = 0L;
        this.workers = new Worker[this.maxPoolSize + 1];
        this.controlState = 0L;
        this.random = new Random();
        this._isTerminated = 0;
    }
    
    public static final /* synthetic */ String access$getSchedulerName$p(final CoroutineScheduler $this) {
        return $this.schedulerName;
    }
    
    public static final /* synthetic */ Semaphore access$getCpuPermits$p(final CoroutineScheduler $this) {
        return $this.cpuPermits;
    }
    
    public static final /* synthetic */ int access$getMAX_YIELDS$cp() {
        return CoroutineScheduler.MAX_YIELDS;
    }
    
    public static final /* synthetic */ int access$getMAX_SPINS$cp() {
        return CoroutineScheduler.MAX_SPINS;
    }
    
    public static final /* synthetic */ int access$getMAX_PARK_TIME_NS$cp() {
        return CoroutineScheduler.MAX_PARK_TIME_NS;
    }
    
    public static final /* synthetic */ long access$getIdleWorkerKeepAliveNs$p(final CoroutineScheduler $this) {
        return $this.idleWorkerKeepAliveNs;
    }
    
    public static final /* synthetic */ Worker[] access$getWorkers$p(final CoroutineScheduler $this) {
        return $this.workers;
    }
    
    public static final /* synthetic */ int access$getCorePoolSize$p(final CoroutineScheduler $this) {
        return $this.corePoolSize;
    }
    
    public static final /* synthetic */ GlobalQueue access$getGlobalQueue$p(final CoroutineScheduler $this) {
        return $this.globalQueue;
    }
    
    public static final /* synthetic */ int access$getMIN_PARK_TIME_NS$cp() {
        return CoroutineScheduler.MIN_PARK_TIME_NS;
    }
    
    public static final /* synthetic */ Symbol access$getNOT_IN_STACK$cp() {
        return CoroutineScheduler.NOT_IN_STACK;
    }
    
    public static final /* synthetic */ Random access$getRandom$p(final CoroutineScheduler $this) {
        return $this.random;
    }
    
    static {
        Companion = new Companion(null);
        MAX_SPINS = SystemPropsKt.systemProp$default("kotlinx.coroutines.scheduler.spins", 1000, 1, 0, 8, null);
        MAX_YIELDS = CoroutineScheduler.MAX_SPINS + SystemPropsKt.systemProp$default("kotlinx.coroutines.scheduler.yields", 0, 0, 0, 8, null);
        MAX_PARK_TIME_NS = (int)TimeUnit.SECONDS.toNanos(1L);
        MIN_PARK_TIME_NS = (int)RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(TasksKt.WORK_STEALING_TIME_RESOLUTION_NS / 4, 10L), CoroutineScheduler.MAX_PARK_TIME_NS);
        NOT_IN_STACK = new Symbol("NOT_IN_STACK");
        parkedWorkersStack$FU = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "parkedWorkersStack");
        controlState$FU = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "controlState");
        _isTerminated$FU = AtomicIntegerFieldUpdater.newUpdater(CoroutineScheduler.class, "_isTerminated");
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\r\u0010\u0002R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0012\u0010\u0002R\u000e\u0010\u0013\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001b" }, d2 = { "Lkotlinx/coroutines/scheduling/CoroutineScheduler$Companion;", "", "()V", "ADDED", "", "ADDED_REQUIRES_HELP", "ALLOWED", "BLOCKING_MASK", "", "BLOCKING_SHIFT", "CREATED_MASK", "FORBIDDEN", "MAX_PARK_TIME_NS", "MAX_PARK_TIME_NS$annotations", "MAX_SPINS", "MAX_SUPPORTED_POOL_SIZE", "MAX_YIELDS", "MIN_PARK_TIME_NS", "MIN_PARK_TIME_NS$annotations", "MIN_SUPPORTED_POOL_SIZE", "NOT_ADDED", "NOT_IN_STACK", "Lkotlinx/coroutines/internal/Symbol;", "PARKED_INDEX_MASK", "PARKED_VERSION_INC", "PARKED_VERSION_MASK", "TERMINATED", "kotlinx-coroutines-core" })
    public static final class Companion
    {
        private Companion() {
        }
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u0019H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001d\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001f\u0010\u000bJ\r\u0010 \u001a\u00020\t¢\u0006\u0004\b \u0010\u0014J\u0017\u0010$\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020\tH\u0016¢\u0006\u0004\b%\u0010\u0014J\r\u0010&\u001a\u00020\u0010¢\u0006\u0004\b&\u0010\u0012J\r\u0010'\u001a\u00020\u0010¢\u0006\u0004\b'\u0010\u0012J\u0017\u0010,\u001a\u00020\u00102\u0006\u0010)\u001a\u00020(H\u0000¢\u0006\u0004\b*\u0010+J\u0011\u0010-\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b-\u0010\u001bJ\u000f\u0010.\u001a\u00020\tH\u0002¢\u0006\u0004\b.\u0010\u0014R*\u0010/\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0013\u00105\u001a\u00020\u00108F@\u0006¢\u0006\u0006\u001a\u0004\b5\u0010\u0012R\u0013\u00106\u001a\u00020\u00108F@\u0006¢\u0006\u0006\u001a\u0004\b6\u0010\u0012R\u0016\u00107\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u00109\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00100R\u0019\u0010;\u001a\u00020:8\u0006@\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R$\u0010@\u001a\u0004\u0018\u00010?8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u0016\u0010F\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u00100R\u0016\u0010G\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u00100R\u0013\u0010K\u001a\u00020H8F@\u0006¢\u0006\u0006\u001a\u0004\bI\u0010JR\u0016\u0010L\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u00100R\"\u0010M\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u0016\u0010S\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u00108¨\u0006T" }, d2 = { "Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;", "Ljava/lang/Thread;", "", "index", "<init>", "(Lkotlinx/coroutines/scheduling/CoroutineScheduler;I)V", "(Lkotlinx/coroutines/scheduling/CoroutineScheduler;)V", "Lkotlinx/coroutines/scheduling/TaskMode;", "taskMode", "", "afterTask", "(Lkotlinx/coroutines/scheduling/TaskMode;)V", "", "taskSubmissionTime", "beforeTask", "(Lkotlinx/coroutines/scheduling/TaskMode;J)V", "", "blockingQuiescence", "()Z", "blockingWorkerIdle", "()V", "cpuWorkerIdle", "nanos", "doPark", "(J)Z", "Lkotlinx/coroutines/scheduling/Task;", "findTask$kotlinx_coroutines_core", "()Lkotlinx/coroutines/scheduling/Task;", "findTask", "findTaskWithCpuPermit", "mode", "idleReset", "idleResetBeforeUnpark", "upperBound", "nextInt$kotlinx_coroutines_core", "(I)I", "nextInt", "run", "tryAcquireCpuPermit", "tryForbidTermination", "Lkotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState;", "newState", "tryReleaseCpu$kotlinx_coroutines_core", "(Lkotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState;)Z", "tryReleaseCpu", "trySteal", "tryTerminateWorker", "indexInArray", "I", "getIndexInArray", "()I", "setIndexInArray", "(I)V", "isBlocking", "isParking", "lastExhaustionTime", "J", "lastStealIndex", "Lkotlinx/coroutines/scheduling/WorkQueue;", "localQueue", "Lkotlinx/coroutines/scheduling/WorkQueue;", "getLocalQueue", "()Lkotlinx/coroutines/scheduling/WorkQueue;", "", "nextParkedWorker", "Ljava/lang/Object;", "getNextParkedWorker", "()Ljava/lang/Object;", "setNextParkedWorker", "(Ljava/lang/Object;)V", "parkTimeNs", "rngState", "Lkotlinx/coroutines/scheduling/CoroutineScheduler;", "getScheduler", "()Lkotlinx/coroutines/scheduling/CoroutineScheduler;", "scheduler", "spins", "state", "Lkotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState;", "getState", "()Lkotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState;", "setState", "(Lkotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState;)V", "terminationDeadline", "kotlinx-coroutines-core" })
    public final class Worker extends Thread
    {
        private volatile int indexInArray;
        @NotNull
        private final WorkQueue localQueue;
        @NotNull
        private volatile WorkerState state;
        private volatile int terminationState;
        private static final AtomicIntegerFieldUpdater terminationState$FU;
        private long terminationDeadline;
        @Nullable
        private volatile Object nextParkedWorker;
        private long lastExhaustionTime;
        private volatile int spins;
        private int parkTimeNs;
        private int rngState;
        private int lastStealIndex;
        
        public final int getIndexInArray() {
            return this.indexInArray;
        }
        
        public final void setIndexInArray(final int index) {
            this.setName(CoroutineScheduler.access$getSchedulerName$p(CoroutineScheduler.this) + "-worker-" + ((index == 0) ? "TERMINATED" : String.valueOf(index)));
            this.indexInArray = index;
        }
        
        @NotNull
        public final CoroutineScheduler getScheduler() {
            return CoroutineScheduler.this;
        }
        
        @NotNull
        public final WorkQueue getLocalQueue() {
            return this.localQueue;
        }
        
        @NotNull
        public final WorkerState getState() {
            return this.state;
        }
        
        public final void setState(@NotNull final WorkerState <set-?>) {
            Intrinsics.checkParameterIsNotNull(<set-?>, "<set-?>");
            this.state = <set-?>;
        }
        
        public final boolean isParking() {
            return this.state == WorkerState.PARKING;
        }
        
        public final boolean isBlocking() {
            return this.state == WorkerState.BLOCKING;
        }
        
        @Nullable
        public final Object getNextParkedWorker() {
            return this.nextParkedWorker;
        }
        
        public final void setNextParkedWorker(@Nullable final Object <set-?>) {
            this.nextParkedWorker = <set-?>;
        }
        
        public final boolean tryForbidTermination() {
            final int state = this.terminationState;
            boolean compareAndSet;
            if (state == 1) {
                compareAndSet = false;
            }
            else if (state == -1) {
                compareAndSet = false;
            }
            else {
                if (state != 0) {
                    throw new IllegalStateException(("Invalid terminationState = " + state).toString());
                }
                compareAndSet = Worker.terminationState$FU.compareAndSet(this, 0, -1);
            }
            return compareAndSet;
        }
        
        public final boolean tryAcquireCpuPermit() {
            boolean b;
            if (this.state == WorkerState.CPU_ACQUIRED) {
                b = true;
            }
            else if (CoroutineScheduler.access$getCpuPermits$p(CoroutineScheduler.this).tryAcquire()) {
                this.state = WorkerState.CPU_ACQUIRED;
                b = true;
            }
            else {
                b = false;
            }
            return b;
        }
        
        public final boolean tryReleaseCpu$kotlinx_coroutines_core(@NotNull final WorkerState newState) {
            Intrinsics.checkParameterIsNotNull(newState, "newState");
            final WorkerState previousState = this.state;
            final boolean hadCpu = previousState == WorkerState.CPU_ACQUIRED;
            if (hadCpu) {
                CoroutineScheduler.access$getCpuPermits$p(CoroutineScheduler.this).release();
            }
            if (previousState != newState) {
                this.state = newState;
            }
            return hadCpu;
        }
        
        @Override
        public void run() {
            boolean wasIdle = false;
            while (!CoroutineScheduler.this.isTerminated() && this.state != WorkerState.TERMINATED) {
                final Task task = this.findTask$kotlinx_coroutines_core();
                if (task == null) {
                    if (this.state == WorkerState.CPU_ACQUIRED) {
                        this.cpuWorkerIdle();
                    }
                    else {
                        this.blockingWorkerIdle();
                    }
                    wasIdle = true;
                }
                else {
                    final TaskMode taskMode = task.getMode();
                    if (wasIdle) {
                        this.idleReset(taskMode);
                        wasIdle = false;
                    }
                    this.beforeTask(taskMode, task.submissionTime);
                    CoroutineScheduler.this.runSafely(task);
                    this.afterTask(taskMode);
                }
            }
            this.tryReleaseCpu$kotlinx_coroutines_core(WorkerState.TERMINATED);
        }
        
        private final void beforeTask(final TaskMode taskMode, final long taskSubmissionTime) {
            if (taskMode != TaskMode.NON_BLOCKING) {
                final CoroutineScheduler this_$iv = CoroutineScheduler.this;
                final int $i$f$incrementBlockingWorkers = 0;
                CoroutineScheduler.controlState$FU.addAndGet(this_$iv, 2097152L);
                if (this.tryReleaseCpu$kotlinx_coroutines_core(WorkerState.BLOCKING)) {
                    CoroutineScheduler.this.requestCpuWorker();
                }
                return;
            }
            if (CoroutineScheduler.access$getCpuPermits$p(CoroutineScheduler.this).availablePermits() == 0) {
                return;
            }
            final long now = TasksKt.schedulerTimeSource.nanoTime();
            if (now - taskSubmissionTime >= TasksKt.WORK_STEALING_TIME_RESOLUTION_NS && now - this.lastExhaustionTime >= TasksKt.WORK_STEALING_TIME_RESOLUTION_NS * 5) {
                this.lastExhaustionTime = now;
                CoroutineScheduler.this.requestCpuWorker();
            }
        }
        
        private final void afterTask(final TaskMode taskMode) {
            if (taskMode != TaskMode.NON_BLOCKING) {
                final CoroutineScheduler this_$iv = CoroutineScheduler.this;
                final int $i$f$decrementBlockingWorkers = 0;
                CoroutineScheduler.controlState$FU.addAndGet(this_$iv, -2097152L);
                final WorkerState currentState = this.state;
                if (currentState != WorkerState.TERMINATED) {
                    if (DebugKt.getASSERTIONS_ENABLED()) {
                        final int n = 0;
                        if (currentState != WorkerState.BLOCKING) {
                            throw new AssertionError();
                        }
                    }
                    this.state = WorkerState.RETIRING;
                }
            }
        }
        
        public final int nextInt$kotlinx_coroutines_core(final int upperBound) {
            this.rngState ^= this.rngState << 13;
            this.rngState ^= this.rngState >> 17;
            this.rngState ^= this.rngState << 5;
            final int mask = upperBound - 1;
            if ((mask & upperBound) == 0x0) {
                return this.rngState & mask;
            }
            return (this.rngState & Integer.MAX_VALUE) % upperBound;
        }
        
        private final void cpuWorkerIdle() {
            final int spins = this.spins;
            if (spins <= CoroutineScheduler.access$getMAX_YIELDS$cp()) {
                this.spins = spins + 1;
                if (spins >= CoroutineScheduler.access$getMAX_SPINS$cp()) {
                    Thread.yield();
                }
            }
            else {
                if (this.parkTimeNs < CoroutineScheduler.access$getMAX_PARK_TIME_NS$cp()) {
                    this.parkTimeNs = RangesKt___RangesKt.coerceAtMost(this.parkTimeNs * 3 >>> 1, CoroutineScheduler.access$getMAX_PARK_TIME_NS$cp());
                }
                this.tryReleaseCpu$kotlinx_coroutines_core(WorkerState.PARKING);
                this.doPark(this.parkTimeNs);
            }
        }
        
        private final void blockingWorkerIdle() {
            this.tryReleaseCpu$kotlinx_coroutines_core(WorkerState.PARKING);
            if (!this.blockingQuiescence()) {
                return;
            }
            this.terminationState = 0;
            if (this.terminationDeadline == 0L) {
                this.terminationDeadline = System.nanoTime() + CoroutineScheduler.access$getIdleWorkerKeepAliveNs$p(CoroutineScheduler.this);
            }
            if (!this.doPark(CoroutineScheduler.access$getIdleWorkerKeepAliveNs$p(CoroutineScheduler.this))) {
                return;
            }
            if (System.nanoTime() - this.terminationDeadline >= 0L) {
                this.terminationDeadline = 0L;
                this.tryTerminateWorker();
            }
        }
        
        private final boolean doPark(final long nanos) {
            CoroutineScheduler.this.parkedWorkersStackPush(this);
            if (!this.blockingQuiescence()) {
                return false;
            }
            LockSupport.parkNanos(nanos);
            return true;
        }
        
        private final void tryTerminateWorker() {
            final Object lock$iv = CoroutineScheduler.access$getWorkers$p(CoroutineScheduler.this);
            final int $i$f$synchronized = 0;
            synchronized (lock$iv) {
                final int n = 0;
                if (CoroutineScheduler.this.isTerminated()) {
                    return;
                }
                if (CoroutineScheduler.this.getCreatedWorkers() <= CoroutineScheduler.access$getCorePoolSize$p(CoroutineScheduler.this)) {
                    return;
                }
                if (!this.blockingQuiescence()) {
                    return;
                }
                if (!Worker.terminationState$FU.compareAndSet(this, 0, 1)) {
                    return;
                }
                final int oldIndex = this.indexInArray;
                this.setIndexInArray(0);
                CoroutineScheduler.this.parkedWorkersStackTopUpdate(this, oldIndex, 0);
                final CoroutineScheduler this_$iv = CoroutineScheduler.this;
                final int $i$f$decrementCreatedWorkers = 0;
                final long state$iv$iv = CoroutineScheduler.controlState$FU.getAndDecrement(this_$iv);
                final int $i$f$createdWorkers = 0;
                final int lastIndex = (int)(state$iv$iv & 0x1FFFFFL);
                if (lastIndex != oldIndex) {
                    final Worker worker = CoroutineScheduler.access$getWorkers$p(CoroutineScheduler.this)[lastIndex];
                    if (worker == null) {
                        Intrinsics.throwNpe();
                    }
                    final Worker lastWorker = worker;
                    (CoroutineScheduler.access$getWorkers$p(CoroutineScheduler.this)[oldIndex] = lastWorker).setIndexInArray(oldIndex);
                    CoroutineScheduler.this.parkedWorkersStackTopUpdate(lastWorker, lastIndex, oldIndex);
                }
                CoroutineScheduler.access$getWorkers$p(CoroutineScheduler.this)[lastIndex] = null;
                final Unit instance = Unit.INSTANCE;
            }
            this.state = WorkerState.TERMINATED;
        }
        
        private final boolean blockingQuiescence() {
            final Task removeFirstWithModeOrNull = CoroutineScheduler.access$getGlobalQueue$p(CoroutineScheduler.this).removeFirstWithModeOrNull(TaskMode.PROBABLY_BLOCKING);
            if (removeFirstWithModeOrNull != null) {
                final Task it = removeFirstWithModeOrNull;
                final int n = 0;
                this.localQueue.add(it, CoroutineScheduler.access$getGlobalQueue$p(CoroutineScheduler.this));
                return false;
            }
            return true;
        }
        
        private final void idleReset(final TaskMode mode) {
            this.terminationDeadline = 0L;
            this.lastStealIndex = 0;
            if (this.state == WorkerState.PARKING) {
                if (DebugKt.getASSERTIONS_ENABLED()) {
                    final int n = 0;
                    if (mode != TaskMode.PROBABLY_BLOCKING) {
                        throw new AssertionError();
                    }
                }
                this.state = WorkerState.BLOCKING;
                this.parkTimeNs = CoroutineScheduler.access$getMIN_PARK_TIME_NS$cp();
            }
            this.spins = 0;
        }
        
        public final void idleResetBeforeUnpark() {
            this.parkTimeNs = CoroutineScheduler.access$getMIN_PARK_TIME_NS$cp();
            this.spins = 0;
        }
        
        @Nullable
        public final Task findTask$kotlinx_coroutines_core() {
            if (this.tryAcquireCpuPermit()) {
                return this.findTaskWithCpuPermit();
            }
            Task task;
            if ((task = this.localQueue.poll()) == null) {
                task = CoroutineScheduler.access$getGlobalQueue$p(CoroutineScheduler.this).removeFirstWithModeOrNull(TaskMode.PROBABLY_BLOCKING);
            }
            return task;
        }
        
        private final Task findTaskWithCpuPermit() {
            final boolean globalFirst = this.nextInt$kotlinx_coroutines_core(2 * CoroutineScheduler.access$getCorePoolSize$p(CoroutineScheduler.this)) == 0;
            if (globalFirst) {
                final Task removeFirstWithModeOrNull = CoroutineScheduler.access$getGlobalQueue$p(CoroutineScheduler.this).removeFirstWithModeOrNull(TaskMode.NON_BLOCKING);
                if (removeFirstWithModeOrNull != null) {
                    final Task it = removeFirstWithModeOrNull;
                    final int n = 0;
                    return it;
                }
            }
            final Task poll = this.localQueue.poll();
            if (poll != null) {
                final Task it = poll;
                final int n2 = 0;
                return it;
            }
            if (!globalFirst) {
                final Task task = CoroutineScheduler.access$getGlobalQueue$p(CoroutineScheduler.this).removeFirstOrNull();
                if (task != null) {
                    final Task it = task;
                    final int n3 = 0;
                    return it;
                }
            }
            return this.trySteal();
        }
        
        private final Task trySteal() {
            final int created = CoroutineScheduler.this.getCreatedWorkers();
            if (created < 2) {
                return null;
            }
            int stealIndex = this.lastStealIndex;
            if (stealIndex == 0) {
                stealIndex = this.nextInt$kotlinx_coroutines_core(created);
            }
            if (++stealIndex > created) {
                stealIndex = 1;
            }
            this.lastStealIndex = stealIndex;
            final Worker worker = CoroutineScheduler.access$getWorkers$p(CoroutineScheduler.this)[stealIndex];
            if (worker != null && worker != this && this.localQueue.trySteal(worker.localQueue, CoroutineScheduler.access$getGlobalQueue$p(CoroutineScheduler.this))) {
                return this.localQueue.poll();
            }
            return null;
        }
        
        private Worker() {
            this.setDaemon(true);
            this.localQueue = new WorkQueue();
            this.state = WorkerState.RETIRING;
            this.terminationState = 0;
            this.nextParkedWorker = CoroutineScheduler.access$getNOT_IN_STACK$cp();
            this.parkTimeNs = CoroutineScheduler.access$getMIN_PARK_TIME_NS$cp();
            this.rngState = CoroutineScheduler.access$getRandom$p(CoroutineScheduler.this).nextInt();
        }
        
        public Worker(final CoroutineScheduler $outer, final int index) {
            this();
            this.setIndexInArray(index);
        }
        
        static {
            terminationState$FU = AtomicIntegerFieldUpdater.newUpdater(Worker.class, "terminationState");
        }
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b" }, d2 = { "Lkotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState;", "", "(Ljava/lang/String;I)V", "CPU_ACQUIRED", "BLOCKING", "PARKING", "RETIRING", "TERMINATED", "kotlinx-coroutines-core" })
    public enum WorkerState
    {
        CPU_ACQUIRED, 
        BLOCKING, 
        PARKING, 
        RETIRING, 
        TERMINATED;
    }
}
