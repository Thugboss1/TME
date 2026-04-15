// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.slot;

import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import cofh.core.gui.slot.ISlotValidator;
import net.minecraft.inventory.Slot;

public class SlotSatchelCreative extends Slot
{
    ISlotValidator validator;
    
    public SlotSatchelCreative(final ISlotValidator validator, final IInventory inventory, final int index, final int x, final int y) {
        super(inventory, index, x, y);
        this.validator = validator;
    }
    
    public boolean func_75214_a(final ItemStack stack) {
        return this.validator.isItemValid(stack);
    }
    
    public void func_75215_d(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return;
        }
        stack.func_190920_e(stack.func_77976_d());
        this.field_75224_c.func_70299_a(this.getSlotIndex(), stack);
        this.func_75218_e();
    }
    
    public ItemStack func_75209_a(final int amount) {
        return this.field_75224_c.func_70301_a(this.getSlotIndex()).func_77946_l();
    }
}
