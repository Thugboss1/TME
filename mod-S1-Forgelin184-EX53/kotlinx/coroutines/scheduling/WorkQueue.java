// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.scheduling;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0013\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0013\u0010\u0014J(\u0010\u0017\u001a\u0004\u0018\u00010\u00042\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\u0015H\u0082\b¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001c\u001a\u00020\u0019H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010 \u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b \u0010!J'\u0010$\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b$\u0010%R\u001e\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040&8\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010*\u001a\u00020\u00198@@\u0000X\u0080\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\u001b¨\u0006+" }, d2 = { "Lkotlinx/coroutines/scheduling/WorkQueue;", "", "<init>", "()V", "Lkotlinx/coroutines/scheduling/Task;", "task", "Lkotlinx/coroutines/scheduling/GlobalQueue;", "globalQueue", "", "add", "(Lkotlinx/coroutines/scheduling/Task;Lkotlinx/coroutines/scheduling/GlobalQueue;)Z", "addLast", "", "addToGlobalQueue", "(Lkotlinx/coroutines/scheduling/GlobalQueue;Lkotlinx/coroutines/scheduling/Task;)V", "offloadAllWork$kotlinx_coroutines_core", "(Lkotlinx/coroutines/scheduling/GlobalQueue;)V", "offloadAllWork", "offloadWork", "poll", "()Lkotlinx/coroutines/scheduling/Task;", "Lkotlin/Function1;", "predicate", "pollExternal", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/scheduling/Task;", "", "size$kotlinx_coroutines_core", "()I", "size", "tryAddLast", "(Lkotlinx/coroutines/scheduling/Task;)Z", "victim", "trySteal", "(Lkotlinx/coroutines/scheduling/WorkQueue;Lkotlinx/coroutines/scheduling/GlobalQueue;)Z", "", "time", "tryStealLastScheduled", "(JLkotlinx/coroutines/scheduling/WorkQueue;Lkotlinx/coroutines/scheduling/GlobalQueue;)Z", "Ljava/util/concurrent/atomic/AtomicReferenceArray;", "buffer", "Ljava/util/concurrent/atomic/AtomicReferenceArray;", "getBufferSize$kotlinx_coroutines_core", "bufferSize", "kotlinx-coroutines-core" })
public final class WorkQueue
{
    private final AtomicReferenceArray<Task> buffer;
    private volatile Object lastScheduledTask;
    private static final AtomicReferenceFieldUpdater lastScheduledTask$FU;
    volatile int producerIndex;
    static final AtomicIntegerFieldUpdater producerIndex$FU;
    volatile int consumerIndex;
    static final AtomicIntegerFieldUpdater consumerIndex$FU;
    
    public final int getBufferSize$kotlinx_coroutines_core() {
        return this.producerIndex - this.consumerIndex;
    }
    
    @Nullable
    public final Task poll() {
        Task task;
        if ((task = WorkQueue.lastScheduledTask$FU.getAndSet(this, null)) == null) {
            final WorkQueue this_$iv = this;
            final int $i$f$pollExternal = 0;
            while (true) {
                final int tailLocal$iv = this_$iv.consumerIndex;
                if (tailLocal$iv - this_$iv.producerIndex == 0) {
                    task = null;
                    break;
                }
                final int index$iv = tailLocal$iv & 0x7F;
                final Task task2 = access$getBuffer$p(this_$iv).get(index$iv);
                if (task2 == null) {
                    continue;
                }
                final Task it;
                final Task element$iv = it = task2;
                if (!true) {
                    task = null;
                    break;
                }
                if (WorkQueue.consumerIndex$FU.compareAndSet(this_$iv, tailLocal$iv, tailLocal$iv + 1)) {
                    task = access$getBuffer$p(this_$iv).getAndSet(index$iv, null);
                    break;
                }
            }
        }
        return task;
    }
    
    public final boolean add(@NotNull final Task task, @NotNull final GlobalQueue globalQueue) {
        Intrinsics.checkParameterIsNotNull(task, "task");
        Intrinsics.checkParameterIsNotNull(globalQueue, "globalQueue");
        final Task task2 = WorkQueue.lastScheduledTask$FU.getAndSet(this, task);
        if (task2 != null) {
            final Task previous = task2;
            return this.addLast(previous, globalQueue);
        }
        return true;
    }
    
