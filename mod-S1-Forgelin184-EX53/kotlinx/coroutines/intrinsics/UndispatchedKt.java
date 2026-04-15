// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.intrinsics;

import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.TimeoutCancellationException;
import org.jetbrains.annotations.Nullable;
import kotlinx.coroutines.JobSupportKt;
import kotlinx.coroutines.internal.ScopesKt;
import kotlinx.coroutines.CompletedExceptionally;
import kotlinx.coroutines.AbstractCoroutine;
import kotlin.jvm.functions.Function2;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.ResultKt;
import kotlin.Result;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000@\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a9\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00042\u001a\u0010\u0005\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0082\b\u001a>\u0010\b\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004H\u0000\u00f8\u0001\u0000¢\u0006\u0002\u0010\t\u001aR\u0010\b\u001a\u00020\u0001\"\u0004\b\u0000\u0010\n\"\u0004\b\u0001\u0010\u0002*\u001e\b\u0001\u0012\u0004\u0012\u0002H\n\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000b2\u0006\u0010\f\u001a\u0002H\n2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004H\u0000\u00f8\u0001\u0000¢\u0006\u0002\u0010\r\u001a>\u0010\u000e\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004H\u0000\u00f8\u0001\u0000¢\u0006\u0002\u0010\t\u001aR\u0010\u000e\u001a\u00020\u0001\"\u0004\b\u0000\u0010\n\"\u0004\b\u0001\u0010\u0002*\u001e\b\u0001\u0012\u0004\u0012\u0002H\n\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000b2\u0006\u0010\f\u001a\u0002H\n2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004H\u0000\u00f8\u0001\u0000¢\u0006\u0002\u0010\r\u001aY\u0010\u000f\u001a\u0004\u0018\u00010\u0007\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\n*\b\u0012\u0004\u0012\u0002H\u00020\u00102\u0006\u0010\f\u001a\u0002H\n2'\u0010\u0005\u001a#\b\u0001\u0012\u0004\u0012\u0002H\n\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000b¢\u0006\u0002\b\u0011H\u0000\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0012\u001aY\u0010\u0013\u001a\u0004\u0018\u00010\u0007\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\n*\b\u0012\u0004\u0012\u0002H\u00020\u00102\u0006\u0010\f\u001a\u0002H\n2'\u0010\u0005\u001a#\b\u0001\u0012\u0004\u0012\u0002H\n\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000b¢\u0006\u0002\b\u0011H\u0000\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0012\u001a?\u0010\u0014\u001a\u0004\u0018\u00010\u0007\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00102\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00062\u000e\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0019H\u0082\b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001a" }, d2 = { "startDirect", "", "T", "completion", "Lkotlin/coroutines/Continuation;", "block", "Lkotlin/Function1;", "", "startCoroutineUndispatched", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)V", "R", "Lkotlin/Function2;", "receiver", "(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)V", "startCoroutineUnintercepted", "startUndispatchedOrReturn", "Lkotlinx/coroutines/AbstractCoroutine;", "Lkotlin/ExtensionFunctionType;", "(Lkotlinx/coroutines/AbstractCoroutine;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "startUndispatchedOrReturnIgnoreTimeout", "undispatchedResult", "shouldThrow", "", "", "startBlock", "Lkotlin/Function0;", "kotlinx-coroutines-core" })
public final class UndispatchedKt
{
    public static final <T> void startCoroutineUnintercepted(@NotNull final Function1<? super Continuation<? super T>, ?> $this$startCoroutineUnintercepted, @NotNull final Continuation<? super T> completion) {
        Intrinsics.checkParameterIsNotNull($this$startCoroutineUnintercepted, "$this$startCoroutineUnintercepted");
        Intrinsics.checkParameterIsNotNull(completion, "completion");
        final int $i$f$startDirect = 0;
        final int $i$f$probeCoroutineCreated = 0;
        final Continuation actualCompletion$iv = DebugProbesKt.probeCoroutineCreated((Continuation<? super Object>)completion);
        Object invoke;
        try {
            final Continuation actualCompletion = actualCompletion$iv;
            final int n = 0;
            invoke = ((Function1)TypeIntrinsics.beforeCheckcastToFunctionOfArity($this$startCoroutineUnintercepted, 1)).invoke(actualCompletion);
        }
        catch (final Throwable e$iv) {
            final Continuation continuation = actualCompletion$iv;
            final Result.Companion companion = Result.Companion;
            continuation.resumeWith(Result.constructor-impl(ResultKt.createFailure(e$iv)));
            return;
        }
        final Object value$iv = invoke;
        if (value$iv != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            final Continuation continuation2 = actualCompletion$iv;
            final Object value = value$iv;
            final Continuation continuation3 = continuation2;
            final Result.Companion companion2 = Result.Companion;
            continuation3.resumeWith(Result.constructor-impl(value));
        }
    }
    
