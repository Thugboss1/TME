// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.slot;

import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;

public class SlotRadioactive extends Slot
{
    public SlotRadioactive(final IInventory inventory, final int index, final int x, final int y) {
        super(inventory, index, x, y);
    }
    
    public boolean func_75214_a(final ItemStack stack) {
        return this.field_75224_c.func_94041_b(this.field_75222_d, stack);
    }
}
