// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;
import kotlin.ResultKt;
import kotlinx.coroutines.internal.StackTraceRecoveryKt;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.InlineMarker;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import kotlinx.coroutines.internal.Symbol;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000N\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\"\u0010\u0004\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0006*\b\u0012\u0004\u0012\u0002H\u00060\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u0000\u001a;\u0010\n\u001a\u00020\u000b*\u0006\u0012\u0002\b\u00030\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011H\u0082\b\u001a.\u0010\u0012\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0006*\b\u0012\u0004\u0012\u0002H\u00060\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00060\u00142\u0006\u0010\u0015\u001a\u00020\tH\u0000\u001a%\u0010\u0016\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0006*\b\u0012\u0004\u0012\u0002H\u00060\u00142\u0006\u0010\u0017\u001a\u0002H\u0006H\u0000¢\u0006\u0002\u0010\u0018\u001a \u0010\u0019\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0006*\b\u0012\u0004\u0012\u0002H\u00060\u00142\u0006\u0010\u001a\u001a\u00020\u001bH\u0000\u001a%\u0010\u001c\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0006*\b\u0012\u0004\u0012\u0002H\u00060\u00142\u0006\u0010\u0017\u001a\u0002H\u0006H\u0000¢\u0006\u0002\u0010\u0018\u001a \u0010\u001d\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0006*\b\u0012\u0004\u0012\u0002H\u00060\u00142\u0006\u0010\u001a\u001a\u00020\u001bH\u0000\u001a\u0010\u0010\u001e\u001a\u00020\u0005*\u0006\u0012\u0002\b\u00030\u0007H\u0002\u001a\u0019\u0010\u001f\u001a\u00020\u0005*\u0006\u0012\u0002\b\u00030\u00142\u0006\u0010\u001a\u001a\u00020\u001bH\u0080\b\u001a'\u0010 \u001a\u00020\u0005*\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010!\u001a\u00020\"2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011H\u0082\b\u001a\u0012\u0010#\u001a\u00020\u000b*\b\u0012\u0004\u0012\u00020\u00050\fH\u0000\"\u0016\u0010\u0000\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0002\u0010\u0003¨\u0006$" }, d2 = { "UNDEFINED", "Lkotlinx/coroutines/internal/Symbol;", "UNDEFINED$annotations", "()V", "dispatch", "", "T", "Lkotlinx/coroutines/DispatchedTask;", "mode", "", "executeUnconfined", "", "Lkotlinx/coroutines/DispatchedContinuation;", "contState", "", "doYield", "block", "Lkotlin/Function0;", "resume", "delegate", "Lkotlin/coroutines/Continuation;", "useMode", "resumeCancellable", "value", "(Lkotlin/coroutines/Continuation;Ljava/lang/Object;)V", "resumeCancellableWithException", "exception", "", "resumeDirect", "resumeDirectWithException", "resumeUnconfined", "resumeWithStackTrace", "runUnconfinedEventLoop", "eventLoop", "Lkotlinx/coroutines/EventLoop;", "yieldUndispatched", "kotlinx-coroutines-core" })
public final class DispatchedKt
{
    private static final Symbol UNDEFINED;
    
    private static final boolean executeUnconfined(@NotNull final DispatchedContinuation<?> $this$executeUnconfined, final Object contState, final int mode, final boolean doYield, final Function0<Unit> block) {
        final int $i$f$executeUnconfined = 0;
        final EventLoop eventLoop = ThreadLocalEventLoop.INSTANCE.getEventLoop$kotlinx_coroutines_core();
        if (doYield && eventLoop.isUnconfinedQueueEmpty()) {
            return false;
        }
        boolean b;
        if (eventLoop.isUnconfinedLoopActive()) {
            $this$executeUnconfined._state = contState;
            $this$executeUnconfined.resumeMode = mode;
            eventLoop.dispatchUnconfined($this$executeUnconfined);
            b = true;
        }
        else {
            final DispatchedTask $this$runUnconfinedEventLoop$iv = $this$executeUnconfined;
            final int $i$f$runUnconfinedEventLoop = 0;
            eventLoop.incrementUseCount(true);
            try {
                block.invoke();
                while (eventLoop.processUnconfinedEvent()) {}
            }
            catch (final Throwable e$iv) {
                $this$runUnconfinedEventLoop$iv.handleFatalException$kotlinx_coroutines_core(e$iv, null);
            }
            finally {
                InlineMarker.finallyStart(1);
                eventLoop.decrementUseCount(true);
                InlineMarker.finallyEnd(1);
            }
            b = false;
        }
        return b;
    }
    
    private static final void resumeUnconfined(@NotNull final DispatchedTask<?> $this$resumeUnconfined) {
        final EventLoop eventLoop = ThreadLocalEventLoop.INSTANCE.getEventLoop$kotlinx_coroutines_core();
        if (eventLoop.isUnconfinedLoopActive()) {
            eventLoop.dispatchUnconfined($this$resumeUnconfined);
        }
        else {
            final DispatchedTask $this$runUnconfinedEventLoop$iv = $this$resumeUnconfined;
            final int $i$f$runUnconfinedEventLoop = 0;
            eventLoop.incrementUseCount(true);
            try {
                final int n = 0;
                resume($this$resumeUnconfined, $this$resumeUnconfined.getDelegate$kotlinx_coroutines_core(), 3);
                while (eventLoop.processUnconfinedEvent()) {}
            }
            catch (final Throwable e$iv) {
                $this$runUnconfinedEventLoop$iv.handleFatalException$kotlinx_coroutines_core(e$iv, null);
            }
            finally {
                eventLoop.decrementUseCount(true);
            }
        }
    }
    
