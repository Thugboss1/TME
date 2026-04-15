// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines.channels;

import org.jetbrains.annotations.Nullable;
import kotlin.Metadata;
import java.util.NoSuchElementException;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005¨\u0006\u0006" }, d2 = { "Lkotlinx/coroutines/channels/ClosedReceiveChannelException;", "Ljava/util/NoSuchElementException;", "Lkotlin/NoSuchElementException;", "message", "", "(Ljava/lang/String;)V", "kotlinx-coroutines-core" })
public final class ClosedReceiveChannelException extends NoSuchElementException
{
    public ClosedReceiveChannelException(@Nullable final String message) {
        super(message);
    }
}
