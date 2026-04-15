// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.RejectedExecutionException;
import kotlin.coroutines.CoroutineContext;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import java.lang.reflect.Method;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.functions.Function0;
import java.util.concurrent.Executor;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\b\u00c0\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J$\u0010\u0011\u001a\u0004\u0018\u0001H\u0012\"\u0004\b\u0000\u0010\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00120\u0014H\u0082\b¢\u0006\u0002\u0010\u0015J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0002J\b\u0010\u001a\u001a\u00020\u0019H\u0002J\u001c\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001d2\n\u0010\u0013\u001a\u00060\u001ej\u0002`\u001fH\u0016J\b\u0010 \u001a\u00020\u0006H\u0002J!\u0010!\u001a\u00020\u00102\n\u0010\"\u001a\u0006\u0012\u0002\b\u00030#2\u0006\u0010\u0005\u001a\u00020\u0019H\u0000¢\u0006\u0002\b$J\r\u0010%\u001a\u00020\u0017H\u0000¢\u0006\u0002\b&J\u0015\u0010'\u001a\u00020\u00172\u0006\u0010(\u001a\u00020)H\u0000¢\u0006\u0002\b*J\b\u0010+\u001a\u00020\u0004H\u0016J\r\u0010\u000f\u001a\u00020\u0017H\u0000¢\u0006\u0002\b,R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006-" }, d2 = { "Lkotlinx/coroutines/CommonPool;", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "()V", "DEFAULT_PARALLELISM_PROPERTY_NAME", "", "executor", "Ljava/util/concurrent/Executor;", "getExecutor", "()Ljava/util/concurrent/Executor;", "parallelism", "", "getParallelism", "()I", "pool", "requestedParallelism", "usePrivatePool", "", "Try", "T", "block", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "close", "", "createPlainPool", "Ljava/util/concurrent/ExecutorService;", "createPool", "dispatch", "context", "Lkotlin/coroutines/CoroutineContext;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "getOrCreatePoolSync", "isGoodCommonPool", "fjpClass", "Ljava/lang/Class;", "isGoodCommonPool$kotlinx_coroutines_core", "restore", "restore$kotlinx_coroutines_core", "shutdown", "timeout", "", "shutdown$kotlinx_coroutines_core", "toString", "usePrivatePool$kotlinx_coroutines_core", "kotlinx-coroutines-core" })
public final class CommonPool extends ExecutorCoroutineDispatcher
{
    @NotNull
    public static final String DEFAULT_PARALLELISM_PROPERTY_NAME = "kotlinx.coroutines.default.parallelism";
    private static final int requestedParallelism;
    private static boolean usePrivatePool;
    private static volatile Executor pool;
    public static final CommonPool INSTANCE;
    
    @NotNull
    @Override
    public Executor getExecutor() {
        Executor executor;
        if ((executor = CommonPool.pool) == null) {
            executor = this.getOrCreatePoolSync();
        }
        return executor;
    }
    
    private final int getParallelism() {
        final Integer value = CommonPool.requestedParallelism;
        final int it = value.intValue();
        final int n = 0;
        final Integer n2 = (it > 0) ? value : null;
        return (n2 != null) ? n2 : RangesKt___RangesKt.coerceAtLeast(Runtime.getRuntime().availableProcessors() - 1, 1);
    }
    
    private final <T> T Try(final Function0<? extends T> block) {
        final int $i$f$Try = 0;
        T invoke;
        try {
            invoke = (T)block.invoke();
        }
        catch (final Throwable e) {
            invoke = null;
        }
        return invoke;
    }
    
    private final ExecutorService createPool() {
        if (System.getSecurityManager() != null) {
            return this.createPlainPool();
        }
        CommonPool this_$iv = this;
        int $i$f$Try = 0;
        Class<?> forName;
        try {
            final int n = 0;
            forName = Class.forName("java.util.concurrent.ForkJoinPool");
        }
        catch (final Throwable e$iv) {
            forName = null;
        }
        final Class<?> clazz = forName;
        if (clazz == null) {
            return this.createPlainPool();
        }
        final Class fjpClass = clazz;
        if (!CommonPool.usePrivatePool && CommonPool.requestedParallelism < 0) {
            this_$iv = this;
            $i$f$Try = 0;
            ExecutorService executorService;
            try {
                final int n2 = 0;
                final Method method = fjpClass.getMethod("commonPool", (Class[])new Class[0]);
                Object o = (method != null) ? method.invoke(null, new Object[0]) : null;
                if (!(o instanceof ExecutorService)) {
                    o = null;
                }
                executorService = (ExecutorService)o;
            }
            catch (final Throwable e$iv2) {
                executorService = null;
            }
            final ExecutorService executorService2 = executorService;
            if (executorService2 != null) {
                ExecutorService it = executorService2;
                final int n3 = 0;
                final ExecutorService executorService3 = CommonPool.INSTANCE.isGoodCommonPool$kotlinx_coroutines_core(fjpClass, it) ? it : null;
                if (executorService3 != null) {
                    it = executorService3;
                    final int n4 = 0;
                    return it;
                }
            }
        }
        this_$iv = this;
        $i$f$Try = 0;
        ExecutorService executorService4;
        try {
            final int n5 = 0;
            ExecutorService instance;
            if (!((instance = fjpClass.getConstructor(Integer.TYPE).newInstance(CommonPool.INSTANCE.getParallelism())) instanceof ExecutorService)) {
                instance = null;
            }
            executorService4 = instance;
        }
        catch (final Throwable e$iv2) {
            executorService4 = null;
        }
        final ExecutorService executorService5 = executorService4;
        if (executorService5 != null) {
            final ExecutorService it = executorService5;
            final int n6 = 0;
            return it;
        }
        return this.createPlainPool();
    }
    
    public final boolean isGoodCommonPool$kotlinx_coroutines_core(@NotNull final Class<?> fjpClass, @NotNull final ExecutorService executor) {
        Intrinsics.checkParameterIsNotNull(fjpClass, "fjpClass");
        Intrinsics.checkParameterIsNotNull(executor, "executor");
        executor.submit((Runnable)CommonPool$isGoodCommonPool.CommonPool$isGoodCommonPool$1.INSTANCE);
        final CommonPool this_$iv = this;
        final int $i$f$Try = 0;
        Integer n2;
        try {
            final int n = 0;
            Object invoke;
            if (!((invoke = fjpClass.getMethod("getPoolSize", (Class[])new Class[0]).invoke(executor, new Object[0])) instanceof Integer)) {
                invoke = null;
            }
            n2 = (Integer)invoke;
        }
        catch (final Throwable e$iv) {
            n2 = null;
        }
        final Integer n3 = n2;
        if (n3 != null) {
            final int actual = n3;
            return actual >= 1;
        }
        return false;
    }
    
    private final ExecutorService createPlainPool() {
        final AtomicInteger threadId = new AtomicInteger();
        final ExecutorService fixedThreadPool = Executors.newFixedThreadPool(this.getParallelism(), (ThreadFactory)new CommonPool$createPlainPool.CommonPool$createPlainPool$1(threadId));
        Intrinsics.checkExpressionValueIsNotNull(fixedThreadPool, "Executors.newFixedThread\u2026Daemon = true }\n        }");
        return fixedThreadPool;
    }
    
    private final synchronized Executor getOrCreatePoolSync() {
        Executor pool;
        if ((pool = CommonPool.pool) == null) {
            final ExecutorService it = this.createPool();
            final int n = 0;
            CommonPool.pool = it;
            pool = it;
        }
        return pool;
    }
    
    @Override
    public void dispatch(@NotNull final CoroutineContext context, @NotNull final Runnable block) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(block, "block");
        try {
            Executor executor;
            if ((executor = CommonPool.pool) == null) {
                executor = this.getOrCreatePoolSync();
            }
            final Executor executor2 = executor;
            final TimeSource timeSource = TimeSourceKt.getTimeSource();
            Runnable wrapTask;
            if (timeSource == null || (wrapTask = timeSource.wrapTask(block)) == null) {
                wrapTask = block;
            }
            executor2.execute(wrapTask);
        }
        catch (final RejectedExecutionException e) {
            final TimeSource timeSource2 = TimeSourceKt.getTimeSource();
            if (timeSource2 != null) {
                timeSource2.unTrackTask();
            }
            DefaultExecutor.INSTANCE.enqueue(block);
        }
    }
    
    public final synchronized void usePrivatePool$kotlinx_coroutines_core() {
        this.shutdown$kotlinx_coroutines_core(0L);
        CommonPool.usePrivatePool = true;
        CommonPool.pool = null;
    }
    
    public final synchronized void shutdown$kotlinx_coroutines_core(final long timeout) {
        Executor pool;
        if (!((pool = CommonPool.pool) instanceof ExecutorService)) {
            pool = null;
        }
        final ExecutorService executorService = (ExecutorService)pool;
        if (executorService != null) {
            final ExecutorService $this$apply = executorService;
            final int n = 0;
            $this$apply.shutdown();
            if (timeout > 0L) {
                $this$apply.awaitTermination(timeout, TimeUnit.MILLISECONDS);
            }
            final List<Runnable> shutdownNow = $this$apply.shutdownNow();
            Intrinsics.checkExpressionValueIsNotNull(shutdownNow, "shutdownNow()");
            final Iterable $this$forEach$iv = shutdownNow;
            final int $i$f$forEach = 0;
            for (final Object element$iv : $this$forEach$iv) {
                final Runnable it = (Runnable)element$iv;
                final int n2 = 0;
                final DefaultExecutor instance = DefaultExecutor.INSTANCE;
                final Runnable runnable = it;
                Intrinsics.checkExpressionValueIsNotNull(runnable, "it");
                instance.enqueue(runnable);
            }
        }
        CommonPool.pool = (Executor)CommonPool$shutdown.CommonPool$shutdown$2.INSTANCE;
    }
    
    public final synchronized void restore$kotlinx_coroutines_core() {
        this.shutdown$kotlinx_coroutines_core(0L);
        CommonPool.usePrivatePool = false;
        CommonPool.pool = null;
    }
    
    @NotNull
    @Override
    public String toString() {
        return "CommonPool";
    }
    
    @Override
    public void close() {
        throw new IllegalStateException("Close cannot be invoked on CommonPool".toString());
    }
    
    private CommonPool() {
    }
    
    static {
        INSTANCE = new CommonPool();
        final int n = 0;
        final CommonPool this_$iv = CommonPool.INSTANCE;
        final int $i$f$Try = 0;
        String property2;
        try {
            final int n2 = 0;
            property2 = System.getProperty("kotlinx.coroutines.default.parallelism");
        }
        catch (final Throwable e$iv) {
            property2 = null;
        }
        final String s = property2;
        int intValue;
        if (s != null) {
            final String property = s;
            final Integer parallelism = StringsKt__StringNumberConversionsKt.toIntOrNull(property);
            if (parallelism == null || parallelism < 1) {
                throw new IllegalStateException(("Expected positive number in kotlinx.coroutines.default.parallelism, but has " + property).toString());
            }
            intValue = parallelism;
        }
        else {
            intValue = -1;
        }
        requestedParallelism = intValue;
    }
}