    private static final void runUnconfinedEventLoop(@NotNull final DispatchedTask<?> $this$runUnconfinedEventLoop, final EventLoop eventLoop, final Function0<Unit> block) {
        final int $i$f$runUnconfinedEventLoop = 0;
        eventLoop.incrementUseCount(true);
        try {
            block.invoke();
            while (eventLoop.processUnconfinedEvent()) {}
        }
        catch (final Throwable e) {
            $this$runUnconfinedEventLoop.handleFatalException$kotlinx_coroutines_core(e, null);
        }
        finally {
            InlineMarker.finallyStart(1);
            eventLoop.decrementUseCount(true);
            InlineMarker.finallyEnd(1);
        }
    }
    
    public static final <T> void resumeCancellable(@NotNull final Continuation<? super T> $this$resumeCancellable, final T value) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "$this$resumeCancellable"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* $this$resumeCancellable */
        //     7: astore_2       
        //     8: aload_2        
        //     9: instanceof      Lkotlinx/coroutines/DispatchedContinuation;
        //    12: ifeq            411
        //    15: aload_0         /* $this$resumeCancellable */
        //    16: checkcast       Lkotlinx/coroutines/DispatchedContinuation;
        //    19: astore_3        /* this_$iv */
        //    20: iconst_0       
        //    21: istore          $i$f$resumeCancellable
        //    23: aload_3         /* this_$iv */
        //    24: getfield        kotlinx/coroutines/DispatchedContinuation.dispatcher:Lkotlinx/coroutines/CoroutineDispatcher;
        //    27: aload_3         /* this_$iv */
        //    28: invokevirtual   kotlinx/coroutines/DispatchedContinuation.getContext:()Lkotlin/coroutines/CoroutineContext;
        //    31: invokevirtual   kotlinx/coroutines/CoroutineDispatcher.isDispatchNeeded:(Lkotlin/coroutines/CoroutineContext;)Z
        //    34: ifeq            65
        //    37: aload_3         /* this_$iv */
        //    38: aload_1         /* value */
        //    39: putfield        kotlinx/coroutines/DispatchedContinuation._state:Ljava/lang/Object;
        //    42: aload_3         /* this_$iv */
        //    43: iconst_1       
        //    44: putfield        kotlinx/coroutines/DispatchedContinuation.resumeMode:I
        //    47: aload_3         /* this_$iv */
        //    48: getfield        kotlinx/coroutines/DispatchedContinuation.dispatcher:Lkotlinx/coroutines/CoroutineDispatcher;
        //    51: aload_3         /* this_$iv */
        //    52: invokevirtual   kotlinx/coroutines/DispatchedContinuation.getContext:()Lkotlin/coroutines/CoroutineContext;
        //    55: aload_3         /* this_$iv */
        //    56: checkcast       Ljava/lang/Runnable;
        //    59: invokevirtual   kotlinx/coroutines/CoroutineDispatcher.dispatch:(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V
        //    62: goto            408
        //    65: aload_3         /* this_$iv */
        //    66: astore          5
        //    68: iconst_1       
        //    69: istore          mode$iv$iv
        //    71: iconst_0       
        //    72: istore          doYield$iv$iv
        //    74: iconst_0       
        //    75: istore          $i$f$executeUnconfined
        //    77: getstatic       kotlinx/coroutines/ThreadLocalEventLoop.INSTANCE:Lkotlinx/coroutines/ThreadLocalEventLoop;
        //    80: invokevirtual   kotlinx/coroutines/ThreadLocalEventLoop.getEventLoop$kotlinx_coroutines_core:()Lkotlinx/coroutines/EventLoop;
        //    83: astore          eventLoop$iv$iv
        //    85: nop            
        //    86: aload           eventLoop$iv$iv
        //    88: invokevirtual   kotlinx/coroutines/EventLoop.isUnconfinedLoopActive:()Z
        //    91: ifeq            120
        //    94: aload           $this$executeUnconfined$iv$iv
        //    96: aload_1         /* value */
        //    97: putfield        kotlinx/coroutines/DispatchedContinuation._state:Ljava/lang/Object;
        //   100: aload           $this$executeUnconfined$iv$iv
        //   102: iload           mode$iv$iv
        //   104: putfield        kotlinx/coroutines/DispatchedContinuation.resumeMode:I
        //   107: aload           eventLoop$iv$iv
        //   109: aload           $this$executeUnconfined$iv$iv
        //   111: checkcast       Lkotlinx/coroutines/DispatchedTask;
        //   114: invokevirtual   kotlinx/coroutines/EventLoop.dispatchUnconfined:(Lkotlinx/coroutines/DispatchedTask;)V
        //   117: goto            407
        //   120: aload           $this$executeUnconfined$iv$iv
        //   122: checkcast       Lkotlinx/coroutines/DispatchedTask;
        //   125: astore          $this$runUnconfinedEventLoop$iv$iv$iv
        //   127: iconst_0       
        //   128: istore          $i$f$runUnconfinedEventLoop
        //   130: aload           eventLoop$iv$iv
        //   132: iconst_1       
        //   133: invokevirtual   kotlinx/coroutines/EventLoop.incrementUseCount:(Z)V
        //   136: nop            
        //   137: iconst_0       
        //   138: istore          $i$a$-executeUnconfined-DispatchedContinuation$resumeCancellable$1$iv
        //   140: aload_3         /* this_$iv */
        //   141: astore          this_$iv$iv
        //   143: iconst_0       
        //   144: istore          $i$f$resumeCancelled
        //   146: aload           this_$iv$iv
        //   148: invokevirtual   kotlinx/coroutines/DispatchedContinuation.getContext:()Lkotlin/coroutines/CoroutineContext;
        //   151: getstatic       kotlinx/coroutines/Job.Key:Lkotlinx/coroutines/Job$Key;
        //   154: checkcast       Lkotlin/coroutines/CoroutineContext$Key;
        //   157: invokeinterface kotlin/coroutines/CoroutineContext.get:(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;
        //   162: checkcast       Lkotlinx/coroutines/Job;
        //   165: astore          job$iv$iv
        //   167: aload           job$iv$iv
        //   169: ifnull          236
        //   172: aload           job$iv$iv
        //   174: invokeinterface kotlinx/coroutines/Job.isActive:()Z
        //   179: ifne            236
        //   182: aload           this_$iv$iv
        //   184: astore          16
        //   186: aload           job$iv$iv
        //   188: invokeinterface kotlinx/coroutines/Job.getCancellationException:()Ljava/util/concurrent/CancellationException;
        //   193: checkcast       Ljava/lang/Throwable;
        //   196: astore          17
        //   198: iconst_0       
        //   199: istore          18
        //   201: aload           16
        //   203: getstatic       kotlin/Result.Companion:Lkotlin/Result$Companion;
        //   206: astore          19
        //   208: astore          20
        //   210: iconst_0       
        //   211: istore          21
        //   213: aload           17
        //   215: invokestatic    kotlin/ResultKt.createFailure:(Ljava/lang/Throwable;)Ljava/lang/Object;
        //   218: invokestatic    kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   221: astore          22
        //   223: aload           20
        //   225: aload           22
        //   227: invokeinterface kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //   232: iconst_1       
        //   233: goto            237
        //   236: iconst_0       
        //   237: ifne            349
        //   240: aload_3         /* this_$iv */
        //   241: astore          13
        //   243: aload_1         /* value */
        //   244: astore          value$iv$iv
        //   246: iconst_0       
        //   247: istore          $i$f$resumeUndispatched
        //   249: aload           this_$iv$iv
        //   251: invokevirtual   kotlinx/coroutines/DispatchedContinuation.getContext:()Lkotlin/coroutines/CoroutineContext;
        //   254: astore          16
        //   256: aload           this_$iv$iv
        //   258: getfield        kotlinx/coroutines/DispatchedContinuation.countOrElement:Ljava/lang/Object;
        //   261: astore          countOrElement$iv$iv$iv
        //   263: iconst_0       
        //   264: istore          $i$f$withCoroutineContext
        //   266: aload           context$iv$iv$iv
        //   268: aload           countOrElement$iv$iv$iv
        //   270: invokestatic    kotlinx/coroutines/internal/ThreadContextKt.updateThreadContext:(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)Ljava/lang/Object;
        //   273: astore          oldValue$iv$iv$iv
        //   275: nop            
        //   276: iconst_0       
        //   277: istore          $i$a$-withCoroutineContext-DispatchedContinuation$resumeUndispatched$1$iv$iv
        //   279: aload           this_$iv$iv
        //   281: getfield        kotlinx/coroutines/DispatchedContinuation.continuation:Lkotlin/coroutines/Continuation;
        //   284: astore          21
        //   286: aload           value$iv$iv
        //   288: astore          22
        //   290: iconst_0       
        //   291: istore          23
        //   293: aload           21
        //   295: getstatic       kotlin/Result.Companion:Lkotlin/Result$Companion;
        //   298: astore          24
        //   300: astore          25
        //   302: iconst_0       
        //   303: istore          26
        //   305: aload           22
        //   307: invokestatic    kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   310: astore          27
        //   312: aload           25
        //   314: aload           27
        //   316: invokeinterface kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //   321: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   324: astore          28
        //   326: aload           context$iv$iv$iv
        //   328: aload           oldValue$iv$iv$iv
        //   330: invokestatic    kotlinx/coroutines/internal/ThreadContextKt.restoreThreadContext:(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V
        //   333: goto            348
        //   336: astore          28
        //   338: aload           context$iv$iv$iv
        //   340: aload           oldValue$iv$iv$iv
        //   342: invokestatic    kotlinx/coroutines/internal/ThreadContextKt.restoreThreadContext:(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V
        //   345: aload           28
        //   347: athrow         
        //   348: nop            
        //   349: nop            
        //   350: nop            
        //   351: nop            
        //   352: aload           eventLoop$iv$iv
        //   354: invokevirtual   kotlinx/coroutines/EventLoop.processUnconfinedEvent:()Z
        //   357: ifne            363
        //   360: goto            366
        //   363: goto            351
        //   366: aload           eventLoop$iv$iv
        //   368: iconst_1       
        //   369: invokevirtual   kotlinx/coroutines/EventLoop.decrementUseCount:(Z)V
        //   372: goto            405
        //   375: astore          e$iv$iv$iv
        //   377: aload           $this$runUnconfinedEventLoop$iv$iv$iv
        //   379: aload           e$iv$iv$iv
        //   381: aconst_null    
        //   382: invokevirtual   kotlinx/coroutines/DispatchedTask.handleFatalException$kotlinx_coroutines_core:(Ljava/lang/Throwable;Ljava/lang/Throwable;)V
        //   385: aload           eventLoop$iv$iv
        //   387: iconst_1       
        //   388: invokevirtual   kotlinx/coroutines/EventLoop.decrementUseCount:(Z)V
        //   391: goto            405
        //   394: astore          29
        //   396: aload           eventLoop$iv$iv
        //   398: iconst_1       
        //   399: invokevirtual   kotlinx/coroutines/EventLoop.decrementUseCount:(Z)V
        //   402: aload           29
        //   404: athrow         
        //   405: nop            
        //   406: nop            
        //   407: nop            
        //   408: goto            442
        //   411: aload_0         /* $this$resumeCancellable */
        //   412: astore_3       
        //   413: iconst_0       
        //   414: istore          4
        //   416: aload_3        
        //   417: getstatic       kotlin/Result.Companion:Lkotlin/Result$Companion;
        //   420: astore          5
        //   422: astore          6
        //   424: iconst_0       
        //   425: istore          7
        //   427: aload_1         /* value */
        //   428: invokestatic    kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   431: astore          8
        //   433: aload           6
        //   435: aload           8
        //   437: invokeinterface kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //   442: return         
        //    Signature:
        //  <T:Ljava/lang/Object;>(Lkotlin/coroutines/Continuation<-TT;>;TT;)V
        //    StackMapTable: 00 11 FE 00 41 07 00 A9 07 00 4B 01 FF 00 36 00 0A 07 00 A9 07 00 04 07 00 A9 07 00 4B 01 07 00 4B 01 01 01 07 00 42 00 00 FF 00 73 00 10 07 00 A9 07 00 04 07 00 A9 07 00 4B 01 07 00 4B 01 01 01 07 00 42 07 00 55 01 01 07 00 4B 01 07 00 AB 00 00 40 01 FF 00 62 00 14 07 00 A9 07 00 04 07 00 A9 07 00 4B 01 07 00 4B 01 01 01 07 00 42 07 00 55 01 01 07 00 4B 07 00 04 01 07 00 B3 07 00 04 01 07 00 04 00 01 07 00 36 FF 00 0B 00 1D 07 00 A9 07 00 04 07 00 A9 07 00 4B 01 07 00 4B 01 01 01 07 00 42 07 00 55 01 01 07 00 4B 07 00 04 01 07 00 B3 07 00 04 01 07 00 04 01 07 00 A9 07 00 04 01 07 00 E9 07 00 A9 01 07 00 04 07 00 E0 00 00 FF 00 00 00 0E 07 00 A9 07 00 04 07 00 A9 07 00 4B 01 07 00 4B 01 01 01 07 00 42 07 00 55 01 01 07 00 4B 00 00 01 0B 02 FF 00 08 00 0C 07 00 A9 07 00 04 07 00 A9 07 00 4B 01 07 00 4B 01 01 01 07 00 42 07 00 55 01 00 01 07 00 36 52 07 00 36 0A F9 00 01 FF 00 00 00 05 07 00 A9 07 00 04 07 00 A9 07 00 4B 01 00 00 F9 00 02 FD 00 1E 07 00 04 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  275    326    336    348    Any
        //  336    338    336    348    Any
        //  136    366    375    394    Ljava/lang/Throwable;
        //  136    366    394    405    Any
        //  375    385    394    405    Any
        //  394    396    394    405    Any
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
    
