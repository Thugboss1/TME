// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;
import kotlin.coroutines.Continuation;
import kotlin.PublishedApi;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000(\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0002\u001a-\u0010\u0010\u001a\u00020\u0011\"\u0004\b\u0000\u0010\u0012*\b\u0012\u0004\u0012\u0002H\u00120\u00132\u0006\u0010\u0014\u001a\u0002H\u00122\u0006\u0010\u0015\u001a\u00020\u0001H\u0000¢\u0006\u0002\u0010\u0016\u001a-\u0010\u0017\u001a\u00020\u0011\"\u0004\b\u0000\u0010\u0012*\b\u0012\u0004\u0012\u0002H\u00120\u00132\u0006\u0010\u0014\u001a\u0002H\u00122\u0006\u0010\u0015\u001a\u00020\u0001H\u0000¢\u0006\u0002\u0010\u0016\u001a(\u0010\u0018\u001a\u00020\u0011\"\u0004\b\u0000\u0010\u0012*\b\u0012\u0004\u0012\u0002H\u00120\u00132\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u0001H\u0000\u001a(\u0010\u001b\u001a\u00020\u0011\"\u0004\b\u0000\u0010\u0012*\b\u0012\u0004\u0012\u0002H\u00120\u00132\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u0001H\u0000\"\u0016\u0010\u0000\u001a\u00020\u00018\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u0002\u0010\u0003\"\u0016\u0010\u0004\u001a\u00020\u00018\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u0005\u0010\u0003\"\u0016\u0010\u0006\u001a\u00020\u00018\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u0007\u0010\u0003\"\u0016\u0010\b\u001a\u00020\u00018\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\t\u0010\u0003\"\u0016\u0010\n\u001a\u00020\u00018\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u000b\u0010\u0003\"\u0018\u0010\f\u001a\u00020\r*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u000e\"\u0018\u0010\u000f\u001a\u00020\r*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001c" }, d2 = { "MODE_ATOMIC_DEFAULT", "", "MODE_ATOMIC_DEFAULT$annotations", "()V", "MODE_CANCELLABLE", "MODE_CANCELLABLE$annotations", "MODE_DIRECT", "MODE_DIRECT$annotations", "MODE_IGNORE", "MODE_IGNORE$annotations", "MODE_UNDISPATCHED", "MODE_UNDISPATCHED$annotations", "isCancellableMode", "", "(I)Z", "isDispatchedMode", "resumeMode", "", "T", "Lkotlin/coroutines/Continuation;", "value", "mode", "(Lkotlin/coroutines/Continuation;Ljava/lang/Object;I)V", "resumeUninterceptedMode", "resumeUninterceptedWithExceptionMode", "exception", "", "resumeWithExceptionMode", "kotlinx-coroutines-core" })
public final class ResumeModeKt
{
    public static final int MODE_ATOMIC_DEFAULT = 0;
    public static final int MODE_CANCELLABLE = 1;
    public static final int MODE_DIRECT = 2;
    public static final int MODE_UNDISPATCHED = 3;
    public static final int MODE_IGNORE = 4;
    
    public static final boolean isCancellableMode(final int $this$isCancellableMode) {
        return $this$isCancellableMode == 1;
    }
    
    public static final boolean isDispatchedMode(final int $this$isDispatchedMode) {
        return $this$isDispatchedMode == 0 || $this$isDispatchedMode == 1;
    }
    