    public final boolean addLast(@NotNull final Task task, @NotNull final GlobalQueue globalQueue) {
        Intrinsics.checkParameterIsNotNull(task, "task");
        Intrinsics.checkParameterIsNotNull(globalQueue, "globalQueue");
        boolean noOffloadingHappened = true;
        while (!this.tryAddLast(task)) {
            this.offloadWork(globalQueue);
            noOffloadingHappened = false;
        }
        return noOffloadingHappened;
    }
    
    public final boolean trySteal(@NotNull final WorkQueue victim, @NotNull final GlobalQueue globalQueue) {
        Intrinsics.checkParameterIsNotNull(victim, "victim");
        Intrinsics.checkParameterIsNotNull(globalQueue, "globalQueue");
        final long time = TasksKt.schedulerTimeSource.nanoTime();
        final int bufferSize = victim.getBufferSize$kotlinx_coroutines_core();
        if (bufferSize == 0) {
            return this.tryStealLastScheduled(time, victim, globalQueue);
        }
        boolean wasStolen = false;
        for (int coerceAtLeast = RangesKt___RangesKt.coerceAtLeast(bufferSize / 2, 1), i = 0; i < coerceAtLeast; ++i) {
            final int it = i;
            final int n = 0;
            final WorkQueue this_$iv = victim;
            final int $i$f$pollExternal = 0;
            Task task4;
            Task task3;
            while (true) {
                final int tailLocal$iv = this_$iv.consumerIndex;
                if (tailLocal$iv - this_$iv.producerIndex == 0) {
                    task3 = (task4 = null);
                    break;
                }
                final int index$iv = tailLocal$iv & 0x7F;
                final Task task5 = access$getBuffer$p(this_$iv).get(index$iv);
                if (task5 == null) {
                    continue;
                }
                final Task task;
                final Task element$iv = task = task5;
                final int n2 = 0;
                if (time - task.submissionTime < TasksKt.WORK_STEALING_TIME_RESOLUTION_NS && victim.getBufferSize$kotlinx_coroutines_core() <= TasksKt.QUEUE_SIZE_OFFLOAD_THRESHOLD) {
                    task3 = (task4 = null);
                    break;
                }
                if (WorkQueue.consumerIndex$FU.compareAndSet(this_$iv, tailLocal$iv, tailLocal$iv + 1)) {
                    task3 = (task4 = access$getBuffer$p(this_$iv).getAndSet(index$iv, null));
                    break;
                }
            }
            if (task4 == null) {
                return wasStolen;
            }
            final Task task2 = task3;
            wasStolen = true;
            this.add(task2, globalQueue);
        }
        return wasStolen;
    }
    
    private final boolean tryStealLastScheduled(final long time, final WorkQueue victim, final GlobalQueue globalQueue) {
        final Task task = (Task)victim.lastScheduledTask;
        if (task == null) {
            return false;
        }
        final Task lastScheduled = task;
        if (time - lastScheduled.submissionTime < TasksKt.WORK_STEALING_TIME_RESOLUTION_NS) {
            return false;
        }
        if (WorkQueue.lastScheduledTask$FU.compareAndSet(victim, lastScheduled, null)) {
            this.add(lastScheduled, globalQueue);
            return true;
        }
        return false;
    }
    
    public final int size$kotlinx_coroutines_core() {
        return (this.lastScheduledTask != null) ? (this.getBufferSize$kotlinx_coroutines_core() + 1) : this.getBufferSize$kotlinx_coroutines_core();
    }
    
    private final void offloadWork(final GlobalQueue globalQueue) {
        for (int coerceAtLeast = RangesKt___RangesKt.coerceAtLeast(this.getBufferSize$kotlinx_coroutines_core() / 2, 1), i = 0; i < coerceAtLeast; ++i) {
            final int it = i;
            final int n = 0;
            final WorkQueue this_$iv = this;
            final int $i$f$pollExternal = 0;
            Task task3;
            Task task2;
            while (true) {
                final int tailLocal$iv = this_$iv.consumerIndex;
                if (tailLocal$iv - this_$iv.producerIndex == 0) {
                    task2 = (task3 = null);
                    break;
                }
                final int index$iv = tailLocal$iv & 0x7F;
                final Task task4 = access$getBuffer$p(this_$iv).get(index$iv);
                if (task4 == null) {
                    continue;
                }
                final Task it2;
                final Task element$iv = it2 = task4;
                if (!true) {
                    task2 = (task3 = null);
                    break;
                }
                if (WorkQueue.consumerIndex$FU.compareAndSet(this_$iv, tailLocal$iv, tailLocal$iv + 1)) {
                    task2 = (task3 = access$getBuffer$p(this_$iv).getAndSet(index$iv, null));
                    break;
                }
            }
            if (task3 == null) {
                return;
            }
            final Task task = task2;
            this.addToGlobalQueue(globalQueue, task);
        }
    }
    
