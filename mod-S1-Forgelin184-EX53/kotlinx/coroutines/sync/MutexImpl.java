// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.sync;

import kotlin.coroutines.ContinuationKt;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.internal.LockFreeLinkedListHead;
import kotlinx.coroutines.internal.AtomicOp;
import kotlin.jvm.JvmField;
import kotlinx.coroutines.DisposableHandle;
import kotlin.TypeCastException;
import kotlinx.coroutines.internal.LockFreeLinkedListKt;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import kotlinx.coroutines.selects.SelectKt;
import kotlinx.coroutines.intrinsics.UndispatchedKt;
import kotlinx.coroutines.internal.AtomicDesc;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.selects.SelectInstance;
import org.jetbrains.annotations.NotNull;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.Nullable;
import kotlinx.coroutines.internal.OpDescriptor;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlinx.coroutines.selects.SelectClause2;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0000\u0018\u00002\u00020\u00012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00010\u0002:\u0006$%&'()B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u0003H\u0096@\u00f8\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000e\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u0003H\u0082@\u00f8\u0001\u0000¢\u0006\u0004\b\u000e\u0010\rJT\u0010\u0015\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00102\b\u0010\b\u001a\u0004\u0018\u00010\u00032\"\u0010\u0014\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0012H\u0016\u00f8\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u001a\u0010\nJ\u0019\u0010\u001b\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001d\u001a\u00020\u00048V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010 \u001a\u00020\u00048@@\u0000X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001eR$\u0010#\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00010\u00028V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006*" }, d2 = { "Lkotlinx/coroutines/sync/MutexImpl;", "Lkotlinx/coroutines/sync/Mutex;", "Lkotlinx/coroutines/selects/SelectClause2;", "", "", "locked", "<init>", "(Z)V", "owner", "holdsLock", "(Ljava/lang/Object;)Z", "", "lock", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lockSuspend", "R", "Lkotlinx/coroutines/selects/SelectInstance;", "select", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "block", "registerSelectClause2", "(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "", "toString", "()Ljava/lang/String;", "tryLock", "unlock", "(Ljava/lang/Object;)V", "isLocked", "()Z", "isLockedEmptyQueueState$kotlinx_coroutines_core", "isLockedEmptyQueueState", "getOnLock", "()Lkotlinx/coroutines/selects/SelectClause2;", "onLock", "LockCont", "LockSelect", "LockWaiter", "LockedQueue", "TryLockDesc", "UnlockOp", "kotlinx-coroutines-core" })
public final class MutexImpl implements Mutex, SelectClause2<Object, Mutex>
{
    volatile Object _state;
    static final AtomicReferenceFieldUpdater _state$FU;
    