    public static final <T> void resumeMode(@NotNull final Continuation<? super T> $this$resumeMode, final T value, final int mode) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "$this$resumeMode"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: iload_2         /* mode */
        //     7: tableswitch {
        //                0: 40
        //                1: 74
        //                2: 82
        //                3: 90
        //                4: 197
        //          default: 200
        //        }
        //    40: aload_0         /* $this$resumeMode */
        //    41: astore_3       
        //    42: iconst_0       
        //    43: istore          4
        //    45: aload_3        
        //    46: getstatic       kotlin/Result.Companion:Lkotlin/Result$Companion;
        //    49: astore          5
        //    51: astore          6
        //    53: iconst_0       
        //    54: istore          7
        //    56: aload_1         /* value */
        //    57: invokestatic    kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //    60: astore          8
        //    62: aload           6
        //    64: aload           8
        //    66: invokeinterface kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //    71: goto            238
        //    74: aload_0         /* $this$resumeMode */
        //    75: aload_1         /* value */
        //    76: invokestatic    kotlinx/coroutines/DispatchedKt.resumeCancellable:(Lkotlin/coroutines/Continuation;Ljava/lang/Object;)V
        //    79: goto            238
        //    82: aload_0         /* $this$resumeMode */
        //    83: aload_1         /* value */
        //    84: invokestatic    kotlinx/coroutines/DispatchedKt.resumeDirect:(Lkotlin/coroutines/Continuation;Ljava/lang/Object;)V
        //    87: goto            238
        //    90: aload_0         /* $this$resumeMode */
        //    91: checkcast       Lkotlinx/coroutines/DispatchedContinuation;
        //    94: astore_3        /* this_$iv */
        //    95: iconst_0       
        //    96: istore          $i$f$resumeUndispatched
        //    98: aload_3         /* this_$iv */
        //    99: invokevirtual   kotlinx/coroutines/DispatchedContinuation.getContext:()Lkotlin/coroutines/CoroutineContext;
        //   102: astore          5
        //   104: aload_3         /* this_$iv */
        //   105: getfield        kotlinx/coroutines/DispatchedContinuation.countOrElement:Ljava/lang/Object;
        //   108: astore          countOrElement$iv$iv
        //   110: iconst_0       
        //   111: istore          $i$f$withCoroutineContext
        //   113: aload           context$iv$iv
        //   115: aload           countOrElement$iv$iv
        //   117: invokestatic    kotlinx/coroutines/internal/ThreadContextKt.updateThreadContext:(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)Ljava/lang/Object;
        //   120: astore          oldValue$iv$iv
        //   122: nop            
        //   123: iconst_0       
        //   124: istore          $i$a$-withCoroutineContext-DispatchedContinuation$resumeUndispatched$1$iv
        //   126: aload_3         /* this_$iv */
        //   127: getfield        kotlinx/coroutines/DispatchedContinuation.continuation:Lkotlin/coroutines/Continuation;
        //   130: astore          10
        //   132: aload_1         /* value */
        //   133: astore          11
        //   135: iconst_0       
        //   136: istore          12
        //   138: aload           10
        //   140: getstatic       kotlin/Result.Companion:Lkotlin/Result$Companion;
        //   143: astore          13
        //   145: astore          14
        //   147: iconst_0       
        //   148: istore          15
        //   150: aload           11
        //   152: invokestatic    kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   155: astore          16
        //   157: aload           14
        //   159: aload           16
        //   161: invokeinterface kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //   166: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   169: astore          17
        //   171: aload           context$iv$iv
        //   173: aload           oldValue$iv$iv
        //   175: invokestatic    kotlinx/coroutines/internal/ThreadContextKt.restoreThreadContext:(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V
        //   178: goto            193
        //   181: astore          17
        //   183: aload           context$iv$iv
        //   185: aload           oldValue$iv$iv
        //   187: invokestatic    kotlinx/coroutines/internal/ThreadContextKt.restoreThreadContext:(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V
        //   190: aload           17
        //   192: athrow         
        //   193: nop            
        //   194: goto            238
        //   197: goto            238
        //   200: new             Ljava/lang/StringBuilder;
        //   203: dup            
        //   204: invokespecial   java/lang/StringBuilder.<init>:()V
        //   207: ldc             "Invalid mode "
        //   209: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   212: iload_2         /* mode */
        //   213: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   216: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   219: astore_3       
        //   220: iconst_0       
        //   221: istore          4
        //   223: new             Ljava/lang/IllegalStateException;
        //   226: dup            
        //   227: aload_3        
        //   228: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   231: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   234: checkcast       Ljava/lang/Throwable;
        //   237: athrow         
        //   238: return         
        //    Signature:
        //  <T:Ljava/lang/Object;>(Lkotlin/coroutines/Continuation<-TT;>;TT;I)V
        //    StackMapTable: 00 09 28 21 07 07 FF 00 5A 00 09 07 00 45 07 00 04 01 07 00 54 01 07 00 71 07 00 04 01 07 00 04 00 01 07 00 73 FF 00 0B 00 12 07 00 45 07 00 04 01 07 00 54 01 07 00 71 07 00 04 01 07 00 04 01 07 00 45 07 00 04 01 07 00 75 07 00 45 01 07 00 04 07 00 67 00 00 FF 00 03 00 03 07 00 45 07 00 04 01 00 00 02 25
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  122    171    181    193    Any
        //  181    183    181    193    Any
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
    
