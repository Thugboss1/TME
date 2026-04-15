// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.internal;

import kotlin.ResultKt;
import kotlin.Result;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlin.jvm.internal.InlineMarker;
import org.jetbrains.annotations.Nullable;
import kotlin.TuplesKt;
import kotlin.Pair;
import java.util.ArrayDeque;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.DebugKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000f\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u001a\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0001H\u0007\u001a9\u0010\t\u001a\u0002H\n\"\b\b\u0000\u0010\n*\u00020\u000b2\u0006\u0010\f\u001a\u0002H\n2\u0006\u0010\r\u001a\u0002H\n2\u0010\u0010\u000e\u001a\f\u0012\b\u0012\u00060\u0007j\u0002`\u00100\u000fH\u0002¢\u0006\u0002\u0010\u0011\u001a\u001e\u0010\u0012\u001a\f\u0012\b\u0012\u00060\u0007j\u0002`\u00100\u000f2\n\u0010\u0013\u001a\u00060\u0014j\u0002`\u0015H\u0002\u001a1\u0010\u0016\u001a\u00020\u00172\u0010\u0010\u0018\u001a\f\u0012\b\u0012\u00060\u0007j\u0002`\u00100\u00192\u0010\u0010\r\u001a\f\u0012\b\u0012\u00060\u0007j\u0002`\u00100\u000fH\u0002¢\u0006\u0002\u0010\u001a\u001a\u0019\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u000bH\u0080H\u00f8\u0001\u0000¢\u0006\u0002\u0010\u001e\u001a+\u0010\u001f\u001a\u0002H\n\"\b\b\u0000\u0010\n*\u00020\u000b2\u0006\u0010\u001d\u001a\u0002H\n2\n\u0010\u0013\u001a\u00060\u0014j\u0002`\u0015H\u0002¢\u0006\u0002\u0010 \u001a\u001f\u0010!\u001a\u0002H\n\"\b\b\u0000\u0010\n*\u00020\u000b2\u0006\u0010\u001d\u001a\u0002H\nH\u0000¢\u0006\u0002\u0010\"\u001a+\u0010!\u001a\u0002H\n\"\b\b\u0000\u0010\n*\u00020\u000b2\u0006\u0010\u001d\u001a\u0002H\n2\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030#H\u0000¢\u0006\u0002\u0010$\u001a\u001f\u0010%\u001a\u0002H\n\"\b\b\u0000\u0010\n*\u00020\u000b2\u0006\u0010\u001d\u001a\u0002H\nH\u0000¢\u0006\u0002\u0010\"\u001a1\u0010&\u001a\u0018\u0012\u0004\u0012\u0002H\n\u0012\u000e\u0012\f\u0012\b\u0012\u00060\u0007j\u0002`\u00100\u00190'\"\b\b\u0000\u0010\n*\u00020\u000b*\u0002H\nH\u0002¢\u0006\u0002\u0010(\u001a\u001c\u0010)\u001a\u00020**\u00060\u0007j\u0002`\u00102\n\u0010+\u001a\u00060\u0007j\u0002`\u0010H\u0002\u001a#\u0010,\u001a\u00020-*\f\u0012\b\u0012\u00060\u0007j\u0002`\u00100\u00192\u0006\u0010.\u001a\u00020\u0001H\u0002¢\u0006\u0002\u0010/\u001a\u0010\u00100\u001a\u00020**\u00060\u0007j\u0002`\u0010H\u0000\u001a\u001b\u00101\u001a\u0002H\n\"\b\b\u0000\u0010\n*\u00020\u000b*\u0002H\nH\u0002¢\u0006\u0002\u0010\"\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0016\u0010\u0002\u001a\n \u0003*\u0004\u0018\u00010\u00010\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0016\u0010\u0005\u001a\n \u0003*\u0004\u0018\u00010\u00010\u0001X\u0082\u0004¢\u0006\u0002\n\u0000*\f\b\u0000\u00102\"\u00020\u00142\u00020\u0014*\f\b\u0000\u00103\"\u00020\u00072\u00020\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u00064" }, d2 = { "baseContinuationImplClass", "", "baseContinuationImplClassName", "kotlin.jvm.PlatformType", "stackTraceRecoveryClass", "stackTraceRecoveryClassName", "artificialFrame", "Ljava/lang/StackTraceElement;", "message", "createFinalException", "E", "", "cause", "result", "resultStackTrace", "Ljava/util/ArrayDeque;", "Lkotlinx/coroutines/internal/StackTraceElement;", "(Ljava/lang/Throwable;Ljava/lang/Throwable;Ljava/util/ArrayDeque;)Ljava/lang/Throwable;", "createStackTrace", "continuation", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "Lkotlinx/coroutines/internal/CoroutineStackFrame;", "mergeRecoveredTraces", "", "recoveredStacktrace", "", "([Ljava/lang/StackTraceElement;Ljava/util/ArrayDeque;)V", "recoverAndThrow", "", "exception", "(Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recoverFromStackFrame", "(Ljava/lang/Throwable;Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;)Ljava/lang/Throwable;", "recoverStackTrace", "(Ljava/lang/Throwable;)Ljava/lang/Throwable;", "Lkotlin/coroutines/Continuation;", "(Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)Ljava/lang/Throwable;", "unwrap", "causeAndStacktrace", "Lkotlin/Pair;", "(Ljava/lang/Throwable;)Lkotlin/Pair;", "elementWiseEquals", "", "e", "frameIndex", "", "methodName", "([Ljava/lang/StackTraceElement;Ljava/lang/String;)I", "isArtificial", "sanitizeStackTrace", "CoroutineStackFrame", "StackTraceElement", "kotlinx-coroutines-core" })
public final class StackTraceRecoveryKt
{
    private static final String baseContinuationImplClass = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
    private static final String stackTraceRecoveryClass = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
    private static final String baseContinuationImplClassName;
    private static final String stackTraceRecoveryClassName;
    