    public static final <R, T> void startCoroutineUnintercepted(@NotNull final Function2<? super R, ? super Continuation<? super T>, ?> $this$startCoroutineUnintercepted, final R receiver, @NotNull final Continuation<? super T> completion) {
        Intrinsics.checkParameterIsNotNull($this$startCoroutineUnintercepted, "$this$startCoroutineUnintercepted");
        Intrinsics.checkParameterIsNotNull(completion, "completion");
        final int $i$f$startDirect = 0;
        final int $i$f$probeCoroutineCreated = 0;
        final Continuation actualCompletion$iv = DebugProbesKt.probeCoroutineCreated((Continuation<? super Object>)completion);
        Object invoke;
        try {
            final Continuation actualCompletion = actualCompletion$iv;
            final int n = 0;
            invoke = ((Function2)TypeIntrinsics.beforeCheckcastToFunctionOfArity($this$startCoroutineUnintercepted, 2)).invoke(receiver, actualCompletion);
        }
        catch (final Throwable e$iv) {
            final Continuation continuation = actualCompletion$iv;
            final Result.Companion companion = Result.Companion;
            continuation.resumeWith(Result.constructor-impl(ResultKt.createFailure(e$iv)));
            return;
        }
        final Object value$iv = invoke;
        if (value$iv != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            final Continuation continuation2 = actualCompletion$iv;
            final Object value = value$iv;
            final Continuation continuation3 = continuation2;
            final Result.Companion companion2 = Result.Companion;
            continuation3.resumeWith(Result.constructor-impl(value));
        }
    }
    
