// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines;

import kotlin.jvm.JvmName;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0007¢\u0006\u0002\b\u0003\u001a\u0011\u0010\u0000\u001a\u00020\u0004*\u00020\u0005H\u0007¢\u0006\u0002\b\u0003\u001a\n\u0010\u0006\u001a\u00020\u0002*\u00020\u0001¨\u0006\u0007" }, d2 = { "asCoroutineDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "Ljava/util/concurrent/Executor;", "from", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "Ljava/util/concurrent/ExecutorService;", "asExecutor", "kotlinx-coroutines-core" })
public final class ExecutorsKt
{
    @JvmName(name = "from")
    @NotNull
    public static final ExecutorCoroutineDispatcher from(@NotNull final ExecutorService $this$asCoroutineDispatcher) {
        Intrinsics.checkParameterIsNotNull($this$asCoroutineDispatcher, "$this$asCoroutineDispatcher");
        return new ExecutorCoroutineDispatcherImpl($this$asCoroutineDispatcher);
    }
    
    @JvmName(name = "from")
    @NotNull
    public static final CoroutineDispatcher from(@NotNull final Executor $this$asCoroutineDispatcher) {
        Intrinsics.checkParameterIsNotNull($this$asCoroutineDispatcher, "$this$asCoroutineDispatcher");
        Executor executor = $this$asCoroutineDispatcher;
        if (!($this$asCoroutineDispatcher instanceof DispatcherExecutor)) {
            executor = null;
        }
        final DispatcherExecutor dispatcherExecutor = (DispatcherExecutor)executor;
        CoroutineDispatcher dispatcher;
        if (dispatcherExecutor == null || (dispatcher = dispatcherExecutor.dispatcher) == null) {
            dispatcher = new ExecutorCoroutineDispatcherImpl($this$asCoroutineDispatcher);
        }
        return dispatcher;
    }
    
    @NotNull
    public static final Executor asExecutor(@NotNull final CoroutineDispatcher $this$asExecutor) {
        Intrinsics.checkParameterIsNotNull($this$asExecutor, "$this$asExecutor");
        CoroutineDispatcher coroutineDispatcher = $this$asExecutor;
        if (!($this$asExecutor instanceof ExecutorCoroutineDispatcher)) {
            coroutineDispatcher = null;
        }
        final ExecutorCoroutineDispatcher executorCoroutineDispatcher = (ExecutorCoroutineDispatcher)coroutineDispatcher;
        Executor executor;
        if (executorCoroutineDispatcher == null || (executor = executorCoroutineDispatcher.getExecutor()) == null) {
            executor = new DispatcherExecutor($this$asExecutor);
        }
        return executor;
    }
}
