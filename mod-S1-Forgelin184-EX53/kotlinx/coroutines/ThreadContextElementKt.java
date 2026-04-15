// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines;

import kotlin.Unit;
import kotlin.jvm.internal.InlineMarker;
import org.jetbrains.annotations.Nullable;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlinx.coroutines.internal.ThreadLocalKey;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.ThreadLocalElement;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u001a+\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u0002H\u0002¢\u0006\u0002\u0010\u0005\u001a\u0019\u0010\u0006\u001a\u00020\u0007*\u0006\u0012\u0002\b\u00030\u0003H\u0086H\u00f8\u0001\u0000¢\u0006\u0002\u0010\b\u001a\u0019\u0010\t\u001a\u00020\n*\u0006\u0012\u0002\b\u00030\u0003H\u0086H\u00f8\u0001\u0000¢\u0006\u0002\u0010\b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b" }, d2 = { "asContextElement", "Lkotlinx/coroutines/ThreadContextElement;", "T", "Ljava/lang/ThreadLocal;", "value", "(Ljava/lang/ThreadLocal;Ljava/lang/Object;)Lkotlinx/coroutines/ThreadContextElement;", "ensurePresent", "", "(Ljava/lang/ThreadLocal;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isPresent", "", "kotlinx-coroutines-core" })
public final class ThreadContextElementKt
{
    @NotNull
    public static final <T> ThreadContextElement<T> asContextElement(@NotNull final ThreadLocal<T> $this$asContextElement, final T value) {
        Intrinsics.checkParameterIsNotNull($this$asContextElement, "$this$asContextElement");
        return new ThreadLocalElement<T>(value, $this$asContextElement);
    }
    
    @Nullable
    public static final Object isPresent(@NotNull final ThreadLocal<?> $this$isPresent, @NotNull final Continuation<? super Boolean> $completion) {
        final int $i$f$isPresent = 0;
        return Boxing.boxBoolean($completion.getContext().get((CoroutineContext.Key<CoroutineContext.Element>)new ThreadLocalKey($this$isPresent)) != null);
    }
    
    @Nullable
    private static final Object isPresent$$forInline(@NotNull final ThreadLocal $this$isPresent, @NotNull final Continuation continuation) {
        final int $i$f$isPresent = 0;
        InlineMarker.mark(3);
        return null.getContext().get((CoroutineContext.Key<CoroutineContext.Element>)new ThreadLocalKey($this$isPresent)) != null;
    }
    
    @Nullable
    public static final Object ensurePresent(@NotNull final ThreadLocal<?> $this$ensurePresent, @NotNull final Continuation<? super Unit> $completion) {
        final int $i$f$ensurePresent = 0;
        final ThreadLocal $this$isPresent$iv = $this$ensurePresent;
        final int $i$f$isPresent = 0;
        if (!Boxing.boxBoolean($completion.getContext().get((CoroutineContext.Key<CoroutineContext.Element>)new ThreadLocalKey($this$isPresent$iv)) != null)) {
            final int n = 0;
            throw new IllegalStateException(("ThreadLocal " + $this$ensurePresent + " is missing from context " + $completion.getContext()).toString());
        }
        return Unit.INSTANCE;
    }
    
    @Nullable
    private static final Object ensurePresent$$forInline(@NotNull final ThreadLocal $this$ensurePresent, @NotNull final Continuation continuation) {
        final int $i$f$ensurePresent = 0;
        final ThreadLocal $this$isPresent$iv = $this$ensurePresent;
        final int $i$f$isPresent = 0;
        InlineMarker.mark(3);
        if (null.getContext().get((CoroutineContext.Key<CoroutineContext.Element>)new ThreadLocalKey($this$isPresent$iv)) == null) {
            final int n = 0;
            final StringBuilder append = new StringBuilder().append("ThreadLocal ").append($this$ensurePresent).append(" is missing from context ");
            InlineMarker.mark(3);
            throw new IllegalStateException(append.append(null.getContext()).toString().toString());
        }
        return Unit.INSTANCE;
    }
}
