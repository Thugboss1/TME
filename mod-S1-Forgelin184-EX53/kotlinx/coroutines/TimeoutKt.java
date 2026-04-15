// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines;

import kotlin.jvm.internal.Intrinsics;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.intrinsics.UndispatchedKt;
import org.jetbrains.annotations.Nullable;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import org.jetbrains.annotations.NotNull;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u00006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0000\u001a_\u0010\u0006\u001a\u0004\u0018\u00010\u0007\"\u0004\b\u0000\u0010\b\"\b\b\u0001\u0010\t*\u0002H\b2\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u0002H\b\u0012\u0004\u0012\u0002H\t0\n2'\u0010\u000b\u001a#\b\u0001\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\t0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00070\f¢\u0006\u0002\b\u000fH\u0002\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0010\u001aH\u0010\u0011\u001a\u0002H\t\"\u0004\b\u0000\u0010\t2\u0006\u0010\u0012\u001a\u00020\u00032'\u0010\u000b\u001a#\b\u0001\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\t0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00070\f¢\u0006\u0002\b\u000fH\u0086@\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0013\u001aJ\u0010\u0014\u001a\u0004\u0018\u0001H\t\"\u0004\b\u0000\u0010\t2\u0006\u0010\u0012\u001a\u00020\u00032'\u0010\u000b\u001a#\b\u0001\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\t0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00070\f¢\u0006\u0002\b\u000fH\u0086@\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0013\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015" }, d2 = { "TimeoutCancellationException", "Lkotlinx/coroutines/TimeoutCancellationException;", "time", "", "coroutine", "Lkotlinx/coroutines/Job;", "setupTimeout", "", "U", "T", "Lkotlinx/coroutines/TimeoutCoroutine;", "block", "Lkotlin/Function2;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/coroutines/Continuation;", "Lkotlin/ExtensionFunctionType;", "(Lkotlinx/coroutines/TimeoutCoroutine;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "withTimeout", "timeMillis", "(JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "withTimeoutOrNull", "kotlinx-coroutines-core" })
public final class TimeoutKt
{
    @Nullable
    public static final <T> Object withTimeout(final long timeMillis, @NotNull final Function2<? super CoroutineScope, ? super Continuation<? super T>, ?> block, @NotNull final Continuation<? super T> $completion) {
        if (timeMillis <= 0L) {
            throw new TimeoutCancellationException("Timed out immediately");
        }
        final Continuation uCont = $completion;
        final int n = 0;
        final Object access$setupTimeout = setupTimeout((TimeoutCoroutine<Object, ? super Object>)new TimeoutCoroutine(timeMillis, uCont), (Function2<? super CoroutineScope, ? super Continuation<? super Object>, ?>)block);
        if (access$setupTimeout == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended($completion);
        }
        return access$setupTimeout;
    }
    
