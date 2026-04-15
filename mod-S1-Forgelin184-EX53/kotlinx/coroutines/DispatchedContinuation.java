// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines;

import kotlinx.coroutines.internal.ThreadContextKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ResultKt;
import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.JvmField;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u0002H\u00010\u00022\u00060\u0003j\u0002`\u00042\b\u0012\u0004\u0012\u0002H\u00010\u0005B\u001b\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0002\u0010\tJ\u0017\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\n\u0018\u00010\u001fj\u0004\u0018\u0001` H\u0016J\u0016\u0010!\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00028\u0000H\u0086\b¢\u0006\u0002\u0010\u001dJ\u0011\u0010\"\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020$H\u0086\bJ\t\u0010%\u001a\u00020&H\u0086\bJ\u0016\u0010'\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00028\u0000H\u0086\b¢\u0006\u0002\u0010\u001dJ\u0011\u0010(\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020$H\u0086\bJ\u001e\u0010)\u001a\u00020\u001a2\f\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000+H\u0016\u00f8\u0001\u0000¢\u0006\u0002\u0010\u001dJ\u000f\u0010,\u001a\u0004\u0018\u00010\u000bH\u0010¢\u0006\u0002\b-J\b\u0010.\u001a\u00020/H\u0016R\u001a\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0000@\u0000X\u0081\u000e¢\u0006\b\n\u0000\u0012\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0012\u0010\u0011\u001a\u00020\u0012X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u00020\u000b8\u0000X\u0081\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0010\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u00060" }, d2 = { "Lkotlinx/coroutines/DispatchedContinuation;", "T", "Lkotlinx/coroutines/DispatchedTask;", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "Lkotlinx/coroutines/internal/CoroutineStackFrame;", "Lkotlin/coroutines/Continuation;", "dispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "continuation", "(Lkotlinx/coroutines/CoroutineDispatcher;Lkotlin/coroutines/Continuation;)V", "_state", "", "_state$annotations", "()V", "callerFrame", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "context", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "countOrElement", "delegate", "getDelegate$kotlinx_coroutines_core", "()Lkotlin/coroutines/Continuation;", "dispatchYield", "", "value", "dispatchYield$kotlinx_coroutines_core", "(Ljava/lang/Object;)V", "getStackTraceElement", "Ljava/lang/StackTraceElement;", "Lkotlinx/coroutines/internal/StackTraceElement;", "resumeCancellable", "resumeCancellableWithException", "exception", "", "resumeCancelled", "", "resumeUndispatched", "resumeUndispatchedWithException", "resumeWith", "result", "Lkotlin/Result;", "takeState", "takeState$kotlinx_coroutines_core", "toString", "", "kotlinx-coroutines-core" })
public final class DispatchedContinuation<T> extends DispatchedTask<T> implements CoroutineStackFrame, Continuation<T>
{
    @JvmField
    @Nullable
    public Object _state;
    @Nullable
    private final CoroutineStackFrame callerFrame;
    @JvmField
    @NotNull
    public final Object countOrElement;
    @JvmField
    @NotNull
    public final CoroutineDispatcher dispatcher;
    @JvmField
    @NotNull
    public final Continuation<T> continuation;
    
    @Nullable
    @Override
    public CoroutineStackFrame getCallerFrame() {
        return this.callerFrame;
    }
    
    @Nullable
    @Override
    public StackTraceElement getStackTraceElement() {
        return null;
    }
    
    @Nullable
    @Override
    public Object takeState$kotlinx_coroutines_core() {
        final Object state = this._state;
        if (DebugKt.getASSERTIONS_ENABLED()) {
            final int n = 0;
            if (state == DispatchedKt.access$getUNDEFINED$p()) {
                throw new AssertionError();
            }
        }
        this._state = DispatchedKt.access$getUNDEFINED$p();
        return state;
    }
    
    @NotNull
    @Override
    public Continuation<T> getDelegate$kotlinx_coroutines_core() {
        return this;
    }
    
    @Override
    public void resumeWith(@NotNull final Object result) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        kotlinx/coroutines/DispatchedContinuation.continuation:Lkotlin/coroutines/Continuation;
        //     4: invokeinterface kotlin/coroutines/Continuation.getContext:()Lkotlin/coroutines/CoroutineContext;
        //     9: astore_2        /* context */
        //    10: aload_1         /* result */
        //    11: invokestatic    kotlinx/coroutines/CompletedExceptionallyKt.toState:(Ljava/lang/Object;)Ljava/lang/Object;
        //    14: astore_3        /* state */
        //    15: aload_0         /* this */
        //    16: getfield        kotlinx/coroutines/DispatchedContinuation.dispatcher:Lkotlinx/coroutines/CoroutineDispatcher;
        //    19: aload_2         /* context */
        //    20: invokevirtual   kotlinx/coroutines/CoroutineDispatcher.isDispatchNeeded:(Lkotlin/coroutines/CoroutineContext;)Z
        //    23: ifeq            51
        //    26: aload_0         /* this */
        //    27: aload_3         /* state */
        //    28: putfield        kotlinx/coroutines/DispatchedContinuation._state:Ljava/lang/Object;
        //    31: aload_0         /* this */
        //    32: iconst_0       
        //    33: putfield        kotlinx/coroutines/DispatchedContinuation.resumeMode:I
        //    36: aload_0         /* this */
        //    37: getfield        kotlinx/coroutines/DispatchedContinuation.dispatcher:Lkotlinx/coroutines/CoroutineDispatcher;
        //    40: aload_2         /* context */
        //    41: aload_0         /* this */
        //    42: checkcast       Ljava/lang/Runnable;
        //    45: invokevirtual   kotlinx/coroutines/CoroutineDispatcher.dispatch:(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V
        //    48: goto            250
        //    51: aload_0         /* this */
        //    52: astore          4
        //    54: iconst_0       
        //    55: istore          mode$iv
        //    57: iconst_0       
        //    58: istore          doYield$iv
        //    60: iconst_0       
        //    61: istore          $i$f$executeUnconfined
        //    63: getstatic       kotlinx/coroutines/ThreadLocalEventLoop.INSTANCE:Lkotlinx/coroutines/ThreadLocalEventLoop;
        //    66: invokevirtual   kotlinx/coroutines/ThreadLocalEventLoop.getEventLoop$kotlinx_coroutines_core:()Lkotlinx/coroutines/EventLoop;
        //    69: astore          eventLoop$iv
        //    71: nop            
        //    72: aload           eventLoop$iv
        //    74: invokevirtual   kotlinx/coroutines/EventLoop.isUnconfinedLoopActive:()Z
        //    77: ifeq            106
        //    80: aload           $this$executeUnconfined$iv
        //    82: aload_3         /* state */
        //    83: putfield        kotlinx/coroutines/DispatchedContinuation._state:Ljava/lang/Object;
        //    86: aload           $this$executeUnconfined$iv
        //    88: iload           mode$iv
        //    90: putfield        kotlinx/coroutines/DispatchedContinuation.resumeMode:I
        //    93: aload           eventLoop$iv
        //    95: aload           $this$executeUnconfined$iv
        //    97: checkcast       Lkotlinx/coroutines/DispatchedTask;
        //   100: invokevirtual   kotlinx/coroutines/EventLoop.dispatchUnconfined:(Lkotlinx/coroutines/DispatchedTask;)V
        //   103: goto            249
        //   106: aload           $this$executeUnconfined$iv
        //   108: checkcast       Lkotlinx/coroutines/DispatchedTask;
        //   111: astore          $this$runUnconfinedEventLoop$iv$iv
        //   113: iconst_0       
        //   114: istore          $i$f$runUnconfinedEventLoop
        //   116: aload           eventLoop$iv
        //   118: iconst_1       
        //   119: invokevirtual   kotlinx/coroutines/EventLoop.incrementUseCount:(Z)V
        //   122: nop            
        //   123: iconst_0       
        //   124: istore          $i$a$-executeUnconfined-DispatchedContinuation$resumeWith$1
        //   126: aload_0         /* this */
        //   127: invokevirtual   kotlinx/coroutines/DispatchedContinuation.getContext:()Lkotlin/coroutines/CoroutineContext;
        //   130: astore          12
        //   132: aload_0         /* this */
        //   133: getfield        kotlinx/coroutines/DispatchedContinuation.countOrElement:Ljava/lang/Object;
        //   136: astore          countOrElement$iv
        //   138: iconst_0       
        //   139: istore          $i$f$withCoroutineContext
        //   141: aload           context$iv
        //   143: aload           countOrElement$iv
        //   145: invokestatic    kotlinx/coroutines/internal/ThreadContextKt.updateThreadContext:(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)Ljava/lang/Object;
        //   148: astore          oldValue$iv
        //   150: nop            
        //   151: iconst_0       
        //   152: istore          $i$a$-withCoroutineContext-DispatchedContinuation$resumeWith$1$1
        //   154: aload_0         /* this */
        //   155: getfield        kotlinx/coroutines/DispatchedContinuation.continuation:Lkotlin/coroutines/Continuation;
        //   158: aload_1         /* result */
        //   159: invokeinterface kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //   164: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   167: astore          16
        //   169: aload           context$iv
        //   171: aload           oldValue$iv
        //   173: invokestatic    kotlinx/coroutines/internal/ThreadContextKt.restoreThreadContext:(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V
        //   176: goto            191
        //   179: astore          16
        //   181: aload           context$iv
        //   183: aload           oldValue$iv
        //   185: invokestatic    kotlinx/coroutines/internal/ThreadContextKt.restoreThreadContext:(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V
        //   188: aload           16
        //   190: athrow         
        //   191: nop            
        //   192: nop            
        //   193: nop            
        //   194: aload           eventLoop$iv
        //   196: invokevirtual   kotlinx/coroutines/EventLoop.processUnconfinedEvent:()Z
        //   199: ifne            205
        //   202: goto            208
        //   205: goto            193
        //   208: aload           eventLoop$iv
        //   210: iconst_1       
        //   211: invokevirtual   kotlinx/coroutines/EventLoop.decrementUseCount:(Z)V
        //   214: goto            247
        //   217: astore          e$iv$iv
        //   219: aload           $this$runUnconfinedEventLoop$iv$iv
        //   221: aload           e$iv$iv
        //   223: aconst_null    
        //   224: invokevirtual   kotlinx/coroutines/DispatchedTask.handleFatalException$kotlinx_coroutines_core:(Ljava/lang/Throwable;Ljava/lang/Throwable;)V
        //   227: aload           eventLoop$iv
        //   229: iconst_1       
        //   230: invokevirtual   kotlinx/coroutines/EventLoop.decrementUseCount:(Z)V
        //   233: goto            247
        //   236: astore          17
        //   238: aload           eventLoop$iv
        //   240: iconst_1       
        //   241: invokevirtual   kotlinx/coroutines/EventLoop.decrementUseCount:(Z)V
        //   244: aload           17
        //   246: athrow         
        //   247: nop            
        //   248: nop            
        //   249: nop            
        //   250: return         
        //    StackMapTable: 00 0C FD 00 33 07 00 83 07 00 5C FF 00 36 00 09 07 00 02 07 00 5C 07 00 83 07 00 5C 07 00 02 01 01 01 07 00 8F 00 00 FF 00 48 00 10 07 00 02 07 00 5C 07 00 83 07 00 5C 07 00 02 01 01 01 07 00 8F 07 00 05 01 01 07 00 83 07 00 5C 01 07 00 5C 00 01 07 00 63 FC 00 0B 07 00 A7 01 0B 02 FF 00 08 00 0B 07 00 02 07 00 5C 07 00 83 07 00 5C 07 00 02 01 01 01 07 00 8F 07 00 05 01 00 01 07 00 63 52 07 00 63 0A F9 00 01 FF 00 00 00 04 07 00 02 07 00 5C 07 00 83 07 00 5C 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  150    169    179    191    Any
        //  179    181    179    191    Any
        //  122    208    217    236    Ljava/lang/Throwable;
        //  122    208    236    247    Any
        //  217    227    236    247    Any
        //  236    238    236    247    Any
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
    
    public final void resumeCancellable(final T value) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     2: istore_2        /* $i$f$resumeCancellable */
        //     3: aload_0         /* this */
        //     4: getfield        kotlinx/coroutines/DispatchedContinuation.dispatcher:Lkotlinx/coroutines/CoroutineDispatcher;
        //     7: aload_0         /* this */
        //     8: invokevirtual   kotlinx/coroutines/DispatchedContinuation.getContext:()Lkotlin/coroutines/CoroutineContext;
        //    11: invokevirtual   kotlinx/coroutines/CoroutineDispatcher.isDispatchNeeded:(Lkotlin/coroutines/CoroutineContext;)Z
        //    14: ifeq            45
        //    17: aload_0         /* this */
        //    18: aload_1         /* value */
        //    19: putfield        kotlinx/coroutines/DispatchedContinuation._state:Ljava/lang/Object;
        //    22: aload_0         /* this */
        //    23: iconst_1       
        //    24: putfield        kotlinx/coroutines/DispatchedContinuation.resumeMode:I
        //    27: aload_0         /* this */
        //    28: getfield        kotlinx/coroutines/DispatchedContinuation.dispatcher:Lkotlinx/coroutines/CoroutineDispatcher;
        //    31: aload_0         /* this */
        //    32: invokevirtual   kotlinx/coroutines/DispatchedContinuation.getContext:()Lkotlin/coroutines/CoroutineContext;
        //    35: aload_0         /* this */
        //    36: checkcast       Ljava/lang/Runnable;
        //    39: invokevirtual   kotlinx/coroutines/CoroutineDispatcher.dispatch:(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V
        //    42: goto            423
        //    45: aload_0         /* this */
        //    46: astore_3       
        //    47: iconst_1       
        //    48: istore          mode$iv
        //    50: iconst_0       
        //    51: istore          doYield$iv
        //    53: iconst_0       
        //    54: istore          $i$f$executeUnconfined
        //    56: getstatic       kotlinx/coroutines/ThreadLocalEventLoop.INSTANCE:Lkotlinx/coroutines/ThreadLocalEventLoop;
        //    59: invokevirtual   kotlinx/coroutines/ThreadLocalEventLoop.getEventLoop$kotlinx_coroutines_core:()Lkotlinx/coroutines/EventLoop;
        //    62: astore          eventLoop$iv
        //    64: nop            
        //    65: aload           eventLoop$iv
        //    67: invokevirtual   kotlinx/coroutines/EventLoop.isUnconfinedLoopActive:()Z
        //    70: ifeq            96
        //    73: aload_3         /* $this$executeUnconfined$iv */
        //    74: aload_1         /* value */
        //    75: putfield        kotlinx/coroutines/DispatchedContinuation._state:Ljava/lang/Object;
        //    78: aload_3         /* $this$executeUnconfined$iv */
        //    79: iload           mode$iv
        //    81: putfield        kotlinx/coroutines/DispatchedContinuation.resumeMode:I
        //    84: aload           eventLoop$iv
        //    86: aload_3         /* $this$executeUnconfined$iv */
        //    87: checkcast       Lkotlinx/coroutines/DispatchedTask;
        //    90: invokevirtual   kotlinx/coroutines/EventLoop.dispatchUnconfined:(Lkotlinx/coroutines/DispatchedTask;)V
        //    93: goto            422
        //    96: aload_3         /* $this$executeUnconfined$iv */
        //    97: checkcast       Lkotlinx/coroutines/DispatchedTask;
        //   100: astore          $this$runUnconfinedEventLoop$iv$iv
        //   102: iconst_0       
        //   103: istore          $i$f$runUnconfinedEventLoop
        //   105: aload           eventLoop$iv
        //   107: iconst_1       
        //   108: invokevirtual   kotlinx/coroutines/EventLoop.incrementUseCount:(Z)V
        //   111: nop            
        //   112: iconst_0       
        //   113: istore          $i$a$-executeUnconfined-DispatchedContinuation$resumeCancellable$1
        //   115: aload_0         /* this */
        //   116: astore          this_$iv
        //   118: iconst_0       
        //   119: istore          $i$f$resumeCancelled
        //   121: aload           this_$iv
        //   123: invokevirtual   kotlinx/coroutines/DispatchedContinuation.getContext:()Lkotlin/coroutines/CoroutineContext;
        //   126: getstatic       kotlinx/coroutines/Job.Key:Lkotlinx/coroutines/Job$Key;
        //   129: checkcast       Lkotlin/coroutines/CoroutineContext$Key;
        //   132: invokeinterface kotlin/coroutines/CoroutineContext.get:(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;
        //   137: checkcast       Lkotlinx/coroutines/Job;
        //   140: astore          job$iv
        //   142: aload           job$iv
        //   144: ifnull          211
        //   147: aload           job$iv
        //   149: invokeinterface kotlinx/coroutines/Job.isActive:()Z
        //   154: ifne            211
        //   157: aload           this_$iv
        //   159: astore          14
        //   161: aload           job$iv
        //   163: invokeinterface kotlinx/coroutines/Job.getCancellationException:()Ljava/util/concurrent/CancellationException;
        //   168: checkcast       Ljava/lang/Throwable;
        //   171: astore          15
        //   173: iconst_0       
        //   174: istore          16
        //   176: aload           14
        //   178: getstatic       kotlin/Result.Companion:Lkotlin/Result$Companion;
        //   181: astore          17
        //   183: astore          18
        //   185: iconst_0       
        //   186: istore          19
        //   188: aload           15
        //   190: invokestatic    kotlin/ResultKt.createFailure:(Ljava/lang/Throwable;)Ljava/lang/Object;
        //   193: invokestatic    kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   196: astore          20
        //   198: aload           18
        //   200: aload           20
        //   202: invokeinterface kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //   207: iconst_1       
        //   208: goto            212
        //   211: iconst_0       
        //   212: ifne            340
        //   215: aload_0         /* this */
        //   216: astore          11
        //   218: aload_1         /* value */
        //   219: astore          value$iv
        //   221: iconst_0       
        //   222: istore          $i$f$resumeUndispatched
        //   224: aload           this_$iv
        //   226: invokevirtual   kotlinx/coroutines/DispatchedContinuation.getContext:()Lkotlin/coroutines/CoroutineContext;
        //   229: astore          14
        //   231: aload           this_$iv
        //   233: getfield        kotlinx/coroutines/DispatchedContinuation.countOrElement:Ljava/lang/Object;
        //   236: astore          countOrElement$iv$iv
        //   238: iconst_0       
        //   239: istore          $i$f$withCoroutineContext
        //   241: aload           context$iv$iv
        //   243: aload           countOrElement$iv$iv
        //   245: invokestatic    kotlinx/coroutines/internal/ThreadContextKt.updateThreadContext:(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)Ljava/lang/Object;
        //   248: astore          oldValue$iv$iv
        //   250: nop            
        //   251: iconst_0       
        //   252: istore          $i$a$-withCoroutineContext-DispatchedContinuation$resumeUndispatched$1$iv
        //   254: aload           this_$iv
        //   256: getfield        kotlinx/coroutines/DispatchedContinuation.continuation:Lkotlin/coroutines/Continuation;
        //   259: astore          19
        //   261: aload           value$iv
        //   263: astore          20
        //   265: iconst_0       
        //   266: istore          21
        //   268: aload           19
        //   270: getstatic       kotlin/Result.Companion:Lkotlin/Result$Companion;
        //   273: astore          22
        //   275: astore          23
        //   277: iconst_0       
        //   278: istore          24
        //   280: aload           20
        //   282: invokestatic    kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   285: astore          25
        //   287: aload           23
        //   289: aload           25
        //   291: invokeinterface kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //   296: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   299: astore          26
        //   301: iconst_1       
        //   302: invokestatic    kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //   305: aload           context$iv$iv
        //   307: aload           oldValue$iv$iv
        //   309: invokestatic    kotlinx/coroutines/internal/ThreadContextKt.restoreThreadContext:(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V
        //   312: iconst_1       
        //   313: invokestatic    kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //   316: goto            339
        //   319: astore          26
        //   321: iconst_1       
        //   322: invokestatic    kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //   325: aload           context$iv$iv
        //   327: aload           oldValue$iv$iv
        //   329: invokestatic    kotlinx/coroutines/internal/ThreadContextKt.restoreThreadContext:(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V
        //   332: iconst_1       
        //   333: invokestatic    kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //   336: aload           26
        //   338: athrow         
        //   339: nop            
        //   340: nop            
        //   341: nop            
        //   342: nop            
        //   343: aload           eventLoop$iv
        //   345: invokevirtual   kotlinx/coroutines/EventLoop.processUnconfinedEvent:()Z
        //   348: ifne            354
        //   351: goto            357
        //   354: goto            342
        //   357: iconst_1       
        //   358: invokestatic    kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //   361: aload           eventLoop$iv
        //   363: iconst_1       
        //   364: invokevirtual   kotlinx/coroutines/EventLoop.decrementUseCount:(Z)V
        //   367: iconst_1       
        //   368: invokestatic    kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //   371: goto            420
        //   374: astore          e$iv$iv
        //   376: aload           $this$runUnconfinedEventLoop$iv$iv
        //   378: aload           e$iv$iv
        //   380: aconst_null    
        //   381: invokevirtual   kotlinx/coroutines/DispatchedTask.handleFatalException$kotlinx_coroutines_core:(Ljava/lang/Throwable;Ljava/lang/Throwable;)V
        //   384: iconst_1       
        //   385: invokestatic    kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //   388: aload           eventLoop$iv
        //   390: iconst_1       
        //   391: invokevirtual   kotlinx/coroutines/EventLoop.decrementUseCount:(Z)V
        //   394: iconst_1       
        //   395: invokestatic    kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //   398: goto            420
        //   401: astore          27
        //   403: iconst_1       
        //   404: invokestatic    kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //   407: aload           eventLoop$iv
        //   409: iconst_1       
        //   410: invokevirtual   kotlinx/coroutines/EventLoop.decrementUseCount:(Z)V
        //   413: iconst_1       
        //   414: invokestatic    kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //   417: aload           27
        //   419: athrow         
        //   420: nop            
        //   421: nop            
        //   422: nop            
        //   423: return         
        //    Signature:
        //  (TT;)V
        //    StackMapTable: 00 0F FC 00 2D 01 FF 00 32 00 08 07 00 02 07 00 5C 01 07 00 02 01 01 01 07 00 8F 00 00 FF 00 72 00 0E 07 00 02 07 00 5C 01 07 00 02 01 01 01 07 00 8F 07 00 05 01 01 07 00 02 01 07 00 CB 00 00 40 01 FF 00 6A 00 12 07 00 02 07 00 5C 01 07 00 02 01 01 01 07 00 8F 07 00 05 01 01 07 00 02 07 00 5C 01 07 00 83 07 00 5C 01 07 00 5C 00 01 07 00 63 FF 00 13 00 1B 07 00 02 07 00 5C 01 07 00 02 01 01 01 07 00 8F 07 00 05 01 01 07 00 02 07 00 5C 01 07 00 83 07 00 5C 01 07 00 5C 01 07 00 09 07 00 5C 01 07 00 F6 07 00 09 01 07 00 5C 07 00 A7 00 00 FF 00 00 00 0C 07 00 02 07 00 5C 01 07 00 02 01 01 01 07 00 8F 07 00 05 01 01 07 00 02 00 00 01 0B 02 FF 00 10 00 0A 07 00 02 07 00 5C 01 07 00 02 01 01 01 07 00 8F 07 00 05 01 00 01 07 00 63 5A 07 00 63 12 F9 00 01 FF 00 00 00 03 07 00 02 07 00 5C 01 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  250    301    319    339    Any
        //  319    321    319    339    Any
        //  111    357    374    401    Ljava/lang/Throwable;
        //  111    357    401    420    Any
        //  374    384    401    420    Any
        //  401    403    401    420    Any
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
    
    public final void resumeCancellableWithException(@NotNull final Throwable exception) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     2: istore_2        /* $i$f$resumeCancellableWithException */
        //     3: aload_1         /* exception */
        //     4: ldc_w           "exception"
        //     7: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    10: aload_0         /* this */
        //    11: getfield        kotlinx/coroutines/DispatchedContinuation.continuation:Lkotlin/coroutines/Continuation;
        //    14: invokeinterface kotlin/coroutines/Continuation.getContext:()Lkotlin/coroutines/CoroutineContext;
        //    19: astore_3        /* context */
        //    20: new             Lkotlinx/coroutines/CompletedExceptionally;
        //    23: dup            
        //    24: aload_1         /* exception */
        //    25: iconst_0       
        //    26: iconst_2       
        //    27: aconst_null    
        //    28: invokespecial   kotlinx/coroutines/CompletedExceptionally.<init>:(Ljava/lang/Throwable;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //    31: astore          state
        //    33: aload_0         /* this */
        //    34: getfield        kotlinx/coroutines/DispatchedContinuation.dispatcher:Lkotlinx/coroutines/CoroutineDispatcher;
        //    37: aload_3         /* context */
        //    38: invokevirtual   kotlinx/coroutines/CoroutineDispatcher.isDispatchNeeded:(Lkotlin/coroutines/CoroutineContext;)Z
        //    41: ifeq            79
        //    44: aload_0         /* this */
        //    45: new             Lkotlinx/coroutines/CompletedExceptionally;
        //    48: dup            
        //    49: aload_1         /* exception */
        //    50: iconst_0       
        //    51: iconst_2       
        //    52: aconst_null    
        //    53: invokespecial   kotlinx/coroutines/CompletedExceptionally.<init>:(Ljava/lang/Throwable;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //    56: putfield        kotlinx/coroutines/DispatchedContinuation._state:Ljava/lang/Object;
        //    59: aload_0         /* this */
        //    60: iconst_1       
        //    61: putfield        kotlinx/coroutines/DispatchedContinuation.resumeMode:I
        //    64: aload_0         /* this */
        //    65: getfield        kotlinx/coroutines/DispatchedContinuation.dispatcher:Lkotlinx/coroutines/CoroutineDispatcher;
        //    68: aload_3         /* context */
        //    69: aload_0         /* this */
        //    70: checkcast       Ljava/lang/Runnable;
        //    73: invokevirtual   kotlinx/coroutines/CoroutineDispatcher.dispatch:(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V
        //    76: goto            477
        //    79: aload_0         /* this */
        //    80: astore          5
        //    82: iconst_1       
        //    83: istore          mode$iv
        //    85: iconst_0       
        //    86: istore          doYield$iv
        //    88: iconst_0       
        //    89: istore          $i$f$executeUnconfined
        //    91: getstatic       kotlinx/coroutines/ThreadLocalEventLoop.INSTANCE:Lkotlinx/coroutines/ThreadLocalEventLoop;
        //    94: invokevirtual   kotlinx/coroutines/ThreadLocalEventLoop.getEventLoop$kotlinx_coroutines_core:()Lkotlinx/coroutines/EventLoop;
        //    97: astore          eventLoop$iv
        //    99: nop            
        //   100: aload           eventLoop$iv
        //   102: invokevirtual   kotlinx/coroutines/EventLoop.isUnconfinedLoopActive:()Z
        //   105: ifeq            135
        //   108: aload           $this$executeUnconfined$iv
        //   110: aload           state
        //   112: putfield        kotlinx/coroutines/DispatchedContinuation._state:Ljava/lang/Object;
        //   115: aload           $this$executeUnconfined$iv
        //   117: iload           mode$iv
        //   119: putfield        kotlinx/coroutines/DispatchedContinuation.resumeMode:I
        //   122: aload           eventLoop$iv
        //   124: aload           $this$executeUnconfined$iv
        //   126: checkcast       Lkotlinx/coroutines/DispatchedTask;
        //   129: invokevirtual   kotlinx/coroutines/EventLoop.dispatchUnconfined:(Lkotlinx/coroutines/DispatchedTask;)V
        //   132: goto            476
        //   135: aload           $this$executeUnconfined$iv
        //   137: checkcast       Lkotlinx/coroutines/DispatchedTask;
        //   140: astore          $this$runUnconfinedEventLoop$iv$iv
        //   142: iconst_0       
        //   143: istore          $i$f$runUnconfinedEventLoop
        //   145: aload           eventLoop$iv
        //   147: iconst_1       
        //   148: invokevirtual   kotlinx/coroutines/EventLoop.incrementUseCount:(Z)V
        //   151: nop            
        //   152: iconst_0       
        //   153: istore          $i$a$-executeUnconfined-DispatchedContinuation$resumeCancellableWithException$1
        //   155: aload_0         /* this */
        //   156: astore          this_$iv
        //   158: iconst_0       
        //   159: istore          $i$f$resumeCancelled
        //   161: aload           this_$iv
        //   163: invokevirtual   kotlinx/coroutines/DispatchedContinuation.getContext:()Lkotlin/coroutines/CoroutineContext;
        //   166: getstatic       kotlinx/coroutines/Job.Key:Lkotlinx/coroutines/Job$Key;
        //   169: checkcast       Lkotlin/coroutines/CoroutineContext$Key;
        //   172: invokeinterface kotlin/coroutines/CoroutineContext.get:(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;
        //   177: checkcast       Lkotlinx/coroutines/Job;
        //   180: astore          job$iv
        //   182: aload           job$iv
        //   184: ifnull          251
        //   187: aload           job$iv
        //   189: invokeinterface kotlinx/coroutines/Job.isActive:()Z
        //   194: ifne            251
        //   197: aload           this_$iv
        //   199: astore          16
        //   201: aload           job$iv
        //   203: invokeinterface kotlinx/coroutines/Job.getCancellationException:()Ljava/util/concurrent/CancellationException;
        //   208: checkcast       Ljava/lang/Throwable;
        //   211: astore          17
        //   213: iconst_0       
        //   214: istore          18
        //   216: aload           16
        //   218: getstatic       kotlin/Result.Companion:Lkotlin/Result$Companion;
        //   221: astore          19
        //   223: astore          20
        //   225: iconst_0       
        //   226: istore          21
        //   228: aload           17
        //   230: invokestatic    kotlin/ResultKt.createFailure:(Ljava/lang/Throwable;)Ljava/lang/Object;
        //   233: invokestatic    kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   236: astore          22
        //   238: aload           20
        //   240: aload           22
        //   242: invokeinterface kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //   247: iconst_1       
        //   248: goto            252
        //   251: iconst_0       
        //   252: ifne            394
        //   255: aload_0         /* this */
        //   256: astore          13
        //   258: aload_1         /* exception */
        //   259: astore          exception$iv
        //   261: iconst_0       
        //   262: istore          $i$f$resumeUndispatchedWithException
        //   264: aload           this_$iv
        //   266: invokevirtual   kotlinx/coroutines/DispatchedContinuation.getContext:()Lkotlin/coroutines/CoroutineContext;
        //   269: astore          16
        //   271: aload           this_$iv
        //   273: getfield        kotlinx/coroutines/DispatchedContinuation.countOrElement:Ljava/lang/Object;
        //   276: astore          countOrElement$iv$iv
        //   278: iconst_0       
        //   279: istore          $i$f$withCoroutineContext
        //   281: aload           context$iv$iv
        //   283: aload           countOrElement$iv$iv
        //   285: invokestatic    kotlinx/coroutines/internal/ThreadContextKt.updateThreadContext:(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)Ljava/lang/Object;
        //   288: astore          oldValue$iv$iv
        //   290: nop            
        //   291: iconst_0       
        //   292: istore          $i$a$-withCoroutineContext-DispatchedContinuation$resumeUndispatchedWithException$1$iv
        //   294: aload           this_$iv
        //   296: getfield        kotlinx/coroutines/DispatchedContinuation.continuation:Lkotlin/coroutines/Continuation;
        //   299: astore          21
        //   301: aload           exception$iv
        //   303: astore          exception$iv$iv
        //   305: iconst_0       
        //   306: istore          $i$f$resumeWithStackTrace
        //   308: aload           $this$resumeWithStackTrace$iv$iv
        //   310: getstatic       kotlin/Result.Companion:Lkotlin/Result$Companion;
        //   313: astore          24
        //   315: aload           exception$iv$iv
        //   317: aload           $this$resumeWithStackTrace$iv$iv
        //   319: invokestatic    kotlinx/coroutines/internal/StackTraceRecoveryKt.recoverStackTrace:(Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)Ljava/lang/Throwable;
        //   322: astore          25
        //   324: astore          26
        //   326: iconst_0       
        //   327: istore          27
        //   329: aload           25
        //   331: invokestatic    kotlin/ResultKt.createFailure:(Ljava/lang/Throwable;)Ljava/lang/Object;
        //   334: invokestatic    kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   337: astore          28
        //   339: aload           26
        //   341: aload           28
        //   343: invokeinterface kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //   348: nop            
        //   349: nop            
        //   350: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   353: astore          29
        //   355: iconst_1       
        //   356: invokestatic    kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //   359: aload           context$iv$iv
        //   361: aload           oldValue$iv$iv
        //   363: invokestatic    kotlinx/coroutines/internal/ThreadContextKt.restoreThreadContext:(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V
        //   366: iconst_1       
        //   367: invokestatic    kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //   370: goto            393
        //   373: astore          29
        //   375: iconst_1       
        //   376: invokestatic    kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //   379: aload           context$iv$iv
        //   381: aload           oldValue$iv$iv
        //   383: invokestatic    kotlinx/coroutines/internal/ThreadContextKt.restoreThreadContext:(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V
        //   386: iconst_1       
        //   387: invokestatic    kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //   390: aload           29
        //   392: athrow         
        //   393: nop            
        //   394: nop            
        //   395: nop            
        //   396: nop            
        //   397: aload           eventLoop$iv
        //   399: invokevirtual   kotlinx/coroutines/EventLoop.processUnconfinedEvent:()Z
        //   402: ifne            408
        //   405: goto            411
        //   408: goto            396
        //   411: iconst_1       
        //   412: invokestatic    kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //   415: aload           eventLoop$iv
        //   417: iconst_1       
        //   418: invokevirtual   kotlinx/coroutines/EventLoop.decrementUseCount:(Z)V
        //   421: iconst_1       
        //   422: invokestatic    kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //   425: goto            474
        //   428: astore          e$iv$iv
        //   430: aload           $this$runUnconfinedEventLoop$iv$iv
        //   432: aload           e$iv$iv
        //   434: aconst_null    
        //   435: invokevirtual   kotlinx/coroutines/DispatchedTask.handleFatalException$kotlinx_coroutines_core:(Ljava/lang/Throwable;Ljava/lang/Throwable;)V
        //   438: iconst_1       
        //   439: invokestatic    kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //   442: aload           eventLoop$iv
        //   444: iconst_1       
        //   445: invokevirtual   kotlinx/coroutines/EventLoop.decrementUseCount:(Z)V
        //   448: iconst_1       
        //   449: invokestatic    kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //   452: goto            474
        //   455: astore          30
        //   457: iconst_1       
        //   458: invokestatic    kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //   461: aload           eventLoop$iv
        //   463: iconst_1       
        //   464: invokevirtual   kotlinx/coroutines/EventLoop.decrementUseCount:(Z)V
        //   467: iconst_1       
        //   468: invokestatic    kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //   471: aload           30
        //   473: athrow         
        //   474: nop            
        //   475: nop            
        //   476: nop            
        //   477: return         
        //    StackMapTable: 00 0F FE 00 4F 01 07 00 83 07 01 0C FF 00 37 00 0A 07 00 02 07 00 63 01 07 00 83 07 01 0C 07 00 02 01 01 01 07 00 8F 00 00 FF 00 73 00 10 07 00 02 07 00 63 01 07 00 83 07 01 0C 07 00 02 01 01 01 07 00 8F 07 00 05 01 01 07 00 02 01 07 00 CB 00 00 40 01 FF 00 78 00 14 07 00 02 07 00 63 01 07 00 83 07 01 0C 07 00 02 01 01 01 07 00 8F 07 00 05 01 01 07 00 02 07 00 63 01 07 00 83 07 00 5C 01 07 00 5C 00 01 07 00 63 FF 00 13 00 1E 07 00 02 07 00 63 01 07 00 83 07 01 0C 07 00 02 01 01 01 07 00 8F 07 00 05 01 01 07 00 02 07 00 63 01 07 00 83 07 00 5C 01 07 00 5C 01 07 00 09 07 00 63 01 07 00 F6 07 00 63 07 00 09 01 07 00 5C 07 00 A7 00 00 FF 00 00 00 0E 07 00 02 07 00 63 01 07 00 83 07 01 0C 07 00 02 01 01 01 07 00 8F 07 00 05 01 01 07 00 02 00 00 01 0B 02 FF 00 10 00 0C 07 00 02 07 00 63 01 07 00 83 07 01 0C 07 00 02 01 01 01 07 00 8F 07 00 05 01 00 01 07 00 63 5A 07 00 63 12 F9 00 01 FF 00 00 00 05 07 00 02 07 00 63 01 07 00 83 07 01 0C 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  290    355    373    393    Any
        //  373    375    373    393    Any
        //  151    411    428    455    Ljava/lang/Throwable;
        //  151    411    455    474    Any
        //  428    438    455    474    Any
        //  455    457    455    474    Any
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
    
    public final boolean resumeCancelled() {
        final int $i$f$resumeCancelled = 0;
        final Job job = this.getContext().get((CoroutineContext.Key<Job>)Job.Key);
        if (job != null && !job.isActive()) {
            final Throwable exception = job.getCancellationException();
            final Result.Companion companion = Result.Companion;
            this.resumeWith(Result.constructor-impl(ResultKt.createFailure(exception)));
            return true;
        }
        return false;
    }
    
    public final void resumeUndispatched(final T value) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     2: istore_2        /* $i$f$resumeUndispatched */
        //     3: aload_0         /* this */
        //     4: invokevirtual   kotlinx/coroutines/DispatchedContinuation.getContext:()Lkotlin/coroutines/CoroutineContext;
        //     7: astore_3       
        //     8: aload_0         /* this */
        //     9: getfield        kotlinx/coroutines/DispatchedContinuation.countOrElement:Ljava/lang/Object;
        //    12: astore          countOrElement$iv
        //    14: iconst_0       
        //    15: istore          $i$f$withCoroutineContext
        //    17: aload_3         /* context$iv */
        //    18: aload           countOrElement$iv
        //    20: invokestatic    kotlinx/coroutines/internal/ThreadContextKt.updateThreadContext:(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)Ljava/lang/Object;
        //    23: astore          oldValue$iv
        //    25: nop            
        //    26: iconst_0       
        //    27: istore          $i$a$-withCoroutineContext-DispatchedContinuation$resumeUndispatched$1
        //    29: aload_0         /* this */
        //    30: getfield        kotlinx/coroutines/DispatchedContinuation.continuation:Lkotlin/coroutines/Continuation;
        //    33: astore          8
        //    35: aload_1         /* value */
        //    36: astore          9
        //    38: iconst_0       
        //    39: istore          10
        //    41: aload           8
        //    43: getstatic       kotlin/Result.Companion:Lkotlin/Result$Companion;
        //    46: astore          11
        //    48: astore          12
        //    50: iconst_0       
        //    51: istore          13
        //    53: aload           9
        //    55: invokestatic    kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //    58: astore          14
        //    60: aload           12
        //    62: aload           14
        //    64: invokeinterface kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //    69: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //    72: astore          15
        //    74: iconst_1       
        //    75: invokestatic    kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //    78: aload_3         /* context$iv */
        //    79: aload           oldValue$iv
        //    81: invokestatic    kotlinx/coroutines/internal/ThreadContextKt.restoreThreadContext:(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V
        //    84: iconst_1       
        //    85: invokestatic    kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //    88: goto            110
        //    91: astore          15
        //    93: iconst_1       
        //    94: invokestatic    kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //    97: aload_3         /* context$iv */
        //    98: aload           oldValue$iv
        //   100: invokestatic    kotlinx/coroutines/internal/ThreadContextKt.restoreThreadContext:(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V
        //   103: iconst_1       
        //   104: invokestatic    kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //   107: aload           15
        //   109: athrow         
        //   110: return         
        //    Signature:
        //  (TT;)V
        //    StackMapTable: 00 02 FF 00 5B 00 07 07 00 02 07 00 5C 01 07 00 83 07 00 5C 01 07 00 5C 00 01 07 00 63 FF 00 12 00 10 07 00 02 07 00 5C 01 07 00 83 07 00 5C 01 07 00 5C 01 07 00 09 07 00 5C 01 07 00 F6 07 00 09 01 07 00 5C 07 00 A7 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  25     74     91     110    Any
        //  91     93     91     110    Any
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
    
    public final void resumeUndispatchedWithException(@NotNull final Throwable exception) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     2: istore_2        /* $i$f$resumeUndispatchedWithException */
        //     3: aload_1         /* exception */
        //     4: ldc_w           "exception"
        //     7: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    10: aload_0         /* this */
        //    11: invokevirtual   kotlinx/coroutines/DispatchedContinuation.getContext:()Lkotlin/coroutines/CoroutineContext;
        //    14: astore_3       
        //    15: aload_0         /* this */
        //    16: getfield        kotlinx/coroutines/DispatchedContinuation.countOrElement:Ljava/lang/Object;
        //    19: astore          countOrElement$iv
        //    21: iconst_0       
        //    22: istore          $i$f$withCoroutineContext
        //    24: aload_3         /* context$iv */
        //    25: aload           countOrElement$iv
        //    27: invokestatic    kotlinx/coroutines/internal/ThreadContextKt.updateThreadContext:(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)Ljava/lang/Object;
        //    30: astore          oldValue$iv
        //    32: nop            
        //    33: iconst_0       
        //    34: istore          $i$a$-withCoroutineContext-DispatchedContinuation$resumeUndispatchedWithException$1
        //    36: aload_0         /* this */
        //    37: getfield        kotlinx/coroutines/DispatchedContinuation.continuation:Lkotlin/coroutines/Continuation;
        //    40: astore          8
        //    42: aload_1         /* exception */
        //    43: astore          exception$iv
        //    45: iconst_0       
        //    46: istore          $i$f$resumeWithStackTrace
        //    48: aload           $this$resumeWithStackTrace$iv
        //    50: getstatic       kotlin/Result.Companion:Lkotlin/Result$Companion;
        //    53: astore          11
        //    55: aload           exception$iv
        //    57: aload           $this$resumeWithStackTrace$iv
        //    59: invokestatic    kotlinx/coroutines/internal/StackTraceRecoveryKt.recoverStackTrace:(Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)Ljava/lang/Throwable;
        //    62: astore          12
        //    64: astore          13
        //    66: iconst_0       
        //    67: istore          14
        //    69: aload           12
        //    71: invokestatic    kotlin/ResultKt.createFailure:(Ljava/lang/Throwable;)Ljava/lang/Object;
        //    74: invokestatic    kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //    77: astore          15
        //    79: aload           13
        //    81: aload           15
        //    83: invokeinterface kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //    88: nop            
        //    89: nop            
        //    90: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //    93: astore          16
        //    95: iconst_1       
        //    96: invokestatic    kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //    99: aload_3         /* context$iv */
        //   100: aload           oldValue$iv
        //   102: invokestatic    kotlinx/coroutines/internal/ThreadContextKt.restoreThreadContext:(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V
        //   105: iconst_1       
        //   106: invokestatic    kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //   109: goto            131
        //   112: astore          16
        //   114: iconst_1       
        //   115: invokestatic    kotlin/jvm/internal/InlineMarker.finallyStart:(I)V
        //   118: aload_3         /* context$iv */
        //   119: aload           oldValue$iv
        //   121: invokestatic    kotlinx/coroutines/internal/ThreadContextKt.restoreThreadContext:(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V
        //   124: iconst_1       
        //   125: invokestatic    kotlin/jvm/internal/InlineMarker.finallyEnd:(I)V
        //   128: aload           16
        //   130: athrow         
        //   131: return         
        //    StackMapTable: 00 02 FF 00 70 00 07 07 00 02 07 00 63 01 07 00 83 07 00 5C 01 07 00 5C 00 01 07 00 63 FF 00 12 00 11 07 00 02 07 00 63 01 07 00 83 07 00 5C 01 07 00 5C 01 07 00 09 07 00 63 01 07 00 F6 07 00 63 07 00 09 01 07 00 5C 07 00 A7 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  32     95     112    131    Any
        //  112    114    112    131    Any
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
    
    public final void dispatchYield$kotlinx_coroutines_core(final T value) {
        final CoroutineContext context = this.continuation.getContext();
        this._state = value;
        this.resumeMode = 1;
        this.dispatcher.dispatchYield(context, this);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "DispatchedContinuation[" + this.dispatcher + ", " + DebugStringsKt.toDebugString(this.continuation) + ']';
    }
    
    public DispatchedContinuation(@NotNull final CoroutineDispatcher dispatcher, @NotNull final Continuation<? super T> continuation) {
        Intrinsics.checkParameterIsNotNull(dispatcher, "dispatcher");
        Intrinsics.checkParameterIsNotNull(continuation, "continuation");
        super(0);
        this.dispatcher = dispatcher;
        this.continuation = (Continuation<T>)continuation;
        this._state = DispatchedKt.access$getUNDEFINED$p();
        Continuation<T> continuation2;
        if (!((continuation2 = this.continuation) instanceof CoroutineStackFrame)) {
            continuation2 = null;
        }
        this.callerFrame = (CoroutineStackFrame)continuation2;
        this.countOrElement = ThreadContextKt.threadContextElements(this.getContext());
    }
    
    @NotNull
    @Override
    public CoroutineContext getContext() {
        return this.continuation.getContext();
    }
}
