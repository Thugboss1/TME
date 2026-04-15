// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines;

import kotlin.jvm.functions.Function1;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.internal.StackTraceRecoveryKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import kotlin.coroutines.Continuation;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import org.jetbrains.annotations.NotNull;
import kotlin.coroutines.CoroutineContext;
import kotlin.PublishedApi;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000¦\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0011\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u00032\u00060\u0004j\u0002`\u0005B\u001d\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0019\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0010¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001b\u0010\u0010J\u0017\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u0011\u0010%\u001a\u0004\u0018\u00010\fH\u0001¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\n\u0018\u00010'j\u0004\u0018\u0001`(H\u0016¢\u0006\u0004\b)\u0010*J\u001f\u0010-\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00012\b\u0010\u0016\u001a\u0004\u0018\u00010\fH\u0010¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u00020\u000eH\u0016¢\u0006\u0004\b.\u0010 J\u000f\u0010/\u001a\u00020\u000eH\u0002¢\u0006\u0004\b/\u0010 J\u001e\u00102\u001a\u00020\u000e2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u000e00H\u0082\b¢\u0006\u0004\b2\u00103J8\u00109\u001a\u00020\u000e2'\u00108\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u0011¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u000e04j\u0002`7H\u0016¢\u0006\u0004\b9\u0010:J8\u0010<\u001a\u00020;2'\u00108\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u0011¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u000e04j\u0002`7H\u0002¢\u0006\u0004\b<\u0010=JB\u0010>\u001a\u00020\u000e2'\u00108\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u0011¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u000e04j\u0002`72\b\u0010\u0016\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b>\u0010?J\u000f\u0010A\u001a\u00020@H\u0014¢\u0006\u0004\bA\u0010BJ:\u0010E\u001a\u00020\u000e2\u0006\u0010C\u001a\u00028\u00002!\u0010D\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b5\u0012\b\b6\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u000e04H\u0016¢\u0006\u0004\bE\u0010FJ#\u0010H\u001a\u0004\u0018\u00010G2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\bH\u0010IJ \u0010L\u001a\u00020\u000e2\f\u0010K\u001a\b\u0012\u0004\u0012\u00028\u00000JH\u0016\u00f8\u0001\u0000¢\u0006\u0004\bL\u0010\u0010J!\u0010P\u001a\u0004\u0018\u00010G2\u0006\u0010M\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\bH\u0000¢\u0006\u0004\bN\u0010OJ\u0011\u0010R\u001a\u0004\u0018\u00010\fH\u0010¢\u0006\u0004\bQ\u0010&J\u000f\u0010S\u001a\u00020@H\u0016¢\u0006\u0004\bS\u0010BJ\u000f\u0010T\u001a\u00020\u0013H\u0002¢\u0006\u0004\bT\u0010UJ#\u0010T\u001a\u0004\u0018\u00010\f2\u0006\u0010C\u001a\u00028\u00002\b\u0010V\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\bT\u0010WJ\u0019\u0010X\u001a\u0004\u0018\u00010\f2\u0006\u0010M\u001a\u00020\u0011H\u0016¢\u0006\u0004\bX\u0010YJ\u000f\u0010Z\u001a\u00020\u0013H\u0002¢\u0006\u0004\bZ\u0010UJ\u001b\u0010\\\u001a\u00020\u000e*\u00020[2\u0006\u0010C\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\\\u0010]J\u001b\u0010^\u001a\u00020\u000e*\u00020[2\u0006\u0010M\u001a\u00020\u0011H\u0016¢\u0006\u0004\b^\u0010_R\u001e\u0010b\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u00058V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\b`\u0010aR\u001c\u0010d\u001a\u00020c8\u0016@\u0016X\u0096\u0004¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gR\"\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0000@\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010h\u001a\u0004\bi\u0010jR\u0016\u0010k\u001a\u00020\u00138V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\bk\u0010UR\u0016\u0010l\u001a\u00020\u00138V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\bl\u0010UR\u0016\u0010m\u001a\u00020\u00138V@\u0016X\u0096\u0004¢\u0006\u0006\u001a\u0004\bm\u0010UR\u0018\u0010o\u001a\u0004\u0018\u00010n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\f8@@\u0000X\u0080\u0004¢\u0006\u0006\u001a\u0004\bq\u0010&\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006r" }, d2 = { "Lkotlinx/coroutines/CancellableContinuationImpl;", "T", "Lkotlinx/coroutines/DispatchedTask;", "Lkotlinx/coroutines/CancellableContinuation;", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "Lkotlinx/coroutines/internal/CoroutineStackFrame;", "Lkotlin/coroutines/Continuation;", "delegate", "", "resumeMode", "<init>", "(Lkotlin/coroutines/Continuation;I)V", "", "proposedUpdate", "", "alreadyResumedError", "(Ljava/lang/Object;)V", "", "cause", "", "cancel", "(Ljava/lang/Throwable;)Z", "state", "cancelResult$kotlinx_coroutines_core", "(Ljava/lang/Object;Ljava/lang/Throwable;)V", "cancelResult", "token", "completeResume", "mode", "dispatchResume", "(I)V", "disposeParentHandle", "()V", "Lkotlinx/coroutines/Job;", "parent", "getContinuationCancellationCause", "(Lkotlinx/coroutines/Job;)Ljava/lang/Throwable;", "getResult", "()Ljava/lang/Object;", "Ljava/lang/StackTraceElement;", "Lkotlinx/coroutines/internal/StackTraceElement;", "getStackTraceElement", "()Ljava/lang/StackTraceElement;", "getSuccessfulResult$kotlinx_coroutines_core", "(Ljava/lang/Object;)Ljava/lang/Object;", "getSuccessfulResult", "initCancellability", "installParentCancellationHandler", "Lkotlin/Function0;", "block", "invokeHandlerSafely", "(Lkotlin/jvm/functions/Function0;)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "Lkotlinx/coroutines/CompletionHandler;", "handler", "invokeOnCancellation", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlinx/coroutines/CancelHandler;", "makeHandler", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/CancelHandler;", "multipleHandlersError", "(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)V", "", "nameString", "()Ljava/lang/String;", "value", "onCancellation", "resume", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "Lkotlinx/coroutines/CancelledContinuation;", "resumeImpl", "(Ljava/lang/Object;I)Lkotlinx/coroutines/CancelledContinuation;", "Lkotlin/Result;", "result", "resumeWith", "exception", "resumeWithExceptionMode$kotlinx_coroutines_core", "(Ljava/lang/Throwable;I)Lkotlinx/coroutines/CancelledContinuation;", "resumeWithExceptionMode", "takeState$kotlinx_coroutines_core", "takeState", "toString", "tryResume", "()Z", "idempotent", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "tryResumeWithException", "(Ljava/lang/Throwable;)Ljava/lang/Object;", "trySuspend", "Lkotlinx/coroutines/CoroutineDispatcher;", "resumeUndispatched", "(Lkotlinx/coroutines/CoroutineDispatcher;Ljava/lang/Object;)V", "resumeUndispatchedWithException", "(Lkotlinx/coroutines/CoroutineDispatcher;Ljava/lang/Throwable;)V", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "callerFrame", "Lkotlin/coroutines/CoroutineContext;", "context", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "Lkotlin/coroutines/Continuation;", "getDelegate$kotlinx_coroutines_core", "()Lkotlin/coroutines/Continuation;", "isActive", "isCancelled", "isCompleted", "Lkotlinx/coroutines/DisposableHandle;", "parentHandle", "Lkotlinx/coroutines/DisposableHandle;", "getState$kotlinx_coroutines_core", "kotlinx-coroutines-core" })
@PublishedApi
public class CancellableContinuationImpl<T> extends DispatchedTask<T> implements CancellableContinuation<T>, CoroutineStackFrame
{
    @NotNull
    private final CoroutineContext context;
    private volatile int _decision;
    private static final AtomicIntegerFieldUpdater _decision$FU;
    private volatile Object _state;
    private static final AtomicReferenceFieldUpdater _state$FU;
    private volatile DisposableHandle parentHandle;
    @NotNull
    private final Continuation<T> delegate;
    
