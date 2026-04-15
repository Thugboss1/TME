// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.slot;

import cofh.api.item.IInventoryContainerItem;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import cofh.core.gui.slot.SlotFalseCopy;

public class SlotSatchelFilter extends SlotFalseCopy
{
    public SlotSatchelFilter(final IInventory inventory, final int index, final int x, final int y) {
        super(inventory, index, x, y);
    }
    
    public boolean func_75214_a(final ItemStack stack) {
        return !(stack.func_77973_b() instanceof IInventoryContainerItem) || ((IInventoryContainerItem)stack.func_77973_b()).getSizeInventory(stack) <= 0;
    }
}
