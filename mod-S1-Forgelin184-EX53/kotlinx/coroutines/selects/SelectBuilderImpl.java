// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.selects;

import kotlin.jvm.JvmField;
import kotlinx.coroutines.internal.AtomicOp;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobCancellingNode;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.intrinsics.CancellableKt;
import kotlinx.coroutines.intrinsics.UndispatchedKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.internal.AtomicDesc;
import kotlin.TypeCastException;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import kotlinx.coroutines.CoroutineExceptionHandlerKt;
import kotlinx.coroutines.internal.StackTraceRecoveryKt;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Result;
import kotlinx.coroutines.internal.OpDescriptor;
import kotlinx.coroutines.DispatchedKt;
import kotlinx.coroutines.CompletedExceptionally;
import kotlin.jvm.internal.Intrinsics;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.DebugKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.Nullable;
import kotlinx.coroutines.DisposableHandle;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.PublishedApi;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.LockFreeLinkedListHead;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0001\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00028\u00000\u00042\b\u0012\u0004\u0012\u00028\u00000\u00052\u00060\u0006j\u0002`\u0007:\u0003RSTB\u0015\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J.\u0010\u0016\u001a\u00020\r2\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\u0012H\u0082\b¢\u0006\u0004\b\u0016\u0010\u0017J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0013H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\n\u0018\u00010\u001aj\u0004\u0018\u0001`\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u001eH\u0001¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\rH\u0002¢\u0006\u0004\b\"\u0010\u0011J8\u0010&\u001a\u00020\r2\u0006\u0010$\u001a\u00020#2\u001c\u0010\u0015\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00130%H\u0016\u00f8\u0001\u0000¢\u0006\u0004\b&\u0010'J\u0019\u0010*\u001a\u0004\u0018\u00010\u00132\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\r2\u0006\u0010,\u001a\u00020\u001eH\u0016¢\u0006\u0004\b-\u0010!J \u00100\u001a\u00020\r2\f\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00000.H\u0016\u00f8\u0001\u0000¢\u0006\u0004\b0\u00101J\u0019\u00104\u001a\u0002032\b\u00102\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b4\u00105J5\u00107\u001a\u00020\r*\u0002062\u001c\u0010\u0015\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00130%H\u0096\u0002\u00f8\u0001\u0000¢\u0006\u0004\b7\u00108JG\u00107\u001a\u00020\r\"\u0004\b\u0001\u00109*\b\u0012\u0004\u0012\u00028\u00010:2\"\u0010\u0015\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00130;H\u0096\u0002\u00f8\u0001\u0000¢\u0006\u0004\b7\u0010<J[\u00107\u001a\u00020\r\"\u0004\b\u0001\u0010=\"\u0004\b\u0002\u00109*\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020>2\u0006\u0010?\u001a\u00028\u00012\"\u0010\u0015\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00130;H\u0096\u0002\u00f8\u0001\u0000¢\u0006\u0004\b7\u0010@R\u001e\u0010C\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u00078V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\bA\u0010BR\u001c\u0010F\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\bD\u0010ER\u0016\u0010J\u001a\u00020G8V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\bH\u0010IR\u0016\u0010K\u001a\u0002038V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\bK\u0010LR\u0018\u0010M\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010P\u001a\u0004\u0018\u00010\u00138B@\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\bO\u0010\u0019R\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0002@\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010Q\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006U" }, d2 = { "Lkotlinx/coroutines/selects/SelectBuilderImpl;", "R", "Lkotlinx/coroutines/internal/LockFreeLinkedListHead;", "Lkotlinx/coroutines/selects/SelectBuilder;", "Lkotlinx/coroutines/selects/SelectInstance;", "Lkotlin/coroutines/Continuation;", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "Lkotlinx/coroutines/internal/CoroutineStackFrame;", "uCont", "<init>", "(Lkotlin/coroutines/Continuation;)V", "Lkotlinx/coroutines/DisposableHandle;", "handle", "", "disposeOnSelect", "(Lkotlinx/coroutines/DisposableHandle;)V", "doAfterSelect", "()V", "Lkotlin/Function0;", "", "value", "block", "doResume", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getResult", "()Ljava/lang/Object;", "Ljava/lang/StackTraceElement;", "Lkotlinx/coroutines/internal/StackTraceElement;", "getStackTraceElement", "()Ljava/lang/StackTraceElement;", "", "e", "handleBuilderException", "(Ljava/lang/Throwable;)V", "initCancellability", "", "timeMillis", "Lkotlin/Function1;", "onTimeout", "(JLkotlin/jvm/functions/Function1;)V", "Lkotlinx/coroutines/internal/AtomicDesc;", "desc", "performAtomicTrySelect", "(Lkotlinx/coroutines/internal/AtomicDesc;)Ljava/lang/Object;", "exception", "resumeSelectCancellableWithException", "Lkotlin/Result;", "result", "resumeWith", "(Ljava/lang/Object;)V", "idempotent", "", "trySelect", "(Ljava/lang/Object;)Z", "Lkotlinx/coroutines/selects/SelectClause0;", "invoke", "(Lkotlinx/coroutines/selects/SelectClause0;Lkotlin/jvm/functions/Function1;)V", "Q", "Lkotlinx/coroutines/selects/SelectClause1;", "Lkotlin/Function2;", "(Lkotlinx/coroutines/selects/SelectClause1;Lkotlin/jvm/functions/Function2;)V", "P", "Lkotlinx/coroutines/selects/SelectClause2;", "param", "(Lkotlinx/coroutines/selects/SelectClause2;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "callerFrame", "getCompletion", "()Lkotlin/coroutines/Continuation;", "completion", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "context", "isSelected", "()Z", "parentHandle", "Lkotlinx/coroutines/DisposableHandle;", "getState", "state", "Lkotlin/coroutines/Continuation;", "AtomicSelectOp", "DisposeNode", "SelectOnCancelling", "kotlinx-coroutines-core" })
@PublishedApi
public final class SelectBuilderImpl<R> extends LockFreeLinkedListHead implements SelectBuilder<R>, SelectInstance<R>, Continuation<R>, CoroutineStackFrame
{
    volatile Object _state;
    static final AtomicReferenceFieldUpdater _state$FU;
    volatile Object _result;
    static final AtomicReferenceFieldUpdater _result$FU;
    private volatile DisposableHandle parentHandle;
    private final Continuation<R> uCont;
    
