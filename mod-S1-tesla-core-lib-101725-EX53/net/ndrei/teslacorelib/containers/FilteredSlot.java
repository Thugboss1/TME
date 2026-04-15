// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.containers;

import net.minecraftforge.items.IItemHandler;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import net.minecraft.item.ItemStack;
import net.ndrei.teslacorelib.inventory.IFilteredItemHandler;
import kotlin.Metadata;
import net.minecraftforge.items.SlotItemHandler;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r" }, d2 = { "Lnet/ndrei/teslacorelib/containers/FilteredSlot;", "Lnet/minecraftforge/items/SlotItemHandler;", "handler", "Lnet/ndrei/teslacorelib/inventory/IFilteredItemHandler;", "index", "", "xPosition", "yPosition", "(Lnet/ndrei/teslacorelib/inventory/IFilteredItemHandler;III)V", "isItemValid", "", "stack", "Lnet/minecraft/item/ItemStack;", "tesla-core-lib" })
public final class FilteredSlot extends SlotItemHandler
{
    private final IFilteredItemHandler handler;
    
    public boolean func_75214_a(@NotNull final ItemStack stack) {
        Intrinsics.checkParameterIsNotNull((Object)stack, "stack");
        return this.handler.canInsertItem(this.getSlotIndex(), stack);
    }
    
    public FilteredSlot(@NotNull final IFilteredItemHandler handler, final int index, final int xPosition, final int yPosition) {
        Intrinsics.checkParameterIsNotNull((Object)handler, "handler");
        super((IItemHandler)handler, index, xPosition, yPosition);
        this.handler = handler;
    }
}