    @NotNull
    public static final <E extends Throwable> E recoverStackTrace(@NotNull final E exception) {
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        if (!DebugKt.getRECOVER_STACK_TRACES()) {
            return exception;
        }
        final Throwable tryCopyException = ExceptionsConstuctorKt.tryCopyException(exception);
        if (tryCopyException != null) {
            final Throwable copy = tryCopyException;
            return (E)sanitizeStackTrace(copy);
        }
        return exception;
    }
    
    private static final <E extends Throwable> E sanitizeStackTrace(@NotNull final E $this$sanitizeStackTrace) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   java/lang/Throwable.getStackTrace:()[Ljava/lang/StackTraceElement;
        //     4: astore_1        /* stackTrace */
        //     5: aload_1         /* stackTrace */
        //     6: arraylength    
        //     7: istore_2        /* size */
        //     8: aload_1         /* stackTrace */
        //     9: dup            
        //    10: ldc             "stackTrace"
        //    12: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    15: getstatic       kotlinx/coroutines/internal/StackTraceRecoveryKt.stackTraceRecoveryClassName:Ljava/lang/String;
        //    18: dup            
        //    19: ldc             "stackTraceRecoveryClassName"
        //    21: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    24: invokestatic    kotlinx/coroutines/internal/StackTraceRecoveryKt.frameIndex:([Ljava/lang/StackTraceElement;Ljava/lang/String;)I
        //    27: istore_3        /* lastIntrinsic */
        //    28: iload_3         /* lastIntrinsic */
        //    29: iconst_1       
        //    30: iadd           
        //    31: istore          startIndex
        //    33: aload_1         /* stackTrace */
        //    34: getstatic       kotlinx/coroutines/internal/StackTraceRecoveryKt.baseContinuationImplClassName:Ljava/lang/String;
        //    37: dup            
        //    38: ldc             "baseContinuationImplClassName"
        //    40: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    43: invokestatic    kotlinx/coroutines/internal/StackTraceRecoveryKt.frameIndex:([Ljava/lang/StackTraceElement;Ljava/lang/String;)I
        //    46: istore          endIndex
        //    48: iload           endIndex
        //    50: iconst_m1      
        //    51: if_icmpne       58
        //    54: iconst_0       
        //    55: goto            62
        //    58: iload_2         /* size */
        //    59: iload           endIndex
        //    61: isub           
        //    62: istore          adjustment
        //    64: iload_2         /* size */
        //    65: iload_3         /* lastIntrinsic */
        //    66: isub           
        //    67: iload           adjustment
        //    69: isub           
        //    70: istore          8
        //    72: iload           8
        //    74: anewarray       Ljava/lang/StackTraceElement;
        //    77: astore          9
        //    79: iconst_0       
        //    80: istore          10
        //    82: iload           10
        //    84: iload           8
        //    86: if_icmpge       141
        //    89: aload           9
        //    91: iload           10
        //    93: iload           10
        //    95: istore          11
        //    97: istore          14
        //    99: astore          13
        //   101: iconst_0       
        //   102: istore          $i$a$-<init>-StackTraceRecoveryKt$sanitizeStackTrace$trace$1
        //   104: iload           it
        //   106: ifne            117
        //   109: ldc             "Coroutine boundary"
        //   111: invokestatic    kotlinx/coroutines/internal/StackTraceRecoveryKt.artificialFrame:(Ljava/lang/String;)Ljava/lang/StackTraceElement;
        //   114: goto            126
        //   117: aload_1         /* stackTrace */
        //   118: iload           startIndex
        //   120: iload           it
        //   122: iadd           
        //   123: iconst_1       
        //   124: isub           
        //   125: aaload         
        //   126: astore          15
        //   128: aload           13
        //   130: iload           14
        //   132: aload           15
        //   134: aastore        
        //   135: iinc            10, 1
        //   138: goto            82
        //   141: aload           9
        //   143: astore          trace
        //   145: aload_0         /* $this$sanitizeStackTrace */
        //   146: aload           trace
        //   148: invokevirtual   java/lang/Throwable.setStackTrace:([Ljava/lang/StackTraceElement;)V
        //   151: aload_0         /* $this$sanitizeStackTrace */
        //   152: areturn        
        //    Signature:
        //  <E:Ljava/lang/Throwable;>(TE;)TE;
        //    StackMapTable: 00 06 FF 00 3A 00 06 07 00 5A 07 00 71 01 01 01 01 00 00 43 01 FF 00 13 00 0B 07 00 5A 07 00 71 01 01 01 01 01 00 01 07 00 71 01 00 00 FF 00 22 00 0F 07 00 5A 07 00 71 01 01 01 01 01 00 01 07 00 71 01 01 01 07 00 71 01 00 00 48 07 00 73 FF 00 0E 00 0B 07 00 5A 07 00 71 01 01 01 01 01 00 01 07 00 71 01 00 00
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
    public static final <E extends Throwable> E recoverStackTrace(@NotNull final E exception, @NotNull final Continuation<?> continuation) {
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        Intrinsics.checkParameterIsNotNull(continuation, "continuation");
        if (!DebugKt.getRECOVER_STACK_TRACES() || !(continuation instanceof CoroutineStackFrame)) {
            return exception;
        }
        return recoverFromStackFrame(exception, (CoroutineStackFrame)continuation);
    }
    
    private static final <E extends Throwable> E recoverFromStackFrame(final E exception, final CoroutineStackFrame continuation) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokestatic    kotlinx/coroutines/internal/StackTraceRecoveryKt.causeAndStacktrace:(Ljava/lang/Throwable;)Lkotlin/Pair;
        //     4: astore          4
        //     6: aload           4
        //     8: invokevirtual   kotlin/Pair.component1:()Ljava/lang/Object;
        //    11: checkcast       Ljava/lang/Throwable;
        //    14: astore_2       
        //    15: aload           4
        //    17: invokevirtual   kotlin/Pair.component2:()Ljava/lang/Object;
        //    20: checkcast       [Ljava/lang/StackTraceElement;
        //    23: astore_3        /* recoveredStacktrace */
        //    24: aload_2         /* cause */
        //    25: invokestatic    kotlinx/coroutines/internal/ExceptionsConstuctorKt.tryCopyException:(Ljava/lang/Throwable;)Ljava/lang/Throwable;
        //    28: dup            
        //    29: ifnull          35
        //    32: goto            38
        //    35: pop            
        //    36: aload_0         /* exception */
        //    37: areturn        
        //    38: astore          newException
        //    40: aload_1         /* continuation */
        //    41: invokestatic    kotlinx/coroutines/internal/StackTraceRecoveryKt.createStackTrace:(Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;)Ljava/util/ArrayDeque;
        //    44: astore          stacktrace
        //    46: aload           stacktrace
        //    48: invokevirtual   java/util/ArrayDeque.isEmpty:()Z
        //    51: ifeq            56
        //    54: aload_0         /* exception */
        //    55: areturn        
        //    56: aload_2         /* cause */
        //    57: aload_0         /* exception */
        //    58: if_acmpeq       67
        //    61: aload_3         /* recoveredStacktrace */
        //    62: aload           stacktrace
        //    64: invokestatic    kotlinx/coroutines/internal/StackTraceRecoveryKt.mergeRecoveredTraces:([Ljava/lang/StackTraceElement;Ljava/util/ArrayDeque;)V
        //    67: aload_2         /* cause */
        //    68: aload           newException
        //    70: aload           stacktrace
        //    72: invokestatic    kotlinx/coroutines/internal/StackTraceRecoveryKt.createFinalException:(Ljava/lang/Throwable;Ljava/lang/Throwable;Ljava/util/ArrayDeque;)Ljava/lang/Throwable;
        //    75: areturn        
        //    Signature:
        //  <E:Ljava/lang/Throwable;>(TE;Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;)TE;
        //    StackMapTable: 00 04 FF 00 23 00 05 07 00 5A 07 00 89 07 00 5A 07 00 71 07 00 8F 00 01 07 00 5A 42 07 00 5A FF 00 11 00 06 07 00 5A 07 00 89 07 00 5A 07 00 71 07 00 5A 07 00 9B 00 00 0A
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
    
    private static final <E extends Throwable> E createFinalException(final E cause, final E result, final ArrayDeque<StackTraceElement> resultStackTrace) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "Coroutine boundary"
        //     3: invokestatic    kotlinx/coroutines/internal/StackTraceRecoveryKt.artificialFrame:(Ljava/lang/String;)Ljava/lang/StackTraceElement;
        //     6: invokevirtual   java/util/ArrayDeque.addFirst:(Ljava/lang/Object;)V
        //     9: aload_0         /* cause */
        //    10: invokevirtual   java/lang/Throwable.getStackTrace:()[Ljava/lang/StackTraceElement;
        //    13: astore_3        /* causeTrace */
        //    14: aload_3         /* causeTrace */
        //    15: dup            
        //    16: ldc             "causeTrace"
        //    18: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    21: getstatic       kotlinx/coroutines/internal/StackTraceRecoveryKt.baseContinuationImplClassName:Ljava/lang/String;
        //    24: dup            
        //    25: ldc             "baseContinuationImplClassName"
        //    27: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    30: invokestatic    kotlinx/coroutines/internal/StackTraceRecoveryKt.frameIndex:([Ljava/lang/StackTraceElement;Ljava/lang/String;)I
        //    33: istore          size
        //    35: iload           size
        //    37: iconst_m1      
        //    38: if_icmpne       96
        //    41: aload_1         /* result */
        //    42: aload_2         /* resultStackTrace */
        //    43: checkcast       Ljava/util/Collection;
        //    46: astore          5
        //    48: astore          9
        //    50: iconst_0       
        //    51: istore          $i$f$toTypedArray
        //    53: aload           $this$toTypedArray$iv
        //    55: astore          thisCollection$iv
        //    57: aload           thisCollection$iv
        //    59: iconst_0       
        //    60: anewarray       Ljava/lang/StackTraceElement;
        //    63: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //    68: dup            
        //    69: ifnonnull       82
        //    72: new             Lkotlin/TypeCastException;
        //    75: dup            
        //    76: ldc             "null cannot be cast to non-null type kotlin.Array<T>"
        //    78: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //    81: athrow         
        //    82: astore          10
        //    84: aload           9
        //    86: aload           10
        //    88: checkcast       [Ljava/lang/StackTraceElement;
        //    91: invokevirtual   java/lang/Throwable.setStackTrace:([Ljava/lang/StackTraceElement;)V
        //    94: aload_1         /* result */
        //    95: areturn        
        //    96: aload_2         /* resultStackTrace */
        //    97: invokevirtual   java/util/ArrayDeque.size:()I
        //   100: iload           size
        //   102: iadd           
        //   103: anewarray       Ljava/lang/StackTraceElement;
        //   106: astore          mergedStackTrace
        //   108: iconst_0       
        //   109: istore          6
        //   111: iload           size
        //   113: istore          7
        //   115: iload           6
        //   117: iload           7
        //   119: if_icmpge       137
        //   122: aload           mergedStackTrace
        //   124: iload           i
        //   126: aload_3         /* causeTrace */
        //   127: iload           i
        //   129: aaload         
        //   130: aastore        
        //   131: iinc            i, 1
        //   134: goto            115
        //   137: iconst_0       
        //   138: istore          6
        //   140: aload_2         /* resultStackTrace */
        //   141: checkcast       Ljava/lang/Iterable;
        //   144: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   149: astore          8
        //   151: aload           8
        //   153: invokeinterface java/util/Iterator.hasNext:()Z
        //   158: ifeq            189
        //   161: aload           8
        //   163: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   168: checkcast       Ljava/lang/StackTraceElement;
        //   171: astore          element
        //   173: aload           mergedStackTrace
        //   175: iload           size
        //   177: iload           index
        //   179: iadd           
        //   180: aload           element
        //   182: aastore        
        //   183: iinc            index, 1
        //   186: goto            151
        //   189: aload_1         /* result */
        //   190: aload           mergedStackTrace
        //   192: invokevirtual   java/lang/Throwable.setStackTrace:([Ljava/lang/StackTraceElement;)V
        //   195: aload_1         /* result */
        //   196: areturn        
        //    Signature:
        //  <E:Ljava/lang/Throwable;>(TE;TE;Ljava/util/ArrayDeque<Ljava/lang/StackTraceElement;>;)TE;
        //    StackMapTable: 00 06 FF 00 52 00 0A 07 00 5A 07 00 5A 07 00 9B 07 00 71 01 07 00 AC 01 07 00 AC 00 07 00 5A 00 01 07 00 BA FF 00 0D 00 05 07 00 5A 07 00 5A 07 00 9B 07 00 71 01 00 00 FE 00 12 07 00 71 01 01 15 FF 00 0D 00 09 07 00 5A 07 00 5A 07 00 9B 07 00 71 01 07 00 71 01 00 07 00 C5 00 00 25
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
    
    private static final <E extends Throwable> Pair<E, StackTraceElement[]> causeAndStacktrace(@NotNull final E $this$causeAndStacktrace) {
        final Throwable cause = $this$causeAndStacktrace.getCause();
        if (cause != null && Intrinsics.areEqual(cause.getClass(), $this$causeAndStacktrace.getClass())) {
            final StackTraceElement[] stackTrace;
            final StackTraceElement[] currentTrace = stackTrace = $this$causeAndStacktrace.getStackTrace();
            Intrinsics.checkExpressionValueIsNotNull(stackTrace, "currentTrace");
            final Object[] $this$any$iv = stackTrace;
            final int $i$f$any = 0;
            for (final StackTraceElement it : $this$any$iv) {
                final Object element$iv = it;
                final int n = 0;
                final StackTraceElement stackTraceElement = it;
                Intrinsics.checkExpressionValueIsNotNull(stackTraceElement, "it");
                if (isArtificial(stackTraceElement)) {
                    final boolean b = true;
                    return b ? TuplesKt.to(cause, currentTrace) : TuplesKt.to($this$causeAndStacktrace, new StackTraceElement[0]);
                }
            }
            final boolean b = false;
            return b ? TuplesKt.to(cause, currentTrace) : TuplesKt.to($this$causeAndStacktrace, new StackTraceElement[0]);
        }
        return TuplesKt.to($this$causeAndStacktrace, new StackTraceElement[0]);
    }
    
    private static final void mergeRecoveredTraces(final StackTraceElement[] recoveredStacktrace, final ArrayDeque<StackTraceElement> result) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_3        /* $this$indexOfFirst$iv */
        //     2: iconst_0       
        //     3: istore          $i$f$indexOfFirst
        //     5: iconst_0       
        //     6: istore          5
        //     8: aload_3         /* $this$indexOfFirst$iv */
        //     9: arraylength    
        //    10: istore          6
        //    12: iload           5
        //    14: iload           6
        //    16: if_icmpge       47
        //    19: aload_3         /* $this$indexOfFirst$iv */
        //    20: iload           index$iv
        //    22: aaload         
        //    23: astore          it
        //    25: iconst_0       
        //    26: istore          $i$a$-indexOfFirst-StackTraceRecoveryKt$mergeRecoveredTraces$startIndex$1
        //    28: aload           it
        //    30: invokestatic    kotlinx/coroutines/internal/StackTraceRecoveryKt.isArtificial:(Ljava/lang/StackTraceElement;)Z
        //    33: ifeq            41
        //    36: iload           index$iv
        //    38: goto            48
        //    41: iinc            index$iv, 1
        //    44: goto            12
        //    47: iconst_m1      
        //    48: iconst_1       
        //    49: iadd           
        //    50: istore_2        /* startIndex */
        //    51: aload_0         /* recoveredStacktrace */
        //    52: arraylength    
        //    53: iconst_1       
        //    54: isub           
        //    55: istore_3        /* lastFrameIndex */
        //    56: iload_3         /* lastFrameIndex */
        //    57: istore          4
        //    59: iload_2         /* startIndex */
        //    60: istore          5
        //    62: iload           4
        //    64: iload           5
        //    66: if_icmplt       122
        //    69: aload_0         /* recoveredStacktrace */
        //    70: iload           i
        //    72: aaload         
        //    73: astore          element
        //    75: aload           element
        //    77: aload_1         /* result */
        //    78: invokevirtual   java/util/ArrayDeque.getLast:()Ljava/lang/Object;
        //    81: dup            
        //    82: ldc             "result.last"
        //    84: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    87: checkcast       Ljava/lang/StackTraceElement;
        //    90: invokestatic    kotlinx/coroutines/internal/StackTraceRecoveryKt.elementWiseEquals:(Ljava/lang/StackTraceElement;Ljava/lang/StackTraceElement;)Z
        //    93: ifeq            101
        //    96: aload_1         /* result */
        //    97: invokevirtual   java/util/ArrayDeque.removeLast:()Ljava/lang/Object;
        //   100: pop            
        //   101: aload_1         /* result */
        //   102: aload_0         /* recoveredStacktrace */
        //   103: iload           i
        //   105: aaload         
        //   106: invokevirtual   java/util/ArrayDeque.addFirst:(Ljava/lang/Object;)V
        //   109: iload           i
        //   111: iload           5
        //   113: if_icmpeq       122
        //   116: iinc            i, -1
        //   119: goto            69
        //   122: return         
        //    Signature:
        //  ([Ljava/lang/StackTraceElement;Ljava/util/ArrayDeque<Ljava/lang/StackTraceElement;>;)V
        //    StackMapTable: 00 07 FF 00 0C 00 07 07 00 71 07 00 9B 00 07 00 71 01 01 01 00 00 FD 00 1C 07 00 73 01 F9 00 05 40 01 FF 00 14 00 06 07 00 71 07 00 9B 01 01 01 01 00 00 FC 00 1F 07 00 73 FA 00 14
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
    public static final Object recoverAndThrow(@NotNull final Throwable exception, @NotNull final Continuation<?> $completion) {
        final int $i$f$recoverAndThrow = 0;
        if (!DebugKt.getRECOVER_STACK_TRACES()) {
            throw exception;
        }
        final Continuation it = $completion;
        final int n = 0;
        if (!(it instanceof CoroutineStackFrame)) {
            throw exception;
        }
        throw recoverFromStackFrame(exception, (CoroutineStackFrame)it);
    }
    
    @Nullable
    private static final Object recoverAndThrow$$forInline(@NotNull final Throwable exception, @NotNull final Continuation continuation) {
        final int $i$f$recoverAndThrow = 0;
        if (!DebugKt.getRECOVER_STACK_TRACES()) {
            throw exception;
        }
        InlineMarker.mark(0);
        final Continuation it = continuation;
        final int n = 0;
        if (!(it instanceof CoroutineStackFrame)) {
            throw exception;
        }
        throw recoverFromStackFrame(exception, (CoroutineStackFrame)it);
    }
    
    @NotNull
    public static final <E extends Throwable> E unwrap(@NotNull final E exception) {
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        if (!DebugKt.getRECOVER_STACK_TRACES()) {
            return exception;
        }
        final Throwable cause = exception.getCause();
        if (cause == null || (Intrinsics.areEqual(cause.getClass(), exception.getClass()) ^ true)) {
            return exception;
        }
        final StackTraceElement[] stackTrace = exception.getStackTrace();
        Intrinsics.checkExpressionValueIsNotNull(stackTrace, "exception.stackTrace");
        final Object[] $this$any$iv = stackTrace;
        final int $i$f$any = 0;
        final Object[] array = $this$any$iv;
        final int length = array.length;
        int i = 0;
        while (true) {
            while (i < length) {
                final StackTraceElement it;
                final Object element$iv = it = (StackTraceElement)array[i];
                final int n = 0;
                final StackTraceElement stackTraceElement = it;
                Intrinsics.checkExpressionValueIsNotNull(stackTraceElement, "it");
                if (isArtificial(stackTraceElement)) {
                    final boolean b = true;
                    if (b) {
                        return (E)cause;
                    }
                    return exception;
                }
                else {
                    ++i;
                }
            }
            final boolean b = false;
            continue;
        }
    }
    
    private static final ArrayDeque<StackTraceElement> createStackTrace(final CoroutineStackFrame continuation) {
        final ArrayDeque stack = new ArrayDeque();
        final StackTraceElement stackTraceElement = continuation.getStackTraceElement();
        if (stackTraceElement != null) {
            final StackTraceElement it = stackTraceElement;
            final int n = 0;
            stack.add(it);
        }
        CoroutineStackFrame last = continuation;
        while (true) {
            CoroutineStackFrame coroutineStackFrame2;
            CoroutineStackFrame coroutineStackFrame;
            if (!((coroutineStackFrame = (coroutineStackFrame2 = last)) instanceof CoroutineStackFrame)) {
                coroutineStackFrame2 = (coroutineStackFrame = null);
            }
            if (coroutineStackFrame == null) {
                break;
            }
            final CoroutineStackFrame callerFrame = coroutineStackFrame2.getCallerFrame();
            if (callerFrame == null) {
                break;
            }
            last = callerFrame;
            final StackTraceElement stackTraceElement2 = last.getStackTraceElement();
            if (stackTraceElement2 == null) {
                continue;
            }
            final StackTraceElement it2 = stackTraceElement2;
            final int n2 = 0;
            stack.add(it2);
        }
        return stack;
    }
    
    @InternalCoroutinesApi
    @NotNull
    public static final StackTraceElement artificialFrame(@NotNull final String message) {
        Intrinsics.checkParameterIsNotNull(message, "message");
        return new StackTraceElement("\b\b\b(" + message, "\b", "\b", -1);
    }
    
    public static final boolean isArtificial(@NotNull final StackTraceElement $this$isArtificial) {
        Intrinsics.checkParameterIsNotNull($this$isArtificial, "$this$isArtificial");
        final String className = $this$isArtificial.getClassName();
        Intrinsics.checkExpressionValueIsNotNull(className, "className");
        return StringsKt__StringsJVMKt.startsWith$default(className, "\b\b\b", false, 2, null);
    }
    
    private static final int frameIndex(@NotNull final StackTraceElement[] $this$frameIndex, final String methodName) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_2        /* $this$indexOfFirst$iv */
        //     2: iconst_0       
        //     3: istore_3        /* $i$f$indexOfFirst */
        //     4: iconst_0       
        //     5: istore          4
        //     7: aload_2         /* $this$indexOfFirst$iv */
        //     8: arraylength    
        //     9: istore          5
        //    11: iload           4
        //    13: iload           5
        //    15: if_icmpge       50
        //    18: aload_2         /* $this$indexOfFirst$iv */
        //    19: iload           index$iv
        //    21: aaload         
        //    22: astore          it
        //    24: iconst_0       
        //    25: istore          $i$a$-indexOfFirst-StackTraceRecoveryKt$frameIndex$1
        //    27: aload_1         /* methodName */
        //    28: aload           it
        //    30: invokevirtual   java/lang/StackTraceElement.getClassName:()Ljava/lang/String;
        //    33: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //    36: ifeq            44
        //    39: iload           index$iv
        //    41: goto            51
        //    44: iinc            index$iv, 1
        //    47: goto            11
        //    50: iconst_m1      
        //    51: ireturn        
        //    StackMapTable: 00 04 FF 00 0B 00 06 07 00 71 07 01 4C 07 00 71 01 01 01 00 00 FD 00 20 07 00 73 01 F9 00 05 40 01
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
    
    private static final boolean elementWiseEquals(@NotNull final StackTraceElement $this$elementWiseEquals, final StackTraceElement e) {
        return $this$elementWiseEquals.getLineNumber() == e.getLineNumber() && Intrinsics.areEqual($this$elementWiseEquals.getMethodName(), e.getMethodName()) && Intrinsics.areEqual($this$elementWiseEquals.getFileName(), e.getFileName()) && Intrinsics.areEqual($this$elementWiseEquals.getClassName(), e.getClassName());
    }
    
    static {
        Object o;
        try {
            final Result.Companion companion = Result.Companion;
            final int n = 0;
            final Class<?> forName = Class.forName("kotlin.coroutines.jvm.internal.BaseContinuationImpl");
            Intrinsics.checkExpressionValueIsNotNull(forName, "Class.forName(baseContinuationImplClass)");
            o = Result.constructor-impl(forName.getCanonicalName());
        }
        catch (final Throwable exception) {
            final Result.Companion companion2 = Result.Companion;
            o = Result.constructor-impl(ResultKt.createFailure(exception));
        }
        final Object $this = o;
        final Throwable exceptionOrNull-impl = Result.exceptionOrNull-impl($this);
        Object o2;
        if (exceptionOrNull-impl == null) {
            o2 = $this;
        }
        else {
            final Throwable it = exceptionOrNull-impl;
            final int n2 = 0;
            o2 = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        baseContinuationImplClassName = (String)o2;
        Object o3;
        try {
            final Result.Companion companion3 = Result.Companion;
            final int n3 = 0;
            final Class<?> forName2 = Class.forName("kotlinx.coroutines.internal.StackTraceRecoveryKt");
            Intrinsics.checkExpressionValueIsNotNull(forName2, "Class.forName(stackTraceRecoveryClass)");
            o3 = Result.constructor-impl(forName2.getCanonicalName());
        }
        catch (final Throwable exception2) {
            final Result.Companion companion4 = Result.Companion;
            o3 = Result.constructor-impl(ResultKt.createFailure(exception2));
        }
        final Object $this2 = o3;
        final Throwable exceptionOrNull-impl2 = Result.exceptionOrNull-impl($this2);
        Object o4;
        if (exceptionOrNull-impl2 == null) {
            o4 = $this2;
        }
        else {
            final Throwable it = exceptionOrNull-impl2;
            final int n4 = 0;
            o4 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        stackTraceRecoveryClassName = (String)o4;
    }
}
