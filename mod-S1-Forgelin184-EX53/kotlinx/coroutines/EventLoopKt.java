// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.Intrinsics;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\u001a\b\u0010\u0000\u001a\u00020\u0001H\u0000\u001a\b\u0010\u0002\u001a\u00020\u0003H\u0007¨\u0006\u0004" }, d2 = { "createEventLoop", "Lkotlinx/coroutines/EventLoop;", "processNextEventInCurrentThread", "", "kotlinx-coroutines-core" })
public final class EventLoopKt
{
    @NotNull
    public static final EventLoop createEventLoop() {
        final Thread currentThread = Thread.currentThread();
        Intrinsics.checkExpressionValueIsNotNull(currentThread, "Thread.currentThread()");
        return new BlockingEventLoop(currentThread);
    }
    
    @InternalCoroutinesApi
    public static final long processNextEventInCurrentThread() {
        final EventLoop currentOrNull$kotlinx_coroutines_core = ThreadLocalEventLoop.INSTANCE.currentOrNull$kotlinx_coroutines_core();
        return (currentOrNull$kotlinx_coroutines_core != null) ? currentOrNull$kotlinx_coroutines_core.processNextEvent() : Long.MAX_VALUE;
    }
}