    @Nullable
    public static final <T> Object withTimeoutOrNull(final long timeMillis, @NotNull final Function2<? super CoroutineScope, ? super Continuation<? super T>, ?> block, @NotNull final Continuation<? super T> $completion) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: instanceof      Lkotlinx/coroutines/TimeoutKt$withTimeoutOrNull$1;
        //     4: ifeq            39
        //     7: aload_3         /* $completion */
        //     8: checkcast       Lkotlinx/coroutines/TimeoutKt$withTimeoutOrNull$1;
        //    11: astore          9
        //    13: aload           9
        //    15: getfield        kotlinx/coroutines/TimeoutKt$withTimeoutOrNull$1.label:I
        //    18: ldc             -2147483648
        //    20: iand           
        //    21: ifeq            39
        //    24: aload           9
        //    26: dup            
        //    27: getfield        kotlinx/coroutines/TimeoutKt$withTimeoutOrNull$1.label:I
        //    30: ldc             -2147483648
        //    32: isub           
        //    33: putfield        kotlinx/coroutines/TimeoutKt$withTimeoutOrNull$1.label:I
        //    36: goto            49
        //    39: new             Lkotlinx/coroutines/TimeoutKt$withTimeoutOrNull$1;
        //    42: dup            
        //    43: aload_3         /* $completion */
        //    44: invokespecial   kotlinx/coroutines/TimeoutKt$withTimeoutOrNull$1.<init>:(Lkotlin/coroutines/Continuation;)V
        //    47: astore          $continuation
        //    49: aload           $continuation
        //    51: getfield        kotlinx/coroutines/TimeoutKt$withTimeoutOrNull$1.result:Ljava/lang/Object;
        //    54: astore          $result
        //    56: invokestatic    kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED:()Ljava/lang/Object;
        //    59: astore          10
        //    61: aload           $continuation
        //    63: getfield        kotlinx/coroutines/TimeoutKt$withTimeoutOrNull$1.label:I
        //    66: tableswitch {
        //                0: 88
        //                1: 205
        //          default: 264
        //        }
        //    88: aload           $result
        //    90: invokestatic    kotlin/ResultKt.throwOnFailure:(Ljava/lang/Object;)V
        //    93: lload_0         /* timeMillis */
        //    94: lconst_0       
        //    95: lcmp           
        //    96: ifgt            101
        //    99: aconst_null    
        //   100: areturn        
        //   101: new             Lkotlin/jvm/internal/Ref$ObjectRef;
        //   104: dup            
        //   105: invokespecial   kotlin/jvm/internal/Ref$ObjectRef.<init>:()V
        //   108: astore          4
        //   110: aload           4
        //   112: aconst_null    
        //   113: checkcast       Lkotlinx/coroutines/TimeoutCoroutine;
        //   116: putfield        kotlin/jvm/internal/Ref$ObjectRef.element:Ljava/lang/Object;
        //   119: nop            
        //   120: aload           $continuation
        //   122: lload_0         /* timeMillis */
        //   123: putfield        kotlinx/coroutines/TimeoutKt$withTimeoutOrNull$1.J$0:J
        //   126: aload           $continuation
        //   128: aload_2         /* block */
        //   129: putfield        kotlinx/coroutines/TimeoutKt$withTimeoutOrNull$1.L$0:Ljava/lang/Object;
        //   132: aload           $continuation
        //   134: aload           coroutine
        //   136: putfield        kotlinx/coroutines/TimeoutKt$withTimeoutOrNull$1.L$1:Ljava/lang/Object;
        //   139: aload           $continuation
        //   141: iconst_1       
        //   142: putfield        kotlinx/coroutines/TimeoutKt$withTimeoutOrNull$1.label:I
        //   145: aload           $continuation
        //   147: checkcast       Lkotlin/coroutines/Continuation;
        //   150: astore          uCont
        //   152: iconst_0       
        //   153: istore          $i$a$-suspendCoroutineUninterceptedOrReturn-TimeoutKt$withTimeoutOrNull$2
        //   155: new             Lkotlinx/coroutines/TimeoutCoroutine;
        //   158: dup            
        //   159: lload_0         /* timeMillis */
        //   160: aload           uCont
        //   162: invokespecial   kotlinx/coroutines/TimeoutCoroutine.<init>:(JLkotlin/coroutines/Continuation;)V
        //   165: astore          timeoutCoroutine
        //   167: aload           coroutine
        //   169: aload           timeoutCoroutine
        //   171: putfield        kotlin/jvm/internal/Ref$ObjectRef.element:Ljava/lang/Object;
        //   174: aload           timeoutCoroutine
        //   176: aload_2         /* block */
        //   177: invokestatic    kotlinx/coroutines/TimeoutKt.access$setupTimeout:(Lkotlinx/coroutines/TimeoutCoroutine;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;
        //   180: nop            
        //   181: dup            
        //   182: invokestatic    kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED:()Ljava/lang/Object;
        //   185: if_acmpne       196
        //   188: aload           $continuation
        //   190: checkcast       Lkotlin/coroutines/Continuation;
        //   193: invokestatic    kotlin/coroutines/jvm/internal/DebugProbesKt.probeCoroutineSuspended:(Lkotlin/coroutines/Continuation;)V
        //   196: dup            
        //   197: aload           10
        //   199: if_acmpne       237
        //   202: aload           10
        //   204: areturn        
        //   205: aload           $continuation
        //   207: getfield        kotlinx/coroutines/TimeoutKt$withTimeoutOrNull$1.L$1:Ljava/lang/Object;
        //   210: checkcast       Lkotlin/jvm/internal/Ref$ObjectRef;
        //   213: astore          coroutine
        //   215: aload           $continuation
        //   217: getfield        kotlinx/coroutines/TimeoutKt$withTimeoutOrNull$1.L$0:Ljava/lang/Object;
        //   220: checkcast       Lkotlin/jvm/functions/Function2;
        //   223: astore_2        /* block */
        //   224: aload           $continuation
        //   226: getfield        kotlinx/coroutines/TimeoutKt$withTimeoutOrNull$1.J$0:J
        //   229: lstore_0        /* timeMillis */
        //   230: aload           $result
        //   232: invokestatic    kotlin/ResultKt.throwOnFailure:(Ljava/lang/Object;)V
        //   235: aload           $result
        //   237: areturn        
        //   238: astore          e
        //   240: aload           e
        //   242: getfield        kotlinx/coroutines/TimeoutCancellationException.coroutine:Lkotlinx/coroutines/Job;
        //   245: aload           coroutine
        //   247: getfield        kotlin/jvm/internal/Ref$ObjectRef.element:Ljava/lang/Object;
        //   250: checkcast       Lkotlinx/coroutines/TimeoutCoroutine;
        //   253: if_acmpne       258
        //   256: aconst_null    
        //   257: areturn        
        //   258: aload           e
        //   260: checkcast       Ljava/lang/Throwable;
        //   263: athrow         
        //   264: new             Ljava/lang/IllegalStateException;
        //   267: dup            
        //   268: ldc             "call to 'resume' before 'invoke' with coroutine"
        //   270: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   273: athrow         
        //    Signature:
        //  <T:Ljava/lang/Object;>(JLkotlin/jvm/functions/Function2<-Lkotlinx/coroutines/CoroutineScope;-Lkotlin/coroutines/Continuation<-TT;>;*>;Lkotlin/coroutines/Continuation<-TT;>;)Ljava/lang/Object; [from metadata: <T:Ljava/lang/Object;>(JLkotlin/jvm/functions/Function2<-Lkotlinx/coroutines/CoroutineScope;-Lkotlin/coroutines/Continuation<-TT;>;+Ljava/lang/Object;>;Lkotlin/coroutines/Continuation<-TT;>;)Ljava/lang/Object;]
        //  
        //    StackMapTable: 00 0A 27 FF 00 09 00 09 04 07 00 4A 07 00 4C 00 00 00 00 00 07 00 28 00 00 FF 00 26 00 0A 04 07 00 4A 07 00 4C 00 00 00 00 07 00 04 07 00 28 07 00 04 00 00 0C FF 00 5E 00 0A 04 07 00 4A 07 00 4C 07 00 64 07 00 4C 01 07 00 36 07 00 04 07 00 28 07 00 04 00 01 07 00 04 FF 00 08 00 0A 04 07 00 4A 07 00 4C 00 00 00 00 07 00 04 07 00 28 07 00 04 00 00 FF 00 1F 00 0A 04 07 00 4A 07 00 4C 07 00 64 00 00 00 07 00 04 07 00 28 07 00 04 00 01 07 00 04 40 07 00 2C FF 00 13 00 0A 04 07 00 4A 07 00 4C 07 00 64 07 00 2C 00 00 07 00 04 07 00 28 07 00 04 00 00 FF 00 05 00 0A 04 07 00 4A 07 00 4C 00 00 00 00 07 00 04 07 00 28 07 00 04 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                             
        //  -----  -----  -----  -----  -------------------------------------------------
        //  119    196    238    264    Lkotlinx/coroutines/TimeoutCancellationException;
        //  230    238    238    264    Lkotlinx/coroutines/TimeoutCancellationException;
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
    
    private static final <U, T extends U> Object setupTimeout(final TimeoutCoroutine<U, ? super T> coroutine, final Function2<? super CoroutineScope, ? super Continuation<? super T>, ?> block) {
        final Continuation cont = coroutine.uCont;
        final CoroutineContext context = cont.getContext();
        JobKt.disposeOnCompletion(coroutine, DelayKt.getDelay(context).invokeOnTimeout(coroutine.time, coroutine));
        return UndispatchedKt.startUndispatchedOrReturnIgnoreTimeout((AbstractCoroutine<? super Object>)coroutine, (TimeoutCoroutine)coroutine, (Function2<? super TimeoutCoroutine, ? super Continuation<? super Object>, ?>)block);
    }
    
    @NotNull
    public static final TimeoutCancellationException TimeoutCancellationException(final long time, @NotNull final Job coroutine) {
        Intrinsics.checkParameterIsNotNull(coroutine, "coroutine");
        return new TimeoutCancellationException("Timed out waiting for " + time + " ms", coroutine);
    }
}
