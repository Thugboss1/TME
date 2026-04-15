// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.zlib.containers.slots;

import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;

public class SlotFilter extends Slot
{
    public SlotFilter(final IInventory inventory, final int slotIndex, final int x, final int y) {
        super(inventory, slotIndex, x, y);
    }
    
    public boolean func_75214_a(final ItemStack itemStack) {
        if (this.field_75224_c instanceof ISlotItemFilter) {
            return ((ISlotItemFilter)this.field_75224_c).isItemValid(this.getSlotIndex(), itemStack);
        }
        return super.func_75214_a(itemStack);
    }
}
