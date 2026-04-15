// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.inventory.slot;

import mekanism.common.base.IUpgradeItem;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;

public class SlotMachineUpgrade extends Slot
{
    public SlotMachineUpgrade(final IInventory inventory, final int index, final int x, final int y) {
        super(inventory, index, x, y);
    }
    
    public boolean func_75214_a(final ItemStack itemstack) {
        return itemstack.func_77973_b() instanceof IUpgradeItem;
    }
}
