// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.inventory;

import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;

public class SlotRestricted extends Slot
{
    public SlotRestricted(final IInventory inventory, final int slotIndex, final int xDisplayPosition, final int yDisplayPosition) {
        super(inventory, slotIndex, xDisplayPosition, yDisplayPosition);
    }
    
    public boolean func_75214_a(@Nonnull final ItemStack stack) {
        return this.field_75224_c.func_94041_b(this.getSlotIndex(), stack);
    }
}
