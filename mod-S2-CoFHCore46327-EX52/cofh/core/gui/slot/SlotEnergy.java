// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.slot;

import cofh.core.util.helpers.EnergyHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;

public class SlotEnergy extends Slot
{
    public SlotEnergy(final IInventory inventory, final int index, final int x, final int y) {
        super(inventory, index, x, y);
    }
    
    public boolean func_75214_a(final ItemStack stack) {
        return EnergyHelper.isEnergyContainerItem(stack) || EnergyHelper.isEnergyHandler(stack);
    }
}