    @NotNull
    @Override
    public CoroutineContext getContext() {
        return this.context;
    }
    
    @Nullable
    public final Object getState$kotlinx_coroutines_core() {
        return this._state;
    }
    
    @Override
    public boolean isActive() {
        return this.getState$kotlinx_coroutines_core() instanceof NotCompleted;
    }
    
    @Override
    public boolean isCompleted() {
        return !(this.getState$kotlinx_coroutines_core() instanceof NotCompleted);
    }
    
    @Override
    public boolean isCancelled() {
        return this.getState$kotlinx_coroutines_core() instanceof CancelledContinuation;
    }
    
    private final void installParentCancellationHandler() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   kotlinx/coroutines/CancellableContinuationImpl.isCompleted:()Z
        //     4: ifeq            8
        //     7: return         
        //     8: aload_0         /* this */
        //     9: getfield        kotlinx/coroutines/CancellableContinuationImpl.delegate:Lkotlin/coroutines/Continuation;
        //    12: invokeinterface kotlin/coroutines/Continuation.getContext:()Lkotlin/coroutines/CoroutineContext;
        //    17: getstatic       kotlinx/coroutines/Job.Key:Lkotlinx/coroutines/Job$Key;
        //    20: checkcast       Lkotlin/coroutines/CoroutineContext$Key;
        //    23: invokeinterface kotlin/coroutines/CoroutineContext.get:(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;
        //    28: checkcast       Lkotlinx/coroutines/Job;
        //    31: dup            
        //    32: ifnull          38
        //    35: goto            40
        //    38: pop            
        //    39: return         
        //    40: astore_1        /* parent */
        //    41: aload_1         /* parent */
        //    42: invokeinterface kotlinx/coroutines/Job.start:()Z
        //    47: pop            
        //    48: aload_1         /* parent */
        //    49: iconst_1       
        //    50: iconst_0       
        //    51: new             Lkotlinx/coroutines/ChildContinuation;
        //    54: dup            
        //    55: aload_1         /* parent */
        //    56: aload_0         /* this */
        //    57: invokespecial   kotlinx/coroutines/ChildContinuation.<init>:(Lkotlinx/coroutines/Job;Lkotlinx/coroutines/CancellableContinuationImpl;)V
        //    60: checkcast       Lkotlinx/coroutines/CompletionHandlerBase;
        //    63: astore_3       
        //    64: istore          7
        //    66: istore          6
        //    68: astore          5
        //    70: iconst_0       
        //    71: istore          $i$f$getAsHandler
        //    73: aload_3         /* $this$asHandler$iv */
        //    74: checkcast       Lkotlin/jvm/functions/Function1;
        //    77: astore          8
        //    79: aload           5
        //    81: iload           6
        //    83: iload           7
        //    85: aload           8
        //    87: iconst_2       
        //    88: aconst_null    
        //    89: invokestatic    kotlinx/coroutines/Job$DefaultImpls.invokeOnCompletion$default:(Lkotlinx/coroutines/Job;ZZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lkotlinx/coroutines/DisposableHandle;
        //    92: astore_2        /* handle */
        //    93: aload_0         /* this */
        //    94: aload_2         /* handle */
        //    95: putfield        kotlinx/coroutines/CancellableContinuationImpl.parentHandle:Lkotlinx/coroutines/DisposableHandle;
        //    98: aload_0         /* this */
        //    99: invokevirtual   kotlinx/coroutines/CancellableContinuationImpl.isCompleted:()Z
        //   102: ifeq            121
        //   105: aload_2         /* handle */
        //   106: invokeinterface kotlinx/coroutines/DisposableHandle.dispose:()V
        //   111: aload_0         /* this */
        //   112: getstatic       kotlinx/coroutines/NonDisposableHandle.INSTANCE:Lkotlinx/coroutines/NonDisposableHandle;
        //   115: checkcast       Lkotlinx/coroutines/DisposableHandle;
        //   118: putfield        kotlinx/coroutines/CancellableContinuationImpl.parentHandle:Lkotlinx/coroutines/DisposableHandle;
        //   121: return         
        //    StackMapTable: 00 04 08 5D 07 00 A1 41 07 00 A1 FF 00 50 00 09 07 00 02 07 00 A1 07 00 C3 07 00 B7 01 07 00 A1 01 01 07 00 B9 00 00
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
    
