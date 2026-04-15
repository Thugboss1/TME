// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.container;

import net.minecraft.item.ItemStack;

public interface ICustomInventory
{
    ItemStack[] getInventorySlots(final int p0);
    
    int getSlotStackLimit(final int p0);
    
    void onSlotUpdate(final int p0);
}