    public static final <T> void resumeCancellableWithException(@NotNull final Continuation<? super T> $this$resumeCancellableWithException, @NotNull final Throwable exception) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "$this$resumeCancellableWithException"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_1         /* exception */
        //     8: ldc_w           "exception"
        //    11: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: aload_0         /* $this$resumeCancellableWithException */
        //    15: astore_2       
        //    16: aload_2        
        //    17: instanceof      Lkotlinx/coroutines/DispatchedContinuation;
        //    20: ifeq            464
        //    23: aload_0         /* $this$resumeCancellableWithException */
        //    24: checkcast       Lkotlinx/coroutines/DispatchedContinuation;
        //    27: astore_3        /* this_$iv */
        //    28: iconst_0       
        //    29: istore          $i$f$resumeCancellableWithException
        //    31: aload_3         /* this_$iv */
        //    32: getfield        kotlinx/coroutines/DispatchedContinuation.continuation:Lkotlin/coroutines/Continuation;
        //    35: invokeinterface kotlin/coroutines/Continuation.getContext:()Lkotlin/coroutines/CoroutineContext;
        //    40: astore          context$iv
        //    42: new             Lkotlinx/coroutines/CompletedExceptionally;
        //    45: dup            
        //    46: aload_1         /* exception */
        //    47: iconst_0       
        //    48: iconst_2       
        //    49: aconst_null    
        //    50: invokespecial   kotlinx/coroutines/CompletedExceptionally.<init>:(Ljava/lang/Throwable;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //    53: astore          state$iv
        //    55: aload_3         /* this_$iv */
        //    56: getfield        kotlinx/coroutines/DispatchedContinuation.dispatcher:Lkotlinx/coroutines/CoroutineDispatcher;
        //    59: aload           context$iv
        //    61: invokevirtual   kotlinx/coroutines/CoroutineDispatcher.isDispatchNeeded:(Lkotlin/coroutines/CoroutineContext;)Z
        //    64: ifeq            103
        //    67: aload_3         /* this_$iv */
        //    68: new             Lkotlinx/coroutines/CompletedExceptionally;
        //    71: dup            
        //    72: aload_1         /* exception */
        //    73: iconst_0       
        //    74: iconst_2       
        //    75: aconst_null    
        //    76: invokespecial   kotlinx/coroutines/CompletedExceptionally.<init>:(Ljava/lang/Throwable;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //    79: putfield        kotlinx/coroutines/DispatchedContinuation._state:Ljava/lang/Object;
        //    82: aload_3         /* this_$iv */
        //    83: iconst_1       
        //    84: putfield        kotlinx/coroutines/DispatchedContinuation.resumeMode:I
        //    87: aload_3         /* this_$iv */
        //    88: getfield        kotlinx/coroutines/DispatchedContinuation.dispatcher:Lkotlinx/coroutines/CoroutineDispatcher;
        //    91: aload           context$iv
        //    93: aload_3         /* this_$iv */
        //    94: checkcast       Ljava/lang/Runnable;
        //    97: invokevirtual   kotlinx/coroutines/CoroutineDispatcher.dispatch:(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V
        //   100: goto            461
        //   103: aload_3         /* this_$iv */
        //   104: astore          7
        //   106: iconst_1       
        //   107: istore          mode$iv$iv
        //   109: iconst_0       
        //   110: istore          doYield$iv$iv
        //   112: iconst_0       
        //   113: istore          $i$f$executeUnconfined
        //   115: getstatic       kotlinx/coroutines/ThreadLocalEventLoop.INSTANCE:Lkotlinx/coroutines/ThreadLocalEventLoop;
        //   118: invokevirtual   kotlinx/coroutines/ThreadLocalEventLoop.getEventLoop$kotlinx_coroutines_core:()Lkotlinx/coroutines/EventLoop;
        //   121: astore          eventLoop$iv$iv
        //   123: nop            
        //   124: aload           eventLoop$iv$iv
        //   126: invokevirtual   kotlinx/coroutines/EventLoop.isUnconfinedLoopActive:()Z
        //   129: ifeq            159
        //   132: aload           $this$executeUnconfined$iv$iv
        //   134: aload           state$iv
        //   136: putfield        kotlinx/coroutines/DispatchedContinuation._state:Ljava/lang/Object;
        //   139: aload           $this$executeUnconfined$iv$iv
        //   141: iload           mode$iv$iv
        //   143: putfield        kotlinx/coroutines/DispatchedContinuation.resumeMode:I
        //   146: aload           eventLoop$iv$iv
        //   148: aload           $this$executeUnconfined$iv$iv
        //   150: checkcast       Lkotlinx/coroutines/DispatchedTask;
        //   153: invokevirtual   kotlinx/coroutines/EventLoop.dispatchUnconfined:(Lkotlinx/coroutines/DispatchedTask;)V
        //   156: goto            460
        //   159: aload           $this$executeUnconfined$iv$iv
        //   161: checkcast       Lkotlinx/coroutines/DispatchedTask;
        //   164: astore          $this$runUnconfinedEventLoop$iv$iv$iv
        //   166: iconst_0       
        //   167: istore          $i$f$runUnconfinedEventLoop
        //   169: aload           eventLoop$iv$iv
        //   171: iconst_1       
        //   172: invokevirtual   kotlinx/coroutines/EventLoop.incrementUseCount:(Z)V
        //   175: nop            
        //   176: iconst_0       
        //   177: istore          $i$a$-executeUnconfined-DispatchedContinuation$resumeCancellableWithException$1$iv
        //   179: aload_3         /* this_$iv */
        //   180: astore          this_$iv$iv
        //   182: iconst_0       
        //   183: istore          $i$f$resumeCancelled
        //   185: aload           this_$iv$iv
        //   187: invokevirtual   kotlinx/coroutines/DispatchedContinuation.getContext:()Lkotlin/coroutines/CoroutineContext;
        //   190: getstatic       kotlinx/coroutines/Job.Key:Lkotlinx/coroutines/Job$Key;
        //   193: checkcast       Lkotlin/coroutines/CoroutineContext$Key;
        //   196: invokeinterface kotlin/coroutines/CoroutineContext.get:(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;
        //   201: checkcast       Lkotlinx/coroutines/Job;
        //   204: astore          job$iv$iv
        //   206: aload           job$iv$iv
        //   208: ifnull          275
        //   211: aload           job$iv$iv
        //   213: invokeinterface kotlinx/coroutines/Job.isActive:()Z
        //   218: ifne            275
        //   221: aload           this_$iv$iv
        //   223: astore          18
        //   225: aload           job$iv$iv
        //   227: invokeinterface kotlinx/coroutines/Job.getCancellationException:()Ljava/util/concurrent/CancellationException;
        //   232: checkcast       Ljava/lang/Throwable;
        //   235: astore          19
        //   237: iconst_0       
        //   238: istore          20
        //   240: aload           18
        //   242: getstatic       kotlin/Result.Companion:Lkotlin/Result$Companion;
        //   245: astore          21
        //   247: astore          22
        //   249: iconst_0       
        //   250: istore          23
        //   252: aload           19
        //   254: invokestatic    kotlin/ResultKt.createFailure:(Ljava/lang/Throwable;)Ljava/lang/Object;
        //   257: invokestatic    kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   260: astore          24
        //   262: aload           22
        //   264: aload           24
        //   266: invokeinterface kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //   271: iconst_1       
        //   272: goto            276
        //   275: iconst_0       
        //   276: ifne            402
        //   279: aload_3         /* this_$iv */
        //   280: astore          15
        //   282: aload_1         /* exception */
        //   283: astore          exception$iv$iv
        //   285: iconst_0       
        //   286: istore          $i$f$resumeUndispatchedWithException
        //   288: aload           this_$iv$iv
        //   290: invokevirtual   kotlinx/coroutines/DispatchedContinuation.getContext:()Lkotlin/coroutines/CoroutineContext;
        //   293: astore          18
        //   295: aload           this_$iv$iv
        //   297: getfield        kotlinx/coroutines/DispatchedContinuation.countOrElement:Ljava/lang/Object;
        //   300: astore          countOrElement$iv$iv$iv
        //   302: iconst_0       
        //   303: istore          $i$f$withCoroutineContext
        //   305: aload           context$iv$iv$iv
        //   307: aload           countOrElement$iv$iv$iv
        //   309: invokestatic    kotlinx/coroutines/internal/ThreadContextKt.updateThreadContext:(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)Ljava/lang/Object;
        //   312: astore          oldValue$iv$iv$iv
        //   314: nop            
        //   315: iconst_0       
        //   316: istore          $i$a$-withCoroutineContext-DispatchedContinuation$resumeUndispatchedWithException$1$iv$iv
        //   318: aload           this_$iv$iv
        //   320: getfield        kotlinx/coroutines/DispatchedContinuation.continuation:Lkotlin/coroutines/Continuation;
        //   323: astore          23
        //   325: aload           exception$iv$iv
        //   327: astore          exception$iv$iv$iv
        //   329: iconst_0       
        //   330: istore          $i$f$resumeWithStackTrace
        //   332: aload           $this$resumeWithStackTrace$iv$iv$iv
        //   334: getstatic       kotlin/Result.Companion:Lkotlin/Result$Companion;
        //   337: astore          26
        //   339: aload           exception$iv$iv$iv
        //   341: aload           $this$resumeWithStackTrace$iv$iv$iv
        //   343: invokestatic    kotlinx/coroutines/internal/StackTraceRecoveryKt.recoverStackTrace:(Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)Ljava/lang/Throwable;
        //   346: astore          27
        //   348: astore          28
        //   350: iconst_0       
        //   351: istore          29
        //   353: aload           27
        //   355: invokestatic    kotlin/ResultKt.createFailure:(Ljava/lang/Throwable;)Ljava/lang/Object;
        //   358: invokestatic    kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   361: astore          30
        //   363: aload           28
        //   365: aload           30
        //   367: invokeinterface kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //   372: nop            
        //   373: nop            
        //   374: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   377: astore          31
        //   379: aload           context$iv$iv$iv
        //   381: aload           oldValue$iv$iv$iv
        //   383: invokestatic    kotlinx/coroutines/internal/ThreadContextKt.restoreThreadContext:(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V
        //   386: goto            401
        //   389: astore          31
        //   391: aload           context$iv$iv$iv
        //   393: aload           oldValue$iv$iv$iv
        //   395: invokestatic    kotlinx/coroutines/internal/ThreadContextKt.restoreThreadContext:(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V
        //   398: aload           31
        //   400: athrow         
        //   401: nop            
        //   402: nop            
        //   403: nop            
        //   404: nop            
        //   405: aload           eventLoop$iv$iv
        //   407: invokevirtual   kotlinx/coroutines/EventLoop.processUnconfinedEvent:()Z
        //   410: ifne            416
        //   413: goto            419
        //   416: goto            404
        //   419: aload           eventLoop$iv$iv
        //   421: iconst_1       
        //   422: invokevirtual   kotlinx/coroutines/EventLoop.decrementUseCount:(Z)V
        //   425: goto            458
        //   428: astore          e$iv$iv$iv
        //   430: aload           $this$runUnconfinedEventLoop$iv$iv$iv
        //   432: aload           e$iv$iv$iv
        //   434: aconst_null    
        //   435: invokevirtual   kotlinx/coroutines/DispatchedTask.handleFatalException$kotlinx_coroutines_core:(Ljava/lang/Throwable;Ljava/lang/Throwable;)V
        //   438: aload           eventLoop$iv$iv
        //   440: iconst_1       
        //   441: invokevirtual   kotlinx/coroutines/EventLoop.decrementUseCount:(Z)V
        //   444: goto            458
        //   447: astore          32
        //   449: aload           eventLoop$iv$iv
        //   451: iconst_1       
        //   452: invokevirtual   kotlinx/coroutines/EventLoop.decrementUseCount:(Z)V
        //   455: aload           32
        //   457: athrow         
        //   458: nop            
        //   459: nop            
        //   460: nop            
        //   461: goto            507
        //   464: aload_0         /* $this$resumeCancellableWithException */
        //   465: astore_3        /* $this$resumeWithStackTrace$iv */
        //   466: iconst_0       
        //   467: istore          $i$f$resumeWithStackTrace
        //   469: aload_3         /* $this$resumeWithStackTrace$iv */
        //   470: getstatic       kotlin/Result.Companion:Lkotlin/Result$Companion;
        //   473: astore          5
        //   475: aload_1         /* exception */
        //   476: aload_3         /* $this$resumeWithStackTrace$iv */
        //   477: invokestatic    kotlinx/coroutines/internal/StackTraceRecoveryKt.recoverStackTrace:(Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)Ljava/lang/Throwable;
        //   480: astore          6
        //   482: astore          7
        //   484: iconst_0       
        //   485: istore          8
        //   487: aload           6
        //   489: invokestatic    kotlin/ResultKt.createFailure:(Ljava/lang/Throwable;)Ljava/lang/Object;
        //   492: invokestatic    kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   495: astore          9
        //   497: aload           7
        //   499: aload           9
        //   501: invokeinterface kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //   506: nop            
        //   507: return         
        //    Signature:
        //  <T:Ljava/lang/Object;>(Lkotlin/coroutines/Continuation<-TT;>;Ljava/lang/Throwable;)V
        //    StackMapTable: 00 11 FF 00 67 00 07 07 00 A9 07 00 36 07 00 A9 07 00 4B 01 07 00 B3 07 01 05 00 00 FF 00 37 00 0C 07 00 A9 07 00 36 07 00 A9 07 00 4B 01 07 00 B3 07 01 05 07 00 4B 01 01 01 07 00 42 00 00 FF 00 73 00 12 07 00 A9 07 00 36 07 00 A9 07 00 4B 01 07 00 B3 07 01 05 07 00 4B 01 01 01 07 00 42 07 00 55 01 01 07 00 4B 01 07 00 AB 00 00 40 01 FF 00 70 00 16 07 00 A9 07 00 36 07 00 A9 07 00 4B 01 07 00 B3 07 01 05 07 00 4B 01 01 01 07 00 42 07 00 55 01 01 07 00 4B 07 00 36 01 07 00 B3 07 00 04 01 07 00 04 00 01 07 00 36 FF 00 0B 00 20 07 00 A9 07 00 36 07 00 A9 07 00 4B 01 07 00 B3 07 01 05 07 00 4B 01 01 01 07 00 42 07 00 55 01 01 07 00 4B 07 00 36 01 07 00 B3 07 00 04 01 07 00 04 01 07 00 A9 07 00 36 01 07 00 E9 07 00 36 07 00 A9 01 07 00 04 07 00 E0 00 00 FF 00 00 00 10 07 00 A9 07 00 36 07 00 A9 07 00 4B 01 07 00 B3 07 01 05 07 00 4B 01 01 01 07 00 42 07 00 55 01 01 07 00 4B 00 00 01 0B 02 FF 00 08 00 0E 07 00 A9 07 00 36 07 00 A9 07 00 4B 01 07 00 B3 07 01 05 07 00 4B 01 01 01 07 00 42 07 00 55 01 00 01 07 00 36 52 07 00 36 0A F9 00 01 FF 00 00 00 07 07 00 A9 07 00 36 07 00 A9 07 00 4B 01 07 00 B3 07 01 05 00 00 FF 00 02 00 03 07 00 A9 07 00 36 07 00 A9 00 00 FF 00 2A 00 07 07 00 A9 07 00 36 07 00 A9 07 00 04 01 07 00 04 07 00 04 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  314    379    389    401    Any
        //  389    391    389    401    Any
        //  175    419    428    447    Ljava/lang/Throwable;
        //  175    419    447    458    Any
        //  428    438    447    458    Any
        //  447    449    447    458    Any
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
    
