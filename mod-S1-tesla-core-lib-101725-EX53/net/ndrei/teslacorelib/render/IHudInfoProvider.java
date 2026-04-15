// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.render;

import org.jetbrains.annotations.NotNull;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import net.minecraft.util.EnumFacing;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&¨\u0006\u0007" }, d2 = { "Lnet/ndrei/teslacorelib/render/IHudInfoProvider;", "", "getHudLines", "", "Lnet/ndrei/teslacorelib/render/HudInfoLine;", "face", "Lnet/minecraft/util/EnumFacing;", "tesla-core-lib" })
public interface IHudInfoProvider
{
    @NotNull
    List<HudInfoLine> getHudLines(@Nullable final EnumFacing p0);
}