    public static final <T> void resumeWithExceptionMode(@NotNull final Continuation<? super T> $this$resumeWithExceptionMode, @NotNull final Throwable exception, final int mode) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "$this$resumeWithExceptionMode"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* exception */
        //     7: ldc             "exception"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: iload_2         /* mode */
        //    13: tableswitch {
        //                0: 48
        //                1: 85
        //                2: 93
        //                3: 101
        //                4: 222
        //          default: 225
        //        }
        //    48: aload_0         /* $this$resumeWithExceptionMode */
        //    49: astore_3       
        //    50: iconst_0       
        //    51: istore          4
        //    53: aload_3        
        //    54: getstatic       kotlin/Result.Companion:Lkotlin/Result$Companion;
        //    57: astore          5
        //    59: astore          6
        //    61: iconst_0       
        //    62: istore          7
        //    64: aload_1         /* exception */
        //    65: invokestatic    kotlin/ResultKt.createFailure:(Ljava/lang/Throwable;)Ljava/lang/Object;
        //    68: invokestatic    kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //    71: astore          8
        //    73: aload           6
        //    75: aload           8
        //    77: invokeinterface kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //    82: goto            263
        //    85: aload_0         /* $this$resumeWithExceptionMode */
        //    86: aload_1         /* exception */
        //    87: invokestatic    kotlinx/coroutines/DispatchedKt.resumeCancellableWithException:(Lkotlin/coroutines/Continuation;Ljava/lang/Throwable;)V
        //    90: goto            263
        //    93: aload_0         /* $this$resumeWithExceptionMode */
        //    94: aload_1         /* exception */
        //    95: invokestatic    kotlinx/coroutines/DispatchedKt.resumeDirectWithException:(Lkotlin/coroutines/Continuation;Ljava/lang/Throwable;)V
        //    98: goto            263
        //   101: aload_0         /* $this$resumeWithExceptionMode */
        //   102: checkcast       Lkotlinx/coroutines/DispatchedContinuation;
        //   105: astore_3        /* this_$iv */
        //   106: iconst_0       
        //   107: istore          $i$f$resumeUndispatchedWithException
        //   109: aload_3         /* this_$iv */
        //   110: invokevirtual   kotlinx/coroutines/DispatchedContinuation.getContext:()Lkotlin/coroutines/CoroutineContext;
        //   113: astore          5
        //   115: aload_3         /* this_$iv */
        //   116: getfield        kotlinx/coroutines/DispatchedContinuation.countOrElement:Ljava/lang/Object;
        //   119: astore          countOrElement$iv$iv
        //   121: iconst_0       
        //   122: istore          $i$f$withCoroutineContext
        //   124: aload           context$iv$iv
        //   126: aload           countOrElement$iv$iv
        //   128: invokestatic    kotlinx/coroutines/internal/ThreadContextKt.updateThreadContext:(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)Ljava/lang/Object;
        //   131: astore          oldValue$iv$iv
        //   133: nop            
        //   134: iconst_0       
        //   135: istore          $i$a$-withCoroutineContext-DispatchedContinuation$resumeUndispatchedWithException$1$iv
        //   137: aload_3         /* this_$iv */
        //   138: getfield        kotlinx/coroutines/DispatchedContinuation.continuation:Lkotlin/coroutines/Continuation;
        //   141: astore          10
        //   143: aload_1         /* exception */
        //   144: astore          exception$iv$iv
        //   146: iconst_0       
        //   147: istore          $i$f$resumeWithStackTrace
        //   149: aload           $this$resumeWithStackTrace$iv$iv
        //   151: getstatic       kotlin/Result.Companion:Lkotlin/Result$Companion;
        //   154: astore          13
        //   156: aload           exception$iv$iv
        //   158: aload           $this$resumeWithStackTrace$iv$iv
        //   160: invokestatic    kotlinx/coroutines/internal/StackTraceRecoveryKt.recoverStackTrace:(Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)Ljava/lang/Throwable;
        //   163: astore          14
        //   165: astore          15
        //   167: iconst_0       
        //   168: istore          16
        //   170: aload           14
        //   172: invokestatic    kotlin/ResultKt.createFailure:(Ljava/lang/Throwable;)Ljava/lang/Object;
        //   175: invokestatic    kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   178: astore          17
        //   180: aload           15
        //   182: aload           17
        //   184: invokeinterface kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //   189: nop            
        //   190: nop            
        //   191: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   194: astore          18
        //   196: aload           context$iv$iv
        //   198: aload           oldValue$iv$iv
        //   200: invokestatic    kotlinx/coroutines/internal/ThreadContextKt.restoreThreadContext:(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V
        //   203: goto            218
        //   206: astore          18
        //   208: aload           context$iv$iv
        //   210: aload           oldValue$iv$iv
        //   212: invokestatic    kotlinx/coroutines/internal/ThreadContextKt.restoreThreadContext:(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V
        //   215: aload           18
        //   217: athrow         
        //   218: nop            
        //   219: goto            263
        //   222: goto            263
        //   225: new             Ljava/lang/StringBuilder;
        //   228: dup            
        //   229: invokespecial   java/lang/StringBuilder.<init>:()V
        //   232: ldc             "Invalid mode "
        //   234: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   237: iload_2         /* mode */
        //   238: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   241: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   244: astore_3       
        //   245: iconst_0       
        //   246: istore          4
        //   248: new             Ljava/lang/IllegalStateException;
        //   251: dup            
        //   252: aload_3        
        //   253: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   256: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   259: checkcast       Ljava/lang/Throwable;
        //   262: athrow         
        //   263: return         
        //    Signature:
        //  <T:Ljava/lang/Object;>(Lkotlin/coroutines/Continuation<-TT;>;Ljava/lang/Throwable;I)V
        //    StackMapTable: 00 09 30 24 07 07 FF 00 68 00 09 07 00 45 07 00 73 01 07 00 54 01 07 00 71 07 00 04 01 07 00 04 00 01 07 00 73 FF 00 0B 00 13 07 00 45 07 00 73 01 07 00 54 01 07 00 71 07 00 04 01 07 00 04 01 07 00 45 07 00 73 01 07 00 75 07 00 73 07 00 45 01 07 00 04 07 00 67 00 00 FF 00 03 00 03 07 00 45 07 00 73 01 00 00 02 25
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  133    196    206    218    Any
        //  206    208    206    218    Any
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
    