    @Override
    public boolean isLocked() {
        final MutexImpl $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final Object state = $this$loop$iv._state;
            final int n = 0;
            final Object o = state;
            if (o instanceof Empty) {
                return ((Empty)state).locked != MutexKt.access$getUNLOCKED$p();
            }
            if (o instanceof LockedQueue) {
                return true;
            }
            if (!(o instanceof OpDescriptor)) {
                throw new IllegalStateException(("Illegal state " + state).toString());
            }
            ((OpDescriptor)state).perform(this);
        }
    }
    
    public final boolean isLockedEmptyQueueState$kotlinx_coroutines_core() {
        final Object state = this._state;
        return state instanceof LockedQueue && ((LockedQueue)state).isEmpty();
    }
    
    @Override
    public boolean tryLock(@Nullable final Object owner) {
        final MutexImpl $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final Object state = $this$loop$iv._state;
            final int n = 0;
            final Object o = state;
            if (o instanceof Empty) {
                if (((Empty)state).locked != MutexKt.access$getUNLOCKED$p()) {
                    return false;
                }
                final Empty update = (owner == null) ? MutexKt.access$getEMPTY_LOCKED$p() : new Empty(owner);
                if (MutexImpl._state$FU.compareAndSet(this, state, update)) {
                    return true;
                }
                continue;
            }
            else if (o instanceof LockedQueue) {
                if (((LockedQueue)state).owner == owner) {
                    final int n2 = 0;
                    throw new IllegalStateException(("Already locked by " + owner).toString());
                }
                return false;
            }
            else {
                if (!(o instanceof OpDescriptor)) {
                    throw new IllegalStateException(("Illegal state " + state).toString());
                }
                ((OpDescriptor)state).perform(this);
            }
        }
    }
    
    @Nullable
    @Override
    public Object lock(@Nullable final Object owner, @NotNull final Continuation<? super Unit> $completion) {
        if (this.tryLock(owner)) {
            return Unit.INSTANCE;
        }
        return this.lockSuspend(owner, $completion);
    }
    
    @Nullable
    final /* synthetic */ Object lockSuspend(@Nullable final Object owner, @NotNull final Continuation<? super Unit> $completion) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: istore_3        /* $i$f$suspendAtomicCancellableCoroutine */
        //     2: aload_2         /* $completion */
        //     3: astore          uCont$iv
        //     5: iconst_0       
        //     6: istore          $i$a$-suspendCoroutineUninterceptedOrReturn-CancellableContinuationKt$suspendAtomicCancellableCoroutine$2$iv
        //     8: new             Lkotlinx/coroutines/CancellableContinuationImpl;
        //    11: dup            
        //    12: aload           uCont$iv
        //    14: invokestatic    kotlin/coroutines/intrinsics/IntrinsicsKt.intercepted:(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
        //    17: iconst_0       
        //    18: invokespecial   kotlinx/coroutines/CancellableContinuationImpl.<init>:(Lkotlin/coroutines/Continuation;I)V
        //    21: astore          cancellable$iv
        //    23: aload           cancellable$iv
        //    25: checkcast       Lkotlinx/coroutines/CancellableContinuation;
        //    28: astore          cont
        //    30: iconst_0       
        //    31: istore          $i$a$-suspendAtomicCancellableCoroutine-MutexImpl$lockSuspend$2
        //    33: new             Lkotlinx/coroutines/sync/MutexImpl$LockCont;
        //    36: dup            
        //    37: aload_1         /* owner */
        //    38: aload           cont
        //    40: invokespecial   kotlinx/coroutines/sync/MutexImpl$LockCont.<init>:(Ljava/lang/Object;Lkotlinx/coroutines/CancellableContinuation;)V
        //    43: astore          waiter
        //    45: aload_0         /* this */
        //    46: astore          $this$loop$iv
        //    48: iconst_0       
        //    49: istore          $i$f$loop
        //    51: nop            
        //    52: aload           $this$loop$iv
        //    54: getfield        kotlinx/coroutines/sync/MutexImpl._state:Ljava/lang/Object;
        //    57: astore          state
        //    59: iconst_0       
        //    60: istore          $i$a$-loop-MutexImpl$lockSuspend$2$1
        //    62: aload           state
        //    64: astore          14
        //    66: aload           14
        //    68: instanceof      Lkotlinx/coroutines/sync/Empty;
        //    71: ifeq            201
        //    74: aload           state
        //    76: checkcast       Lkotlinx/coroutines/sync/Empty;
        //    79: getfield        kotlinx/coroutines/sync/Empty.locked:Ljava/lang/Object;
        //    82: invokestatic    kotlinx/coroutines/sync/MutexKt.access$getUNLOCKED$p:()Lkotlinx/coroutines/internal/Symbol;
        //    85: if_acmpeq       117
        //    88: aload_0         /* this */
        //    89: getstatic       kotlinx/coroutines/sync/MutexImpl._state$FU:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;
        //    92: swap           
        //    93: aload           state
        //    95: new             Lkotlinx/coroutines/sync/MutexImpl$LockedQueue;
        //    98: dup            
        //    99: aload           state
        //   101: checkcast       Lkotlinx/coroutines/sync/Empty;
        //   104: getfield        kotlinx/coroutines/sync/Empty.locked:Ljava/lang/Object;
        //   107: invokespecial   kotlinx/coroutines/sync/MutexImpl$LockedQueue.<init>:(Ljava/lang/Object;)V
        //   110: invokevirtual   java/util/concurrent/atomic/AtomicReferenceFieldUpdater.compareAndSet:(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z
        //   113: pop            
        //   114: goto            481
        //   117: aload_1         /* owner */
        //   118: ifnonnull       127
        //   121: invokestatic    kotlinx/coroutines/sync/MutexKt.access$getEMPTY_LOCKED$p:()Lkotlinx/coroutines/sync/Empty;
        //   124: goto            135
        //   127: new             Lkotlinx/coroutines/sync/Empty;
        //   130: dup            
        //   131: aload_1         /* owner */
        //   132: invokespecial   kotlinx/coroutines/sync/Empty.<init>:(Ljava/lang/Object;)V
        //   135: astore          update
        //   137: aload_0         /* this */
        //   138: getstatic       kotlinx/coroutines/sync/MutexImpl._state$FU:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;
        //   141: swap           
        //   142: aload           state
        //   144: aload           update
        //   146: invokevirtual   java/util/concurrent/atomic/AtomicReferenceFieldUpdater.compareAndSet:(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z
        //   149: ifeq            198
        //   152: aload           cont
        //   154: checkcast       Lkotlin/coroutines/Continuation;
        //   157: astore          16
        //   159: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   162: astore          17
        //   164: iconst_0       
        //   165: istore          18
        //   167: aload           16
        //   169: getstatic       kotlin/Result.Companion:Lkotlin/Result$Companion;
        //   172: astore          19
        //   174: astore          20
        //   176: iconst_0       
        //   177: istore          21
        //   179: aload           17
        //   181: invokestatic    kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   184: astore          22
        //   186: aload           20
        //   188: aload           22
        //   190: invokeinterface kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //   195: goto            485
        //   198: goto            481
        //   201: aload           14
        //   203: instanceof      Lkotlinx/coroutines/sync/MutexImpl$LockedQueue;
        //   206: ifeq            419
        //   209: aload           state
        //   211: checkcast       Lkotlinx/coroutines/sync/MutexImpl$LockedQueue;
        //   214: getfield        kotlinx/coroutines/sync/MutexImpl$LockedQueue.owner:Ljava/lang/Object;
        //   217: astore          curOwner
        //   219: aload           curOwner
        //   221: aload_1         /* owner */
        //   222: if_acmpeq       229
        //   225: iconst_1       
        //   226: goto            230
        //   229: iconst_0       
        //   230: istore          16
        //   232: iconst_0       
        //   233: istore          17
        //   235: iconst_0       
        //   236: istore          18
        //   238: iload           16
        //   240: ifne            283
        //   243: iconst_0       
        //   244: istore          $i$a$-check-MutexImpl$lockSuspend$2$1$1
        //   246: new             Ljava/lang/StringBuilder;
        //   249: dup            
        //   250: invokespecial   java/lang/StringBuilder.<init>:()V
        //   253: ldc             "Already locked by "
        //   255: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   258: aload_1         /* owner */
        //   259: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   262: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   265: astore          18
        //   267: new             Ljava/lang/IllegalStateException;
        //   270: dup            
        //   271: aload           18
        //   273: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   276: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   279: checkcast       Ljava/lang/Throwable;
        //   282: athrow         
        //   283: aload           state
        //   285: checkcast       Lkotlinx/coroutines/sync/MutexImpl$LockedQueue;
        //   288: astore          16
        //   290: aload           waiter
        //   292: checkcast       Lkotlinx/coroutines/internal/LockFreeLinkedListNode;
        //   295: astore          node$iv
        //   297: iconst_0       
        //   298: istore          $i$f$addLastIf
        //   300: aload           this_$iv
        //   302: astore          this_$iv$iv
        //   304: iconst_0       
        //   305: istore          $i$f$makeCondAddOp
        //   307: new             Lkotlinx/coroutines/sync/MutexImpl$lockSuspend$$inlined$suspendAtomicCancellableCoroutine$lambda$1;
        //   310: dup            
        //   311: aload           node$iv
        //   313: aload           node$iv
        //   315: aload           state
        //   317: aload           cont
        //   319: aload           waiter
        //   321: aload_0         /* this */
        //   322: aload_1         /* owner */
        //   323: invokespecial   kotlinx/coroutines/sync/MutexImpl$lockSuspend$$inlined$suspendAtomicCancellableCoroutine$lambda$1.<init>:(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Ljava/lang/Object;Lkotlinx/coroutines/CancellableContinuation;Lkotlinx/coroutines/sync/MutexImpl$LockCont;Lkotlinx/coroutines/sync/MutexImpl;Ljava/lang/Object;)V
        //   326: checkcast       Lkotlinx/coroutines/internal/LockFreeLinkedListNode$CondAddOp;
        //   329: nop            
        //   330: astore          condAdd$iv
        //   332: nop            
        //   333: aload           this_$iv
        //   335: invokevirtual   kotlinx/coroutines/internal/LockFreeLinkedListNode.getPrev:()Ljava/lang/Object;
        //   338: dup            
        //   339: ifnonnull       352
        //   342: new             Lkotlin/TypeCastException;
        //   345: dup            
        //   346: ldc             "null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */"
        //   348: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //   351: athrow         
        //   352: checkcast       Lkotlinx/coroutines/internal/LockFreeLinkedListNode;
        //   355: astore          prev$iv
        //   357: aload           prev$iv
        //   359: aload           node$iv
        //   361: aload           this_$iv
        //   363: aload           condAdd$iv
        //   365: invokevirtual   kotlinx/coroutines/internal/LockFreeLinkedListNode.tryCondAddNext:(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/LockFreeLinkedListNode;Lkotlinx/coroutines/internal/LockFreeLinkedListNode$CondAddOp;)I
        //   368: tableswitch {
        //                2: 392
        //                3: 396
        //          default: 400
        //        }
        //   392: iconst_1       
        //   393: goto            403
        //   396: iconst_0       
        //   397: goto            403
        //   400: goto            332
        //   403: ifeq            481
        //   406: aload           cont
        //   408: aload           waiter
        //   410: checkcast       Lkotlinx/coroutines/internal/LockFreeLinkedListNode;
        //   413: invokestatic    kotlinx/coroutines/CancellableContinuationKt.removeOnCancellation:(Lkotlinx/coroutines/CancellableContinuation;Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)V
        //   416: goto            485
        //   419: aload           14
        //   421: instanceof      Lkotlinx/coroutines/internal/OpDescriptor;
        //   424: ifeq            440
        //   427: aload           state
        //   429: checkcast       Lkotlinx/coroutines/internal/OpDescriptor;
        //   432: aload_0         /* this */
        //   433: invokevirtual   kotlinx/coroutines/internal/OpDescriptor.perform:(Ljava/lang/Object;)Ljava/lang/Object;
        //   436: pop            
        //   437: goto            481
        //   440: new             Ljava/lang/StringBuilder;
        //   443: dup            
        //   444: invokespecial   java/lang/StringBuilder.<init>:()V
        //   447: ldc             "Illegal state "
        //   449: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   452: aload           state
        //   454: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   457: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   460: astore          15
        //   462: iconst_0       
        //   463: istore          16
        //   465: new             Ljava/lang/IllegalStateException;
        //   468: dup            
        //   469: aload           15
        //   471: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   474: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   477: checkcast       Ljava/lang/Throwable;
        //   480: athrow         
        //   481: nop            
        //   482: goto            51
        //   485: aload           cancellable$iv
        //   487: invokevirtual   kotlinx/coroutines/CancellableContinuationImpl.getResult:()Ljava/lang/Object;
        //   490: nop            
        //   491: dup            
        //   492: invokestatic    kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED:()Ljava/lang/Object;
        //   495: if_acmpne       502
        //   498: aload_2         /* $completion */
        //   499: invokestatic    kotlin/coroutines/jvm/internal/DebugProbesKt.probeCoroutineSuspended:(Lkotlin/coroutines/Continuation;)V
        //   502: nop            
        //   503: areturn        
        //    Signature:
        //  (Ljava/lang/Object;Lkotlin/coroutines/Continuation<-Lkotlin/Unit;>;)Ljava/lang/Object;
        //    StackMapTable: 00 14 FF 00 33 00 0C 07 00 02 07 00 05 07 00 B5 01 07 00 B5 01 07 00 A5 07 00 B0 01 07 00 45 07 00 02 01 00 00 FE 00 41 07 00 05 01 07 00 05 09 47 07 00 51 FC 00 3E 07 00 51 FA 00 02 FC 00 1B 07 00 05 40 01 FE 00 34 01 01 01 FF 00 30 00 16 07 00 02 07 00 05 07 00 B5 01 07 00 B5 01 07 00 A5 07 00 B0 01 07 00 45 07 00 02 01 07 00 05 01 07 00 05 07 00 05 07 00 41 07 00 C4 01 07 00 C4 01 07 00 CB 00 00 53 07 00 05 27 03 03 42 01 FF 00 0F 00 0F 07 00 02 07 00 05 07 00 B5 01 07 00 B5 01 07 00 A5 07 00 B0 01 07 00 45 07 00 02 01 07 00 05 01 07 00 05 00 00 14 28 FF 00 03 00 14 07 00 02 07 00 05 07 00 B5 01 07 00 B5 01 07 00 A5 07 00 B0 01 07 00 45 07 00 02 01 07 00 05 01 07 00 05 07 00 05 07 00 05 07 00 05 01 07 00 05 00 00 50 07 00 05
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
    
    @NotNull
    @Override
    public SelectClause2<Object, Mutex> getOnLock() {
        return this;
    }
    
    @Override
    public <R> void registerSelectClause2(@NotNull final SelectInstance<? super R> select, @Nullable final Object owner, @NotNull final Function2<? super Mutex, ? super Continuation<? super R>, ?> block) {
        Intrinsics.checkParameterIsNotNull(select, "select");
        Intrinsics.checkParameterIsNotNull(block, "block");
        while (!select.isSelected()) {
            final Object state = this._state;
            if (state instanceof Empty) {
                if (((Empty)state).locked != MutexKt.access$getUNLOCKED$p()) {
                    MutexImpl._state$FU.compareAndSet(this, state, new LockedQueue(((Empty)state).locked));
                }
                else {
                    final Object failure = select.performAtomicTrySelect(new TryLockDesc(this, owner));
                    if (failure == null) {
                        UndispatchedKt.startCoroutineUnintercepted((Function2<? super MutexImpl, ? super Continuation<? super Object>, ?>)block, this, select.getCompletion());
                        return;
                    }
                    if (failure == SelectKt.getALREADY_SELECTED()) {
                        return;
                    }
                    if (failure == MutexKt.access$getLOCK_FAIL$p()) {
                        continue;
                    }
                    throw new IllegalStateException(("performAtomicTrySelect(TryLockDesc) returned " + failure).toString());
                }
            }
            else if (state instanceof LockedQueue) {
                if (((LockedQueue)state).owner == owner) {
                    final int n = 0;
                    throw new IllegalStateException(("Already locked by " + owner).toString());
                }
                final LockSelect node = new LockSelect(owner, this, (SelectInstance<? super R>)select, (Function2<? super Mutex, ? super Continuation<? super R>, ?>)block);
                final LockFreeLinkedListNode this_$iv = (LockedQueue)state;
                final int $i$f$addLastIf = 0;
                final LockFreeLinkedListNode this_$iv$iv = this_$iv;
                final int $i$f$makeCondAddOp = 0;
                final LockFreeLinkedListNode.CondAddOp condAdd$iv = new LockFreeLinkedListNode.CondAddOp(node, node, this, state) {
                    @Nullable
                    @Override
                    public Object prepare(@NotNull final LockFreeLinkedListNode affected) {
                        Intrinsics.checkParameterIsNotNull(affected, "affected");
                        final int n = 0;
                        return (this.this$0._state == this.$state$inlined) ? null : LockFreeLinkedListKt.getCONDITION_FALSE();
                    }
                };
                boolean b = false;
            Label_0395:
                while (true) {
                    final Object prev = this_$iv.getPrev();
                    if (prev == null) {
                        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
                    }
                    final LockFreeLinkedListNode prev$iv = (LockFreeLinkedListNode)prev;
                    switch (prev$iv.tryCondAddNext(node, this_$iv, condAdd$iv)) {
                        case 1: {
                            b = true;
                            break Label_0395;
                        }
                        case 2: {
                            b = false;
                            break Label_0395;
                        }
                        default: {
                            continue;
                        }
                    }
                }
                if (b) {
                    select.disposeOnSelect(node);
                    return;
                }
                continue;
            }
            else {
                if (!(state instanceof OpDescriptor)) {
                    throw new IllegalStateException(("Illegal state " + state).toString());
                }
                ((OpDescriptor)state).perform(this);
            }
        }
    }
    
    @Override
    public boolean holdsLock(@NotNull final Object owner) {
        Intrinsics.checkParameterIsNotNull(owner, "owner");
        final Object state = this._state;
        final int n = 0;
        final Object o = state;
        return (o instanceof Empty) ? (((Empty)state).locked == owner) : (o instanceof LockedQueue && ((LockedQueue)state).owner == owner);
    }
    
    @Override
    public void unlock(@Nullable final Object owner) {
        final MutexImpl $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final Object state = $this$loop$iv._state;
            final int n = 0;
            final Object o = state;
            if (o instanceof Empty) {
                if (owner == null) {
                    if (((Empty)state).locked == MutexKt.access$getUNLOCKED$p()) {
                        final int n2 = 0;
                        throw new IllegalStateException("Mutex is not locked".toString());
                    }
                }
                else if (((Empty)state).locked != owner) {
                    final int n3 = 0;
                    throw new IllegalStateException(("Mutex is locked by " + ((Empty)state).locked + " but expected " + owner).toString());
                }
                if (MutexImpl._state$FU.compareAndSet(this, state, MutexKt.access$getEMPTY_UNLOCKED$p())) {
                    return;
                }
                continue;
            }
            else if (o instanceof OpDescriptor) {
                ((OpDescriptor)state).perform(this);
            }
            else {
                if (!(o instanceof LockedQueue)) {
                    throw new IllegalStateException(("Illegal state " + state).toString());
                }
                if (owner != null && ((LockedQueue)state).owner != owner) {
                    final int n4 = 0;
                    throw new IllegalStateException(("Mutex is locked by " + ((LockedQueue)state).owner + " but expected " + owner).toString());
                }
                final LockFreeLinkedListNode waiter = ((LockedQueue)state).removeFirstOrNull();
                if (waiter == null) {
                    final UnlockOp op = new UnlockOp((LockedQueue)state);
                    if (MutexImpl._state$FU.compareAndSet(this, state, op) && op.perform(this) == null) {
                        return;
                    }
                    continue;
                }
                else {
                    final Object token = ((LockWaiter)waiter).tryResumeLockWaiter();
                    if (token != null) {
                        final LockedQueue lockedQueue = (LockedQueue)state;
                        Object owner2;
                        if ((owner2 = ((LockWaiter)waiter).owner) == null) {
                            owner2 = MutexKt.access$getLOCKED$p();
                        }
                        lockedQueue.owner = owner2;
                        ((LockWaiter)waiter).completeResumeLockWaiter(token);
                        return;
                    }
                    continue;
                }
            }
        }
    }
    
    @NotNull
    @Override
    public String toString() {
        final MutexImpl $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final Object state = $this$loop$iv._state;
            final int n = 0;
            final Object o = state;
            if (o instanceof Empty) {
                return "Mutex[" + ((Empty)state).locked + ']';
            }
            if (o instanceof OpDescriptor) {
                ((OpDescriptor)state).perform(this);
            }
            else {
                if (o instanceof LockedQueue) {
                    return "Mutex[" + ((LockedQueue)state).owner + ']';
                }
                throw new IllegalStateException(("Illegal state " + state).toString());
            }
        }
    }
    
    public MutexImpl(final boolean locked) {
        this._state = (locked ? MutexKt.access$getEMPTY_LOCKED$p() : MutexKt.access$getEMPTY_UNLOCKED$p());
    }
    
    static {
        _state$FU = AtomicReferenceFieldUpdater.newUpdater(MutexImpl.class, Object.class, "_state");
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001:\u0001\rB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u001e\u0010\u0007\u001a\u00020\b2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0016J\u0016\u0010\f\u001a\u0004\u0018\u00010\u00052\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\nH\u0016R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e" }, d2 = { "Lkotlinx/coroutines/sync/MutexImpl$TryLockDesc;", "Lkotlinx/coroutines/internal/AtomicDesc;", "mutex", "Lkotlinx/coroutines/sync/MutexImpl;", "owner", "", "(Lkotlinx/coroutines/sync/MutexImpl;Ljava/lang/Object;)V", "complete", "", "op", "Lkotlinx/coroutines/internal/AtomicOp;", "failure", "prepare", "PrepareOp", "kotlinx-coroutines-core" })
    private static final class TryLockDesc extends AtomicDesc
    {
        @JvmField
        @NotNull
        public final MutexImpl mutex;
        @JvmField
        @Nullable
        public final Object owner;
        
        @Nullable
        @Override
        public Object prepare(@NotNull final AtomicOp<?> op) {
            Intrinsics.checkParameterIsNotNull(op, "op");
            final PrepareOp prepare = new PrepareOp(op);
            if (!MutexImpl._state$FU.compareAndSet(this.mutex, MutexKt.access$getEMPTY_UNLOCKED$p(), prepare)) {
                return MutexKt.access$getLOCK_FAIL$p();
            }
            return prepare.perform(this.mutex);
        }
        
        @Override
        public void complete(@NotNull final AtomicOp<?> op, @Nullable final Object failure) {
            Intrinsics.checkParameterIsNotNull(op, "op");
            final Empty update = (failure != null) ? MutexKt.access$getEMPTY_UNLOCKED$p() : ((this.owner == null) ? MutexKt.access$getEMPTY_LOCKED$p() : new Empty(this.owner));
            MutexImpl._state$FU.compareAndSet(this.mutex, op, update);
        }
        
        public TryLockDesc(@NotNull final MutexImpl mutex, @Nullable final Object owner) {
            Intrinsics.checkParameterIsNotNull(mutex, "mutex");
            this.mutex = mutex;
            this.owner = owner;
        }
        
        @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0002\u0010\u0004J\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016R\u0012\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b" }, d2 = { "Lkotlinx/coroutines/sync/MutexImpl$TryLockDesc$PrepareOp;", "Lkotlinx/coroutines/internal/OpDescriptor;", "op", "Lkotlinx/coroutines/internal/AtomicOp;", "(Lkotlinx/coroutines/sync/MutexImpl$TryLockDesc;Lkotlinx/coroutines/internal/AtomicOp;)V", "perform", "", "affected", "kotlinx-coroutines-core" })
        private final class PrepareOp extends OpDescriptor
        {
            private final AtomicOp<?> op;
            
            @Nullable
            @Override
            public Object perform(@Nullable final Object affected) {
                final Object update = this.op.isDecided() ? MutexKt.access$getEMPTY_UNLOCKED$p() : this.op;
                if (affected == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.sync.MutexImpl");
                }
                MutexImpl._state$FU.compareAndSet(affected, this, update);
                return null;
            }
            
            public PrepareOp(final AtomicOp<?> op) {
                Intrinsics.checkParameterIsNotNull(op, "op");
                this.op = op;
            }
        }
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016R\u0012\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0007" }, d2 = { "Lkotlinx/coroutines/sync/MutexImpl$LockedQueue;", "Lkotlinx/coroutines/internal/LockFreeLinkedListHead;", "owner", "", "(Ljava/lang/Object;)V", "toString", "", "kotlinx-coroutines-core" })
    private static final class LockedQueue extends LockFreeLinkedListHead
    {
        @JvmField
        @NotNull
        public Object owner;
        
        @NotNull
        @Override
        public String toString() {
            return "LockedQueue[" + this.owner + ']';
        }
        
        public LockedQueue(@NotNull final Object owner) {
            Intrinsics.checkParameterIsNotNull(owner, "owner");
            this.owner = owner;
        }
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\"\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0004H&J\u0006\u0010\t\u001a\u00020\u0007J\n\u0010\n\u001a\u0004\u0018\u00010\u0004H&R\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b" }, d2 = { "Lkotlinx/coroutines/sync/MutexImpl$LockWaiter;", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lkotlinx/coroutines/DisposableHandle;", "owner", "", "(Ljava/lang/Object;)V", "completeResumeLockWaiter", "", "token", "dispose", "tryResumeLockWaiter", "kotlinx-coroutines-core" })
    private abstract static class LockWaiter extends LockFreeLinkedListNode implements DisposableHandle
    {
        @JvmField
        @Nullable
        public final Object owner;
        
        @Override
        public final void dispose() {
            this.remove();
        }
        
        @Nullable
        public abstract Object tryResumeLockWaiter();
        
        public abstract void completeResumeLockWaiter(@NotNull final Object p0);
        
        public LockWaiter(@Nullable final Object owner) {
            this.owner = owner;
        }
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0003H\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\n\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0016R\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\r" }, d2 = { "Lkotlinx/coroutines/sync/MutexImpl$LockCont;", "Lkotlinx/coroutines/sync/MutexImpl$LockWaiter;", "owner", "", "cont", "Lkotlinx/coroutines/CancellableContinuation;", "", "(Ljava/lang/Object;Lkotlinx/coroutines/CancellableContinuation;)V", "completeResumeLockWaiter", "token", "toString", "", "tryResumeLockWaiter", "kotlinx-coroutines-core" })
    private static final class LockCont extends LockWaiter
    {
        @JvmField
        @NotNull
        public final CancellableContinuation<Unit> cont;
        
        @Nullable
        @Override
        public Object tryResumeLockWaiter() {
            return CancellableContinuation.DefaultImpls.tryResume$default(this.cont, Unit.INSTANCE, null, 2, null);
        }
        
        @Override
        public void completeResumeLockWaiter(@NotNull final Object token) {
            Intrinsics.checkParameterIsNotNull(token, "token");
            this.cont.completeResume(token);
        }
        
        @NotNull
        @Override
        public String toString() {
            return "LockCont[" + this.owner + ", " + this.cont + ']';
        }
        
        public LockCont(@Nullable final Object owner, @NotNull final CancellableContinuation<? super Unit> cont) {
            Intrinsics.checkParameterIsNotNull(cont, "cont");
            super(owner);
            this.cont = (CancellableContinuation<Unit>)cont;
        }
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002BL\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\b\u0012\"\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00040\n\u00f8\u0001\u0000¢\u0006\u0002\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0004H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0004H\u0016R1\u0010\t\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00040\n8\u0006X\u0087\u0004\u00f8\u0001\u0000¢\u0006\u0004\n\u0002\u0010\rR\u0010\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0014" }, d2 = { "Lkotlinx/coroutines/sync/MutexImpl$LockSelect;", "R", "Lkotlinx/coroutines/sync/MutexImpl$LockWaiter;", "owner", "", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "block", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "(Ljava/lang/Object;Lkotlinx/coroutines/sync/Mutex;Lkotlinx/coroutines/selects/SelectInstance;Lkotlin/jvm/functions/Function2;)V", "Lkotlin/jvm/functions/Function2;", "completeResumeLockWaiter", "", "token", "toString", "", "tryResumeLockWaiter", "kotlinx-coroutines-core" })
    private static final class LockSelect<R> extends LockWaiter
    {
        @JvmField
        @NotNull
        public final Mutex mutex;
        @JvmField
        @NotNull
        public final SelectInstance<R> select;
        @JvmField
        @NotNull
        public final Function2<Mutex, Continuation<? super R>, Object> block;
        
        @Nullable
        @Override
        public Object tryResumeLockWaiter() {
            return this.select.trySelect(null) ? MutexKt.access$getSELECT_SUCCESS$p() : null;
        }
        
        @Override
        public void completeResumeLockWaiter(@NotNull final Object token) {
            Intrinsics.checkParameterIsNotNull(token, "token");
            if (DebugKt.getASSERTIONS_ENABLED()) {
                final int n = 0;
                if (token != MutexKt.access$getSELECT_SUCCESS$p()) {
                    throw new AssertionError();
                }
            }
            ContinuationKt.startCoroutine((Function2<? super Mutex, ? super Continuation<? super Object>, ?>)this.block, this.mutex, (Continuation<? super Object>)this.select.getCompletion());
        }
        
        @NotNull
        @Override
        public String toString() {
            return "LockSelect[" + this.owner + ", " + this.mutex + ", " + this.select + ']';
        }
        
        public LockSelect(@Nullable final Object owner, @NotNull final Mutex mutex, @NotNull final SelectInstance<? super R> select, @NotNull final Function2<? super Mutex, ? super Continuation<? super R>, ?> block) {
            Intrinsics.checkParameterIsNotNull(mutex, "mutex");
            Intrinsics.checkParameterIsNotNull(select, "select");
            Intrinsics.checkParameterIsNotNull(block, "block");
            super(owner);
            this.mutex = mutex;
            this.select = (SelectInstance<R>)select;
            this.block = (Function2<Mutex, Continuation<? super R>, Object>)block;
        }
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b" }, d2 = { "Lkotlinx/coroutines/sync/MutexImpl$UnlockOp;", "Lkotlinx/coroutines/internal/OpDescriptor;", "queue", "Lkotlinx/coroutines/sync/MutexImpl$LockedQueue;", "(Lkotlinx/coroutines/sync/MutexImpl$LockedQueue;)V", "perform", "", "affected", "kotlinx-coroutines-core" })
    private static final class UnlockOp extends OpDescriptor
    {
        @JvmField
        @NotNull
        public final LockedQueue queue;
        
        @Nullable
        @Override
        public Object perform(@Nullable final Object affected) {
            final boolean success = this.queue.isEmpty();
            final Object update = success ? MutexKt.access$getEMPTY_UNLOCKED$p() : this.queue;
            if (affected == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.sync.MutexImpl");
            }
            MutexImpl._state$FU.compareAndSet(affected, this, update);
            return (((MutexImpl)affected)._state == this.queue) ? MutexKt.access$getUNLOCK_FAIL$p() : null;
        }
        
        public UnlockOp(@NotNull final LockedQueue queue) {
            Intrinsics.checkParameterIsNotNull(queue, "queue");
            this.queue = queue;
        }
    }
}
