// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.future;

import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.JobKt;
import java.util.concurrent.ExecutionException;
import kotlinx.coroutines.CompletableDeferredKt;
import java.util.concurrent.Future;
import java.util.concurrent.CompletionStage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.Deferred;
import kotlin.coroutines.EmptyCoroutineContext;
import java.util.function.BiConsumer;
import kotlinx.coroutines.CoroutineContextKt;
import kotlin.jvm.internal.Intrinsics;
import java.util.concurrent.CompletableFuture;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;
import kotlinx.coroutines.CoroutineScope;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000D\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001c\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003\u001a\u0010\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00040\u0001*\u00020\u0005\u001a\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0003\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0007\u001a!\u0010\b\u001a\u0002H\u0002\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0007H\u0086@\u00f8\u0001\u0000¢\u0006\u0002\u0010\t\u001a[\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2'\u0010\u0010\u001a#\b\u0001\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0011¢\u0006\u0002\b\u0014\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0015\u001a\u0018\u0010\u0016\u001a\u00020\u0004*\u00020\u00052\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u0001H\u0002\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0017" }, d2 = { "asCompletableFuture", "Ljava/util/concurrent/CompletableFuture;", "T", "Lkotlinx/coroutines/Deferred;", "", "Lkotlinx/coroutines/Job;", "asDeferred", "Ljava/util/concurrent/CompletionStage;", "await", "(Ljava/util/concurrent/CompletionStage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "future", "Lkotlinx/coroutines/CoroutineScope;", "context", "Lkotlin/coroutines/CoroutineContext;", "start", "Lkotlinx/coroutines/CoroutineStart;", "block", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function2;)Ljava/util/concurrent/CompletableFuture;", "setupCancellation", "kotlinx-coroutines-jdk8" })
public final class FutureKt
{
    @NotNull
    public static final <T> CompletableFuture<T> future(@NotNull final CoroutineScope $this$future, @NotNull final CoroutineContext context, @NotNull final CoroutineStart start, @NotNull final Function2<? super CoroutineScope, ? super Continuation<? super T>, ?> block) {
        Intrinsics.checkParameterIsNotNull($this$future, "$this$future");
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(start, "start");
        Intrinsics.checkParameterIsNotNull(block, "block");
        if (start.isLazy()) {
            final int n = 0;
            throw new IllegalArgumentException((start + " start is not supported").toString());
        }
        final CoroutineContext newContext = CoroutineContextKt.newCoroutineContext($this$future, context);
        final CompletableFuture future = new CompletableFuture();
        final CompletableFutureCoroutine coroutine = new CompletableFutureCoroutine(newContext, future);
        future.whenComplete((BiConsumer)coroutine);
        coroutine.start(start, coroutine, block);
        return future;
    }
    
    @NotNull
    public static final <T> CompletableFuture<T> asCompletableFuture(@NotNull final Deferred<? extends T> $this$asCompletableFuture) {
        Intrinsics.checkParameterIsNotNull($this$asCompletableFuture, "$this$asCompletableFuture");
        final CompletableFuture future = new CompletableFuture();
        setupCancellation($this$asCompletableFuture, future);
        $this$asCompletableFuture.invokeOnCompletion((Function1<? super Throwable, Unit>)new FutureKt$asCompletableFuture.FutureKt$asCompletableFuture$1((Deferred)$this$asCompletableFuture, future));
        return future;
    }
    
    @NotNull
    public static final CompletableFuture<Unit> asCompletableFuture(@NotNull final Job $this$asCompletableFuture) {
        Intrinsics.checkParameterIsNotNull($this$asCompletableFuture, "$this$asCompletableFuture");
        final CompletableFuture future = new CompletableFuture();
        setupCancellation($this$asCompletableFuture, future);
        $this$asCompletableFuture.invokeOnCompletion((Function1<? super Throwable, Unit>)new FutureKt$asCompletableFuture.FutureKt$asCompletableFuture$2(future));
        return future;
    }
    
    private static final void setupCancellation(@NotNull final Job $this$setupCancellation, final CompletableFuture<?> future) {
        future.whenComplete((BiConsumer<?, ? super Throwable>)new FutureKt$setupCancellation.FutureKt$setupCancellation$1($this$setupCancellation));
    }
    
    @NotNull
    public static final <T> Deferred<T> asDeferred(@NotNull final CompletionStage<T> $this$asDeferred) {
        Intrinsics.checkParameterIsNotNull($this$asDeferred, "$this$asDeferred");
        if ($this$asDeferred instanceof Future && ((Future<Object>)$this$asDeferred).isDone()) {
            CompletableDeferred<Object> completableDeferred;
            try {
                completableDeferred = CompletableDeferredKt.CompletableDeferred(((Future<Object>)$this$asDeferred).get());
            }
            catch (final Throwable e) {
                Throwable t;
                if (!((t = e) instanceof ExecutionException)) {
                    t = null;
                }
                final ExecutionException ex = (ExecutionException)t;
                Throwable cause;
                if (ex == null || (cause = ex.getCause()) == null) {
                    cause = e;
                }
                final Throwable original = cause;
                final CompletableDeferred it = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
                final int n = 0;
                it.completeExceptionally(original);
                completableDeferred = it;
            }
            return (Deferred<T>)completableDeferred;
        }
        final CompletableDeferred result = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        $this$asDeferred.whenComplete((BiConsumer<? super Object, ? super Throwable>)new FutureKt$asDeferred.FutureKt$asDeferred$2(result));
        if ($this$asDeferred instanceof Future) {
            JobKt.cancelFutureOnCompletion(result, (Future<?>)$this$asDeferred);
        }
        return result;
    }
    
    @Nullable
    public static final <T> Object await(@NotNull final CompletionStage<T> $this$await, @NotNull final Continuation<? super T> $completion) {
        if ($this$await instanceof Future && ((Future)$this$await).isDone()) {
            try {
                return ((Future)$this$await).get();
            }
            catch (final ExecutionException e) {
                Throwable cause;
                if ((cause = e.getCause()) == null) {
                    cause = e;
                }
                throw cause;
            }
        }
        final int $i$f$suspendCancellableCoroutine = 0;
        final Continuation uCont$iv = $completion;
        final int n = 0;
        final CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted((Continuation<? super T>)uCont$iv), 1);
        final CancellableContinuation cont = cancellable$iv;
        final int n2 = 0;
        final ContinuationConsumer consumer = new ContinuationConsumer(cont);
        $this$await.whenComplete(consumer);
        cont.invokeOnCancellation(new Function1<Throwable, Unit>(consumer, $this$await) {
            public final void invoke(@Nullable final Throwable it) {
                CompletionStage $this_await$inlined;
                if (!(($this_await$inlined = this.$this_await$inlined) instanceof CompletableFuture)) {
                    $this_await$inlined = null;
                }
                final CompletableFuture completableFuture = (CompletableFuture)$this_await$inlined;
                if (completableFuture != null) {
                    completableFuture.cancel(false);
                }
                this.$consumer.cont = null;
            }
        });
        final Object result = cancellable$iv.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended($completion);
        }
        return result;
    }
}
