// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.slot;

import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;

public class SlotRemoveOnly extends SlotBase
{
    public SlotRemoveOnly(final IInventory inventory, final int index, final int x, final int y) {
        super(inventory, index, x, y);
    }
    
    @Override
    public boolean func_75214_a(final ItemStack stack) {
        return false;
    }
}
