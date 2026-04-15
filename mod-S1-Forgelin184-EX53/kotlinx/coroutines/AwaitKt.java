// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines;

import java.util.Iterator;
import kotlin.Unit;
import kotlin.TypeCastException;
import java.util.Collection;
import org.jetbrains.annotations.Nullable;
import kotlin.ResultKt;
import java.util.List;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000*\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0002\u001a=\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u001e\u0010\u0003\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00050\u0004\"\b\u0012\u0004\u0012\u0002H\u00020\u0005H\u0086@\u00f8\u0001\u0000¢\u0006\u0002\u0010\u0006\u001a%\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\u0004\"\u00020\nH\u0086@\u00f8\u0001\u0000¢\u0006\u0002\u0010\u000b\u001a-\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00050\fH\u0086@\u00f8\u0001\u0000¢\u0006\u0002\u0010\r\u001a\u001b\u0010\u0007\u001a\u00020\b*\b\u0012\u0004\u0012\u00020\n0\fH\u0086@\u00f8\u0001\u0000¢\u0006\u0002\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e" }, d2 = { "awaitAll", "", "T", "deferreds", "", "Lkotlinx/coroutines/Deferred;", "([Lkotlinx/coroutines/Deferred;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "joinAll", "", "jobs", "Lkotlinx/coroutines/Job;", "([Lkotlinx/coroutines/Job;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "(Ljava/util/Collection;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core" })
public final class AwaitKt
{
    @Nullable
    public static final <T> Object awaitAll(@NotNull Deferred<? extends T>[] deferreds, @NotNull final Continuation<? super List<? extends T>> $completion) {
        final Continuation $continuation;
        Label_0049: {
            if ($completion instanceof AwaitKt$awaitAll.AwaitKt$awaitAll$1) {
                final AwaitKt$awaitAll.AwaitKt$awaitAll$1 awaitKt$awaitAll$1 = (AwaitKt$awaitAll.AwaitKt$awaitAll$1)$completion;
                if ((awaitKt$awaitAll$1.label & Integer.MIN_VALUE) != 0x0) {
                    final AwaitKt$awaitAll.AwaitKt$awaitAll$1 awaitKt$awaitAll$2 = awaitKt$awaitAll$1;
                    awaitKt$awaitAll$2.label -= Integer.MIN_VALUE;
                    break Label_0049;
                }
            }
            $continuation = (Continuation)new AwaitKt$awaitAll.AwaitKt$awaitAll$1((Continuation)$completion);
        }
        final Object $result = ((AwaitKt$awaitAll.AwaitKt$awaitAll$1)$continuation).result;
        final Object coroutine_SUSPENDED = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object await = null;
        switch (((AwaitKt$awaitAll.AwaitKt$awaitAll$1)$continuation).label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                if (deferreds.length == 0) {
                    return CollectionsKt__CollectionsKt.emptyList();
                }
                final AwaitAll awaitAll = new AwaitAll(deferreds);
                final Continuation $completion2 = $continuation;
                ((AwaitKt$awaitAll.AwaitKt$awaitAll$1)$continuation).L$0 = deferreds;
                ((AwaitKt$awaitAll.AwaitKt$awaitAll$1)$continuation).label = 1;
                if ((await = awaitAll.await($completion2)) == coroutine_SUSPENDED) {
                    return coroutine_SUSPENDED;
                }
                break;
            }
            case 1: {
                deferreds = (Deferred[])((AwaitKt$awaitAll.AwaitKt$awaitAll$1)$continuation).L$0;
                ResultKt.throwOnFailure($result);
                await = $result;
                break;
            }
            default: {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
        return (List<Object>)await;
    }
    
    @Nullable
    public static final <T> Object awaitAll(@NotNull Collection<? extends Deferred<? extends T>> $this$awaitAll, @NotNull final Continuation<? super List<? extends T>> $completion) {
        final Continuation $continuation;
        Label_0049: {
            if ($completion instanceof AwaitKt$awaitAll.AwaitKt$awaitAll$2) {
                final AwaitKt$awaitAll.AwaitKt$awaitAll$2 awaitKt$awaitAll$2 = (AwaitKt$awaitAll.AwaitKt$awaitAll$2)$completion;
                if ((awaitKt$awaitAll$2.label & Integer.MIN_VALUE) != 0x0) {
                    final AwaitKt$awaitAll.AwaitKt$awaitAll$2 awaitKt$awaitAll$3 = awaitKt$awaitAll$2;
                    awaitKt$awaitAll$3.label -= Integer.MIN_VALUE;
                    break Label_0049;
                }
            }
            $continuation = (Continuation)new AwaitKt$awaitAll.AwaitKt$awaitAll$2((Continuation)$completion);
        }
        final Object $result = ((AwaitKt$awaitAll.AwaitKt$awaitAll$2)$continuation).result;
        final Object coroutine_SUSPENDED = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object await = null;
        switch (((AwaitKt$awaitAll.AwaitKt$awaitAll$2)$continuation).label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                if ($this$awaitAll.isEmpty()) {
                    return CollectionsKt__CollectionsKt.emptyList();
                }
                final Collection $this$toTypedArray$iv = $this$awaitAll;
                final int $i$f$toTypedArray = 0;
                final Collection thisCollection$iv = $this$toTypedArray$iv;
                final Deferred[] array = thisCollection$iv.toArray(new Deferred[0]);
                if (array == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                final AwaitAll awaitAll = new AwaitAll(array);
                final Continuation $completion2 = $continuation;
                ((AwaitKt$awaitAll.AwaitKt$awaitAll$2)$continuation).L$0 = $this$awaitAll;
                ((AwaitKt$awaitAll.AwaitKt$awaitAll$2)$continuation).label = 1;
                if ((await = awaitAll.await($completion2)) == coroutine_SUSPENDED) {
                    return coroutine_SUSPENDED;
                }
                break;
            }
            case 1: {
                $this$awaitAll = (Collection)((AwaitKt$awaitAll.AwaitKt$awaitAll$2)$continuation).L$0;
                ResultKt.throwOnFailure($result);
                await = $result;
                break;
            }
            default: {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
        return (List<Object>)await;
    }
    
    @Nullable
    public static final Object joinAll(@NotNull Job[] jobs, @NotNull final Continuation<? super Unit> $completion) {
        final Continuation $continuation;
        Label_0049: {
            if ($completion instanceof AwaitKt$joinAll.AwaitKt$joinAll$1) {
                final AwaitKt$joinAll.AwaitKt$joinAll$1 awaitKt$joinAll$1 = (AwaitKt$joinAll.AwaitKt$joinAll$1)$completion;
                if ((awaitKt$joinAll$1.label & Integer.MIN_VALUE) != 0x0) {
                    final AwaitKt$joinAll.AwaitKt$joinAll$1 awaitKt$joinAll$2 = awaitKt$joinAll$1;
                    awaitKt$joinAll$2.label -= Integer.MIN_VALUE;
                    break Label_0049;
                }
            }
            $continuation = (Continuation)new AwaitKt$joinAll.AwaitKt$joinAll$1((Continuation)$completion);
        }
        final Object $result = ((AwaitKt$joinAll.AwaitKt$joinAll$1)$continuation).result;
        final Object coroutine_SUSPENDED = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        while (true) {
            int i$2 = 0;
            Label_0269: {
                Object[] $this$forEach$iv = null;
                Object[] l$2 = null;
                int i$0 = 0;
                switch (((AwaitKt$joinAll.AwaitKt$joinAll$1)$continuation).label) {
                    case 0: {
                        ResultKt.throwOnFailure($result);
                        $this$forEach$iv = jobs;
                        final int $i$f$forEach = 0;
                        l$2 = $this$forEach$iv;
                        i$0 = l$2.length;
                        i$2 = 0;
                        break;
                    }
                    case 1: {
                        final Job it = (Job)((AwaitKt$joinAll.AwaitKt$joinAll$1)$continuation).L$4;
                        final Object element$iv = ((AwaitKt$joinAll.AwaitKt$joinAll$1)$continuation).L$3;
                        i$2 = ((AwaitKt$joinAll.AwaitKt$joinAll$1)$continuation).I$1;
                        i$0 = ((AwaitKt$joinAll.AwaitKt$joinAll$1)$continuation).I$0;
                        l$2 = (Job[])((AwaitKt$joinAll.AwaitKt$joinAll$1)$continuation).L$2;
                        $this$forEach$iv = (Job[])((AwaitKt$joinAll.AwaitKt$joinAll$1)$continuation).L$1;
                        jobs = (Job[])((AwaitKt$joinAll.AwaitKt$joinAll$1)$continuation).L$0;
                        ResultKt.throwOnFailure($result);
                        break Label_0269;
                    }
                    default: {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
                if (i$2 >= i$0) {
                    return Unit.INSTANCE;
                }
                Job it;
                final Object element$iv = it = (Job)l$2[i$2];
                final int n = 0;
                final Job job = it;
                final Continuation continuation = $continuation;
                ((AwaitKt$joinAll.AwaitKt$joinAll$1)$continuation).L$0 = jobs;
                ((AwaitKt$joinAll.AwaitKt$joinAll$1)$continuation).L$1 = $this$forEach$iv;
                ((AwaitKt$joinAll.AwaitKt$joinAll$1)$continuation).L$2 = l$2;
                ((AwaitKt$joinAll.AwaitKt$joinAll$1)$continuation).I$0 = i$0;
                ((AwaitKt$joinAll.AwaitKt$joinAll$1)$continuation).I$1 = i$2;
                ((AwaitKt$joinAll.AwaitKt$joinAll$1)$continuation).L$3 = element$iv;
                ((AwaitKt$joinAll.AwaitKt$joinAll$1)$continuation).L$4 = it;
                ((AwaitKt$joinAll.AwaitKt$joinAll$1)$continuation).label = 1;
                if (job.join(continuation) == coroutine_SUSPENDED) {
                    return coroutine_SUSPENDED;
                }
            }
            ++i$2;
            continue;
        }
    }
    
    @Nullable
    public static final Object joinAll(@NotNull Collection<? extends Job> $this$joinAll, @NotNull final Continuation<? super Unit> $completion) {
        final Continuation $continuation;
        Label_0049: {
            if ($completion instanceof AwaitKt$joinAll.AwaitKt$joinAll$3) {
                final AwaitKt$joinAll.AwaitKt$joinAll$3 awaitKt$joinAll$3 = (AwaitKt$joinAll.AwaitKt$joinAll$3)$completion;
                if ((awaitKt$joinAll$3.label & Integer.MIN_VALUE) != 0x0) {
                    final AwaitKt$joinAll.AwaitKt$joinAll$3 awaitKt$joinAll$4 = awaitKt$joinAll$3;
                    awaitKt$joinAll$4.label -= Integer.MIN_VALUE;
                    break Label_0049;
                }
            }
            $continuation = (Continuation)new AwaitKt$joinAll.AwaitKt$joinAll$3((Continuation)$completion);
        }
        final Object $result = ((AwaitKt$joinAll.AwaitKt$joinAll$3)$continuation).result;
        final Object coroutine_SUSPENDED = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Iterable $this$forEach$iv = null;
        Iterator iterator = null;
        switch (((AwaitKt$joinAll.AwaitKt$joinAll$3)$continuation).label) {
            case 0: {
                ResultKt.throwOnFailure($result);
                $this$forEach$iv = $this$joinAll;
                final int $i$f$forEach = 0;
                iterator = $this$forEach$iv.iterator();
                break;
            }
            case 1: {
                final Job it = (Job)((AwaitKt$joinAll.AwaitKt$joinAll$3)$continuation).L$4;
                final Object element$iv = ((AwaitKt$joinAll.AwaitKt$joinAll$3)$continuation).L$3;
                iterator = (Iterator)((AwaitKt$joinAll.AwaitKt$joinAll$3)$continuation).L$2;
                $this$forEach$iv = (Iterable)((AwaitKt$joinAll.AwaitKt$joinAll$3)$continuation).L$1;
                $this$joinAll = (Collection)((AwaitKt$joinAll.AwaitKt$joinAll$3)$continuation).L$0;
                ResultKt.throwOnFailure($result);
                break;
            }
            default: {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
        while (true) {
            if (!iterator.hasNext()) {
                return Unit.INSTANCE;
            }
            final Object element$iv = iterator.next();
            final Job it = (Job)element$iv;
            final int n = 0;
            final Job job = it;
            final Continuation continuation = $continuation;
            ((AwaitKt$joinAll.AwaitKt$joinAll$3)$continuation).L$0 = $this$joinAll;
            ((AwaitKt$joinAll.AwaitKt$joinAll$3)$continuation).L$1 = $this$forEach$iv;
            ((AwaitKt$joinAll.AwaitKt$joinAll$3)$continuation).L$2 = iterator;
            ((AwaitKt$joinAll.AwaitKt$joinAll$3)$continuation).L$3 = element$iv;
            ((AwaitKt$joinAll.AwaitKt$joinAll$3)$continuation).L$4 = it;
            ((AwaitKt$joinAll.AwaitKt$joinAll$3)$continuation).label = 1;
            if (job.join(continuation) == coroutine_SUSPENDED) {
                return coroutine_SUSPENDED;
            }
            continue;
        }
    }
}