    public static final <T> void startCoroutineUndispatched(@NotNull final Function1<? super Continuation<? super T>, ?> $this$startCoroutineUndispatched, @NotNull final Continuation<? super T> completion) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "$this$startCoroutineUndispatched"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* completion */
        //     7: ldc             "completion"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: iconst_0       
        //    13: istore_2        /* $i$f$startDirect */
        //    14: iconst_0       
        //    15: istore_3        /* $i$f$probeCoroutineCreated */
        //    16: aload_1         /* completion */
        //    17: invokestatic    kotlin/coroutines/jvm/internal/DebugProbesKt.probeCoroutineCreated:(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
        //    20: astore          actualCompletion$iv
        //    22: nop            
        //    23: aload           actualCompletion$iv
        //    25: astore          actualCompletion
        //    27: iconst_0       
        //    28: istore          $i$a$-startDirect-UndispatchedKt$startCoroutineUndispatched$1
        //    30: aload_1         /* completion */
        //    31: invokeinterface kotlin/coroutines/Continuation.getContext:()Lkotlin/coroutines/CoroutineContext;
        //    36: astore          7
        //    38: aconst_null    
        //    39: astore          countOrElement$iv
        //    41: iconst_0       
        //    42: istore          $i$f$withCoroutineContext
        //    44: aload           context$iv
        //    46: aload           countOrElement$iv
        //    48: invokestatic    kotlinx/coroutines/internal/ThreadContextKt.updateThreadContext:(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)Ljava/lang/Object;
        //    51: astore          oldValue$iv
        //    53: nop            
        //    54: iconst_0       
        //    55: istore          $i$a$-withCoroutineContext-UndispatchedKt$startCoroutineUndispatched$1$1
        //    57: aload_0         /* $this$startCoroutineUndispatched */
        //    58: astore          12
        //    60: aload           actualCompletion
        //    62: astore          13
        //    64: iconst_0       
        //    65: istore          14
        //    67: aload           12
        //    69: iconst_1       
        //    70: invokestatic    kotlin/jvm/internal/TypeIntrinsics.beforeCheckcastToFunctionOfArity:(Ljava/lang/Object;I)Ljava/lang/Object;
        //    73: checkcast       Lkotlin/jvm/functions/Function1;
        //    76: aload           13
        //    78: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //    83: astore          15
        //    85: aload           context$iv
        //    87: aload           oldValue$iv
        //    89: invokestatic    kotlinx/coroutines/internal/ThreadContextKt.restoreThreadContext:(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V
        //    92: aload           15
        //    94: goto            109
        //    97: astore          15
        //    99: aload           context$iv
        //   101: aload           oldValue$iv
        //   103: invokestatic    kotlinx/coroutines/internal/ThreadContextKt.restoreThreadContext:(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V
        //   106: aload           15
        //   108: athrow         
        //   109: nop            
        //   110: astore          16
        //   112: goto            158
        //   115: astore          e$iv
        //   117: aload           actualCompletion$iv
        //   119: astore          5
        //   121: iconst_0       
        //   122: istore          6
        //   124: aload           5
        //   126: getstatic       kotlin/Result.Companion:Lkotlin/Result$Companion;
        //   129: astore          7
        //   131: astore          8
        //   133: iconst_0       
        //   134: istore          9
        //   136: aload           e$iv
        //   138: invokestatic    kotlin/ResultKt.createFailure:(Ljava/lang/Throwable;)Ljava/lang/Object;
        //   141: invokestatic    kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   144: astore          10
        //   146: aload           8
        //   148: aload           10
        //   150: invokeinterface kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //   155: goto            207
        //   158: aload           16
        //   160: astore_3        /* value$iv */
        //   161: aload_3         /* value$iv */
        //   162: invokestatic    kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED:()Ljava/lang/Object;
        //   165: if_acmpeq       206
        //   168: aload           actualCompletion$iv
        //   170: astore          16
        //   172: aload_3         /* value$iv */
        //   173: astore          17
        //   175: iconst_0       
        //   176: istore          5
        //   178: aload           16
        //   180: getstatic       kotlin/Result.Companion:Lkotlin/Result$Companion;
        //   183: astore          6
        //   185: astore          7
        //   187: iconst_0       
        //   188: istore          8
        //   190: aload           17
        //   192: invokestatic    kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   195: astore          9
        //   197: aload           7
        //   199: aload           9
        //   201: invokeinterface kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //   206: nop            
        //   207: return         
        //    Signature:
        //  <T:Ljava/lang/Object;>(Lkotlin/jvm/functions/Function1<-Lkotlin/coroutines/Continuation<-TT;>;*>;Lkotlin/coroutines/Continuation<-TT;>;)V [from metadata: <T:Ljava/lang/Object;>(Lkotlin/jvm/functions/Function1<-Lkotlin/coroutines/Continuation<-TT;>;+Ljava/lang/Object;>;Lkotlin/coroutines/Continuation<-TT;>;)V]
        //  
        //    StackMapTable: 00 06 FF 00 61 00 0B 07 00 43 07 00 49 01 01 07 00 49 07 00 49 01 07 00 86 05 01 07 00 04 00 01 07 00 2C FF 00 0B 00 10 07 00 43 07 00 49 01 01 07 00 49 07 00 49 01 07 00 86 05 01 07 00 04 01 07 00 43 07 00 49 01 07 00 04 00 01 07 00 04 FF 00 05 00 05 07 00 43 07 00 49 01 01 07 00 49 00 01 07 00 2C FF 00 2A 00 11 07 00 43 07 00 49 01 01 07 00 49 07 00 49 01 07 00 86 05 01 07 00 04 01 07 00 43 07 00 49 01 07 00 04 07 00 04 00 00 FF 00 2F 00 11 07 00 43 07 00 49 01 07 00 04 07 00 49 00 00 07 00 04 00 00 07 00 04 01 07 00 43 07 00 49 01 07 00 04 07 00 04 00 00 FF 00 00 00 0B 07 00 43 07 00 49 01 00 07 00 49 00 00 07 00 04 00 00 07 00 04 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  53     85     97     109    Any
        //  97     99     97     109    Any
        //  22     112    115    158    Ljava/lang/Throwable;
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
    
