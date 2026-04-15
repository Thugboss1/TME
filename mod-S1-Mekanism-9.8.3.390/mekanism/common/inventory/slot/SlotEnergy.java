// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.inventory.slot;

import mekanism.common.util.ChargeUtils;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;

public class SlotEnergy
{
    public static class SlotCharge extends Slot
    {
        public SlotCharge(final IInventory inventory, final int index, final int x, final int y) {
            super(inventory, index, x, y);
        }
        
        public boolean func_75214_a(final ItemStack itemstack) {
            return ChargeUtils.canBeCharged(itemstack);
        }
    }
    
    public static class SlotDischarge extends Slot
    {
        public SlotDischarge(final IInventory inventory, final int index, final int x, final int y) {
            super(inventory, index, x, y);
        }
        
        public boolean func_75214_a(final ItemStack itemstack) {
            return ChargeUtils.canBeDischarged(itemstack);
        }
    }
}
