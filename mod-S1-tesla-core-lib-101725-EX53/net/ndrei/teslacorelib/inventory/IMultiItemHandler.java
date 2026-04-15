// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.inventory;

import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import net.minecraftforge.items.IItemHandler;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0003H&J \u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&J\u0012\u0010\r\u001a\u0004\u0018\u00010\u00012\u0006\u0010\b\u001a\u00020\u0003H&J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0003H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0010" }, d2 = { "Lnet/ndrei/teslacorelib/inventory/IMultiItemHandler;", "Lnet/ndrei/teslacorelib/inventory/IFilteredItemHandler;", "inventories", "", "getInventories", "()I", "canExtractItem", "", "inventory", "slot", "canInsertItem", "stack", "Lnet/minecraft/item/ItemStack;", "getFilteredInventory", "getInventory", "Lnet/minecraftforge/items/IItemHandler;", "tesla-core-lib" })
public interface IMultiItemHandler extends IFilteredItemHandler
{
    int getInventories();
    
    @NotNull
    IItemHandler getInventory(final int p0);
    
    @Nullable
    IFilteredItemHandler getFilteredInventory(final int p0);
    
    boolean canInsertItem(final int p0, final int p1, @NotNull final ItemStack p2);
    
    boolean canExtractItem(final int p0, final int p1);
}
