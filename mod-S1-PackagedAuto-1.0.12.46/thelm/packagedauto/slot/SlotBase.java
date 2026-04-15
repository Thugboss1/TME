// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.slot;

import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;

public class SlotBase extends Slot
{
    public final IInventory inventory;
    
    public SlotBase(final IInventory inventory, final int index, final int xPosition, final int yPosition) {
        super(inventory, index, xPosition, yPosition);
        this.inventory = inventory;
    }
    
    public boolean func_75214_a(final ItemStack stack) {
        return this.inventory.func_94041_b(this.getSlotIndex(), stack);
    }
}
