// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.config;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\n" }, d2 = { "Lnet/ndrei/teslacorelib/config/IModConfigFlagsProvider;", "", "modConfigFlags", "Lnet/ndrei/teslacorelib/config/IModConfigFlags;", "getModConfigFlags", "()Lnet/ndrei/teslacorelib/config/IModConfigFlags;", "getFlag", "", "key", "", "tesla-core-lib" })
public interface IModConfigFlagsProvider
{
    @NotNull
    IModConfigFlags getModConfigFlags();
    
    boolean getFlag(@NotNull final String p0);
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 3)
    public static final class DefaultImpls
    {
        public static boolean getFlag(final IModConfigFlagsProvider $this, @NotNull final String key) {
            Intrinsics.checkParameterIsNotNull((Object)key, "key");
            return $this.getModConfigFlags().getFlag(key);
        }
    }
}
