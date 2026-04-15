// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 2, d1 = { "\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0004" }, d2 = { "DefaultDelay", "Lkotlinx/coroutines/Delay;", "getDefaultDelay", "()Lkotlinx/coroutines/Delay;", "kotlinx-coroutines-core" })
public final class DefaultExecutorKt
{
    @NotNull
    private static final Delay DefaultDelay;
    
    @NotNull
    public static final Delay getDefaultDelay() {
        return DefaultExecutorKt.DefaultDelay;
    }
    
    static {
        DefaultDelay = DefaultExecutor.INSTANCE;
    }
}
