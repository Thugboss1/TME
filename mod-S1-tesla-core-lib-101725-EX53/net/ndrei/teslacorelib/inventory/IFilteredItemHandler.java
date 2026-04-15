// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.inventory;

import org.jetbrains.annotations.NotNull;
import net.minecraft.item.ItemStack;
import kotlin.Metadata;
import net.minecraftforge.items.IItemHandlerModifiable;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t" }, d2 = { "Lnet/ndrei/teslacorelib/inventory/IFilteredItemHandler;", "Lnet/minecraftforge/items/IItemHandlerModifiable;", "canExtractItem", "", "slot", "", "canInsertItem", "stack", "Lnet/minecraft/item/ItemStack;", "tesla-core-lib" })
public interface IFilteredItemHandler extends IItemHandlerModifiable
{
    boolean canInsertItem(final int p0, @NotNull final ItemStack p1);
    
    boolean canExtractItem(final int p0);
}
