// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u001a\u001f\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002¢\u0006\u0002\u0010\u0004\u001a\u001e\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¨\u0006\u0007" }, d2 = { "CompletableDeferred", "Lkotlinx/coroutines/CompletableDeferred;", "T", "value", "(Ljava/lang/Object;)Lkotlinx/coroutines/CompletableDeferred;", "parent", "Lkotlinx/coroutines/Job;", "kotlinx-coroutines-core" })
public final class CompletableDeferredKt
{
    @NotNull
    public static final <T> CompletableDeferred<T> CompletableDeferred(@Nullable final Job parent) {
        return new CompletableDeferredImpl<T>(parent);
    }
    
    @NotNull
    public static final <T> CompletableDeferred<T> CompletableDeferred(final T value) {
        final CompletableDeferredImpl $this$apply = new CompletableDeferredImpl(null);
        final int n = 0;
        $this$apply.complete(value);
        return $this$apply;
    }
}
