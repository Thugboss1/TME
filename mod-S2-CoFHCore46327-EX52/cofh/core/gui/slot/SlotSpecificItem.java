// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.slot;

import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import cofh.core.inventory.ComparableItemStack;
import net.minecraft.inventory.Slot;

public class SlotSpecificItem extends Slot
{
    protected final ComparableItemStack stack;
    protected int slotStackLimit;
    
    public SlotSpecificItem(final IInventory inventory, final int index, final int x, final int y, final ItemStack stack) {
        super(inventory, index, x, y);
        this.slotStackLimit = -1;
        this.stack = new ComparableItemStack(stack);
    }
    
    public boolean func_75214_a(final ItemStack stack) {
        return this.stack.isItemEqual(new ComparableItemStack(stack));
    }
    
    public SlotSpecificItem setSlotStackLimit(final int slotStackLimit) {
        this.slotStackLimit = slotStackLimit;
        return this;
    }
    
    public int func_75219_a() {
        return (this.slotStackLimit <= 0) ? this.field_75224_c.func_70297_j_() : this.slotStackLimit;
    }
}
