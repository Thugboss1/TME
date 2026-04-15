// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.flow.internal;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.ScopeCoroutine;
import kotlinx.coroutines.Job;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.Metadata;
import kotlinx.coroutines.flow.FlowCollector;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001b\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005H\u0002J\u0019\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00028\u0000H\u0096@\u00f8\u0001\u0000¢\u0006\u0002\u0010\u000fJ\u001b\u0010\u0010\u001a\u0004\u0018\u00010\u0011*\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0082\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013" }, d2 = { "Lkotlinx/coroutines/flow/internal/SafeCollector;", "T", "Lkotlinx/coroutines/flow/FlowCollector;", "collector", "collectContext", "Lkotlin/coroutines/CoroutineContext;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/CoroutineContext;)V", "collectContextSize", "", "lastEmissionContext", "checkContext", "", "currentContext", "emit", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "transitiveCoroutineParent", "Lkotlinx/coroutines/Job;", "collectJob", "kotlinx-coroutines-core" })
public final class SafeCollector<T> implements FlowCollector<T>
{
    private final int collectContextSize;
    private CoroutineContext lastEmissionContext;
    private final FlowCollector<T> collector;
    private final CoroutineContext collectContext;
    
    @Nullable
    @Override
    public Object emit(final T value, @NotNull final Continuation<? super Unit> $completion) {
        final CoroutineContext currentContext = $completion.getContext();
        if (this.lastEmissionContext != currentContext) {
            this.checkContext(currentContext);
            this.lastEmissionContext = currentContext;
        }
        return this.collector.emit(value, $completion);
    }
    
    private final void checkContext(final CoroutineContext currentContext) {
        final int result = currentContext.fold(0, (Function2<? super Integer, ? super CoroutineContext.Element, ? extends Integer>)new SafeCollector$checkContext$result.SafeCollector$checkContext$result$1(this)).intValue();
        if (result != this.collectContextSize) {
            throw new IllegalStateException(("Flow invariant is violated:\n" + "\t\tFlow was collected in " + this.collectContext + ",\n" + "\t\tbut emission happened in " + currentContext + ".\n" + "\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
        }
    }
    
    private final Job transitiveCoroutineParent(@Nullable Job $this$transitiveCoroutineParent, final Job collectJob) {
        while ($this$transitiveCoroutineParent != null) {
            if ($this$transitiveCoroutineParent == collectJob) {
                return $this$transitiveCoroutineParent;
            }
            if (!($this$transitiveCoroutineParent instanceof ScopeCoroutine)) {
                return $this$transitiveCoroutineParent;
            }
            $this$transitiveCoroutineParent = ((ScopeCoroutine)$this$transitiveCoroutineParent).getParent$kotlinx_coroutines_core();
        }
        return null;
    }
    
    public SafeCollector(@NotNull final FlowCollector<? super T> collector, @NotNull final CoroutineContext collectContext) {
        Intrinsics.checkParameterIsNotNull(collector, "collector");
        Intrinsics.checkParameterIsNotNull(collectContext, "collectContext");
        this.collector = (FlowCollector<T>)collector;
        this.collectContext = collectContext;
        this.collectContextSize = this.collectContext.fold(0, (Function2<? super Integer, ? super CoroutineContext.Element, ? extends Integer>)SafeCollector$collectContextSize.SafeCollector$collectContextSize$1.INSTANCE).intValue();
    }
}
