// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.sync;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlinx.coroutines.internal.SegmentQueue;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\u00020\tH\u0096@\u00f8\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\f\u001a\u00020\tH\u0082@\u00f8\u0001\u0000¢\u0006\u0004\b\f\u0010\u000bJ\r\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u00048V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u000eR\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001d\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001e" }, d2 = { "Lkotlinx/coroutines/sync/SemaphoreImpl;", "Lkotlinx/coroutines/sync/Semaphore;", "Lkotlinx/coroutines/internal/SegmentQueue;", "Lkotlinx/coroutines/sync/SemaphoreSegment;", "", "permits", "acquiredPermits", "<init>", "(II)V", "", "acquire", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addToQueueAndSuspend", "incPermits", "()I", "", "id", "prev", "newSegment", "(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", "release", "()V", "resumeNextFromQueue$kotlinx_coroutines_core", "resumeNextFromQueue", "", "tryAcquire", "()Z", "getAvailablePermits", "availablePermits", "I", "kotlinx-coroutines-core" })
final class SemaphoreImpl extends SegmentQueue<SemaphoreSegment> implements Semaphore
{
    private volatile int _availablePermits;
    private static final AtomicIntegerFieldUpdater _availablePermits$FU;
    volatile long enqIdx;
    static final AtomicLongFieldUpdater enqIdx$FU;
    private volatile long deqIdx;
    private static final AtomicLongFieldUpdater deqIdx$FU;
    private final int permits;
    
    @NotNull
    @Override
    public SemaphoreSegment newSegment(final long id, @Nullable final SemaphoreSegment prev) {
        return new SemaphoreSegment(id, prev);
    }
    
    @Override
    public int getAvailablePermits() {
        return Math.max(this._availablePermits, 0);
    }
    