    public static final <R, T> void startCoroutineUndispatched(@NotNull final Function2<? super R, ? super Continuation<? super T>, ?> $this$startCoroutineUndispatched, final R receiver, @NotNull final Continuation<? super T> completion) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "$this$startCoroutineUndispatched"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* completion */
        //     7: ldc             "completion"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: iconst_0       
        //    13: istore_3        /* $i$f$startDirect */
        //    14: iconst_0       
        //    15: istore          $i$f$probeCoroutineCreated
        //    17: aload_2         /* completion */
        //    18: invokestatic    kotlin/coroutines/jvm/internal/DebugProbesKt.probeCoroutineCreated:(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
        //    21: astore          actualCompletion$iv
        //    23: nop            
        //    24: aload           actualCompletion$iv
        //    26: astore          actualCompletion
        //    28: iconst_0       
        //    29: istore          $i$a$-startDirect-UndispatchedKt$startCoroutineUndispatched$2
        //    31: aload_2         /* completion */
        //    32: invokeinterface kotlin/coroutines/Continuation.getContext:()Lkotlin/coroutines/CoroutineContext;
        //    37: astore          8
        //    39: aconst_null    
        //    40: astore          countOrElement$iv
        //    42: iconst_0       
        //    43: istore          $i$f$withCoroutineContext
        //    45: aload           context$iv
        //    47: aload           countOrElement$iv
        //    49: invokestatic    kotlinx/coroutines/internal/ThreadContextKt.updateThreadContext:(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)Ljava/lang/Object;
        //    52: astore          oldValue$iv
        //    54: nop            
        //    55: iconst_0       
        //    56: istore          $i$a$-withCoroutineContext-UndispatchedKt$startCoroutineUndispatched$2$1
        //    58: aload_0         /* $this$startCoroutineUndispatched */
        //    59: astore          13
        //    61: aload_1         /* receiver */
        //    62: astore          14
        //    64: aload           actualCompletion
        //    66: astore          15
        //    68: iconst_0       
        //    69: istore          16
        //    71: aload           13
        //    73: iconst_2       
        //    74: invokestatic    kotlin/jvm/internal/TypeIntrinsics.beforeCheckcastToFunctionOfArity:(Ljava/lang/Object;I)Ljava/lang/Object;
        //    77: checkcast       Lkotlin/jvm/functions/Function2;
        //    80: aload           14
        //    82: aload           15
        //    84: invokeinterface kotlin/jvm/functions/Function2.invoke:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //    89: astore          17
        //    91: aload           context$iv
        //    93: aload           oldValue$iv
        //    95: invokestatic    kotlinx/coroutines/internal/ThreadContextKt.restoreThreadContext:(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V
        //    98: aload           17
        //   100: goto            115
        //   103: astore          17
        //   105: aload           context$iv
        //   107: aload           oldValue$iv
        //   109: invokestatic    kotlinx/coroutines/internal/ThreadContextKt.restoreThreadContext:(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V
        //   112: aload           17
        //   114: athrow         
        //   115: nop            
        //   116: astore          18
        //   118: goto            164
        //   121: astore          e$iv
        //   123: aload           actualCompletion$iv
        //   125: astore          20
        //   127: iconst_0       
        //   128: istore          6
        //   130: aload           20
        //   132: getstatic       kotlin/Result.Companion:Lkotlin/Result$Companion;
        //   135: astore          7
        //   137: astore          8
        //   139: iconst_0       
        //   140: istore          9
        //   142: aload           e$iv
        //   144: invokestatic    kotlin/ResultKt.createFailure:(Ljava/lang/Throwable;)Ljava/lang/Object;
        //   147: invokestatic    kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   150: astore          10
        //   152: aload           8
        //   154: aload           10
        //   156: invokeinterface kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //   161: goto            216
        //   164: aload           18
        //   166: astore          value$iv
        //   168: aload           value$iv
        //   170: invokestatic    kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED:()Ljava/lang/Object;
        //   173: if_acmpeq       215
        //   176: aload           actualCompletion$iv
        //   178: astore          18
        //   180: aload           value$iv
        //   182: astore          19
        //   184: iconst_0       
        //   185: istore          20
        //   187: aload           18
        //   189: getstatic       kotlin/Result.Companion:Lkotlin/Result$Companion;
        //   192: astore          6
        //   194: astore          7
        //   196: iconst_0       
        //   197: istore          8
        //   199: aload           19
        //   201: invokestatic    kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   204: astore          9
        //   206: aload           7
        //   208: aload           9
        //   210: invokeinterface kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //   215: nop            
        //   216: return         
        //    Signature:
        //  <R:Ljava/lang/Object;T:Ljava/lang/Object;>(Lkotlin/jvm/functions/Function2<-TR;-Lkotlin/coroutines/Continuation<-TT;>;*>;TR;Lkotlin/coroutines/Continuation<-TT;>;)V [from metadata: <R:Ljava/lang/Object;T:Ljava/lang/Object;>(Lkotlin/jvm/functions/Function2<-TR;-Lkotlin/coroutines/Continuation<-TT;>;+Ljava/lang/Object;>;TR;Lkotlin/coroutines/Continuation<-TT;>;)V]
        //  
        //    StackMapTable: 00 06 FF 00 67 00 0C 07 00 6F 07 00 04 07 00 49 01 01 07 00 49 07 00 49 01 07 00 86 05 01 07 00 04 00 01 07 00 2C FF 00 0B 00 12 07 00 6F 07 00 04 07 00 49 01 01 07 00 49 07 00 49 01 07 00 86 05 01 07 00 04 01 07 00 6F 07 00 04 07 00 49 01 07 00 04 00 01 07 00 04 FF 00 05 00 06 07 00 6F 07 00 04 07 00 49 01 01 07 00 49 00 01 07 00 2C FF 00 2A 00 13 07 00 6F 07 00 04 07 00 49 01 01 07 00 49 07 00 49 01 07 00 86 05 01 07 00 04 01 07 00 6F 07 00 04 07 00 49 01 07 00 04 07 00 04 00 00 FF 00 32 00 13 07 00 6F 07 00 04 07 00 49 01 07 00 04 07 00 49 07 00 04 00 00 07 00 04 01 07 00 04 01 07 00 6F 07 00 04 07 00 49 01 07 00 04 07 00 04 00 00 FF 00 00 00 06 07 00 6F 07 00 04 07 00 49 01 00 07 00 49 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  54     91     103    115    Any
        //  103    105    103    115    Any
        //  23     118    121    164    Ljava/lang/Throwable;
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
    