    public static final <T> void resumeDirect(@NotNull final Continuation<? super T> $this$resumeDirect, final T value) {
        Intrinsics.checkParameterIsNotNull($this$resumeDirect, "$this$resumeDirect");
        if ($this$resumeDirect instanceof DispatchedContinuation) {
            final Continuation<T> continuation = ((DispatchedContinuation)$this$resumeDirect).continuation;
            final Result.Companion companion = Result.Companion;
            continuation.resumeWith(Result.constructor-impl(value));
        }
        else {
            final Result.Companion companion2 = Result.Companion;
            $this$resumeDirect.resumeWith(Result.constructor-impl(value));
        }
    }
    
    public static final <T> void resumeDirectWithException(@NotNull final Continuation<? super T> $this$resumeDirectWithException, @NotNull final Throwable exception) {
        Intrinsics.checkParameterIsNotNull($this$resumeDirectWithException, "$this$resumeDirectWithException");
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        if ($this$resumeDirectWithException instanceof DispatchedContinuation) {
            final Continuation $this$resumeWithStackTrace$iv = $this$resumeDirectWithException.continuation;
            final int $i$f$resumeWithStackTrace = 0;
            final Continuation continuation = $this$resumeWithStackTrace$iv;
            final Result.Companion companion = Result.Companion;
            continuation.resumeWith(Result.constructor-impl(ResultKt.createFailure(StackTraceRecoveryKt.recoverStackTrace(exception, $this$resumeWithStackTrace$iv))));
        }
        else {
            final Continuation $this$resumeWithStackTrace$iv = $this$resumeDirectWithException;
            final int $i$f$resumeWithStackTrace = 0;
            final Continuation continuation2 = $this$resumeWithStackTrace$iv;
            final Result.Companion companion2 = Result.Companion;
            continuation2.resumeWith(Result.constructor-impl(ResultKt.createFailure(StackTraceRecoveryKt.recoverStackTrace(exception, $this$resumeWithStackTrace$iv))));
        }
    }
    