    @Nullable
    @Override
    public CoroutineStackFrame getCallerFrame() {
        Continuation<T> delegate;
        if (!((delegate = this.delegate) instanceof CoroutineStackFrame)) {
            delegate = null;
        }
        return (CoroutineStackFrame)delegate;
    }
    
    @Nullable
    @Override
    public StackTraceElement getStackTraceElement() {
        return null;
    }
    
    @Nullable
    @Override
    public Object takeState$kotlinx_coroutines_core() {
        return this.getState$kotlinx_coroutines_core();
    }
    
    @Override
    public void cancelResult$kotlinx_coroutines_core(@Nullable final Object state, @NotNull final Throwable cause) {
        Intrinsics.checkParameterIsNotNull(cause, "cause");
        if (state instanceof CompletedWithCancellation) {
            final CancellableContinuationImpl this_$iv = this;
            final int $i$f$invokeHandlerSafely = 0;
            try {
                final int n = 0;
                ((CompletedWithCancellation)state).onCancellation.invoke(cause);
            }
            catch (final Throwable ex$iv) {
                CoroutineExceptionHandlerKt.handleCoroutineException(this_$iv.getContext(), new CompletionHandlerException("Exception in cancellation handler for " + this_$iv, ex$iv));
            }
        }
    }
    
