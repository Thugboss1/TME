// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.sync;

import kotlin.jvm.internal.InlineMarker;
import kotlin.Unit;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlinx.coroutines.internal.Symbol;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0016\u001a5\u0010\u0017\u001a\u0002H\u0018\"\u0004\b\u0000\u0010\u0018*\u00020\u00142\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u0002H\u00180\u001cH\u0086H\u00f8\u0001\u0000¢\u0006\u0002\u0010\u001d\"\u0016\u0010\u0000\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0002\u0010\u0003\"\u0016\u0010\u0004\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0005\u0010\u0003\"\u0016\u0010\u0006\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\b\u0010\u0003\"\u0016\u0010\t\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\n\u0010\u0003\"\u0016\u0010\u000b\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\f\u0010\u0003\"\u0016\u0010\r\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u000e\u0010\u0003\"\u0016\u0010\u000f\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0010\u0010\u0003\"\u0016\u0010\u0011\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0012\u0010\u0003\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001e" }, d2 = { "EMPTY_LOCKED", "Lkotlinx/coroutines/sync/Empty;", "EMPTY_LOCKED$annotations", "()V", "EMPTY_UNLOCKED", "EMPTY_UNLOCKED$annotations", "ENQUEUE_FAIL", "Lkotlinx/coroutines/internal/Symbol;", "ENQUEUE_FAIL$annotations", "LOCKED", "LOCKED$annotations", "LOCK_FAIL", "LOCK_FAIL$annotations", "SELECT_SUCCESS", "SELECT_SUCCESS$annotations", "UNLOCKED", "UNLOCKED$annotations", "UNLOCK_FAIL", "UNLOCK_FAIL$annotations", "Mutex", "Lkotlinx/coroutines/sync/Mutex;", "locked", "", "withLock", "T", "owner", "", "action", "Lkotlin/Function0;", "(Lkotlinx/coroutines/sync/Mutex;Ljava/lang/Object;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core" })
public final class MutexKt
{
    private static final Symbol LOCK_FAIL;
    private static final Symbol ENQUEUE_FAIL;
    private static final Symbol UNLOCK_FAIL;
    private static final Symbol SELECT_SUCCESS;
    private static final Symbol LOCKED;
    private static final Symbol UNLOCKED;
    private static final Empty EMPTY_LOCKED;
    private static final Empty EMPTY_UNLOCKED;
    
    @NotNull
    public static final Mutex Mutex(final boolean locked) {
        return new MutexImpl(locked);
    }
    
    @Nullable
    public static final <T> Object withLock(@NotNull Mutex $this$withLock, @Nullable Object owner, @NotNull Function0<? extends T> action, @NotNull final Continuation<? super T> $completion) {
        final Continuation $continuation;
        Label_0049: {
            if ($completion instanceof MutexKt$withLock.MutexKt$withLock$1) {
                final MutexKt$withLock.MutexKt$withLock$1 mutexKt$withLock$1 = (MutexKt$withLock.MutexKt$withLock$1)$completion;
                if ((mutexKt$withLock$1.label & Integer.MIN_VALUE) != 0x0) {
                    final MutexKt$withLock.MutexKt$withLock$1 mutexKt$withLock$2 = mutexKt$withLock$1;
                    mutexKt$withLock$2.label -= Integer.MIN_VALUE;
                    break Label_0049;
                }
            }
            $continuation = (Continuation)new MutexKt$withLock.MutexKt$withLock$1((Continuation)$completion);
        }
        final Object $result = ((MutexKt$withLock.MutexKt$withLock$1)$continuation).result;
        final Object coroutine_SUSPENDED = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (((MutexKt$withLock.MutexKt$withLock$1)$continuation).label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                final int $i$f$withLock = 0;
                final Mutex mutex = $this$withLock;
                final Object o = owner;
                final Continuation continuation = $continuation;
                ((MutexKt$withLock.MutexKt$withLock$1)$continuation).L$0 = $this$withLock;
                ((MutexKt$withLock.MutexKt$withLock$1)$continuation).L$1 = owner;
                ((MutexKt$withLock.MutexKt$withLock$1)$continuation).L$2 = action;
                ((MutexKt$withLock.MutexKt$withLock$1)$continuation).label = 1;
                if (mutex.lock(o, continuation) == coroutine_SUSPENDED) {
                    return coroutine_SUSPENDED;
                }
                break;
            }
            case 1: {
                action = (Function0)((MutexKt$withLock.MutexKt$withLock$1)$continuation).L$2;
                owner = ((MutexKt$withLock.MutexKt$withLock$1)$continuation).L$1;
                $this$withLock = (Mutex)((MutexKt$withLock.MutexKt$withLock$1)$continuation).L$0;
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
            $this$withLock.unlock(owner);
            InlineMarker.finallyEnd(1);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
    
    @Nullable
    private static final Object withLock$$forInline(@NotNull final Mutex $this$withLock, @Nullable final Object owner, @NotNull final Function0 action, @NotNull final Continuation continuation) {
        final int $i$f$withLock = 0;
        InlineMarker.mark(0);
        $this$withLock.lock(owner, continuation);
        InlineMarker.mark(2);
        InlineMarker.mark(1);
        try {
            return action.invoke();
        }
        finally {
            InlineMarker.finallyStart(1);
            $this$withLock.unlock(owner);
            InlineMarker.finallyEnd(1);
        }
    }
    
    static {
        LOCK_FAIL = new Symbol("LOCK_FAIL");
        ENQUEUE_FAIL = new Symbol("ENQUEUE_FAIL");
        UNLOCK_FAIL = new Symbol("UNLOCK_FAIL");
        SELECT_SUCCESS = new Symbol("SELECT_SUCCESS");
        LOCKED = new Symbol("LOCKED");
        UNLOCKED = new Symbol("UNLOCKED");
        EMPTY_LOCKED = new Empty(MutexKt.LOCKED);
        EMPTY_UNLOCKED = new Empty(MutexKt.UNLOCKED);
    }
}
