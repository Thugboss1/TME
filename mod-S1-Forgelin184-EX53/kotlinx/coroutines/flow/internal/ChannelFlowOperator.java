// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.ContinuationInterceptor;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.channels.ProducerScope;
import kotlin.jvm.functions.Function2;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.Nullable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.JvmField;
import kotlinx.coroutines.flow.Flow;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000>\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\b \u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u0002H\u00020\u0003B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u001f\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\u000eH\u0096@\u00f8\u0001\u0000¢\u0006\u0002\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012H\u0094@\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0013J'\u0010\u0014\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\u000e2\u0006\u0010\u0015\u001a\u00020\u0007H\u0082@\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\u000eH¤@\u00f8\u0001\u0000¢\u0006\u0002\u0010\u000fJ\b\u0010\u0018\u001a\u00020\u0019H\u0016R\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001a" }, d2 = { "Lkotlinx/coroutines/flow/internal/ChannelFlowOperator;", "S", "T", "Lkotlinx/coroutines/flow/internal/ChannelFlow;", "flow", "Lkotlinx/coroutines/flow/Flow;", "context", "Lkotlin/coroutines/CoroutineContext;", "capacity", "", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/coroutines/CoroutineContext;I)V", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "collectTo", "scope", "Lkotlinx/coroutines/channels/ProducerScope;", "(Lkotlinx/coroutines/channels/ProducerScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "collectWithContextUndispatched", "newContext", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "flowCollect", "toString", "", "kotlinx-coroutines-core" })
public abstract class ChannelFlowOperator<S, T> extends ChannelFlow<T>
{
    @JvmField
    @NotNull
    public final Flow<S> flow;
    
    @Nullable
    protected abstract Object flowCollect(@NotNull final FlowCollector<? super T> p0, @NotNull final Continuation<? super Unit> p1);
    
    @Nullable
    final /* synthetic */ Object collectWithContextUndispatched(@NotNull final FlowCollector<? super T> collector, @NotNull final CoroutineContext newContext, @NotNull final Continuation<? super Unit> $completion) {
        final FlowCollector originalContextCollector = ChannelFlowKt.access$withUndispatchedContextCollector(collector, $completion.getContext());
        return ChannelFlowKt.withContextUndispatched$default(newContext, null, (Function2)new ChannelFlowOperator$collectWithContextUndispatched.ChannelFlowOperator$collectWithContextUndispatched$2(this, (Continuation)null), originalContextCollector, $completion, 2, null);
    }
    
    @Nullable
    @Override
    protected Object collectTo(@NotNull final ProducerScope<? super T> scope, @NotNull final Continuation<? super Unit> $completion) {
        return collectTo$suspendImpl(this, scope, $completion);
    }
    
    static /* synthetic */ Object collectTo$suspendImpl(final ChannelFlowOperator this, final ProducerScope scope, final Continuation $completion) {
        return this.flowCollect(new SendingCollector(scope), $completion);
    }
    
    @Nullable
    @Override
    public Object collect(@NotNull final FlowCollector<? super T> collector, @NotNull final Continuation<? super Unit> $completion) {
        return collect$suspendImpl(this, collector, $completion);
    }
    
    static /* synthetic */ Object collect$suspendImpl(final ChannelFlowOperator this, final FlowCollector collector, final Continuation $completion) {
        if (this.capacity == -3) {
            final CoroutineContext collectContext = $completion.getContext();
            final CoroutineContext newContext = collectContext.plus(this.context);
            if (Intrinsics.areEqual(newContext, collectContext)) {
                return this.flowCollect(collector, $completion);
            }
            if (Intrinsics.areEqual(newContext.get((CoroutineContext.Key<ContinuationInterceptor>)ContinuationInterceptor.Key), collectContext.get((CoroutineContext.Key<ContinuationInterceptor>)ContinuationInterceptor.Key))) {
                return this.collectWithContextUndispatched(collector, newContext, $completion);
            }
        }
        return this.collect(collector, $completion);
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.flow + " -> " + super.toString();
    }
    
    public ChannelFlowOperator(@NotNull final Flow<? extends S> flow, @NotNull final CoroutineContext context, final int capacity) {
        Intrinsics.checkParameterIsNotNull(flow, "flow");
        Intrinsics.checkParameterIsNotNull(context, "context");
        super(context, capacity);
        this.flow = (Flow<S>)flow;
    }
}
