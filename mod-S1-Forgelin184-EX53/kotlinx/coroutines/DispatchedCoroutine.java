// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines;

import kotlin.jvm.internal.Intrinsics;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.Nullable;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlinx.coroutines.internal.ScopeCoroutine;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0002\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000e\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u000b8P@\u0010X\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019" }, d2 = { "Lkotlinx/coroutines/DispatchedCoroutine;", "T", "Lkotlinx/coroutines/internal/ScopeCoroutine;", "Lkotlin/coroutines/CoroutineContext;", "context", "Lkotlin/coroutines/Continuation;", "uCont", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/Continuation;)V", "", "state", "", "mode", "", "afterCompletionInternal", "(Ljava/lang/Object;I)V", "getResult", "()Ljava/lang/Object;", "", "tryResume", "()Z", "trySuspend", "getDefaultResumeMode$kotlinx_coroutines_core", "()I", "defaultResumeMode", "kotlinx-coroutines-core" })
final class DispatchedCoroutine<T> extends ScopeCoroutine<T>
{
    private volatile int _decision;
    private static final AtomicIntegerFieldUpdater _decision$FU;
    
    @Override
    public int getDefaultResumeMode$kotlinx_coroutines_core() {
        return 1;
    }
    
    private final boolean trySuspend() {
        final DispatchedCoroutine $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final int decision = $this$loop$iv._decision;
            final int n = 0;
            switch (decision) {
                case 0: {
                    if (DispatchedCoroutine._decision$FU.compareAndSet(this, 0, 1)) {
                        return true;
                    }
                    continue;
                }
                case 2: {
                    return false;
                }
                default: {
                    throw new IllegalStateException("Already suspended".toString());
                }
            }
        }
    }
    
    private final boolean tryResume() {
        final DispatchedCoroutine $this$loop$iv = this;
        final int $i$f$loop = 0;
        while (true) {
            final int decision = $this$loop$iv._decision;
            final int n = 0;
            switch (decision) {
                case 0: {
                    if (DispatchedCoroutine._decision$FU.compareAndSet(this, 0, 2)) {
                        return true;
                    }
                    continue;
                }
                case 1: {
                    return false;
                }
                default: {
                    throw new IllegalStateException("Already resumed".toString());
                }
            }
        }
    }
    
    @Override
    protected void afterCompletionInternal(@Nullable final Object state, final int mode) {
        if (this.tryResume()) {
            return;
        }
        super.afterCompletionInternal(state, mode);
    }
    
    @Nullable
    public final Object getResult() {
        if (this.trySuspend()) {
            return IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        }
        final Object state = JobSupportKt.unboxState(this.getState$kotlinx_coroutines_core());
        if (state instanceof CompletedExceptionally) {
            throw ((CompletedExceptionally)state).cause;
        }
        return state;
    }
    
    public DispatchedCoroutine(@NotNull final CoroutineContext context, @NotNull final Continuation<? super T> uCont) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(uCont, "uCont");
        super(context, uCont);
        this._decision = 0;
    }
    
    static {
        _decision$FU = AtomicIntegerFieldUpdater.newUpdater(DispatchedCoroutine.class, "_decision");
    }
}
