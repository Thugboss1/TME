// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib;

import org.jetbrains.annotations.Nullable;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 2, d1 = { "\u0000\u0016\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a@\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u0002\"\b\b\u0001\u0010\u0001*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u0002H\u0002\u0012\u0006\u0012\u0004\u0018\u0001H\u00010\u0006H\u0086\b¢\u0006\u0002\u0010\u0007¨\u0006\b" }, d2 = { "mapFirstOrNull", "R", "T", "", "", "filter", "Lkotlin/Function1;", "(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "tesla-core-lib" })
public final class _magicKt
{
    @Nullable
    public static final <T, R> R mapFirstOrNull(@NotNull final Iterable<? extends T> $receiver, @NotNull final Function1<? super T, ? extends R> filter) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull((Object)filter, "filter");
        final Iterable $receiver$iv = $receiver;
        for (final Object it : $receiver$iv) {
            final Object element$iv = it;
            final Object value = filter.invoke(it);
            if (value != null) {
                return (R)value;
            }
        }
        return null;
    }
}
