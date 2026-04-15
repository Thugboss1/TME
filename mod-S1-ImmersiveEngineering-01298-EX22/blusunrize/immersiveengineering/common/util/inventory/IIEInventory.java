// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.inventory;

import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;

public interface IIEInventory
{
    NonNullList<ItemStack> getInventory();
    
    boolean isStackValid(final int p0, final ItemStack p1);
    
    int getSlotLimit(final int p0);
    
    void doGraphicalUpdates(final int p0);
    
    default NonNullList<ItemStack> getDroppedItems() {
        return this.getInventory();
    }
    
    default int getComparatedSize() {
        return (this.getInventory() != null) ? this.getInventory().size() : 0;
    }
}
