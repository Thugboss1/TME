// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.render;

import org.jetbrains.annotations.NotNull;
import net.ndrei.teslacorelib.utils.BlockCube;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006" }, d2 = { "Lnet/ndrei/teslacorelib/render/IWorkAreaProvider;", "", "getWorkArea", "Lnet/ndrei/teslacorelib/utils/BlockCube;", "getWorkAreaColor", "", "tesla-core-lib" })
public interface IWorkAreaProvider
{
    @NotNull
    BlockCube getWorkArea();
    
    int getWorkAreaColor();
}