    private final void addToGlobalQueue(final GlobalQueue globalQueue, final Task task) {
        if (!globalQueue.addLast(task)) {
            final int n = 0;
            throw new IllegalStateException("GlobalQueue could not be closed yet".toString());
        }
    }
    
    public final void offloadAllWork$kotlinx_coroutines_core(@NotNull final GlobalQueue globalQueue) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "globalQueue"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: getstatic       kotlinx/coroutines/scheduling/WorkQueue.lastScheduledTask$FU:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;
        //    10: swap           
        //    11: aconst_null    
        //    12: invokevirtual   java/util/concurrent/atomic/AtomicReferenceFieldUpdater.getAndSet:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //    15: checkcast       Lkotlinx/coroutines/scheduling/Task;
        //    18: dup            
        //    19: ifnull          44
        //    22: astore_2       
        //    23: iconst_0       
        //    24: istore_3       
        //    25: iconst_0       
        //    26: istore          4
        //    28: aload_2        
        //    29: astore          it
        //    31: iconst_0       
        //    32: istore          $i$a$-let-WorkQueue$offloadAllWork$1
        //    34: aload_0         /* this */
        //    35: aload_1         /* globalQueue */
        //    36: aload           it
        //    38: invokespecial   kotlinx/coroutines/scheduling/WorkQueue.addToGlobalQueue:(Lkotlinx/coroutines/scheduling/GlobalQueue;Lkotlinx/coroutines/scheduling/Task;)V
        //    41: goto            45
        //    44: pop            
        //    45: nop            
        //    46: aload_0         /* this */
        //    47: aload_1         /* globalQueue */
        //    48: aload_0         /* this */
        //    49: astore_2       
        //    50: astore          10
        //    52: astore          9
        //    54: iconst_0       
        //    55: istore          $i$f$pollExternal
        //    57: nop            
        //    58: aload_2         /* this_$iv */
        //    59: getfield        kotlinx/coroutines/scheduling/WorkQueue.consumerIndex:I
        //    62: istore          tailLocal$iv
        //    64: iload           tailLocal$iv
        //    66: aload_2         /* this_$iv */
        //    67: getfield        kotlinx/coroutines/scheduling/WorkQueue.producerIndex:I
        //    70: isub           
        //    71: ifne            78
        //    74: aconst_null    
        //    75: goto            158
        //    78: iload           tailLocal$iv
        //    80: bipush          127
        //    82: iand           
        //    83: istore          index$iv
        //    85: aload_2         /* this_$iv */
        //    86: invokestatic    kotlinx/coroutines/scheduling/WorkQueue.access$getBuffer$p:(Lkotlinx/coroutines/scheduling/WorkQueue;)Ljava/util/concurrent/atomic/AtomicReferenceArray;
        //    89: iload           index$iv
        //    91: invokevirtual   java/util/concurrent/atomic/AtomicReferenceArray.get:(I)Ljava/lang/Object;
        //    94: checkcast       Lkotlinx/coroutines/scheduling/Task;
        //    97: dup            
        //    98: ifnull          104
        //   101: goto            108
        //   104: pop            
        //   105: goto            57
        //   108: astore          element$iv
        //   110: aload           element$iv
        //   112: astore          it
        //   114: iconst_1       
        //   115: ifne            122
        //   118: aconst_null    
        //   119: goto            158
        //   122: aload_2         /* this_$iv */
        //   123: getstatic       kotlinx/coroutines/scheduling/WorkQueue.consumerIndex$FU:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;
        //   126: swap           
        //   127: iload           tailLocal$iv
        //   129: iload           tailLocal$iv
        //   131: iconst_1       
        //   132: iadd           
        //   133: invokevirtual   java/util/concurrent/atomic/AtomicIntegerFieldUpdater.compareAndSet:(Ljava/lang/Object;II)Z
        //   136: ifeq            155
        //   139: aload_2         /* this_$iv */
        //   140: invokestatic    kotlinx/coroutines/scheduling/WorkQueue.access$getBuffer$p:(Lkotlinx/coroutines/scheduling/WorkQueue;)Ljava/util/concurrent/atomic/AtomicReferenceArray;
        //   143: iload           index$iv
        //   145: aconst_null    
        //   146: invokevirtual   java/util/concurrent/atomic/AtomicReferenceArray.getAndSet:(ILjava/lang/Object;)Ljava/lang/Object;
        //   149: checkcast       Lkotlinx/coroutines/scheduling/Task;
        //   152: goto            158
        //   155: goto            57
        //   158: astore          11
        //   160: aload           9
        //   162: aload           10
        //   164: aload           11
        //   166: dup            
        //   167: ifnull          173
        //   170: goto            175
        //   173: pop            
        //   174: return         
        //   175: invokespecial   kotlinx/coroutines/scheduling/WorkQueue.addToGlobalQueue:(Lkotlinx/coroutines/scheduling/GlobalQueue;Lkotlinx/coroutines/scheduling/Task;)V
        //   178: goto            45
        //    StackMapTable: 00 0B 6C 07 00 54 00 FF 00 0B 00 0B 07 00 02 07 00 9C 07 00 02 00 01 00 00 00 00 07 00 02 07 00 9C 00 00 FF 00 14 00 0B 07 00 02 07 00 9C 07 00 02 00 01 01 00 00 00 07 00 02 07 00 9C 00 00 FF 00 19 00 0B 07 00 02 07 00 9C 07 00 02 00 01 01 01 00 00 07 00 02 07 00 9C 00 01 07 00 54 43 07 00 54 FF 00 0D 00 0B 07 00 02 07 00 9C 07 00 02 00 01 01 01 07 00 54 07 00 54 07 00 02 07 00 9C 00 00 20 FF 00 02 00 0B 07 00 02 07 00 9C 07 00 02 00 01 01 00 00 00 07 00 02 07 00 9C 00 01 07 00 54 FF 00 0E 00 0C 07 00 02 07 00 9C 07 00 02 00 01 01 00 00 00 07 00 02 07 00 9C 07 00 54 00 03 07 00 02 07 00 9C 07 00 54 FF 00 01 00 0C 07 00 02 07 00 9C 07 00 02 00 01 01 00 00 00 07 00 02 07 00 9C 07 00 54 00 03 07 00 02 07 00 9C 07 00 54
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
    
