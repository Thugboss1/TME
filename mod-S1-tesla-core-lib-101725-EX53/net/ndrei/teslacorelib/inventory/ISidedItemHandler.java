// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.inventory;

import org.jetbrains.annotations.NotNull;
import net.minecraft.util.EnumFacing;
import kotlin.Metadata;
import net.minecraftforge.items.IItemHandler;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006" }, d2 = { "Lnet/ndrei/teslacorelib/inventory/ISidedItemHandler;", "Lnet/minecraftforge/items/IItemHandler;", "getSlotsForFace", "", "side", "Lnet/minecraft/util/EnumFacing;", "tesla-core-lib" })
public interface ISidedItemHandler extends IItemHandler
{
    @NotNull
    int[] getSlotsForFace(@NotNull final EnumFacing p0);
}
