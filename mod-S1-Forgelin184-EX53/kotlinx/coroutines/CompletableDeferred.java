// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.functions.Function2;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.DeprecationLevel;
import kotlin.Deprecated;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0000\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH&¨\u0006\n" }, d2 = { "Lkotlinx/coroutines/CompletableDeferred;", "T", "Lkotlinx/coroutines/Deferred;", "complete", "", "value", "(Ljava/lang/Object;)Z", "completeExceptionally", "exception", "", "kotlinx-coroutines-core" })
public interface CompletableDeferred<T> extends Deferred<T>
{
    boolean complete(final T p0);
    
    boolean completeExceptionally(@NotNull final Throwable p0);
    
    @Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 3)
    public static final class DefaultImpls
    {
        @Deprecated(message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.", level = DeprecationLevel.ERROR)
        @NotNull
        @java.lang.Deprecated
        public static <T> Job plus(final CompletableDeferred<T> $this, @NotNull final Job other) {
            Intrinsics.checkParameterIsNotNull(other, "other");
            return Deferred.DefaultImpls.plus((Deferred<?>)$this, other);
        }
        
        @NotNull
        public static <T> CoroutineContext plus(final CompletableDeferred<T> $this, @NotNull final CoroutineContext context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            return Deferred.DefaultImpls.plus((Deferred<?>)$this, context);
        }
        
        public static <T, R> R fold(final CompletableDeferred<T> $this, final R initial, @NotNull final Function2<? super R, ? super Element, ? extends R> operation) {
            Intrinsics.checkParameterIsNotNull(operation, "operation");
            return Deferred.DefaultImpls.fold((Deferred<?>)$this, initial, operation);
        }
        
        @Nullable
        public static <T, E extends Element> E get(final CompletableDeferred<T> $this, @NotNull final CoroutineContext.Key<E> key) {
            Intrinsics.checkParameterIsNotNull(key, "key");
            return Deferred.DefaultImpls.get((Deferred<?>)$this, key);
        }
        
        @NotNull
        public static <T> CoroutineContext minusKey(final CompletableDeferred<T> $this, @NotNull final CoroutineContext.Key<?> key) {
            Intrinsics.checkParameterIsNotNull(key, "key");
            return Deferred.DefaultImpls.minusKey((Deferred<?>)$this, key);
        }
    }
}
