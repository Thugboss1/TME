// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.inventory.slot;

import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;

public class SlotOutput extends Slot
{
    public SlotOutput(final IInventory inventory, final int index, final int x, final int y) {
        super(inventory, index, x, y);
    }
    
    public boolean func_75214_a(final ItemStack itemstack) {
        return false;
    }
}
