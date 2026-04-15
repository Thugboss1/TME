// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.inventory;

import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;

public class SlotCheckValid extends Slot
{
    public SlotCheckValid(final IInventory inventory, final int id, final int x, final int y) {
        super(inventory, id, x, y);
    }
    
    public boolean func_75214_a(final ItemStack stack) {
        return this.field_75224_c.func_94041_b(this.getSlotIndex(), stack);
    }
}
