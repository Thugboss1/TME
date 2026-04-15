// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.util.collectionUtils;

import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import java.util.Collection;

public final class ScopeUtilsKt
{
    @Nullable
    public static final <T> Collection<T> concat(@Nullable final Collection<? extends T> $this$concat, @NotNull final Collection<? extends T> collection) {
        Intrinsics.checkParameterIsNotNull(collection, "collection");
        if (collection.isEmpty()) {
            return (Collection<T>)$this$concat;
        }
        if ($this$concat == null) {
            return (Collection<T>)collection;
        }
        if ($this$concat instanceof LinkedHashSet) {
            ((LinkedHashSet)$this$concat).addAll(collection);
            return (Collection<T>)$this$concat;
        }
        final LinkedHashSet result = new LinkedHashSet((Collection<? extends E>)$this$concat);
        result.addAll(collection);
        return result;
    }
}