    public static final boolean yieldUndispatched(@NotNull final DispatchedContinuation<? super Unit> $this$yieldUndispatched) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "$this$yieldUndispatched"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* $this$yieldUndispatched */
        //     8: astore_1       
        //     9: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //    12: astore_2       
        //    13: iconst_1       
        //    14: istore_3       
        //    15: iconst_1       
        //    16: istore          doYield$iv
        //    18: iconst_0       
        //    19: istore          $i$f$executeUnconfined
        //    21: getstatic       kotlinx/coroutines/ThreadLocalEventLoop.INSTANCE:Lkotlinx/coroutines/ThreadLocalEventLoop;
        //    24: invokevirtual   kotlinx/coroutines/ThreadLocalEventLoop.getEventLoop$kotlinx_coroutines_core:()Lkotlinx/coroutines/EventLoop;
        //    27: astore          eventLoop$iv
        //    29: aload           eventLoop$iv
        //    31: invokevirtual   kotlinx/coroutines/EventLoop.isUnconfinedQueueEmpty:()Z
        //    34: ifeq            41
        //    37: iconst_0       
        //    38: goto            153
        //    41: aload           eventLoop$iv
        //    43: invokevirtual   kotlinx/coroutines/EventLoop.isUnconfinedLoopActive:()Z
        //    46: ifeq            72
        //    49: aload_1         /* $this$executeUnconfined$iv */
        //    50: aload_2         /* contState$iv */
        //    51: putfield        kotlinx/coroutines/DispatchedContinuation._state:Ljava/lang/Object;
        //    54: aload_1         /* $this$executeUnconfined$iv */
        //    55: iload_3         /* mode$iv */
        //    56: putfield        kotlinx/coroutines/DispatchedContinuation.resumeMode:I
        //    59: aload           eventLoop$iv
        //    61: aload_1         /* $this$executeUnconfined$iv */
        //    62: checkcast       Lkotlinx/coroutines/DispatchedTask;
        //    65: invokevirtual   kotlinx/coroutines/EventLoop.dispatchUnconfined:(Lkotlinx/coroutines/DispatchedTask;)V
        //    68: iconst_1       
        //    69: goto            152
        //    72: aload_1         /* $this$executeUnconfined$iv */
        //    73: checkcast       Lkotlinx/coroutines/DispatchedTask;
        //    76: astore          $this$runUnconfinedEventLoop$iv$iv
        //    78: iconst_0       
        //    79: istore          $i$f$runUnconfinedEventLoop
        //    81: aload           eventLoop$iv
        //    83: iconst_1       
        //    84: invokevirtual   kotlinx/coroutines/EventLoop.incrementUseCount:(Z)V
        //    87: nop            
        //    88: iconst_0       
        //    89: istore          $i$a$-executeUnconfined-DispatchedKt$yieldUndispatched$1
        //    91: aload_0         /* $this$yieldUndispatched */
        //    92: invokevirtual   kotlinx/coroutines/DispatchedContinuation.run:()V
        //    95: nop            
        //    96: nop            
        //    97: aload           eventLoop$iv
        //    99: invokevirtual   kotlinx/coroutines/EventLoop.processUnconfinedEvent:()Z
        //   102: ifne            108
        //   105: goto            111
        //   108: goto            96
        //   111: aload           eventLoop$iv
        //   113: iconst_1       
        //   114: invokevirtual   kotlinx/coroutines/EventLoop.decrementUseCount:(Z)V
        //   117: goto            150
        //   120: astore          e$iv$iv
        //   122: aload           $this$runUnconfinedEventLoop$iv$iv
        //   124: aload           e$iv$iv
        //   126: aconst_null    
        //   127: invokevirtual   kotlinx/coroutines/DispatchedTask.handleFatalException$kotlinx_coroutines_core:(Ljava/lang/Throwable;Ljava/lang/Throwable;)V
        //   130: aload           eventLoop$iv
        //   132: iconst_1       
        //   133: invokevirtual   kotlinx/coroutines/EventLoop.decrementUseCount:(Z)V
        //   136: goto            150
        //   139: astore          10
        //   141: aload           eventLoop$iv
        //   143: iconst_1       
        //   144: invokevirtual   kotlinx/coroutines/EventLoop.decrementUseCount:(Z)V
        //   147: aload           10
        //   149: athrow         
        //   150: nop            
        //   151: iconst_0       
        //   152: nop            
        //   153: ireturn        
        //    Signature:
        //  (Lkotlinx/coroutines/DispatchedContinuation<-Lkotlin/Unit;>;)Z
        //    StackMapTable: 00 0A FF 00 29 00 07 07 00 4B 07 00 4B 07 00 E0 01 01 01 07 00 42 00 00 1E FE 00 17 07 00 55 01 01 0B 02 FF 00 08 00 09 07 00 4B 07 00 4B 07 00 E0 01 01 01 07 00 42 07 00 55 01 00 01 07 00 36 52 07 00 36 0A FF 00 01 00 07 07 00 4B 07 00 4B 07 00 E0 01 01 01 07 00 42 00 01 01 40 01
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  87     111    120    139    Ljava/lang/Throwable;
        //  87     111    139    150    Any
        //  120    130    139    150    Any
        //  139    141    139    150    Any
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
    