    private static final <T> void startDirect(final Continuation<? super T> completion, final Function1<? super Continuation<? super T>, ?> block) {
        final int $i$f$startDirect = 0;
        final int $i$f$probeCoroutineCreated = 0;
        final Continuation actualCompletion = DebugProbesKt.probeCoroutineCreated((Continuation<? super Object>)completion);
        Object invoke;
        try {
            invoke = block.invoke(actualCompletion);
        }
        catch (final Throwable e) {
            final Continuation continuation = actualCompletion;
            final Result.Companion companion = Result.Companion;
            continuation.resumeWith(Result.constructor-impl(ResultKt.createFailure(e)));
            return;
        }
        final Object value = invoke;
        if (value != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            final Continuation continuation2 = actualCompletion;
            final Object value2 = value;
            final Continuation continuation3 = continuation2;
            final Result.Companion companion2 = Result.Companion;
            continuation3.resumeWith(Result.constructor-impl(value2));
        }
    }
    
    @Nullable
    public static final <T, R> Object startUndispatchedOrReturn(@NotNull final AbstractCoroutine<? super T> $this$startUndispatchedOrReturn, final R receiver, @NotNull final Function2<? super R, ? super Continuation<? super T>, ?> block) {
        Intrinsics.checkParameterIsNotNull($this$startUndispatchedOrReturn, "$this$startUndispatchedOrReturn");
        Intrinsics.checkParameterIsNotNull(block, "block");
        $this$startUndispatchedOrReturn.initParentJob$kotlinx_coroutines_core();
        final AbstractCoroutine $this$undispatchedResult$iv = $this$startUndispatchedOrReturn;
        final int $i$f$undispatchedResult = 0;
        Object invoke;
        try {
            final int n = 0;
            invoke = ((Function2)TypeIntrinsics.beforeCheckcastToFunctionOfArity(block, 2)).invoke(receiver, $this$startUndispatchedOrReturn);
        }
        catch (final Throwable e$iv) {
            invoke = new CompletedExceptionally(e$iv, false, 2, null);
        }
        final Object result$iv = invoke;
        Object o;
        if (result$iv == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            o = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        }
        else if ($this$undispatchedResult$iv.makeCompletingOnce$kotlinx_coroutines_core(result$iv, 4)) {
            final Object state$iv = $this$undispatchedResult$iv.getState$kotlinx_coroutines_core();
            if (state$iv instanceof CompletedExceptionally) {
                final Throwable it = ((CompletedExceptionally)state$iv).cause;
                final int n2 = 0;
                if (true) {
                    throw ScopesKt.tryRecover($this$undispatchedResult$iv, ((CompletedExceptionally)state$iv).cause);
                }
                if (result$iv instanceof CompletedExceptionally) {
                    throw ScopesKt.tryRecover($this$undispatchedResult$iv, ((CompletedExceptionally)result$iv).cause);
                }
                o = result$iv;
            }
            else {
                o = JobSupportKt.unboxState(state$iv);
            }
        }
        else {
            o = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        }
        return o;
    }
    
