// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.selects.SelectInstance;
import org.jetbrains.annotations.Nullable;
import kotlin.ResultKt;
import org.jetbrains.annotations.NotNull;
import kotlin.coroutines.Continuation;
import kotlin.Metadata;
import kotlinx.coroutines.selects.SelectClause1;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\b\u0012\u0004\u0012\u0002H\u00010\u0004B\u000f\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0011\u0010\u000f\u001a\u00028\u0000H\u0096@\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\r\u0010\u0017\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0018JH\u0010\u0019\u001a\u00020\u001a\"\u0004\b\u0001\u0010\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u0002H\u001b0\u001d2\"\u0010\u001e\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u001b0 \u0012\u0006\u0012\u0004\u0018\u00010!0\u001fH\u0016\u00f8\u0001\u0000¢\u0006\u0002\u0010\"R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\f8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006#" }, d2 = { "Lkotlinx/coroutines/CompletableDeferredImpl;", "T", "Lkotlinx/coroutines/JobSupport;", "Lkotlinx/coroutines/CompletableDeferred;", "Lkotlinx/coroutines/selects/SelectClause1;", "parent", "Lkotlinx/coroutines/Job;", "(Lkotlinx/coroutines/Job;)V", "onAwait", "getOnAwait", "()Lkotlinx/coroutines/selects/SelectClause1;", "onCancelComplete", "", "getOnCancelComplete$kotlinx_coroutines_core", "()Z", "await", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "complete", "value", "(Ljava/lang/Object;)Z", "completeExceptionally", "exception", "", "getCompleted", "()Ljava/lang/Object;", "registerSelectClause1", "", "R", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "block", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "(Lkotlinx/coroutines/selects/SelectInstance;Lkotlin/jvm/functions/Function2;)V", "kotlinx-coroutines-core" })
final class CompletableDeferredImpl<T> extends JobSupport implements CompletableDeferred<T>, SelectClause1<T>
{
    @Override
    public boolean getOnCancelComplete$kotlinx_coroutines_core() {
        return true;
    }
    
    @Override
    public T getCompleted() {
        return (T)this.getCompletedInternal$kotlinx_coroutines_core();
    }
    
    @Nullable
    @Override
    public Object await(@NotNull final Continuation<? super T> $completion) {
        final Continuation $continuation;
        Label_0046: {
            if ($completion instanceof CompletableDeferredImpl$await.CompletableDeferredImpl$await$1) {
                final CompletableDeferredImpl$await.CompletableDeferredImpl$await$1 completableDeferredImpl$await$1 = (CompletableDeferredImpl$await.CompletableDeferredImpl$await$1)$completion;
                if ((completableDeferredImpl$await$1.label & Integer.MIN_VALUE) != 0x0) {
                    final CompletableDeferredImpl$await.CompletableDeferredImpl$await$1 completableDeferredImpl$await$2 = completableDeferredImpl$await$1;
                    completableDeferredImpl$await$2.label -= Integer.MIN_VALUE;
                    break Label_0046;
                }
            }
            $continuation = (Continuation)new CompletableDeferredImpl$await.CompletableDeferredImpl$await$1(this, (Continuation)$completion);
        }
        final Object $result = ((CompletableDeferredImpl$await.CompletableDeferredImpl$await$1)$continuation).result;
        final Object coroutine_SUSPENDED = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object awaitInternal$kotlinx_coroutines_core = null;
        switch (((CompletableDeferredImpl$await.CompletableDeferredImpl$await$1)$continuation).label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                final CompletableDeferredImpl completableDeferredImpl = this;
                final Continuation $completion2 = $continuation;
                ((CompletableDeferredImpl$await.CompletableDeferredImpl$await$1)$continuation).L$0 = this;
                ((CompletableDeferredImpl$await.CompletableDeferredImpl$await$1)$continuation).label = 1;
                if ((awaitInternal$kotlinx_coroutines_core = completableDeferredImpl.awaitInternal$kotlinx_coroutines_core($completion2)) == coroutine_SUSPENDED) {
                    return coroutine_SUSPENDED;
                }
                break;
            }
            case 1: {
                this = (CompletableDeferredImpl)((CompletableDeferredImpl$await.CompletableDeferredImpl$await$1)$continuation).L$0;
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
    
    @Override
    public boolean complete(final T value) {
        return this.makeCompleting$kotlinx_coroutines_core(value);
    }
    
    @Override
    public boolean completeExceptionally(@NotNull final Throwable exception) {
        Intrinsics.checkParameterIsNotNull(exception, "exception");
        return this.makeCompleting$kotlinx_coroutines_core(new CompletedExceptionally(exception, false, 2, null));
    }
    
    public CompletableDeferredImpl(@Nullable final Job parent) {
        super(true);
        this.initParentJobInternal$kotlinx_coroutines_core(parent);
    }
}
