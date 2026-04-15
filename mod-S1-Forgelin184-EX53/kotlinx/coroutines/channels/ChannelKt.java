// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.channels;

import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u001a\u001c\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005" }, d2 = { "Channel", "Lkotlinx/coroutines/channels/Channel;", "E", "capacity", "", "kotlinx-coroutines-core" })
public final class ChannelKt
{
    @NotNull
    public static final <E> Channel<E> Channel(final int capacity) {
        return switch (capacity) {
            case 0 -> new RendezvousChannel<E>();
            case Integer.MAX_VALUE -> new LinkedListChannel<E>();
            case -1 -> new ConflatedChannel<E>();
            case -2 -> new ArrayChannel<E>(Channel.Factory.getCHANNEL_DEFAULT_CAPACITY$kotlinx_coroutines_core());
            default -> new ArrayChannel<E>(capacity);
        };
    }
}