    @Nullable
    @Override
    public CoroutineStackFrame getCallerFrame() {
        Continuation<R> uCont;
        if (!((uCont = this.uCont) instanceof CoroutineStackFrame)) {
            uCont = null;
        }
        return (CoroutineStackFrame)uCont;
    }
    
    @Nullable
    @Override
    public StackTraceElement getStackTraceElement() {
        return null;
    }
    
    @NotNull
    @Override
    public CoroutineContext getContext() {
        return this.uCont.getContext();
    }
    
    @NotNull
    @Override
    public Continuation<R> getCompletion() {
        return this;
    }
    
    private final void doResume(final Function0<?> value, final Function0<Unit> block) {
        final int $i$f$doResume = 0;
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n = 0;
            if (!this.isSelected()) {
                throw new AssertionError();
            }
        }
        final SelectBuilderImpl $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final Object result = $this$loop$iv._result;
            final int n2 = 0;
            if (result == SelectKt.access$getUNDECIDED$p()) {
                if (SelectBuilderImpl._result$FU.compareAndSet(this, SelectKt.access$getUNDECIDED$p(), value.invoke())) {
                    return;
                }
                continue;
            }
            else {
                if (result != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    throw new IllegalStateException("Already resumed");
                }
                if (SelectBuilderImpl._result$FU.compareAndSet(this, IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED(), SelectKt.access$getRESUMED$p())) {
                    block.invoke();
                    return;
                }
                continue;
            }
        }
    }
    
    @Override
    public void resumeWith(@NotNull final Object result) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_2        /* this_$iv */
        //     2: iconst_0       
        //     3: istore_3        /* $i$f$doResume */
        //     4: iconst_0       
        //     5: istore          4
        //     7: invokestatic    kotlinx/coroutines/DebugKt.getASSERTIONS_ENABLED:()Z
        //    10: ifeq            34
        //    13: iconst_0       
        //    14: istore          $i$a$-assert-SelectBuilderImpl$doResume$1$iv
        //    16: aload_2         /* this_$iv */
        //    17: invokevirtual   kotlinx/coroutines/selects/SelectBuilderImpl.isSelected:()Z
        //    20: ifne            34
        //    23: new             Ljava/lang/AssertionError;
        //    26: dup            
        //    27: invokespecial   java/lang/AssertionError.<init>:()V
        //    30: checkcast       Ljava/lang/Throwable;
        //    33: athrow         
        //    34: aload_2         /* this_$iv */
        //    35: astore          $this$loop$iv$iv
        //    37: iconst_0       
        //    38: istore          $i$f$loop
        //    40: nop            
        //    41: aload           $this$loop$iv$iv
        //    43: getfield        kotlinx/coroutines/selects/SelectBuilderImpl._result:Ljava/lang/Object;
        //    46: astore          result$iv
        //    48: iconst_0       
        //    49: istore          $i$a$-loop-SelectBuilderImpl$doResume$2$iv
        //    51: nop            
        //    52: aload           result$iv
        //    54: invokestatic    kotlinx/coroutines/selects/SelectKt.access$getUNDECIDED$p:()Ljava/lang/Object;
        //    57: if_acmpne       96
        //    60: aload_2         /* this_$iv */
        //    61: invokestatic    kotlinx/coroutines/selects/SelectKt.access$getUNDECIDED$p:()Ljava/lang/Object;
        //    64: astore          18
        //    66: astore          17
        //    68: iconst_0       
        //    69: istore          $i$a$-doResume-SelectBuilderImpl$resumeWith$1
        //    71: aload_1         /* result */
        //    72: invokestatic    kotlinx/coroutines/CompletedExceptionallyKt.toState:(Ljava/lang/Object;)Ljava/lang/Object;
        //    75: astore          19
        //    77: aload           17
        //    79: getstatic       kotlinx/coroutines/selects/SelectBuilderImpl._result$FU:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;
        //    82: swap           
        //    83: aload           18
        //    85: aload           19
        //    87: invokevirtual   java/util/concurrent/atomic/AtomicReferenceFieldUpdater.compareAndSet:(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z
        //    90: ifeq            223
        //    93: goto            227
        //    96: aload           result$iv
        //    98: invokestatic    kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED:()Ljava/lang/Object;
        //   101: if_acmpne       210
        //   104: aload_2         /* this_$iv */
        //   105: getstatic       kotlinx/coroutines/selects/SelectBuilderImpl._result$FU:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;
        //   108: swap           
        //   109: invokestatic    kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED:()Ljava/lang/Object;
        //   112: invokestatic    kotlinx/coroutines/selects/SelectKt.access$getRESUMED$p:()Ljava/lang/Object;
        //   115: invokevirtual   java/util/concurrent/atomic/AtomicReferenceFieldUpdater.compareAndSet:(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z
        //   118: ifeq            223
        //   121: iconst_0       
        //   122: istore          $i$a$-doResume-SelectBuilderImpl$resumeWith$2
        //   124: aload_1         /* result */
        //   125: invokestatic    kotlin/Result.isFailure-impl:(Ljava/lang/Object;)Z
        //   128: ifeq            196
        //   131: aload_0         /* this */
        //   132: getfield        kotlinx/coroutines/selects/SelectBuilderImpl.uCont:Lkotlin/coroutines/Continuation;
        //   135: astore          9
        //   137: aload_1         /* result */
        //   138: invokestatic    kotlin/Result.exceptionOrNull-impl:(Ljava/lang/Object;)Ljava/lang/Throwable;
        //   141: dup            
        //   142: ifnonnull       148
        //   145: invokestatic    kotlin/jvm/internal/Intrinsics.throwNpe:()V
        //   148: astore          exception$iv
        //   150: iconst_0       
        //   151: istore          $i$f$resumeWithStackTrace
        //   153: aload           $this$resumeWithStackTrace$iv
        //   155: getstatic       kotlin/Result.Companion:Lkotlin/Result$Companion;
        //   158: astore          12
        //   160: aload           exception$iv
        //   162: aload           $this$resumeWithStackTrace$iv
        //   164: invokestatic    kotlinx/coroutines/internal/StackTraceRecoveryKt.recoverStackTrace:(Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)Ljava/lang/Throwable;
        //   167: astore          13
        //   169: astore          14
        //   171: iconst_0       
        //   172: istore          15
        //   174: aload           13
        //   176: invokestatic    kotlin/ResultKt.createFailure:(Ljava/lang/Throwable;)Ljava/lang/Object;
        //   179: invokestatic    kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   182: astore          16
        //   184: aload           14
        //   186: aload           16
        //   188: invokeinterface kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //   193: goto            206
        //   196: aload_0         /* this */
        //   197: getfield        kotlinx/coroutines/selects/SelectBuilderImpl.uCont:Lkotlin/coroutines/Continuation;
        //   200: aload_1         /* result */
        //   201: invokeinterface kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //   206: nop            
        //   207: goto            227
        //   210: new             Ljava/lang/IllegalStateException;
        //   213: dup            
        //   214: ldc             "Already resumed"
        //   216: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   219: checkcast       Ljava/lang/Throwable;
        //   222: athrow         
        //   223: nop            
        //   224: goto            40
        //   227: return         
        //    StackMapTable: 00 09 FE 00 22 07 00 02 01 01 FF 00 05 00 06 07 00 02 07 00 A0 07 00 02 01 07 00 02 01 00 00 FD 00 37 07 00 A0 01 FF 00 33 00 0A 07 00 02 07 00 A0 07 00 02 01 07 00 02 01 07 00 A0 01 01 07 00 0B 00 01 07 00 8B FA 00 2F 09 FA 00 03 0C FC 00 03 01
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
    
    @Override
    public void resumeSelectCancellableWithException(@NotNull final Throwable exception) {
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        final SelectBuilderImpl this_$iv = this;
        final int $i$f$doResume = 0;
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n = 0;
            if (!this_$iv.isSelected()) {
                throw new AssertionError();
            }
        }
        final SelectBuilderImpl $this$loop$iv$iv = this_$iv;
        final int $i$f$loop = 0;
        while (true) {
            final Object result$iv = $this$loop$iv$iv._result;
            final int n2 = 0;
            if (result$iv == SelectKt.access$getUNDECIDED$p()) {
                final SelectBuilderImpl selectBuilderImpl = this_$iv;
                final Object access$getUNDECIDED$p = SelectKt.access$getUNDECIDED$p();
                final SelectBuilderImpl selectBuilderImpl2 = selectBuilderImpl;
                final int n3 = 0;
                if (SelectBuilderImpl._result$FU.compareAndSet(selectBuilderImpl2, access$getUNDECIDED$p, new CompletedExceptionally(exception, false, 2, null))) {
                    break;
                }
                continue;
            }
            else {
                if (result$iv != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    throw new IllegalStateException("Already resumed");
                }
                if (SelectBuilderImpl._result$FU.compareAndSet(this_$iv, IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED(), SelectKt.access$getRESUMED$p())) {
                    final int n4 = 0;
                    DispatchedKt.resumeCancellableWithException(IntrinsicsKt__IntrinsicsJvmKt.intercepted((Continuation<? super Object>)this.uCont), exception);
                    break;
                }
                continue;
            }
        }
    }
    
    @PublishedApi
    @Nullable
    public final Object getResult() {
        if (!this.isSelected()) {
            this.initCancellability();
        }
        Object result = this._result;
        if (result == SelectKt.access$getUNDECIDED$p()) {
            if (SelectBuilderImpl._result$FU.compareAndSet(this, SelectKt.access$getUNDECIDED$p(), IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED())) {
                return IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            }
            result = this._result;
        }
        if (result == SelectKt.access$getRESUMED$p()) {
            throw new IllegalStateException("Already resumed");
        }
        if (result instanceof CompletedExceptionally) {
            throw ((CompletedExceptionally)result).cause;
        }
        return result;
    }
    
    private final void initCancellability() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   kotlinx/coroutines/selects/SelectBuilderImpl.getContext:()Lkotlin/coroutines/CoroutineContext;
        //     4: getstatic       kotlinx/coroutines/Job.Key:Lkotlinx/coroutines/Job$Key;
        //     7: checkcast       Lkotlin/coroutines/CoroutineContext$Key;
        //    10: invokeinterface kotlin/coroutines/CoroutineContext.get:(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;
        //    15: checkcast       Lkotlinx/coroutines/Job;
        //    18: dup            
        //    19: ifnull          25
        //    22: goto            27
        //    25: pop            
        //    26: return         
        //    27: astore_1        /* parent */
        //    28: aload_1         /* parent */
        //    29: iconst_1       
        //    30: iconst_0       
        //    31: new             Lkotlinx/coroutines/selects/SelectBuilderImpl$SelectOnCancelling;
        //    34: dup            
        //    35: aload_0         /* this */
        //    36: aload_1         /* parent */
        //    37: invokespecial   kotlinx/coroutines/selects/SelectBuilderImpl$SelectOnCancelling.<init>:(Lkotlinx/coroutines/selects/SelectBuilderImpl;Lkotlinx/coroutines/Job;)V
        //    40: checkcast       Lkotlinx/coroutines/CompletionHandlerBase;
        //    43: astore_3       
        //    44: istore          7
        //    46: istore          6
        //    48: astore          5
        //    50: iconst_0       
        //    51: istore          $i$f$getAsHandler
        //    53: aload_3         /* $this$asHandler$iv */
        //    54: checkcast       Lkotlin/jvm/functions/Function1;
        //    57: astore          8
        //    59: aload           5
        //    61: iload           6
        //    63: iload           7
        //    65: aload           8
        //    67: iconst_2       
        //    68: aconst_null    
        //    69: invokestatic    kotlinx/coroutines/Job$DefaultImpls.invokeOnCompletion$default:(Lkotlinx/coroutines/Job;ZZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lkotlinx/coroutines/DisposableHandle;
        //    72: astore_2        /* newRegistration */
        //    73: aload_0         /* this */
        //    74: aload_2         /* newRegistration */
        //    75: putfield        kotlinx/coroutines/selects/SelectBuilderImpl.parentHandle:Lkotlinx/coroutines/DisposableHandle;
        //    78: aload_0         /* this */
        //    79: invokevirtual   kotlinx/coroutines/selects/SelectBuilderImpl.isSelected:()Z
        //    82: ifeq            91
        //    85: aload_2         /* newRegistration */
        //    86: invokeinterface kotlinx/coroutines/DisposableHandle.dispose:()V
        //    91: return         
        //    StackMapTable: 00 03 59 07 01 08 41 07 01 08 FF 00 3F 00 09 07 00 02 07 01 08 07 01 25 07 01 19 01 07 01 08 01 01 07 01 1B 00 00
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
    
    private final Object getState() {
        final SelectBuilderImpl $this$loop$iv = this;
        final int $i$f$loop = 0;
        Object state;
        while (true) {
            state = $this$loop$iv._state;
            final int n = 0;
            if (!(state instanceof OpDescriptor)) {
                break;
            }
            ((OpDescriptor)state).perform(this);
        }
        return state;
    }
    
    @PublishedApi
    public final void handleBuilderException(@NotNull final Throwable e) {
        Intrinsics.checkParameterIsNotNull(e, "e");
        if (this.trySelect(null)) {
            final Result.Companion companion = Result.Companion;
            this.resumeWith(Result.constructor-impl(ResultKt.createFailure(e)));
        }
        else if (!(e instanceof CancellationException)) {
            final Object result = this.getResult();
            if (!(result instanceof CompletedExceptionally) || StackTraceRecoveryKt.unwrap(((CompletedExceptionally)result).cause) != StackTraceRecoveryKt.unwrap(e)) {
                CoroutineExceptionHandlerKt.handleCoroutineException(this.getContext(), e);
            }
        }
    }
    
    @Override
    public boolean isSelected() {
        return this.getState() != this;
    }
    
    @Override
    public void disposeOnSelect(@NotNull final DisposableHandle handle) {
        Intrinsics.checkParameterIsNotNull(handle, "handle");
        final DisposeNode node = new DisposeNode(handle);
        if (!this.isSelected()) {
            this.addLast(node);
            if (!this.isSelected()) {
                return;
            }
        }
        handle.dispose();
    }
    
    private final void doAfterSelect() {
        final DisposableHandle parentHandle = this.parentHandle;
        if (parentHandle != null) {
            parentHandle.dispose();
        }
        final LockFreeLinkedListHead this_$iv = this;
        final int $i$f$forEach = 0;
        final Object next = this_$iv.getNext();
        if (next == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
        }
        for (LockFreeLinkedListNode cur$iv = (LockFreeLinkedListNode)next; Intrinsics.areEqual(cur$iv, this_$iv) ^ true; cur$iv = cur$iv.getNextNode()) {
            if (cur$iv instanceof DisposeNode) {
                final DisposeNode it = (DisposeNode)cur$iv;
                final int n = 0;
                it.handle.dispose();
            }
        }
    }
    
    @Override
    public boolean trySelect(@Nullable final Object idempotent) {
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n = 0;
            if (idempotent instanceof OpDescriptor) {
                throw new AssertionError();
            }
        }
        while (true) {
            final Object state = this.getState();
            if (state != this) {
                return idempotent != null && state == idempotent;
            }
            if (SelectBuilderImpl._state$FU.compareAndSet(this, this, idempotent)) {
                this.doAfterSelect();
                return true;
            }
        }
    }
    
    @Nullable
    @Override
    public Object performAtomicTrySelect(@NotNull final AtomicDesc desc) {
        Intrinsics.checkParameterIsNotNull(desc, "desc");
        return new AtomicSelectOp(desc).perform(null);
    }
    
    @Override
    public void invoke(@NotNull final SelectClause0 $this$invoke, @NotNull final Function1<? super Continuation<? super R>, ?> block) {
        Intrinsics.checkParameterIsNotNull($this$invoke, "$this$invoke");
        Intrinsics.checkParameterIsNotNull(block, "block");
        $this$invoke.registerSelectClause0((SelectInstance<? super Object>)this, (Function1<? super Continuation<? super Object>, ?>)block);
    }
    
    @Override
    public <Q> void invoke(@NotNull final SelectClause1<? extends Q> $this$invoke, @NotNull final Function2<? super Q, ? super Continuation<? super R>, ?> block) {
        Intrinsics.checkParameterIsNotNull($this$invoke, "$this$invoke");
        Intrinsics.checkParameterIsNotNull(block, "block");
        $this$invoke.registerSelectClause1((SelectInstance<? super Object>)this, (Function2<? super Q, ? super Continuation<? super Object>, ?>)block);
    }
    
    @Override
    public <P, Q> void invoke(@NotNull final SelectClause2<? super P, ? extends Q> $this$invoke, final P param, @NotNull final Function2<? super Q, ? super Continuation<? super R>, ?> block) {
        Intrinsics.checkParameterIsNotNull($this$invoke, "$this$invoke");
        Intrinsics.checkParameterIsNotNull(block, "block");
        $this$invoke.registerSelectClause2((SelectInstance<? super Object>)this, param, (Function2<? super Q, ? super Continuation<? super Object>, ?>)block);
    }
    
    @Override
    public void onTimeout(final long timeMillis, @NotNull final Function1<? super Continuation<? super R>, ?> block) {
        Intrinsics.checkParameterIsNotNull(block, "block");
        if (timeMillis <= 0L) {
            if (this.trySelect(null)) {
                UndispatchedKt.startCoroutineUnintercepted((Function1<? super Continuation<? super Object>, ?>)block, this.getCompletion());
            }
            return;
        }
        final int $i$f$Runnable = 0;
        final Runnable action = new Runnable(this, block) {
            @Override
            public final void run() {
                final int n = 0;
                if (this.this$0.trySelect(null)) {
                    CancellableKt.startCoroutineCancellable((Function1<? super Continuation<? super Object>, ?>)this.$block$inlined, this.this$0.getCompletion());
                }
            }
        };
        this.disposeOnSelect(DelayKt.getDelay(this.getContext()).invokeOnTimeout(timeMillis, action));
    }
    
    public SelectBuilderImpl(@NotNull final Continuation<? super R> uCont) {
        Intrinsics.checkParameterIsNotNull(uCont, "uCont");
        this.uCont = (Continuation<R>)uCont;
        this._state = this;
        this._result = SelectKt.access$getUNDECIDED$p();
    }
    
    @Override
    public <P, Q> void invoke(@NotNull final SelectClause2<? super P, ? extends Q> $this$invoke, @NotNull final Function2<? super Q, ? super Continuation<? super R>, ?> block) {
        Intrinsics.checkParameterIsNotNull($this$invoke, "$this$invoke");
        Intrinsics.checkParameterIsNotNull(block, "block");
        DefaultImpls.invoke((SelectBuilder<? super Object>)this, (SelectClause2<? super Object, ?>)$this$invoke, (Function2<? super Object, ? super Continuation<? super Object>, ?>)block);
    }
    
    static {
        _state$FU = AtomicReferenceFieldUpdater.newUpdater(SelectBuilderImpl.class, Object.class, "_state");
        _result$FU = AtomicReferenceFieldUpdater.newUpdater(SelectBuilderImpl.class, Object.class, "_result");
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0096\u0002J\b\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b" }, d2 = { "Lkotlinx/coroutines/selects/SelectBuilderImpl$SelectOnCancelling;", "Lkotlinx/coroutines/JobCancellingNode;", "Lkotlinx/coroutines/Job;", "job", "(Lkotlinx/coroutines/selects/SelectBuilderImpl;Lkotlinx/coroutines/Job;)V", "invoke", "", "cause", "", "toString", "", "kotlinx-coroutines-core" })
    private final class SelectOnCancelling extends JobCancellingNode<Job>
    {
        @Override
        public void invoke(@Nullable final Throwable cause) {
            if (SelectBuilderImpl.this.trySelect(null)) {
                SelectBuilderImpl.this.resumeSelectCancellableWithException(this.job.getCancellationException());
            }
        }
        
        @NotNull
        @Override
        public String toString() {
            return "SelectOnCancelling[" + SelectBuilderImpl.this + ']';
        }
        
        public SelectOnCancelling(final Job job) {
            Intrinsics.checkParameterIsNotNull(job, "job");
            super(job);
        }
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u001c\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\n\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0002J\u0014\u0010\u000b\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\f\u001a\u0004\u0018\u00010\u0002R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\r" }, d2 = { "Lkotlinx/coroutines/selects/SelectBuilderImpl$AtomicSelectOp;", "Lkotlinx/coroutines/internal/AtomicOp;", "", "desc", "Lkotlinx/coroutines/internal/AtomicDesc;", "(Lkotlinx/coroutines/selects/SelectBuilderImpl;Lkotlinx/coroutines/internal/AtomicDesc;)V", "complete", "", "affected", "failure", "completeSelect", "prepare", "prepareIfNotSelected", "kotlinx-coroutines-core" })
    private final class AtomicSelectOp extends AtomicOp<Object>
    {
        @JvmField
        @NotNull
        public final AtomicDesc desc;
        
        @Nullable
        @Override
        public Object prepare(@Nullable final Object affected) {
            if (affected == null) {
                final Object prepareIfNotSelected = this.prepareIfNotSelected();
                if (prepareIfNotSelected != null) {
                    final Object it = prepareIfNotSelected;
                    final int n = 0;
                    return it;
                }
            }
            return this.desc.prepare(this);
        }
        
        @Override
        public void complete(@Nullable final Object affected, @Nullable final Object failure) {
            this.completeSelect(failure);
            this.desc.complete(this, failure);
        }
        
        @Nullable
        public final Object prepareIfNotSelected() {
            final SelectBuilderImpl $this$loop$iv = SelectBuilderImpl.this;
            final int $i$f$loop = 0;
            while (true) {
                final Object state = $this$loop$iv._state;
                final int n = 0;
                if (state == this) {
                    return null;
                }
                if (state instanceof OpDescriptor) {
                    ((OpDescriptor)state).perform(SelectBuilderImpl.this);
                }
                else {
                    if (state != SelectBuilderImpl.this) {
                        return SelectKt.getALREADY_SELECTED();
                    }
                    if (SelectBuilderImpl._state$FU.compareAndSet(SelectBuilderImpl.this, SelectBuilderImpl.this, this)) {
                        return null;
                    }
                    continue;
                }
            }
        }
        
        private final void completeSelect(final Object failure) {
            final boolean selectSuccess = failure == null;
            final SelectBuilderImpl update = selectSuccess ? null : SelectBuilderImpl.this;
            if (SelectBuilderImpl._state$FU.compareAndSet(SelectBuilderImpl.this, this, update) && selectSuccess) {
                SelectBuilderImpl.this.doAfterSelect();
            }
        }
        
        public AtomicSelectOp(final AtomicDesc desc) {
            Intrinsics.checkParameterIsNotNull(desc, "desc");
            this.desc = desc;
        }
    }
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005" }, d2 = { "Lkotlinx/coroutines/selects/SelectBuilderImpl$DisposeNode;", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "handle", "Lkotlinx/coroutines/DisposableHandle;", "(Lkotlinx/coroutines/DisposableHandle;)V", "kotlinx-coroutines-core" })
    private static final class DisposeNode extends LockFreeLinkedListNode
    {
        @JvmField
        @NotNull
        public final DisposableHandle handle;
        
        public DisposeNode(@NotNull final DisposableHandle handle) {
            Intrinsics.checkParameterIsNotNull(handle, "handle");
            this.handle = handle;
        }
    }
}
