// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines;

import java.util.concurrent.Future;
import kotlin.coroutines.Continuation;
import java.util.concurrent.CancellationException;
import kotlin.jvm.JvmName;
import kotlin.DeprecationLevel;
import kotlin.Deprecated;
import org.jetbrains.annotations.Nullable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import kotlin.coroutines.CoroutineContext;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 4, d1 = { "kotlinx/coroutines/JobKt__FutureKt", "kotlinx/coroutines/JobKt__JobKt" })
public final class JobKt
{
    public static final boolean isActive(@NotNull final CoroutineContext $this$isActive) {
        return JobKt__JobKt.isActive($this$isActive);
    }
    
    @InternalCoroutinesApi
    @NotNull
    public static final DisposableHandle DisposableHandle(@NotNull final Function0<Unit> block) {
        return JobKt__JobKt.DisposableHandle(block);
    }
    
    @NotNull
    public static final CompletableJob Job(@Nullable final Job parent) {
        return JobKt__JobKt.Job(parent);
    }
    
    public static final void cancel(@NotNull final CoroutineContext $this$cancel, @Nullable final CancellationException cause) {
        JobKt__JobKt.cancel($this$cancel, cause);
    }
    
    public static final void cancel(@NotNull final Job $this$cancel, @NotNull final String message, @Nullable final Throwable cause) {
        JobKt__JobKt.cancel($this$cancel, message, cause);
    }
    
    @Nullable
    public static final Object cancelAndJoin(@NotNull final Job $this$cancelAndJoin, @NotNull final Continuation<? super Unit> $completion) {
        return JobKt__JobKt.cancelAndJoin($this$cancelAndJoin, $completion);
    }
    
    public static final void cancelChildren(@NotNull final CoroutineContext $this$cancelChildren, @Nullable final CancellationException cause) {
        JobKt__JobKt.cancelChildren($this$cancelChildren, cause);
    }
    
    public static final void cancelChildren(@NotNull final Job $this$cancelChildren, @Nullable final CancellationException cause) {
        JobKt__JobKt.cancelChildren($this$cancelChildren, cause);
    }
    
    public static final void cancelFutureOnCancellation(@NotNull final CancellableContinuation<?> $this$cancelFutureOnCancellation, @NotNull final Future<?> future) {
        JobKt__FutureKt.cancelFutureOnCancellation($this$cancelFutureOnCancellation, future);
    }
    
    @InternalCoroutinesApi
    @NotNull
    public static final DisposableHandle cancelFutureOnCompletion(@NotNull final Job $this$cancelFutureOnCompletion, @NotNull final Future<?> future) {
        return JobKt__FutureKt.cancelFutureOnCompletion($this$cancelFutureOnCompletion, future);
    }
    
    @NotNull
    public static final DisposableHandle disposeOnCompletion(@NotNull final Job $this$disposeOnCompletion, @NotNull final DisposableHandle handle) {
        return JobKt__JobKt.disposeOnCompletion($this$disposeOnCompletion, handle);
    }
    
    public static final void ensureActive(@NotNull final CoroutineContext $this$ensureActive) {
        JobKt__JobKt.ensureActive($this$ensureActive);
    }
    
    public static final void ensureActive(@NotNull final Job $this$ensureActive) {
        JobKt__JobKt.ensureActive($this$ensureActive);
    }
}