    public static final <T> void resumeUninterceptedMode(@NotNull final Continuation<? super T> $this$resumeUninterceptedMode, final T value, final int mode) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "$this$resumeUninterceptedMode"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: iload_2         /* mode */
        //     7: tableswitch {
        //                0: 40
        //                1: 77
        //                2: 88
        //                3: 122
        //                4: 212
        //          default: 215
        //        }
        //    40: aload_0         /* $this$resumeUninterceptedMode */
        //    41: invokestatic    kotlin/coroutines/intrinsics/IntrinsicsKt.intercepted:(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
        //    44: astore_3       
        //    45: iconst_0       
        //    46: istore          4
        //    48: aload_3        
        //    49: getstatic       kotlin/Result.Companion:Lkotlin/Result$Companion;
        //    52: astore          5
        //    54: astore          6
        //    56: iconst_0       
        //    57: istore          7
        //    59: aload_1         /* value */
        //    60: invokestatic    kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //    63: astore          8
        //    65: aload           6
        //    67: aload           8
        //    69: invokeinterface kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //    74: goto            253
        //    77: aload_0         /* $this$resumeUninterceptedMode */
        //    78: invokestatic    kotlin/coroutines/intrinsics/IntrinsicsKt.intercepted:(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
        //    81: aload_1         /* value */
        //    82: invokestatic    kotlinx/coroutines/DispatchedKt.resumeCancellable:(Lkotlin/coroutines/Continuation;Ljava/lang/Object;)V
        //    85: goto            253
        //    88: aload_0         /* $this$resumeUninterceptedMode */
        //    89: astore_3       
        //    90: iconst_0       
        //    91: istore          4
        //    93: aload_3        
        //    94: getstatic       kotlin/Result.Companion:Lkotlin/Result$Companion;
        //    97: astore          5
        //    99: astore          6
        //   101: iconst_0       
        //   102: istore          7
        //   104: aload_1         /* value */
        //   105: invokestatic    kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   108: astore          8
        //   110: aload           6
        //   112: aload           8
        //   114: invokeinterface kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //   119: goto            253
        //   122: aload_0         /* $this$resumeUninterceptedMode */
        //   123: invokeinterface kotlin/coroutines/Continuation.getContext:()Lkotlin/coroutines/CoroutineContext;
        //   128: astore_3       
        //   129: aconst_null    
        //   130: astore          countOrElement$iv
        //   132: iconst_0       
        //   133: istore          $i$f$withCoroutineContext
        //   135: aload_3         /* context$iv */
        //   136: aload           countOrElement$iv
        //   138: invokestatic    kotlinx/coroutines/internal/ThreadContextKt.updateThreadContext:(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)Ljava/lang/Object;
        //   141: astore          oldValue$iv
        //   143: nop            
        //   144: iconst_0       
        //   145: istore          $i$a$-withCoroutineContext-ResumeModeKt$resumeUninterceptedMode$1
        //   147: aload_0         /* $this$resumeUninterceptedMode */
        //   148: astore          8
        //   150: aload_1         /* value */
        //   151: astore          9
        //   153: iconst_0       
        //   154: istore          10
        //   156: aload           8
        //   158: getstatic       kotlin/Result.Companion:Lkotlin/Result$Companion;
        //   161: astore          11
        //   163: astore          12
        //   165: iconst_0       
        //   166: istore          13
        //   168: aload           9
        //   170: invokestatic    kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   173: astore          14
        //   175: aload           12
        //   177: aload           14
        //   179: invokeinterface kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //   184: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   187: astore          15
        //   189: aload_3         /* context$iv */
        //   190: aload           oldValue$iv
        //   192: invokestatic    kotlinx/coroutines/internal/ThreadContextKt.restoreThreadContext:(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V
        //   195: goto            209
        //   198: astore          15
        //   200: aload_3         /* context$iv */
        //   201: aload           oldValue$iv
        //   203: invokestatic    kotlinx/coroutines/internal/ThreadContextKt.restoreThreadContext:(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V
        //   206: aload           15
        //   208: athrow         
        //   209: goto            253
        //   212: goto            253
        //   215: new             Ljava/lang/StringBuilder;
        //   218: dup            
        //   219: invokespecial   java/lang/StringBuilder.<init>:()V
        //   222: ldc             "Invalid mode "
        //   224: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   227: iload_2         /* mode */
        //   228: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   231: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   234: astore_3       
        //   235: iconst_0       
        //   236: istore          4
        //   238: new             Ljava/lang/IllegalStateException;
        //   241: dup            
        //   242: aload_3        
        //   243: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   246: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   249: checkcast       Ljava/lang/Throwable;
        //   252: athrow         
        //   253: return         
        //    Signature:
        //  <T:Ljava/lang/Object;>(Lkotlin/coroutines/Continuation<-TT;>;TT;I)V
        //    StackMapTable: 00 09 28 24 0A 21 FF 00 4B 00 07 07 00 45 07 00 04 01 07 00 71 05 01 07 00 04 00 01 07 00 73 FF 00 0A 00 10 07 00 45 07 00 04 01 07 00 71 05 01 07 00 04 01 07 00 45 07 00 04 01 07 00 75 07 00 45 01 07 00 04 07 00 67 00 00 FF 00 02 00 03 07 00 45 07 00 04 01 00 00 02 25
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  143    189    198    209    Any
        //  198    200    198    209    Any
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
    
