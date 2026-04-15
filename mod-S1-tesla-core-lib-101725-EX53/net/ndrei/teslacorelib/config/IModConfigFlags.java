// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.config;

import net.minecraftforge.common.config.Configuration;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&J\u0018\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\tH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u000e" }, d2 = { "Lnet/ndrei/teslacorelib/config/IModConfigFlags;", "", "configuration", "Lnet/minecraftforge/common/config/Configuration;", "getConfiguration", "()Lnet/minecraftforge/common/config/Configuration;", "checkIfConfigChanged", "", "getFlag", "", "key", "", "setDefaultFlag", "value", "tesla-core-lib" })
public interface IModConfigFlags
{
    boolean setDefaultFlag(@NotNull final String p0, final boolean p1);
    
    boolean getFlag(@NotNull final String p0);
    
    @NotNull
    Configuration getConfiguration();
    
    void checkIfConfigChanged();
}
