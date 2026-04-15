// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.sync;

import kotlinx.coroutines.internal.SystemPropsKt;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.InlineMarker;
import kotlin.Unit;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import kotlinx.coroutines.internal.Symbol;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u0007\u001a)\u0010\r\u001a\u0002H\u000e\"\u0004\b\u0000\u0010\u000e*\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u0010H\u0086H\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0011\"\u0016\u0010\u0000\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0002\u0010\u0003\"\u0016\u0010\u0004\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0005\u0010\u0003\"\u0016\u0010\u0006\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\b\u0010\u0003\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012" }, d2 = { "CANCELLED", "Lkotlinx/coroutines/internal/Symbol;", "CANCELLED$annotations", "()V", "RESUMED", "RESUMED$annotations", "SEGMENT_SIZE", "", "SEGMENT_SIZE$annotations", "Semaphore", "Lkotlinx/coroutines/sync/Semaphore;", "permits", "acquiredPermits", "withPermit", "T", "action", "Lkotlin/Function0;", "(Lkotlinx/coroutines/sync/Semaphore;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core" })
public final class SemaphoreKt
{
    private static final Symbol RESUMED;
    private static final Symbol CANCELLED;
    private static final int SEGMENT_SIZE;
    
    @NotNull
    public static final Semaphore Semaphore(final int permits, final int acquiredPermits) {
        return new SemaphoreImpl(permits, acquiredPermits);
    }
    
    @Nullable
    public static final <T> Object withPermit(@NotNull Semaphore $this$withPermit, @NotNull Function0<? extends T> action, @NotNull final Continuation<? super T> $completion) {
        final Continuation $continuation;
        Label_0049: {
            if ($completion instanceof SemaphoreKt$withPermit.SemaphoreKt$withPermit$1) {
                final SemaphoreKt$withPermit.SemaphoreKt$withPermit$1 semaphoreKt$withPermit$1 = (SemaphoreKt$withPermit.SemaphoreKt$withPermit$1)$completion;
                if ((semaphoreKt$withPermit$1.label & Integer.MIN_VALUE) != 0x0) {
                    final SemaphoreKt$withPermit.SemaphoreKt$withPermit$1 semaphoreKt$withPermit$2 = semaphoreKt$withPermit$1;
                    semaphoreKt$withPermit$2.label -= Integer.MIN_VALUE;
                    break Label_0049;
                }
            }
            $continuation = (Continuation)new SemaphoreKt$withPermit.SemaphoreKt$withPermit$1((Continuation)$completion);
        }
        final Object $result = ((SemaphoreKt$withPermit.SemaphoreKt$withPermit$1)$continuation).result;
        final Object coroutine_SUSPENDED = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (((SemaphoreKt$withPermit.SemaphoreKt$withPermit$1)$continuation).label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                final int $i$f$withPermit = 0;
                final Semaphore semaphore = $this$withPermit;
                final Continuation continuation = $continuation;
                ((SemaphoreKt$withPermit.SemaphoreKt$withPermit$1)$continuation).L$0 = $this$withPermit;
                ((SemaphoreKt$withPermit.SemaphoreKt$withPermit$1)$continuation).L$1 = action;
                ((SemaphoreKt$withPermit.SemaphoreKt$withPermit$1)$continuation).label = 1;
                if (semaphore.acquire(continuation) == coroutine_SUSPENDED) {
                    return coroutine_SUSPENDED;
                }
                break;
            }
            case 1: {
                action = (Function0)((SemaphoreKt$withPermit.SemaphoreKt$withPermit$1)$continuation).L$1;
                $this$withPermit = (Semaphore)((SemaphoreKt$withPermit.SemaphoreKt$withPermit$1)$continuation).L$0;
                ResultKt.throwOnFailure($result);
                break;
            }
            default: {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
        try {
            return action.invoke();
        }
        finally {
            InlineMarker.finallyStart(1);
            $this$withPermit.release();
            InlineMarker.finallyEnd(1);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
    
    @Nullable
    private static final Object withPermit$$forInline(@NotNull final Semaphore $this$withPermit, @NotNull final Function0 action, @NotNull final Continuation continuation) {
        final int $i$f$withPermit = 0;
        InlineMarker.mark(0);
        $this$withPermit.acquire(continuation);
        InlineMarker.mark(2);
        InlineMarker.mark(1);
        try {
            return action.invoke();
        }
        finally {
            InlineMarker.finallyStart(1);
            $this$withPermit.release();
            InlineMarker.finallyEnd(1);
        }
    }
    
    static {
        RESUMED = new Symbol("RESUMED");
        CANCELLED = new Symbol("CANCELLED");
        SEGMENT_SIZE = SystemPropsKt.systemProp$default("kotlinx.coroutines.semaphore.segmentSize", 16, 0, 0, 12, null);
    }
}
