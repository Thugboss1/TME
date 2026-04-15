// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.capabilities.inventory;

import net.minecraft.util.EnumFacing;
import net.ndrei.teslacorelib.inventory.BoundingRectangle;
import net.minecraft.item.EnumDyeColor;
import org.jetbrains.annotations.NotNull;
import net.ndrei.teslacorelib.inventory.ColoredItemHandlerInfo;
import java.util.List;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J \u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH&J(\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H&J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0004H&J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00032\u0006\u0010\u000b\u001a\u00020\fH&J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0013H&J\u0010\u0010\u0017\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fH&J\u001e\u0010\u0018\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00130\u0003H&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u001a" }, d2 = { "Lnet/ndrei/teslacorelib/capabilities/inventory/ISidedItemHandlerConfig;", "", "coloredInfo", "", "Lnet/ndrei/teslacorelib/inventory/ColoredItemHandlerInfo;", "getColoredInfo", "()Ljava/util/List;", "addColoredInfo", "", "name", "", "color", "Lnet/minecraft/item/EnumDyeColor;", "highlight", "Lnet/ndrei/teslacorelib/inventory/BoundingRectangle;", "index", "", "info", "getSidesForColor", "Lnet/minecraft/util/EnumFacing;", "isSideSet", "", "side", "removeColoredInfo", "setSidesForColor", "sides", "tesla-core-lib" })
public interface ISidedItemHandlerConfig
{
    @NotNull
    List<ColoredItemHandlerInfo> getColoredInfo();
    
    void addColoredInfo(@NotNull final String p0, @NotNull final EnumDyeColor p1, @NotNull final BoundingRectangle p2);
    
    void addColoredInfo(@NotNull final String p0, @NotNull final EnumDyeColor p1, @NotNull final BoundingRectangle p2, final int p3);
    
    void addColoredInfo(@NotNull final ColoredItemHandlerInfo p0);
    
    @NotNull
    List<EnumFacing> getSidesForColor(@NotNull final EnumDyeColor p0);
    
    void setSidesForColor(@NotNull final EnumDyeColor p0, @NotNull final List<? extends EnumFacing> p1);
    
    boolean isSideSet(@NotNull final EnumDyeColor p0, @NotNull final EnumFacing p1);
    
    void removeColoredInfo(@NotNull final EnumDyeColor p0);
}
