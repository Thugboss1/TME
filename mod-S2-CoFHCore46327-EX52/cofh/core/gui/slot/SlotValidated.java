// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.slot;

import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;

public class SlotValidated extends Slot
{
    ISlotValidator validator;
    
    public SlotValidated(final ISlotValidator validator, final IInventory inventory, final int index, final int x, final int y) {
        super(inventory, index, x, y);
        this.validator = validator;
    }
    
    public boolean func_75214_a(final ItemStack stack) {
        return this.validator.isItemValid(stack);
    }
}
