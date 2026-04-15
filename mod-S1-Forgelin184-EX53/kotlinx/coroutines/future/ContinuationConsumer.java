// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.future;

import kotlin.ResultKt;
import java.util.concurrent.CompletionException;
import kotlin.Result;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.JvmField;
import kotlin.coroutines.Continuation;
import kotlin.Metadata;
import java.util.function.BiConsumer;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u0012\u0012\u0006\u0012\u0004\u0018\u0001H\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002B\u0015\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J!\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00018\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0002\u0010\u000bR\u001a\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\f" }, d2 = { "Lkotlinx/coroutines/future/ContinuationConsumer;", "T", "Ljava/util/function/BiConsumer;", "", "cont", "Lkotlin/coroutines/Continuation;", "(Lkotlin/coroutines/Continuation;)V", "accept", "", "result", "exception", "(Ljava/lang/Object;Ljava/lang/Throwable;)V", "kotlinx-coroutines-jdk8" })
final class ContinuationConsumer<T> implements BiConsumer<T, Throwable>
{
    @JvmField
    @Nullable
    public volatile Continuation<? super T> cont;
    
    @Override
    public void accept(@Nullable final T result, @Nullable final Throwable exception) {
        final Continuation<? super T> cont2 = this.cont;
        if (cont2 != null) {
            final Continuation cont = cont2;
            if (exception == null) {
                final Continuation continuation = cont;
                final Result.Companion companion = Result.Companion;
                continuation.resumeWith(Result.constructor-impl(result));
            }
            else {
                final Continuation continuation2 = cont;
                Throwable t = exception;
                if (!(exception instanceof CompletionException)) {
                    t = null;
                }
                final CompletionException ex = (CompletionException)t;
                Throwable cause;
                if (ex == null || (cause = ex.getCause()) == null) {
                    cause = exception;
                }
                final Throwable exception2 = cause;
                final Continuation continuation3 = continuation2;
                final Result.Companion companion2 = Result.Companion;
                continuation3.resumeWith(Result.constructor-impl(ResultKt.createFailure(exception2)));
            }
        }
    }
    
    public ContinuationConsumer(@Nullable final Continuation<? super T> cont) {
        this.cont = cont;
    }
}