    @Override
    public boolean tryAcquire() {
        final SemaphoreImpl $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final int p = $this$loop$iv._availablePermits;
            final int n = 0;
            if (p <= 0) {
                return false;
            }
            if (SemaphoreImpl._availablePermits$FU.compareAndSet(this, p, p - 1)) {
                return true;
            }
        }
    }
    
    @Nullable
    @Override
    public Object acquire(@NotNull final Continuation<? super Unit> $completion) {
        final int p = SemaphoreImpl._availablePermits$FU.getAndDecrement(this);
        if (p > 0) {
            return Unit.INSTANCE;
        }
        return this.addToQueueAndSuspend($completion);
    }
    
    @Override
    public void release() {
        final int p = this.incPermits();
        if (p >= 0) {
            return;
        }
        this.resumeNextFromQueue$kotlinx_coroutines_core();
    }
    
    public final int incPermits() {
        final SemaphoreImpl $this$getAndUpdate$iv = this;
        final int $i$f$getAndUpdate = 0;
        while (true) {
            final int cur;
            final int cur$iv = cur = $this$getAndUpdate$iv._availablePermits;
            final int n = 0;
            if (cur >= this.permits) {
                final int n2 = 0;
                throw new IllegalStateException(("The number of released permits cannot be greater than " + this.permits).toString());
            }
            final int upd$iv = cur + 1;
            if (SemaphoreImpl._availablePermits$FU.compareAndSet($this$getAndUpdate$iv, cur$iv, upd$iv)) {
                return cur$iv;
            }
        }
    }
    
    @Nullable
    final /* synthetic */ Object addToQueueAndSuspend(@NotNull final Continuation<? super Unit> $completion) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: istore_2        /* $i$f$suspendAtomicCancellableCoroutine */
        //     2: aload_1         /* $completion */
        //     3: astore_3        /* uCont$iv */
        //     4: iconst_0       
        //     5: istore          $i$a$-suspendCoroutineUninterceptedOrReturn-CancellableContinuationKt$suspendAtomicCancellableCoroutine$2$iv
        //     7: new             Lkotlinx/coroutines/CancellableContinuationImpl;
        //    10: dup            
        //    11: aload_3         /* uCont$iv */
        //    12: invokestatic    kotlin/coroutines/intrinsics/IntrinsicsKt.intercepted:(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
        //    15: iconst_0       
        //    16: invokespecial   kotlinx/coroutines/CancellableContinuationImpl.<init>:(Lkotlin/coroutines/Continuation;I)V
        //    19: astore          cancellable$iv
        //    21: aload           cancellable$iv
        //    23: checkcast       Lkotlinx/coroutines/CancellableContinuation;
        //    26: astore          cont
        //    28: iconst_0       
        //    29: istore          $i$a$-suspendAtomicCancellableCoroutine-SemaphoreImpl$addToQueueAndSuspend$2
        //    31: aload_0         /* this */
        //    32: invokestatic    kotlinx/coroutines/sync/SemaphoreImpl.access$getTail$p:(Lkotlinx/coroutines/sync/SemaphoreImpl;)Lkotlinx/coroutines/sync/SemaphoreSegment;
        //    35: astore          last
        //    37: aload_0         /* this */
        //    38: getstatic       kotlinx/coroutines/sync/SemaphoreImpl.enqIdx$FU:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;
        //    41: swap           
        //    42: invokevirtual   java/util/concurrent/atomic/AtomicLongFieldUpdater.getAndIncrement:(Ljava/lang/Object;)J
        //    45: lstore          enqIdx
        //    47: aload_0         /* this */
        //    48: aload           last
        //    50: lload           enqIdx
        //    52: invokestatic    kotlinx/coroutines/sync/SemaphoreKt.access$getSEGMENT_SIZE$p:()I
        //    55: i2l            
        //    56: ldiv           
        //    57: invokestatic    kotlinx/coroutines/sync/SemaphoreImpl.access$getSegment:(Lkotlinx/coroutines/sync/SemaphoreImpl;Lkotlinx/coroutines/sync/SemaphoreSegment;J)Lkotlinx/coroutines/sync/SemaphoreSegment;
        //    60: astore          segment
        //    62: lload           enqIdx
        //    64: invokestatic    kotlinx/coroutines/sync/SemaphoreKt.access$getSEGMENT_SIZE$p:()I
        //    67: i2l            
        //    68: lrem           
        //    69: l2i            
        //    70: istore          i
        //    72: aload           segment
        //    74: ifnull          127
        //    77: aload           segment
        //    79: astore          this_$iv
        //    81: iconst_0       
        //    82: istore          $i$f$get
        //    84: aload           this_$iv
        //    86: getfield        kotlinx/coroutines/sync/SemaphoreSegment.acquirers:Ljava/util/concurrent/atomic/AtomicReferenceArray;
        //    89: iload           i
        //    91: invokevirtual   java/util/concurrent/atomic/AtomicReferenceArray.get:(I)Ljava/lang/Object;
        //    94: invokestatic    kotlinx/coroutines/sync/SemaphoreKt.access$getRESUMED$p:()Lkotlinx/coroutines/internal/Symbol;
        //    97: if_acmpeq       127
        //   100: aload           segment
        //   102: astore          13
        //   104: aconst_null    
        //   105: astore          expected$iv
        //   107: iconst_0       
        //   108: istore          $i$f$cas
        //   110: aload           this_$iv
        //   112: getfield        kotlinx/coroutines/sync/SemaphoreSegment.acquirers:Ljava/util/concurrent/atomic/AtomicReferenceArray;
        //   115: iload           i
        //   117: aload           expected$iv
        //   119: aload           cont
        //   121: invokevirtual   java/util/concurrent/atomic/AtomicReferenceArray.compareAndSet:(ILjava/lang/Object;Ljava/lang/Object;)Z
        //   124: ifne            173
        //   127: aload           cont
        //   129: checkcast       Lkotlin/coroutines/Continuation;
        //   132: astore          13
        //   134: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   137: astore          14
        //   139: iconst_0       
        //   140: istore          15
        //   142: aload           13
        //   144: getstatic       kotlin/Result.Companion:Lkotlin/Result$Companion;
        //   147: astore          16
        //   149: astore          17
        //   151: iconst_0       
        //   152: istore          18
        //   154: aload           14
        //   156: invokestatic    kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   159: astore          19
        //   161: aload           17
        //   163: aload           19
        //   165: invokeinterface kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //   170: goto            214
        //   173: aload           cont
        //   175: new             Lkotlinx/coroutines/sync/CancelSemaphoreAcquisitionHandler;
        //   178: dup            
        //   179: aload_0         /* this */
        //   180: aload           segment
        //   182: iload           i
        //   184: invokespecial   kotlinx/coroutines/sync/CancelSemaphoreAcquisitionHandler.<init>:(Lkotlinx/coroutines/sync/SemaphoreImpl;Lkotlinx/coroutines/sync/SemaphoreSegment;I)V
        //   187: checkcast       Lkotlinx/coroutines/CancelHandlerBase;
        //   190: astore          13
        //   192: astore          20
        //   194: iconst_0       
        //   195: istore          $i$f$getAsHandler
        //   197: aload           $this$asHandler$iv
        //   199: checkcast       Lkotlin/jvm/functions/Function1;
        //   202: astore          21
        //   204: aload           20
        //   206: aload           21
        //   208: invokeinterface kotlinx/coroutines/CancellableContinuation.invokeOnCancellation:(Lkotlin/jvm/functions/Function1;)V
        //   213: nop            
        //   214: nop            
        //   215: aload           cancellable$iv
        //   217: invokevirtual   kotlinx/coroutines/CancellableContinuationImpl.getResult:()Ljava/lang/Object;
        //   220: nop            
        //   221: dup            
        //   222: invokestatic    kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED:()Ljava/lang/Object;
        //   225: if_acmpne       232
        //   228: aload_1         /* $completion */
        //   229: invokestatic    kotlin/coroutines/jvm/internal/DebugProbesKt.probeCoroutineSuspended:(Lkotlin/coroutines/Continuation;)V
        //   232: nop            
        //   233: areturn        
        //    Signature:
        //  (Lkotlin/coroutines/Continuation<-Lkotlin/Unit;>;)Ljava/lang/Object;
        //    StackMapTable: 00 04 FF 00 7F 00 0C 07 00 02 07 00 C4 01 07 00 C4 01 07 00 91 07 00 9C 01 07 00 3C 04 07 00 3C 01 00 00 FE 00 2D 07 00 3C 05 01 FF 00 28 00 0F 07 00 02 07 00 C4 01 07 00 C4 01 07 00 91 07 00 9C 01 07 00 3C 04 07 00 3C 01 07 00 82 00 01 00 00 51 07 00 82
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
    
    public final void resumeNextFromQueue$kotlinx_coroutines_core() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: aload_0         /* this */
        //     2: invokevirtual   kotlinx/coroutines/sync/SemaphoreImpl.getHead:()Lkotlinx/coroutines/internal/Segment;
        //     5: checkcast       Lkotlinx/coroutines/sync/SemaphoreSegment;
        //     8: astore_1        /* first */
        //     9: aload_0         /* this */
        //    10: getstatic       kotlinx/coroutines/sync/SemaphoreImpl.deqIdx$FU:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;
        //    13: swap           
        //    14: invokevirtual   java/util/concurrent/atomic/AtomicLongFieldUpdater.getAndIncrement:(Ljava/lang/Object;)J
        //    17: lstore_2        /* deqIdx */
        //    18: aload_0         /* this */
        //    19: aload_1         /* first */
        //    20: checkcast       Lkotlinx/coroutines/internal/Segment;
        //    23: lload_2         /* deqIdx */
        //    24: invokestatic    kotlinx/coroutines/sync/SemaphoreKt.access$getSEGMENT_SIZE$p:()I
        //    27: i2l            
        //    28: ldiv           
        //    29: invokevirtual   kotlinx/coroutines/sync/SemaphoreImpl.getSegmentAndMoveHead:(Lkotlinx/coroutines/internal/Segment;J)Lkotlinx/coroutines/internal/Segment;
        //    32: checkcast       Lkotlinx/coroutines/sync/SemaphoreSegment;
        //    35: dup            
        //    36: ifnull          42
        //    39: goto            46
        //    42: pop            
        //    43: goto            0
        //    46: astore          segment
        //    48: lload_2         /* deqIdx */
        //    49: invokestatic    kotlinx/coroutines/sync/SemaphoreKt.access$getSEGMENT_SIZE$p:()I
        //    52: i2l            
        //    53: lrem           
        //    54: l2i            
        //    55: istore          i
        //    57: aload           segment
        //    59: astore          7
        //    61: invokestatic    kotlinx/coroutines/sync/SemaphoreKt.access$getRESUMED$p:()Lkotlinx/coroutines/internal/Symbol;
        //    64: astore          value$iv
        //    66: iconst_0       
        //    67: istore          $i$f$getAndSet
        //    69: aload           this_$iv
        //    71: getfield        kotlinx/coroutines/sync/SemaphoreSegment.acquirers:Ljava/util/concurrent/atomic/AtomicReferenceArray;
        //    74: iload           i
        //    76: aload           value$iv
        //    78: invokevirtual   java/util/concurrent/atomic/AtomicReferenceArray.getAndSet:(ILjava/lang/Object;)Ljava/lang/Object;
        //    81: astore          cont
        //    83: aload           cont
        //    85: ifnonnull       89
        //    88: return         
        //    89: aload           cont
        //    91: invokestatic    kotlinx/coroutines/sync/SemaphoreKt.access$getCANCELLED$p:()Lkotlinx/coroutines/internal/Symbol;
        //    94: if_acmpne       100
        //    97: goto            0
        //   100: aload           cont
        //   102: checkcast       Lkotlinx/coroutines/CancellableContinuation;
        //   105: checkcast       Lkotlin/coroutines/Continuation;
        //   108: astore          7
        //   110: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   113: astore          8
        //   115: iconst_0       
        //   116: istore          9
        //   118: aload           7
        //   120: getstatic       kotlin/Result.Companion:Lkotlin/Result$Companion;
        //   123: astore          10
        //   125: astore          11
        //   127: iconst_0       
        //   128: istore          12
        //   130: aload           8
        //   132: invokestatic    kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   135: astore          13
        //   137: aload           11
        //   139: aload           13
        //   141: invokeinterface kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //   146: return         
        //    StackMapTable: 00 05 00 FF 00 29 00 03 07 00 02 07 00 3C 04 00 01 07 00 3C 43 07 00 3C FF 00 2A 00 09 07 00 02 07 00 3C 04 07 00 3C 01 07 00 82 07 00 3C 07 01 0F 01 00 00 0A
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
    
    public SemaphoreImpl(final int permits, final int acquiredPermits) {
        this.permits = permits;
        if (this.permits <= 0) {
            final int n = 0;
            throw new IllegalArgumentException(("Semaphore should have at least 1 permit, but had " + this.permits).toString());
        }
        final int permits2 = this.permits;
        boolean b = false;
        Label_0100: {
            if (0 <= acquiredPermits) {
                if (permits2 >= acquiredPermits) {
                    b = true;
                    break Label_0100;
                }
            }
            b = false;
        }
        if (!b) {
            final int n2 = 0;
            throw new IllegalArgumentException(("The number of acquired permits should be in 0.." + this.permits).toString());
        }
        this._availablePermits = this.permits - acquiredPermits;
        this.enqIdx = 0L;
        this.deqIdx = 0L;
    }
    
    static {
        _availablePermits$FU = AtomicIntegerFieldUpdater.newUpdater(SemaphoreImpl.class, "_availablePermits");
        enqIdx$FU = AtomicLongFieldUpdater.newUpdater(SemaphoreImpl.class, "enqIdx");
        deqIdx$FU = AtomicLongFieldUpdater.newUpdater(SemaphoreImpl.class, "deqIdx");
    }
}