    public static final <T> void resumeUninterceptedWithExceptionMode(@NotNull final Continuation<? super T> $this$resumeUninterceptedWithExceptionMode, @NotNull final Throwable exception, final int mode) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "$this$resumeUninterceptedWithExceptionMode"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* exception */
        //     7: ldc             "exception"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: iload_2         /* mode */
        //    13: tableswitch {
        //                0: 48
        //                1: 88
        //                2: 99
        //                3: 136
        //                4: 229
        //          default: 232
        //        }
        //    48: aload_0         /* $this$resumeUninterceptedWithExceptionMode */
        //    49: invokestatic    kotlin/coroutines/intrinsics/IntrinsicsKt.intercepted:(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
        //    52: astore_3       
        //    53: iconst_0       
        //    54: istore          4
        //    56: aload_3        
        //    57: getstatic       kotlin/Result.Companion:Lkotlin/Result$Companion;
        //    60: astore          5
        //    62: astore          6
        //    64: iconst_0       
        //    65: istore          7
        //    67: aload_1         /* exception */
        //    68: invokestatic    kotlin/ResultKt.createFailure:(Ljava/lang/Throwable;)Ljava/lang/Object;
        //    71: invokestatic    kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //    74: astore          8
        //    76: aload           6
        //    78: aload           8
        //    80: invokeinterface kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //    85: goto            270
        //    88: aload_0         /* $this$resumeUninterceptedWithExceptionMode */
        //    89: invokestatic    kotlin/coroutines/intrinsics/IntrinsicsKt.intercepted:(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
        //    92: aload_1         /* exception */
        //    93: invokestatic    kotlinx/coroutines/DispatchedKt.resumeCancellableWithException:(Lkotlin/coroutines/Continuation;Ljava/lang/Throwable;)V
        //    96: goto            270
        //    99: aload_0         /* $this$resumeUninterceptedWithExceptionMode */
        //   100: astore_3       
        //   101: iconst_0       
        //   102: istore          4
        //   104: aload_3        
        //   105: getstatic       kotlin/Result.Companion:Lkotlin/Result$Companion;
        //   108: astore          5
        //   110: astore          6
        //   112: iconst_0       
        //   113: istore          7
        //   115: aload_1         /* exception */
        //   116: invokestatic    kotlin/ResultKt.createFailure:(Ljava/lang/Throwable;)Ljava/lang/Object;
        //   119: invokestatic    kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   122: astore          8
        //   124: aload           6
        //   126: aload           8
        //   128: invokeinterface kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //   133: goto            270
        //   136: aload_0         /* $this$resumeUninterceptedWithExceptionMode */
        //   137: invokeinterface kotlin/coroutines/Continuation.getContext:()Lkotlin/coroutines/CoroutineContext;
        //   142: astore_3       
        //   143: aconst_null    
        //   144: astore          countOrElement$iv
        //   146: iconst_0       
        //   147: istore          $i$f$withCoroutineContext
        //   149: aload_3         /* context$iv */
        //   150: aload           countOrElement$iv
        //   152: invokestatic    kotlinx/coroutines/internal/ThreadContextKt.updateThreadContext:(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)Ljava/lang/Object;
        //   155: astore          oldValue$iv
        //   157: nop            
        //   158: iconst_0       
        //   159: istore          $i$a$-withCoroutineContext-ResumeModeKt$resumeUninterceptedWithExceptionMode$1
        //   161: aload_0         /* $this$resumeUninterceptedWithExceptionMode */
        //   162: astore          8
        //   164: aload_1         /* exception */
        //   165: astore          9
        //   167: iconst_0       
        //   168: istore          10
        //   170: aload           8
        //   172: getstatic       kotlin/Result.Companion:Lkotlin/Result$Companion;
        //   175: astore          11
        //   177: astore          12
        //   179: iconst_0       
        //   180: istore          13
        //   182: aload           9
        //   184: invokestatic    kotlin/ResultKt.createFailure:(Ljava/lang/Throwable;)Ljava/lang/Object;
        //   187: invokestatic    kotlin/Result.constructor-impl:(Ljava/lang/Object;)Ljava/lang/Object;
        //   190: astore          14
        //   192: aload           12
        //   194: aload           14
        //   196: invokeinterface kotlin/coroutines/Continuation.resumeWith:(Ljava/lang/Object;)V
        //   201: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //   204: astore          15
        //   206: aload_3         /* context$iv */
        //   207: aload           oldValue$iv
        //   209: invokestatic    kotlinx/coroutines/internal/ThreadContextKt.restoreThreadContext:(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V
        //   212: goto            226
        //   215: astore          15
        //   217: aload_3         /* context$iv */
        //   218: aload           oldValue$iv
        //   220: invokestatic    kotlinx/coroutines/internal/ThreadContextKt.restoreThreadContext:(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V
        //   223: aload           15
        //   225: athrow         
        //   226: goto            270
        //   229: goto            270
        //   232: new             Ljava/lang/StringBuilder;
        //   235: dup            
        //   236: invokespecial   java/lang/StringBuilder.<init>:()V
        //   239: ldc             "Invalid mode "
        //   241: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   244: iload_2         /* mode */
        //   245: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   248: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   251: astore_3       
        //   252: iconst_0       
        //   253: istore          4
        //   255: new             Ljava/lang/IllegalStateException;
        //   258: dup            
        //   259: aload_3        
        //   260: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   263: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   266: checkcast       Ljava/lang/Throwable;
        //   269: athrow         
        //   270: return         
        //    Signature:
        //  <T:Ljava/lang/Object;>(Lkotlin/coroutines/Continuation<-TT;>;Ljava/lang/Throwable;I)V
        //    StackMapTable: 00 09 30 27 0A 24 FF 00 4E 00 07 07 00 45 07 00 73 01 07 00 71 05 01 07 00 04 00 01 07 00 73 FF 00 0A 00 10 07 00 45 07 00 73 01 07 00 71 05 01 07 00 04 01 07 00 45 07 00 73 01 07 00 75 07 00 45 01 07 00 04 07 00 67 00 00 FF 00 02 00 03 07 00 45 07 00 73 01 00 00 02 25
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  157    206    215    226    Any
        //  215    217    215    226    Any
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
}
