// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines;

import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import kotlin.ReplaceWith;
import kotlin.Deprecated;
import kotlin.jvm.internal.InlineMarker;
import org.jetbrains.annotations.Nullable;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000*\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a3\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012\u001a\b\u0004\u0010\u0002\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0087H\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0006\u001a=\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012\b\b\u0002\u0010\u0007\u001a\u00020\b2\u001a\b\u0004\u0010\u0002\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0087H\u00f8\u0001\u0000¢\u0006\u0002\u0010\t\u001a3\u0010\n\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012\u001a\b\u0004\u0010\u0002\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0086H\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0006\u001a\u0018\u0010\u000b\u001a\u00020\u0005*\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\f\u001a\u00020\rH\u0007\u001a\u0018\u0010\u000e\u001a\u00020\u0005*\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u000f\u001a\u00020\u0010H\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011" }, d2 = { "suspendAtomicCancellableCoroutine", "T", "block", "Lkotlin/Function1;", "Lkotlinx/coroutines/CancellableContinuation;", "", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "holdCancellability", "", "(ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "suspendCancellableCoroutine", "disposeOnCancellation", "handle", "Lkotlinx/coroutines/DisposableHandle;", "removeOnCancellation", "node", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "kotlinx-coroutines-core" })
public final class CancellableContinuationKt
{
    @Nullable
    public static final <T> Object suspendCancellableCoroutine(@NotNull final Function1<? super CancellableContinuation<? super T>, Unit> block, @NotNull final Continuation<? super T> $completion) {
        final int $i$f$suspendCancellableCoroutine = 0;
        final Continuation uCont = $completion;
        final int n = 0;
        final CancellableContinuationImpl cancellable = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted((Continuation<? super T>)uCont), 1);
        block.invoke(cancellable);
        final Object result = cancellable.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended($completion);
        }
        return result;
    }
    
    @Nullable
    private static final Object suspendCancellableCoroutine$$forInline(@NotNull final Function1 block, @NotNull final Continuation frame) {
        final int $i$f$suspendCancellableCoroutine = 0;
        InlineMarker.mark(0);
        final Continuation uCont = frame;
        final int n = 0;
        final CancellableContinuationImpl cancellable = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted((Continuation<? super T>)uCont), 1);
        block.invoke(cancellable);
        final Object result = cancellable.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(frame);
        }
        InlineMarker.mark(1);
        return result;
    }
    
    @InternalCoroutinesApi
    @Nullable
    public static final <T> Object suspendAtomicCancellableCoroutine(@NotNull final Function1<? super CancellableContinuation<? super T>, Unit> block, @NotNull final Continuation<? super T> $completion) {
        final int $i$f$suspendAtomicCancellableCoroutine = 0;
        final Continuation uCont = $completion;
        final int n = 0;
        final CancellableContinuationImpl cancellable = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted((Continuation<? super T>)uCont), 0);
        block.invoke(cancellable);
        final Object result = cancellable.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended($completion);
        }
        return result;
    }
    
    @InternalCoroutinesApi
    @Nullable
    private static final Object suspendAtomicCancellableCoroutine$$forInline(@NotNull final Function1 block, @NotNull final Continuation frame) {
        final int $i$f$suspendAtomicCancellableCoroutine = 0;
        InlineMarker.mark(0);
        final Continuation uCont = frame;
        final int n = 0;
        final CancellableContinuationImpl cancellable = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted((Continuation<? super T>)uCont), 0);
        block.invoke(cancellable);
        final Object result = cancellable.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(frame);
        }
        InlineMarker.mark(1);
        return result;
    }
    
    @Deprecated(message = "holdCancellability parameter is deprecated and is no longer used", replaceWith = @ReplaceWith(imports = {}, expression = "suspendAtomicCancellableCoroutine(block)"))
    @InternalCoroutinesApi
    @Nullable
    @java.lang.Deprecated
    public static final <T> Object suspendAtomicCancellableCoroutine(final boolean holdCancellability, @NotNull final Function1<? super CancellableContinuation<? super T>, Unit> block, @NotNull final Continuation<? super T> $completion) {
        final int $i$f$suspendAtomicCancellableCoroutine = 0;
        final int $i$f$suspendAtomicCancellableCoroutine2 = 0;
        final Continuation uCont$iv = $completion;
        final int n = 0;
        final CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted((Continuation<? super T>)uCont$iv), 0);
        block.invoke(cancellable$iv);
        final Object result = cancellable$iv.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended($completion);
        }
        return result;
    }
    
    @Deprecated(message = "holdCancellability parameter is deprecated and is no longer used", replaceWith = @ReplaceWith(imports = {}, expression = "suspendAtomicCancellableCoroutine(block)"))
    @InternalCoroutinesApi
    @Nullable
    @java.lang.Deprecated
    private static final Object suspendAtomicCancellableCoroutine$$forInline(final boolean holdCancellability, @NotNull final Function1 block, @NotNull final Continuation frame) {
        final int $i$f$suspendAtomicCancellableCoroutine = 0;
        final int $i$f$suspendAtomicCancellableCoroutine2 = 0;
        InlineMarker.mark(0);
        final Continuation uCont$iv = frame;
        final int n = 0;
        final CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted((Continuation<? super T>)uCont$iv), 0);
        block.invoke(cancellable$iv);
        final Object result = cancellable$iv.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(frame);
        }
        InlineMarker.mark(1);
        return result;
    }
    
    public static final void removeOnCancellation(@NotNull final CancellableContinuation<?> $this$removeOnCancellation, @NotNull final LockFreeLinkedListNode node) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "$this$removeOnCancellation"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* node */
        //     7: ldc             "node"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* $this$removeOnCancellation */
        //    13: new             Lkotlinx/coroutines/RemoveOnCancel;
        //    16: dup            
        //    17: aload_1         /* node */
        //    18: invokespecial   kotlinx/coroutines/RemoveOnCancel.<init>:(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)V
        //    21: checkcast       Lkotlinx/coroutines/CancelHandlerBase;
        //    24: astore_2       
        //    25: astore          4
        //    27: iconst_0       
        //    28: istore_3        /* $i$f$getAsHandler */
        //    29: aload_2         /* $this$asHandler$iv */
        //    30: checkcast       Lkotlin/jvm/functions/Function1;
        //    33: astore          5
        //    35: aload           4
        //    37: aload           5
        //    39: invokeinterface kotlinx/coroutines/CancellableContinuation.invokeOnCancellation:(Lkotlin/jvm/functions/Function1;)V
        //    44: return         
        //    Signature:
        //  (Lkotlinx/coroutines/CancellableContinuation<*>;Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)V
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
    
    @InternalCoroutinesApi
    public static final void disposeOnCancellation(@NotNull final CancellableContinuation<?> $this$disposeOnCancellation, @NotNull final DisposableHandle handle) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "$this$disposeOnCancellation"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* handle */
        //     7: ldc             "handle"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* $this$disposeOnCancellation */
        //    13: new             Lkotlinx/coroutines/DisposeOnCancel;
        //    16: dup            
        //    17: aload_1         /* handle */
        //    18: invokespecial   kotlinx/coroutines/DisposeOnCancel.<init>:(Lkotlinx/coroutines/DisposableHandle;)V
        //    21: checkcast       Lkotlinx/coroutines/CancelHandlerBase;
        //    24: astore_2       
        //    25: astore          4
        //    27: iconst_0       
        //    28: istore_3        /* $i$f$getAsHandler */
        //    29: aload_2         /* $this$asHandler$iv */
        //    30: checkcast       Lkotlin/jvm/functions/Function1;
        //    33: astore          5
        //    35: aload           4
        //    37: aload           5
        //    39: invokeinterface kotlinx/coroutines/CancellableContinuation.invokeOnCancellation:(Lkotlin/jvm/functions/Function1;)V
        //    44: return         
        //    Signature:
        //  (Lkotlinx/coroutines/CancellableContinuation<*>;Lkotlinx/coroutines/DisposableHandle;)V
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
