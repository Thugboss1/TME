// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.compatibility;

import org.jetbrains.annotations.NotNull;
import net.minecraft.item.ItemStack;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007" }, d2 = { "Lnet/ndrei/teslacorelib/compatibility/IItemColorDelegate;", "", "getColorFromItemStack", "", "stack", "Lnet/minecraft/item/ItemStack;", "tintIndex", "tesla-core-lib" })
public interface IItemColorDelegate
{
    int getColorFromItemStack(@NotNull final ItemStack p0, final int p1);
}