    public static final <T> void dispatch(@NotNull final DispatchedTask<? super T> $this$dispatch, final int mode) {
        Intrinsics.checkParameterIsNotNull($this$dispatch, "$this$dispatch");
        final Continuation delegate = $this$dispatch.getDelegate$kotlinx_coroutines_core();
        if (ResumeModeKt.isDispatchedMode(mode) && delegate instanceof DispatchedContinuation && ResumeModeKt.isCancellableMode(mode) == ResumeModeKt.isCancellableMode($this$dispatch.resumeMode)) {
            final CoroutineDispatcher dispatcher = ((DispatchedContinuation)delegate).dispatcher;
            final CoroutineContext context = delegate.getContext();
            if (dispatcher.isDispatchNeeded(context)) {
                dispatcher.dispatch(context, $this$dispatch);
            }
            else {
                resumeUnconfined($this$dispatch);
            }
        }
        else {
            resume((DispatchedTask<? super Object>)$this$dispatch, delegate, mode);
        }
    }
    
    public static final <T> void resume(@NotNull final DispatchedTask<? super T> $this$resume, @NotNull final Continuation<? super T> delegate, final int useMode) {
        Intrinsics.checkParameterIsNotNull($this$resume, "$this$resume");
        Intrinsics.checkParameterIsNotNull(delegate, "delegate");
        final Object state = $this$resume.takeState$kotlinx_coroutines_core();
        final Throwable exception = $this$resume.getExceptionalResult$kotlinx_coroutines_core(state);
        if (exception != null) {
            final Throwable recovered = (delegate instanceof DispatchedTask) ? exception : StackTraceRecoveryKt.recoverStackTrace(exception, delegate);
            ResumeModeKt.resumeWithExceptionMode((Continuation<? super Object>)delegate, recovered, useMode);
        }
        else {
            ResumeModeKt.resumeMode((Continuation<? super Object>)delegate, $this$resume.getSuccessfulResult$kotlinx_coroutines_core(state), useMode);
        }
    }
    
    public static final void resumeWithStackTrace(@NotNull final Continuation<?> $this$resumeWithStackTrace, @NotNull final Throwable exception) {
        final int $i$f$resumeWithStackTrace = 0;
        Intrinsics.checkParameterIsNotNull($this$resumeWithStackTrace, "$this$resumeWithStackTrace");
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        final Result.Companion companion = Result.Companion;
        $this$resumeWithStackTrace.resumeWith(Result.constructor-impl(ResultKt.createFailure(StackTraceRecoveryKt.recoverStackTrace(exception, $this$resumeWithStackTrace))));
    }
    
    static {
        UNDEFINED = new Symbol("UNDEFINED");
    }
}
