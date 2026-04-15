// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines;

import java.util.ServiceLoader;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.coroutines.CoroutineContext;
import java.util.List;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000\u001e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u001a\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0000\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t" }, d2 = { "handlers", "", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "handleCoroutineExceptionImpl", "", "context", "Lkotlin/coroutines/CoroutineContext;", "exception", "", "kotlinx-coroutines-core" })
public final class CoroutineExceptionHandlerImplKt
{
    private static final List<CoroutineExceptionHandler> handlers;
    
    public static final void handleCoroutineExceptionImpl(@NotNull final CoroutineContext context, @NotNull final Throwable exception) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        for (final CoroutineExceptionHandler handler : CoroutineExceptionHandlerImplKt.handlers) {
            try {
                handler.handleException(context, exception);
            }
            catch (final Throwable t) {
                final Thread currentThread3;
                final Thread currentThread = currentThread3 = Thread.currentThread();
                Intrinsics.checkExpressionValueIsNotNull(currentThread3, "currentThread");
                currentThread3.getUncaughtExceptionHandler().uncaughtException(currentThread, CoroutineExceptionHandlerKt.handlerException(exception, t));
            }
        }
        final Thread currentThread4;
        final Thread currentThread2 = currentThread4 = Thread.currentThread();
        Intrinsics.checkExpressionValueIsNotNull(currentThread4, "currentThread");
        currentThread4.getUncaughtExceptionHandler().uncaughtException(currentThread2, exception);
    }
    
    static {
        final Iterator<CoroutineExceptionHandler> iterator = ServiceLoader.load(CoroutineExceptionHandler.class, CoroutineExceptionHandler.class.getClassLoader()).iterator();
        Intrinsics.checkExpressionValueIsNotNull(iterator, "ServiceLoader.load(\n    \u2026.classLoader\n).iterator()");
        handlers = SequencesKt___SequencesKt.toList(SequencesKt__SequencesKt.asSequence((Iterator<?>)iterator));
    }
}