    @Override
    public boolean cancel(@Nullable final Throwable cause) {
        final CancellableContinuationImpl $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final Object state = $this$loop$iv._state;
            final int n = 0;
            if (!(state instanceof NotCompleted)) {
                return false;
            }
            final CancelledContinuation update = new CancelledContinuation(this, cause, state instanceof CancelHandler);
            if (!CancellableContinuationImpl._state$FU.compareAndSet(this, state, update)) {
                continue;
            }
            if (state instanceof CancelHandler) {
                final CancellableContinuationImpl this_$iv = this;
                final int $i$f$invokeHandlerSafely = 0;
                try {
                    final int n2 = 0;
                    ((CancelHandler)state).invoke(cause);
                }
                catch (final Throwable ex$iv) {
                    CoroutineExceptionHandlerKt.handleCoroutineException(this_$iv.getContext(), new CompletionHandlerException("Exception in cancellation handler for " + this_$iv, ex$iv));
                }
            }
            this.disposeParentHandle();
            this.dispatchResume(0);
            return true;
        }
    }
    
    private final void invokeHandlerSafely(final Function0<Unit> block) {
        final int $i$f$invokeHandlerSafely = 0;
        try {
            block.invoke();
        }
        catch (final Throwable ex) {
            CoroutineExceptionHandlerKt.handleCoroutineException(this.getContext(), new CompletionHandlerException("Exception in cancellation handler for " + this, ex));
        }
    }
    
    @NotNull
    public Throwable getContinuationCancellationCause(@NotNull final Job parent) {
        Intrinsics.checkParameterIsNotNull(parent, "parent");
        return parent.getCancellationException();
    }
    
    private final boolean trySuspend() {
        final CancellableContinuationImpl $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final int decision = $this$loop$iv._decision;
            final int n = 0;
            switch (decision) {
                case 0: {
                    if (CancellableContinuationImpl._decision$FU.compareAndSet(this, 0, 1)) {
                        return true;
                    }
                    continue;
                }
                case 2: {
                    return false;
                }
                default: {
                    throw new IllegalStateException("Already suspended".toString());
                }
            }
        }
    }
    
    private final boolean tryResume() {
        final CancellableContinuationImpl $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final int decision = $this$loop$iv._decision;
            final int n = 0;
            switch (decision) {
                case 0: {
                    if (CancellableContinuationImpl._decision$FU.compareAndSet(this, 0, 2)) {
                        return true;
                    }
                    continue;
                }
                case 1: {
                    return false;
                }
                default: {
                    throw new IllegalStateException("Already resumed".toString());
                }
            }
        }
    }
    
    @PublishedApi
    @Nullable
    public final Object getResult() {
        this.installParentCancellationHandler();
        if (this.trySuspend()) {
            return IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        }
        final Object state = this.getState$kotlinx_coroutines_core();
        if (state instanceof CompletedExceptionally) {
            throw StackTraceRecoveryKt.recoverStackTrace(((CompletedExceptionally)state).cause, this);
        }
        if (this.resumeMode == 1) {
            final Job job = this.getContext().get((CoroutineContext.Key<Job>)Job.Key);
            if (job != null && !job.isActive()) {
                final CancellationException cause = job.getCancellationException();
                this.cancelResult$kotlinx_coroutines_core(state, cause);
                throw StackTraceRecoveryKt.recoverStackTrace((Throwable)cause, this);
            }
        }
        return this.getSuccessfulResult$kotlinx_coroutines_core(state);
    }
    
    @Override
    public void resumeWith(@NotNull final Object result) {
        this.resumeImpl(CompletedExceptionallyKt.toState(result), this.resumeMode);
    }
    
    @Override
    public void resume(final T value, @NotNull final Function1<? super Throwable, Unit> onCancellation) {
        Intrinsics.checkParameterIsNotNull(onCancellation, "onCancellation");
        final CancelledContinuation cancelled = this.resumeImpl(new CompletedWithCancellation(value, onCancellation), this.resumeMode);
        if (cancelled != null) {
            final CancellableContinuationImpl this_$iv = this;
            final int $i$f$invokeHandlerSafely = 0;
            try {
                final int n = 0;
                onCancellation.invoke(cancelled.cause);
            }
            catch (final Throwable ex$iv) {
                CoroutineExceptionHandlerKt.handleCoroutineException(this_$iv.getContext(), new CompletionHandlerException("Exception in cancellation handler for " + this_$iv, ex$iv));
            }
        }
    }
    
    @Nullable
    public final CancelledContinuation resumeWithExceptionMode$kotlinx_coroutines_core(@NotNull final Throwable exception, final int mode) {
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        return this.resumeImpl(new CompletedExceptionally(exception, false, 2, null), mode);
    }
    
    @Override
    public void invokeOnCancellation(@NotNull final Function1<? super Throwable, Unit> handler) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "handler"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aconst_null    
        //     8: checkcast       Lkotlinx/coroutines/CancelHandler;
        //    11: astore_2        /* handleCache */
        //    12: aload_0         /* this */
        //    13: astore_3        /* $this$loop$iv */
        //    14: iconst_0       
        //    15: istore          $i$f$loop
        //    17: nop            
        //    18: aload_3         /* $this$loop$iv */
        //    19: getfield        kotlinx/coroutines/CancellableContinuationImpl._state:Ljava/lang/Object;
        //    22: astore          state
        //    24: iconst_0       
        //    25: istore          $i$a$-loop-CancellableContinuationImpl$invokeOnCancellation$1
        //    27: aload           state
        //    29: astore          7
        //    31: aload           7
        //    33: instanceof      Lkotlinx/coroutines/Active;
        //    36: ifeq            91
        //    39: aload_2         /* handleCache */
        //    40: dup            
        //    41: ifnull          47
        //    44: goto            73
        //    47: pop            
        //    48: aload_0         /* this */
        //    49: aload_1         /* handler */
        //    50: invokespecial   kotlinx/coroutines/CancellableContinuationImpl.makeHandler:(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/CancelHandler;
        //    53: astore          8
        //    55: iconst_0       
        //    56: istore          9
        //    58: iconst_0       
        //    59: istore          10
        //    61: aload           8
        //    63: astore          it
        //    65: iconst_0       
        //    66: istore          $i$a$-also-CancellableContinuationImpl$invokeOnCancellation$1$node$1
        //    68: aload           it
        //    70: astore_2        /* handleCache */
        //    71: aload           8
        //    73: astore          node
        //    75: aload_0         /* this */
        //    76: getstatic       kotlinx/coroutines/CancellableContinuationImpl._state$FU:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;
        //    79: swap           
        //    80: aload           state
        //    82: aload           node
        //    84: invokevirtual   java/util/concurrent/atomic/AtomicReferenceFieldUpdater.compareAndSet:(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z
        //    87: ifeq            238
        //    90: return         
        //    91: aload           7
        //    93: instanceof      Lkotlinx/coroutines/CancelHandler;
        //    96: ifeq            109
        //    99: aload_0         /* this */
        //   100: aload_1         /* handler */
        //   101: aload           state
        //   103: invokespecial   kotlinx/coroutines/CancellableContinuationImpl.multipleHandlersError:(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)V
        //   106: goto            238
        //   109: aload           7
        //   111: instanceof      Lkotlinx/coroutines/CancelledContinuation;
        //   114: ifeq            237
        //   117: aload           state
        //   119: checkcast       Lkotlinx/coroutines/CancelledContinuation;
        //   122: invokevirtual   kotlinx/coroutines/CancelledContinuation.makeHandled:()Z
        //   125: ifne            135
        //   128: aload_0         /* this */
        //   129: aload_1         /* handler */
        //   130: aload           state
        //   132: invokespecial   kotlinx/coroutines/CancellableContinuationImpl.multipleHandlersError:(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)V
        //   135: aload_0         /* this */
        //   136: astore          this_$iv
        //   138: iconst_0       
        //   139: istore          $i$f$invokeHandlerSafely
        //   141: nop            
        //   142: iconst_0       
        //   143: istore          $i$a$-invokeHandlerSafely-CancellableContinuationImpl$invokeOnCancellation$1$1
        //   145: aload_1         /* handler */
        //   146: astore          10
        //   148: aload           state
        //   150: dup            
        //   151: instanceof      Lkotlinx/coroutines/CompletedExceptionally;
        //   154: ifne            159
        //   157: pop            
        //   158: aconst_null    
        //   159: checkcast       Lkotlinx/coroutines/CompletedExceptionally;
        //   162: dup            
        //   163: ifnull          172
        //   166: getfield        kotlinx/coroutines/CompletedExceptionally.cause:Ljava/lang/Throwable;
        //   169: goto            174
        //   172: pop            
        //   173: aconst_null    
        //   174: astore          cause$iv
        //   176: iconst_0       
        //   177: istore          $i$f$invokeIt
        //   179: aload           $this$invokeIt$iv
        //   181: aload           cause$iv
        //   183: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   188: pop            
        //   189: nop            
        //   190: goto            235
        //   193: astore          ex$iv
        //   195: aload           this_$iv
        //   197: invokevirtual   kotlinx/coroutines/CancellableContinuationImpl.getContext:()Lkotlin/coroutines/CoroutineContext;
        //   200: new             Lkotlinx/coroutines/CompletionHandlerException;
        //   203: dup            
        //   204: new             Ljava/lang/StringBuilder;
        //   207: dup            
        //   208: invokespecial   java/lang/StringBuilder.<init>:()V
        //   211: ldc             "Exception in cancellation handler for "
        //   213: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   216: aload           this_$iv
        //   218: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   221: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   224: aload           ex$iv
        //   226: invokespecial   kotlinx/coroutines/CompletionHandlerException.<init>:(Ljava/lang/String;Ljava/lang/Throwable;)V
        //   229: checkcast       Ljava/lang/Throwable;
        //   232: invokestatic    kotlinx/coroutines/CoroutineExceptionHandlerKt.handleCoroutineException:(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V
        //   235: nop            
        //   236: return         
        //   237: return         
        //   238: nop            
        //   239: goto            17
        //    Signature:
        //  (Lkotlin/jvm/functions/Function1<-Ljava/lang/Throwable;Lkotlin/Unit;>;)V
        //    StackMapTable: 00 0D FE 00 11 07 01 05 07 00 02 01 FF 00 1D 00 08 07 00 02 07 00 B9 07 01 05 07 00 02 01 07 00 E3 01 07 00 E3 00 01 07 01 05 59 07 01 05 11 11 19 FF 00 17 00 0E 07 00 02 07 00 B9 07 01 05 07 00 02 01 07 00 E3 01 07 00 E3 01 01 07 00 B9 00 00 07 00 02 00 01 07 00 E3 4C 07 01 48 41 07 00 D2 FF 00 12 00 0E 07 00 02 07 00 B9 07 01 05 07 00 02 01 07 00 E3 01 07 00 E3 01 00 00 00 00 07 00 02 00 01 07 00 D2 29 FF 00 01 00 08 07 00 02 07 00 B9 07 01 05 07 00 02 01 07 00 E3 01 07 00 E3 00 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  141    190    193    235    Ljava/lang/Throwable;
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
    
    private final void multipleHandlersError(final Function1<? super Throwable, Unit> handler, final Object state) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + handler + ", already has " + state).toString());
    }
    
    private final CancelHandler makeHandler(final Function1<? super Throwable, Unit> handler) {
        return (CancelHandler)((handler instanceof CancelHandler) ? handler : ((CancelHandler)new InvokeOnCancel(handler)));
    }
    
    private final void dispatchResume(final int mode) {
        if (this.tryResume()) {
            return;
        }
        DispatchedKt.dispatch((DispatchedTask<? super Object>)this, mode);
    }
    
    private final CancelledContinuation resumeImpl(final Object proposedUpdate, final int resumeMode) {
        final CancellableContinuationImpl $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final Object state = $this$loop$iv._state;
            final int n = 0;
            final Object o = state;
            if (o instanceof NotCompleted) {
                if (!CancellableContinuationImpl._state$FU.compareAndSet(this, state, proposedUpdate)) {
                    continue;
                }
                this.disposeParentHandle();
                this.dispatchResume(resumeMode);
                return null;
            }
            else {
                if (o instanceof CancelledContinuation && ((CancelledContinuation)state).makeResumed()) {
                    return (CancelledContinuation)state;
                }
                this.alreadyResumedError(proposedUpdate);
            }
        }
    }
    
    private final void alreadyResumedError(final Object proposedUpdate) {
        throw new IllegalStateException(("Already resumed, but proposed with update " + proposedUpdate).toString());
    }
    
    private final void disposeParentHandle() {
        final DisposableHandle parentHandle = this.parentHandle;
        if (parentHandle != null) {
            final DisposableHandle it = parentHandle;
            final int n = 0;
            it.dispose();
            this.parentHandle = NonDisposableHandle.INSTANCE;
        }
    }
    
    @Nullable
    @Override
    public Object tryResume(final T value, @Nullable final Object idempotent) {
        final CancellableContinuationImpl $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final Object state = $this$loop$iv._state;
            final int n = 0;
            final Object o = state;
            if (o instanceof NotCompleted) {
                final Object update = (idempotent == null) ? value : new CompletedIdempotentResult(idempotent, value, (NotCompleted)state);
                if (!CancellableContinuationImpl._state$FU.compareAndSet(this, state, update)) {
                    continue;
                }
                this.disposeParentHandle();
                return state;
            }
            else {
                if (o instanceof CompletedIdempotentResult) {
                    Object token;
                    if (((CompletedIdempotentResult)state).idempotentResume == idempotent) {
                        if (DebugKt.getASSERTIONS_ENABLED()) {
                            final int n2 = 0;
                            if (((CompletedIdempotentResult)state).result != value) {
                                throw new AssertionError();
                            }
                        }
                        token = ((CompletedIdempotentResult)state).token;
                    }
                    else {
                        token = null;
                    }
                    return token;
                }
                return null;
            }
        }
    }
    
    @Nullable
    @Override
    public Object tryResumeWithException(@NotNull final Throwable exception) {
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        final CancellableContinuationImpl $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final Object state = $this$loop$iv._state;
            final int n = 0;
            if (!(state instanceof NotCompleted)) {
                return null;
            }
            final CompletedExceptionally update = new CompletedExceptionally(exception, false, 2, null);
            if (!CancellableContinuationImpl._state$FU.compareAndSet(this, state, update)) {
                continue;
            }
            this.disposeParentHandle();
            return state;
        }
    }
    
    @Override
    public void completeResume(@NotNull final Object token) {
        Intrinsics.checkParameterIsNotNull(token, "token");
        this.dispatchResume(this.resumeMode);
    }
    
    @Override
    public void resumeUndispatched(@NotNull final CoroutineDispatcher $this$resumeUndispatched, final T value) {
        Intrinsics.checkParameterIsNotNull($this$resumeUndispatched, "$this$resumeUndispatched");
        Continuation<T> delegate;
        if (!((delegate = this.delegate) instanceof DispatchedContinuation)) {
            delegate = null;
        }
        final DispatchedContinuation dispatchedContinuation;
        final DispatchedContinuation dc = dispatchedContinuation = (DispatchedContinuation)delegate;
        this.resumeImpl(value, (((dispatchedContinuation != null) ? dispatchedContinuation.dispatcher : null) == $this$resumeUndispatched) ? 3 : this.resumeMode);
    }
    
    @Override
    public void resumeUndispatchedWithException(@NotNull final CoroutineDispatcher $this$resumeUndispatchedWithException, @NotNull final Throwable exception) {
        Intrinsics.checkParameterIsNotNull($this$resumeUndispatchedWithException, "$this$resumeUndispatchedWithException");
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        Continuation<T> delegate;
        if (!((delegate = this.delegate) instanceof DispatchedContinuation)) {
            delegate = null;
        }
        final DispatchedContinuation dc = (DispatchedContinuation)delegate;
        final CompletedExceptionally proposedUpdate = new CompletedExceptionally(exception, false, 2, null);
        final DispatchedContinuation dispatchedContinuation = dc;
        this.resumeImpl(proposedUpdate, (((dispatchedContinuation != null) ? dispatchedContinuation.dispatcher : null) == $this$resumeUndispatchedWithException) ? 3 : this.resumeMode);
    }
    
    @Override
    public <T> T getSuccessfulResult$kotlinx_coroutines_core(@Nullable final Object state) {
        return (T)((state instanceof CompletedIdempotentResult) ? ((CompletedIdempotentResult)state).result : ((state instanceof CompletedWithCancellation) ? ((CompletedWithCancellation)state).result : state));
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.nameString() + '(' + DebugStringsKt.toDebugString(this.delegate) + "){" + this.getState$kotlinx_coroutines_core() + "}@" + DebugStringsKt.getHexAddress(this);
    }
    
    @NotNull
    protected String nameString() {
        return "CancellableContinuation";
    }
    
    @NotNull
    @Override
    public final Continuation<T> getDelegate$kotlinx_coroutines_core() {
        return this.delegate;
    }
    
    public CancellableContinuationImpl(@NotNull final Continuation<? super T> delegate, final int resumeMode) {
        Intrinsics.checkParameterIsNotNull(delegate, "delegate");
        super(resumeMode);
        this.delegate = (Continuation<T>)delegate;
        this.context = this.delegate.getContext();
        this._decision = 0;
        this._state = Active.INSTANCE;
    }
    
    static {
        _decision$FU = AtomicIntegerFieldUpdater.newUpdater(CancellableContinuationImpl.class, "_decision");
        _state$FU = AtomicReferenceFieldUpdater.newUpdater(CancellableContinuationImpl.class, Object.class, "_state");
    }
}
