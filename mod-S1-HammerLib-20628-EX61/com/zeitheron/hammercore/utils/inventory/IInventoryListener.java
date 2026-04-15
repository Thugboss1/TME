// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.inventory;

import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;

public interface IInventoryListener
{
    void slotChange(final int p0, final ItemStack p1);
    
    default IInventory getInventory() {
        return null;
    }
}
