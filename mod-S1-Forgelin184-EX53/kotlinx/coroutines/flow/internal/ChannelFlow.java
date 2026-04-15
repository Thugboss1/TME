// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.flow.internal;

import kotlinx.coroutines.DebugStringsKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.channels.BroadcastKt;
import kotlinx.coroutines.channels.BroadcastChannel;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.CoroutineScope;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.Nullable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.channels.ProducerScope;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.DebugKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.JvmField;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u001e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u001f\u0010\u001b\u001a\u00020\f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001dH\u0096@\u00f8\u0001\u0000¢\u0006\u0002\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\nH¤@\u00f8\u0001\u0000¢\u0006\u0002\u0010 J\u001e\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H$J\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000#2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010$\u001a\u00020\u0014H\u0016J \u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006R\u0010\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R9\u0010\b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\t8@X\u0080\u0004\u00f8\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006&" }, d2 = { "Lkotlinx/coroutines/flow/internal/ChannelFlow;", "T", "Lkotlinx/coroutines/flow/Flow;", "context", "Lkotlin/coroutines/CoroutineContext;", "capacity", "", "(Lkotlin/coroutines/CoroutineContext;I)V", "collectToFun", "Lkotlin/Function2;", "Lkotlinx/coroutines/channels/ProducerScope;", "Lkotlin/coroutines/Continuation;", "", "", "getCollectToFun$kotlinx_coroutines_core", "()Lkotlin/jvm/functions/Function2;", "produceCapacity", "getProduceCapacity", "()I", "additionalToStringProps", "", "broadcastImpl", "Lkotlinx/coroutines/channels/BroadcastChannel;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "start", "Lkotlinx/coroutines/CoroutineStart;", "collect", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "collectTo", "(Lkotlinx/coroutines/channels/ProducerScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "create", "produceImpl", "Lkotlinx/coroutines/channels/ReceiveChannel;", "toString", "update", "kotlinx-coroutines-core" })
@InternalCoroutinesApi
public abstract class ChannelFlow<T> implements Flow<T>
{
    @JvmField
    @NotNull
    public final CoroutineContext context;
    @JvmField
    public final int capacity;
    
    @NotNull
    public final ChannelFlow<T> update(@NotNull final CoroutineContext context, final int capacity) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        final CoroutineContext newContext = context.plus(this.context);
        int n;
        if (this.capacity == -3) {
            n = capacity;
        }
        else if (capacity == -3) {
            n = this.capacity;
        }
        else if (this.capacity == -2) {
            n = capacity;
        }
        else if (capacity == -2) {
            n = this.capacity;
        }
        else if (this.capacity == -1) {
            n = -1;
        }
        else if (capacity == -1) {
            n = -1;
        }
        else {
            if (DebugKt.getASSERTIONS_ENABLED()) {
                final int n2 = 0;
                if (this.capacity < 0) {
                    throw new AssertionError();
                }
            }
            if (DebugKt.getASSERTIONS_ENABLED()) {
                final int n3 = 0;
                if (capacity < 0) {
                    throw new AssertionError();
                }
            }
            final int sum = this.capacity + capacity;
            n = ((sum >= 0) ? sum : Integer.MAX_VALUE);
        }
        final int newCapacity = n;
        if (Intrinsics.areEqual(newContext, this.context) && newCapacity == this.capacity) {
            return this;
        }
        return this.create(newContext, newCapacity);
    }
    
    @NotNull
    protected abstract ChannelFlow<T> create(@NotNull final CoroutineContext p0, final int p1);
    
    @Nullable
    protected abstract Object collectTo(@NotNull final ProducerScope<? super T> p0, @NotNull final Continuation<? super Unit> p1);
    
    @NotNull
    public final Function2<ProducerScope<? super T>, Continuation<? super Unit>, Object> getCollectToFun$kotlinx_coroutines_core() {
        return (Function2<ProducerScope<? super T>, Continuation<? super Unit>, Object>)new ChannelFlow$collectToFun.ChannelFlow$collectToFun$1(this, (Continuation)null);
    }
    
    private final int getProduceCapacity() {
        return (this.capacity == -3) ? -2 : this.capacity;
    }
    
    @NotNull
    public BroadcastChannel<T> broadcastImpl(@NotNull final CoroutineScope scope, @NotNull final CoroutineStart start) {
        Intrinsics.checkParameterIsNotNull(scope, "scope");
        Intrinsics.checkParameterIsNotNull(start, "start");
        return BroadcastKt.broadcast$default(scope, this.context, this.getProduceCapacity(), start, null, this.getCollectToFun$kotlinx_coroutines_core(), 8, null);
    }
    
    @NotNull
    public ReceiveChannel<T> produceImpl(@NotNull final CoroutineScope scope) {
        Intrinsics.checkParameterIsNotNull(scope, "scope");
        return ProduceKt.produce(scope, this.context, this.getProduceCapacity(), (Function2<? super ProducerScope<? super T>, ? super Continuation<? super Unit>, ?>)this.getCollectToFun$kotlinx_coroutines_core());
    }
    
    @Nullable
    @Override
    public Object collect(@NotNull final FlowCollector<? super T> collector, @NotNull final Continuation<? super Unit> $completion) {
        return collect$suspendImpl(this, collector, $completion);
    }
    
    static /* synthetic */ Object collect$suspendImpl(final ChannelFlow this, final FlowCollector collector, final Continuation $completion) {
        return CoroutineScopeKt.coroutineScope((Function2<? super CoroutineScope, ? super Continuation<? super Object>, ?>)new ChannelFlow$collect.ChannelFlow$collect$2(this, collector, (Continuation)null), (Continuation<? super Object>)$completion);
    }
    
    @NotNull
    @Override
    public String toString() {
        return DebugStringsKt.getClassSimpleName(this) + '[' + this.additionalToStringProps() + "context=" + this.context + ", capacity=" + this.capacity + ']';
    }
    
    @NotNull
    public String additionalToStringProps() {
        return "";
    }
    
    public ChannelFlow(@NotNull final CoroutineContext context, final int capacity) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.context = context;
        this.capacity = capacity;
    }
}
