// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.selects.SelectInstance;
import kotlin.ResultKt;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.coroutines.Continuation;
import kotlin.Metadata;
import kotlinx.coroutines.selects.SelectClause1;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0012\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\b\u0012\u0004\u0012\u0002H\u00010\u0004B\u0015\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0011\u0010\r\u001a\u00028\u0000H\u0096@\u00f8\u0001\u0000¢\u0006\u0002\u0010\u000eJ\r\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0010JH\u0010\u0011\u001a\u00020\u0012\"\u0004\b\u0001\u0010\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00130\u00152\"\u0010\u0016\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00130\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0017H\u0016\u00f8\u0001\u0000¢\u0006\u0002\u0010\u001aR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001b" }, d2 = { "Lkotlinx/coroutines/DeferredCoroutine;", "T", "Lkotlinx/coroutines/AbstractCoroutine;", "Lkotlinx/coroutines/Deferred;", "Lkotlinx/coroutines/selects/SelectClause1;", "parentContext", "Lkotlin/coroutines/CoroutineContext;", "active", "", "(Lkotlin/coroutines/CoroutineContext;Z)V", "onAwait", "getOnAwait", "()Lkotlinx/coroutines/selects/SelectClause1;", "await", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCompleted", "()Ljava/lang/Object;", "registerSelectClause1", "", "R", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "block", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "(Lkotlinx/coroutines/selects/SelectInstance;Lkotlin/jvm/functions/Function2;)V", "kotlinx-coroutines-core" })
class DeferredCoroutine<T> extends AbstractCoroutine<T> implements Deferred<T>, SelectClause1<T>
{
    @Override
    public T getCompleted() {
        return (T)this.getCompletedInternal$kotlinx_coroutines_core();
    }
    
    @Nullable
    @Override
    public Object await(@NotNull final Continuation<? super T> $completion) {
        return await$suspendImpl(this, $completion);
    }
    
    static /* synthetic */ Object await$suspendImpl(DeferredCoroutine this, final Continuation $completion) {
        final Continuation $continuation;
        Label_0046: {
            if ($completion instanceof DeferredCoroutine$await.DeferredCoroutine$await$1) {
                final DeferredCoroutine$await.DeferredCoroutine$await$1 deferredCoroutine$await$1 = (DeferredCoroutine$await.DeferredCoroutine$await$1)$completion;
                if ((deferredCoroutine$await$1.label & Integer.MIN_VALUE) != 0x0) {
                    final DeferredCoroutine$await.DeferredCoroutine$await$1 deferredCoroutine$await$2 = deferredCoroutine$await$1;
                    deferredCoroutine$await$2.label -= Integer.MIN_VALUE;
                    break Label_0046;
                }
            }
            $continuation = (Continuation)new DeferredCoroutine$await.DeferredCoroutine$await$1(this, $completion);
        }
        final Object $result = ((DeferredCoroutine$await.DeferredCoroutine$await$1)$continuation).result;
        final Object coroutine_SUSPENDED = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object awaitInternal$kotlinx_coroutines_core = null;
        switch (((DeferredCoroutine$await.DeferredCoroutine$await$1)$continuation).label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                final DeferredCoroutine deferredCoroutine = this;
                final Continuation $completion2 = $continuation;
                ((DeferredCoroutine$await.DeferredCoroutine$await$1)$continuation).L$0 = this;
                ((DeferredCoroutine$await.DeferredCoroutine$await$1)$continuation).label = 1;
                if ((awaitInternal$kotlinx_coroutines_core = deferredCoroutine.awaitInternal$kotlinx_coroutines_core($completion2)) == coroutine_SUSPENDED) {
                    return coroutine_SUSPENDED;
                }
                break;
            }
            case 1: {
                this = (DeferredCoroutine)((DeferredCoroutine$await.DeferredCoroutine$await$1)$continuation).L$0;
                ResultKt.throwOnFailure($result);
                awaitInternal$kotlinx_coroutines_core = $result;
                break;
            }
            default: {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
        return awaitInternal$kotlinx_coroutines_core;
    }
    
    @NotNull
    @Override
    public SelectClause1<T> getOnAwait() {
        return this;
    }
    
    @Override
    public <R> void registerSelectClause1(@NotNull final SelectInstance<? super R> select, @NotNull final Function2<? super T, ? super Continuation<? super R>, ?> block) {
        Intrinsics.checkParameterIsNotNull(select, "select");
        Intrinsics.checkParameterIsNotNull(block, "block");
        this.registerSelectClause1Internal$kotlinx_coroutines_core((SelectInstance<? super Object>)select, (Function2<? super Object, ? super Continuation<? super Object>, ?>)block);
    }
    
    public DeferredCoroutine(@NotNull final CoroutineContext parentContext, final boolean active) {
        Intrinsics.checkParameterIsNotNull(parentContext, "parentContext");
        super(parentContext, active);
    }
}
