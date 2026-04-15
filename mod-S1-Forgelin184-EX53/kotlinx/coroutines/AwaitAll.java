// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import java.util.List;
import kotlin.coroutines.Continuation;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0002\f\rB\u001d\u0012\u0014\u0010\u0005\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0086@\u00f8\u0001\u0000¢\u0006\u0004\b\t\u0010\nR$\u0010\u0005\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u00038\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e" }, d2 = { "Lkotlinx/coroutines/AwaitAll;", "T", "", "", "Lkotlinx/coroutines/Deferred;", "deferreds", "<init>", "([Lkotlinx/coroutines/Deferred;)V", "", "await", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "[Lkotlinx/coroutines/Deferred;", "AwaitAllNode", "DisposeHandlersOnCancel", "kotlinx-coroutines-core" })
final class AwaitAll<T>
{
    volatile int notCompletedCount;
    static final AtomicIntegerFieldUpdater notCompletedCount$FU;
    private final Deferred<T>[] deferreds;
    
    @Nullable
    public final Object await(@NotNull final Continuation<? super List<? extends T>> $completion) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: istore_2        /* $i$f$suspendCancellableCoroutine */
        //     2: aload_1         /* $completion */
        //     3: astore_3        /* uCont$iv */
        //     4: iconst_0       
        //     5: istore          $i$a$-suspendCoroutineUninterceptedOrReturn-CancellableContinuationKt$suspendCancellableCoroutine$2$iv
        //     7: new             Lkotlinx/coroutines/CancellableContinuationImpl;
        //    10: dup            
        //    11: aload_3         /* uCont$iv */
        //    12: invokestatic    kotlin/coroutines/intrinsics/IntrinsicsKt.intercepted:(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
        //    15: iconst_1       
        //    16: invokespecial   kotlinx/coroutines/CancellableContinuationImpl.<init>:(Lkotlin/coroutines/Continuation;I)V
        //    19: astore          cancellable$iv
        //    21: aload           cancellable$iv
        //    23: checkcast       Lkotlinx/coroutines/CancellableContinuation;
        //    26: astore          cont
        //    28: iconst_0       
        //    29: istore          $i$a$-suspendCancellableCoroutine-AwaitAll$await$2
        //    31: aload_0         /* this */
        //    32: invokestatic    kotlinx/coroutines/AwaitAll.access$getDeferreds$p:(Lkotlinx/coroutines/AwaitAll;)[Lkotlinx/coroutines/Deferred;
        //    35: arraylength    
        //    36: istore          8
        //    38: iload           8
        //    40: anewarray       Lkotlinx/coroutines/AwaitAll$AwaitAllNode;
        //    43: astore          9
        //    45: iconst_0       
        //    46: istore          10
        //    48: iload           10
        //    50: iload           8
        //    52: if_icmpge       184
        //    55: aload           9
        //    57: iload           10
        //    59: iload           10
        //    61: invokestatic    kotlin/coroutines/jvm/internal/Boxing.boxInt:(I)Ljava/lang/Integer;
        //    64: checkcast       Ljava/lang/Number;
        //    67: invokevirtual   java/lang/Number.intValue:()I
        //    70: istore          11
        //    72: istore          12
        //    74: astore          13
        //    76: iconst_0       
        //    77: istore          $i$a$-<init>-AwaitAll$await$2$nodes$1
        //    79: aload_0         /* this */
        //    80: invokestatic    kotlinx/coroutines/AwaitAll.access$getDeferreds$p:(Lkotlinx/coroutines/AwaitAll;)[Lkotlinx/coroutines/Deferred;
        //    83: iload           i
        //    85: aaload         
        //    86: astore          deferred
        //    88: aload           deferred
        //    90: invokeinterface kotlinx/coroutines/Deferred.start:()Z
        //    95: pop            
        //    96: new             Lkotlinx/coroutines/AwaitAll$AwaitAllNode;
        //    99: dup            
        //   100: aload_0         /* this */
        //   101: aload           cont
        //   103: aload           deferred
        //   105: checkcast       Lkotlinx/coroutines/Job;
        //   108: invokespecial   kotlinx/coroutines/AwaitAll$AwaitAllNode.<init>:(Lkotlinx/coroutines/AwaitAll;Lkotlinx/coroutines/CancellableContinuation;Lkotlinx/coroutines/Job;)V
        //   111: astore          16
        //   113: iconst_0       
        //   114: istore          17
        //   116: iconst_0       
        //   117: istore          18
        //   119: aload           16
        //   121: astore          $this$apply
        //   123: iconst_0       
        //   124: istore          $i$a$-apply-AwaitAll$await$2$nodes$1$1
        //   126: aload           $this$apply
        //   128: aload           deferred
        //   130: aload           $this$apply
        //   132: checkcast       Lkotlinx/coroutines/CompletionHandlerBase;
        //   135: astore          21
        //   137: astore          22
        //   139: astore          23
        //   141: iconst_0       
        //   142: istore          $i$f$getAsHandler
        //   144: aload           $this$asHandler$iv
        //   146: checkcast       Lkotlin/jvm/functions/Function1;
        //   149: astore          25
        //   151: aload           23
        //   153: aload           22
        //   155: aload           25
        //   157: invokeinterface kotlinx/coroutines/Deferred.invokeOnCompletion:(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/DisposableHandle;
        //   162: invokevirtual   kotlinx/coroutines/AwaitAll$AwaitAllNode.setHandle:(Lkotlinx/coroutines/DisposableHandle;)V
        //   165: nop            
        //   166: aload           16
        //   168: nop            
        //   169: astore          26
        //   171: aload           13
        //   173: iload           12
        //   175: aload           26
        //   177: aastore        
        //   178: iinc            10, 1
        //   181: goto            48
        //   184: aload           9
        //   186: astore          nodes
        //   188: new             Lkotlinx/coroutines/AwaitAll$DisposeHandlersOnCancel;
        //   191: dup            
        //   192: aload_0         /* this */
        //   193: aload           nodes
        //   195: invokespecial   kotlinx/coroutines/AwaitAll$DisposeHandlersOnCancel.<init>:(Lkotlinx/coroutines/AwaitAll;[Lkotlinx/coroutines/AwaitAll$AwaitAllNode;)V
        //   198: astore          disposer
        //   200: aload           nodes
        //   202: astore          $this$forEach$iv
        //   204: iconst_0       
        //   205: istore          $i$f$forEach
        //   207: aload           $this$forEach$iv
        //   209: astore          11
        //   211: aload           11
        //   213: arraylength    
        //   214: istore          14
        //   216: iconst_0       
        //   217: istore          15
        //   219: iload           15
        //   221: iload           14
        //   223: if_icmpge       253
        //   226: aload           11
        //   228: iload           15
        //   230: aaload         
        //   231: astore          element$iv
        //   233: aload           element$iv
        //   235: astore          it
        //   237: iconst_0       
        //   238: istore          $i$a$-forEach-AwaitAll$await$2$1
        //   240: aload           it
        //   242: aload           disposer
        //   244: invokevirtual   kotlinx/coroutines/AwaitAll$AwaitAllNode.setDisposer:(Lkotlinx/coroutines/AwaitAll$DisposeHandlersOnCancel;)V
        //   247: iinc            15, 1
        //   250: goto            219
        //   253: nop            
        //   254: aload           cont
        //   256: invokeinterface kotlinx/coroutines/CancellableContinuation.isCompleted:()Z
        //   261: ifeq            272
        //   264: aload           disposer
        //   266: invokevirtual   kotlinx/coroutines/AwaitAll$DisposeHandlersOnCancel.disposeAll:()V
        //   269: goto            302
        //   272: aload           cont
        //   274: aload           disposer
        //   276: checkcast       Lkotlinx/coroutines/CancelHandlerBase;
        //   279: astore          9
        //   281: astore          13
        //   283: iconst_0       
        //   284: istore          $i$f$getAsHandler
        //   286: aload           $this$asHandler$iv
        //   288: checkcast       Lkotlin/jvm/functions/Function1;
        //   291: astore          12
        //   293: aload           13
        //   295: aload           12
        //   297: invokeinterface kotlinx/coroutines/CancellableContinuation.invokeOnCancellation:(Lkotlin/jvm/functions/Function1;)V
        //   302: nop            
        //   303: nop            
        //   304: aload           cancellable$iv
        //   306: invokevirtual   kotlinx/coroutines/CancellableContinuationImpl.getResult:()Ljava/lang/Object;
        //   309: nop            
        //   310: dup            
        //   311: invokestatic    kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED:()Ljava/lang/Object;
        //   314: if_acmpne       321
        //   317: aload_1         /* $completion */
        //   318: invokestatic    kotlin/coroutines/jvm/internal/DebugProbesKt.probeCoroutineSuspended:(Lkotlin/coroutines/Continuation;)V
        //   321: nop            
        //   322: areturn        
        //    Signature:
        //  (Lkotlin/coroutines/Continuation<-Ljava/util/List<+TT;>;>;)Ljava/lang/Object;
        //    StackMapTable: 00 07 FF 00 30 00 0B 07 00 02 07 00 3C 01 07 00 3C 01 07 00 2B 07 00 36 01 01 07 00 3E 01 00 00 FB 00 87 FF 00 22 00 1C 07 00 02 07 00 3C 01 07 00 3C 01 07 00 2B 07 00 36 01 07 00 20 07 00 3E 01 07 00 3E 00 00 01 01 00 00 00 00 00 00 00 00 00 00 00 07 00 3E 00 00 21 12 FF 00 1D 00 1C 07 00 02 07 00 3C 01 07 00 3C 01 07 00 2B 07 00 36 01 07 00 20 07 00 05 01 07 00 3E 00 00 01 01 00 00 00 00 00 00 00 00 00 00 00 07 00 3E 00 00 52 07 00 05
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
    
    public AwaitAll(@NotNull final Deferred<? extends T>[] deferreds) {
        Intrinsics.checkParameterIsNotNull(deferreds, "deferreds");
        this.deferreds = (Deferred<T>[])deferreds;
        this.notCompletedCount = this.deferreds.length;
    }
    
    static {
        notCompletedCount$FU = AtomicIntegerFieldUpdater.newUpdater(AwaitAll.class, "notCompletedCount");
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u000e\u0012\f0\u0004R\b\u0012\u0004\u0012\u00028\u00000\u00050\u0003¢\u0006\u0002\u0010\u0006J\u0006\u0010\b\u001a\u00020\tJ\u0013\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016R \u0010\u0002\u001a\u0012\u0012\u000e\u0012\f0\u0004R\b\u0012\u0004\u0012\u00028\u00000\u00050\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\u000f" }, d2 = { "Lkotlinx/coroutines/AwaitAll$DisposeHandlersOnCancel;", "Lkotlinx/coroutines/CancelHandler;", "nodes", "", "Lkotlinx/coroutines/AwaitAll$AwaitAllNode;", "Lkotlinx/coroutines/AwaitAll;", "(Lkotlinx/coroutines/AwaitAll;[Lkotlinx/coroutines/AwaitAll$AwaitAllNode;)V", "[Lkotlinx/coroutines/AwaitAll$AwaitAllNode;", "disposeAll", "", "invoke", "cause", "", "toString", "", "kotlinx-coroutines-core" })
    private final class DisposeHandlersOnCancel extends CancelHandler
    {
        private final AwaitAllNode[] nodes;
        
        public final void disposeAll() {
            final Object[] $this$forEach$iv = this.nodes;
            final int $i$f$forEach = 0;
            for (final AwaitAllNode it : $this$forEach$iv) {
                final Object element$iv = it;
                final int n = 0;
                it.getHandle().dispose();
            }
        }
        
        @Override
        public void invoke(@Nullable final Throwable cause) {
            this.disposeAll();
        }
        
        @NotNull
        @Override
        public String toString() {
            return "DisposeHandlersOnCancel[" + this.nodes + ']';
        }
        
        public DisposeHandlersOnCancel(final AwaitAllNode[] nodes) {
            Intrinsics.checkParameterIsNotNull(nodes, "nodes");
            this.nodes = nodes;
        }
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B!\u0012\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0002\u0010\u0007J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0096\u0002R\u001a\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\b\u001a\u000e\u0018\u00010\tR\b\u0012\u0004\u0012\u00028\u00000\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0019" }, d2 = { "Lkotlinx/coroutines/AwaitAll$AwaitAllNode;", "Lkotlinx/coroutines/JobNode;", "Lkotlinx/coroutines/Job;", "continuation", "Lkotlinx/coroutines/CancellableContinuation;", "", "job", "(Lkotlinx/coroutines/AwaitAll;Lkotlinx/coroutines/CancellableContinuation;Lkotlinx/coroutines/Job;)V", "disposer", "Lkotlinx/coroutines/AwaitAll$DisposeHandlersOnCancel;", "Lkotlinx/coroutines/AwaitAll;", "getDisposer", "()Lkotlinx/coroutines/AwaitAll$DisposeHandlersOnCancel;", "setDisposer", "(Lkotlinx/coroutines/AwaitAll$DisposeHandlersOnCancel;)V", "handle", "Lkotlinx/coroutines/DisposableHandle;", "getHandle", "()Lkotlinx/coroutines/DisposableHandle;", "setHandle", "(Lkotlinx/coroutines/DisposableHandle;)V", "invoke", "", "cause", "", "kotlinx-coroutines-core" })
    private final class AwaitAllNode extends JobNode<Job>
    {
        @NotNull
        public DisposableHandle handle;
        @Nullable
        private volatile DisposeHandlersOnCancel disposer;
        private final CancellableContinuation<List<? extends T>> continuation;
        
        @NotNull
        public final DisposableHandle getHandle() {
            final DisposableHandle handle = this.handle;
            if (handle == null) {
                Intrinsics.throwUninitializedPropertyAccessException("handle");
            }
            return handle;
        }
        
        public final void setHandle(@NotNull final DisposableHandle <set-?>) {
            Intrinsics.checkParameterIsNotNull(<set-?>, "<set-?>");
            this.handle = <set-?>;
        }
        
        @Nullable
        public final DisposeHandlersOnCancel getDisposer() {
            return this.disposer;
        }
        
        public final void setDisposer(@Nullable final DisposeHandlersOnCancel <set-?>) {
            this.disposer = <set-?>;
        }
        
        @Override
        public void invoke(@Nullable final Throwable cause) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ifnull          45
            //     4: aload_0         /* this */
            //     5: getfield        kotlinx/coroutines/AwaitAll$AwaitAllNode.continuation:Lkotlinx/coroutines/CancellableContinuation;
            //     8: aload_1         /* cause */
            //     9: invokeinterface kotlinx/coroutines/CancellableContinuation.tryResumeWithException:(Ljava/lang/Throwable;)Ljava/lang/Object;
            //    14: astore_2        /* token */
            //    15: aload_2         /* token */
            //    16: ifnull          195
            //    19: aload_0         /* this */
            //    20: getfield        kotlinx/coroutines/AwaitAll$AwaitAllNode.continuation:Lkotlinx/coroutines/CancellableContinuation;
            //    23: aload_2         /* token */
            //    24: invokeinterface kotlinx/coroutines/CancellableContinuation.completeResume:(Ljava/lang/Object;)V
            //    29: aload_0         /* this */
            //    30: getfield        kotlinx/coroutines/AwaitAll$AwaitAllNode.disposer:Lkotlinx/coroutines/AwaitAll$DisposeHandlersOnCancel;
            //    33: astore_3        /* disposer */
            //    34: aload_3         /* disposer */
            //    35: ifnull          195
            //    38: aload_3         /* disposer */
            //    39: invokevirtual   kotlinx/coroutines/AwaitAll$DisposeHandlersOnCancel.disposeAll:()V
            //    42: goto            195
            //    45: aload_0         /* this */
            //    46: getfield        kotlinx/coroutines/AwaitAll$AwaitAllNode.this$0:Lkotlinx/coroutines/AwaitAll;
            //    49: getstatic       kotlinx/coroutines/AwaitAll.notCompletedCount$FU:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;
            //    52: swap           
            //    53: invokevirtual   java/util/concurrent/atomic/AtomicIntegerFieldUpdater.decrementAndGet:(Ljava/lang/Object;)I
            //    56: ifne            195
            //    59: aload_0         /* this */
            //    60: getfield        kotlinx/coroutines/AwaitAll$AwaitAllNode.continuation:Lkotlinx/coroutines/CancellableContinuation;
            //    63: checkcast       Lkotlin/coroutines/Continuation;
            //    66: astore_2       
            //    67: aload_0         /* this */
            //    68: getfield        kotlinx/coroutines/AwaitAll$AwaitAllNode.this$0:Lkotlinx/coroutines/AwaitAll;
            //    71: invokestatic    kotlinx/coroutines/AwaitAll.access$getDeferreds$p:(Lkotlinx/coroutines/AwaitAll;)[Lkotlinx/coroutines/Deferred;
            //    74: astore_3        /* $this$map$iv */
            //    75: iconst_0       
            //    76: istore          $i$f$map
            //    78: aload_3         /* $this$map$iv */
            //    79: astore          5
            //    81: new             Ljava/util/ArrayList;
            //    84: dup            
            //    85: aload_3         /* $this$map$iv */
            //    86: arraylength    
            //    87: invokespecial   java/util/ArrayList.<init>:(I)V
            //    90: checkcast       Ljava/util/Collection;
            //    93: astore          destination$iv$iv
            //    95: iconst_0       
            //    96: istore          $i$f$mapTo
            //    98: aload           $this$mapTo$iv$iv
            //   100: astore          8
            //   102: aload           8
            //   104: arraylength    
            //   105: istore          9
            //   107: iconst_0       
            //   108: istore          10
            //   110: iload           10
            //   112: iload           9
            //   114: if_icmpge       160
            //   117: aload           8
            //   119: iload           10
            //   121: aaload         
            //   122: astore          item$iv$iv
            //   124: aload           destination$iv$iv
            //   126: aload           item$iv$iv
            //   128: astore          12
            //   130: astore          14
            //   132: iconst_0       
            //   133: istore          $i$a$-map-AwaitAll$AwaitAllNode$invoke$1
            //   135: aload           it
            //   137: invokeinterface kotlinx/coroutines/Deferred.getCompleted:()Ljava/lang/Object;
            //   142: astore          15
            //   144: aload           14
            //   146: aload           15
            //   148: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   153: pop            
            //   154: iinc            10, 1
            //   157: goto            110
            //   160: aload           destination$iv$iv
            //   162: checkcast       Ljava/util/List;
            //   165: astore_3        /* $this$map$iv */
            //   166: iconst_0       
            //   167: istore          4
            //   169: aload_2        
            //   170: getstatic       kotlin/Result.Companion:Lkotlin/Result$Companion;
            //   173: astore          5
            //   175: astore          6
            //   177: iconst_0       
            //   178: istore          7
            //   180: aload_3        
            //   181: invokestatic    kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
            //   184: astore          8
            //   186: aload           6
            //   188: aload           8
            //   190: invokeinterface kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
            //   195: return         
            //    StackMapTable: 00 04 2D FF 00 40 00 0B 07 00 02 07 00 74 07 00 66 07 00 76 01 07 00 76 07 00 72 01 07 00 76 01 01 00 00 31 FF 00 22 00 02 07 00 02 07 00 74 00 00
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
        
        public AwaitAllNode(@NotNull final CancellableContinuation<? super List<? extends T>> continuation, final Job job) {
            Intrinsics.checkParameterIsNotNull(continuation, "continuation");
            Intrinsics.checkParameterIsNotNull(job, "job");
            super(job);
            this.continuation = (CancellableContinuation<List<? extends T>>)continuation;
        }
    }
}