    @Nullable
    public static final <T, R> Object startUndispatchedOrReturnIgnoreTimeout(@NotNull final AbstractCoroutine<? super T> $this$startUndispatchedOrReturnIgnoreTimeout, final R receiver, @NotNull final Function2<? super R, ? super Continuation<? super T>, ?> block) {
        Intrinsics.checkParameterIsNotNull($this$startUndispatchedOrReturnIgnoreTimeout, "$this$startUndispatchedOrReturnIgnoreTimeout");
        Intrinsics.checkParameterIsNotNull(block, "block");
        $this$startUndispatchedOrReturnIgnoreTimeout.initParentJob$kotlinx_coroutines_core();
        final AbstractCoroutine $this$undispatchedResult$iv = $this$startUndispatchedOrReturnIgnoreTimeout;
        final int $i$f$undispatchedResult = 0;
        Object invoke;
        try {
            final int n = 0;
            invoke = ((Function2)TypeIntrinsics.beforeCheckcastToFunctionOfArity(block, 2)).invoke(receiver, $this$startUndispatchedOrReturnIgnoreTimeout);
        }
        catch (final Throwable e$iv) {
            invoke = new CompletedExceptionally(e$iv, false, 2, null);
        }
        final Object result$iv = invoke;
        Object o;
        if (result$iv == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            o = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        }
        else if ($this$undispatchedResult$iv.makeCompletingOnce$kotlinx_coroutines_core(result$iv, 4)) {
            final Object state$iv = $this$undispatchedResult$iv.getState$kotlinx_coroutines_core();
            if (state$iv instanceof CompletedExceptionally) {
                final Throwable e = ((CompletedExceptionally)state$iv).cause;
                final int n2 = 0;
                if (e instanceof TimeoutCancellationException || ((TimeoutCancellationException)e).coroutine != $this$startUndispatchedOrReturnIgnoreTimeout) {
                    throw ScopesKt.tryRecover($this$undispatchedResult$iv, ((CompletedExceptionally)state$iv).cause);
                }
                if (result$iv instanceof CompletedExceptionally) {
                    throw ScopesKt.tryRecover($this$undispatchedResult$iv, ((CompletedExceptionally)result$iv).cause);
                }
                o = result$iv;
            }
            else {
                o = JobSupportKt.unboxState(state$iv);
            }
        }
        else {
            o = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        }
        return o;
    }
    
    private static final <T> Object undispatchedResult(@NotNull final AbstractCoroutine<? super T> $this$undispatchedResult, final Function1<? super Throwable, Boolean> shouldThrow, final Function0<?> startBlock) {
        final int $i$f$undispatchedResult = 0;
        Object invoke;
        try {
            invoke = startBlock.invoke();
        }
        catch (final Throwable e) {
            invoke = new CompletedExceptionally(e, false, 2, null);
        }
        final Object result = invoke;
        Object o;
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            o = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        }
        else if ($this$undispatchedResult.makeCompletingOnce$kotlinx_coroutines_core(result, 4)) {
            final Object state = $this$undispatchedResult.getState$kotlinx_coroutines_core();
            if (state instanceof CompletedExceptionally) {
                if (shouldThrow.invoke(((CompletedExceptionally)state).cause)) {
                    throw ScopesKt.tryRecover($this$undispatchedResult, ((CompletedExceptionally)state).cause);
                }
                if (result instanceof CompletedExceptionally) {
                    throw ScopesKt.tryRecover($this$undispatchedResult, ((CompletedExceptionally)result).cause);
                }
                o = result;
            }
            else {
                o = JobSupportKt.unboxState(state);
            }
        }
        else {
            o = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        }
        return o;
    }
}