    private final Task pollExternal(final Function1<? super Task, Boolean> predicate) {
        final int $i$f$pollExternal = 0;
        while (true) {
            final int tailLocal = this.consumerIndex;
            if (tailLocal - this.producerIndex == 0) {
                return null;
            }
            final int index = tailLocal & 0x7F;
            final Task task = access$getBuffer$p(this).get(index);
            if (task == null) {
                continue;
            }
            final Task element = task;
            if (!predicate.invoke(element)) {
                return null;
            }
            if (WorkQueue.consumerIndex$FU.compareAndSet(this, tailLocal, tailLocal + 1)) {
                return access$getBuffer$p(this).getAndSet(index, null);
            }
        }
    }
    
    private final boolean tryAddLast(final Task task) {
        if (this.getBufferSize$kotlinx_coroutines_core() == 127) {
            return false;
        }
        final int headLocal = this.producerIndex;
        final int nextIndex = headLocal & 0x7F;
        if (this.buffer.get(nextIndex) != null) {
            return false;
        }
        this.buffer.lazySet(nextIndex, task);
        WorkQueue.producerIndex$FU.incrementAndGet(this);
        return true;
    }
    
    public WorkQueue() {
        this.buffer = new AtomicReferenceArray<Task>(128);
        this.lastScheduledTask = null;
        this.producerIndex = 0;
        this.consumerIndex = 0;
    }
    
    public static final /* synthetic */ AtomicReferenceArray access$getBuffer$p(final WorkQueue $this) {
        return $this.buffer;
    }
    
    static {
        lastScheduledTask$FU = AtomicReferenceFieldUpdater.newUpdater(WorkQueue.class, Object.class, "lastScheduledTask");
        producerIndex$FU = AtomicIntegerFieldUpdater.newUpdater(WorkQueue.class, "producerIndex");
        consumerIndex$FU = AtomicIntegerFieldUpdater.newUpdater(WorkQueue.class, "consumerIndex");
    }
}
