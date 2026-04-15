// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.items;

import com.zuxelus.energycontrol.items.cards.ItemCardMain;
import net.minecraft.item.ItemStack;
import com.zuxelus.zlib.items.ItemInventory;

public class InventoryCardHolder extends ItemInventory
{
    public InventoryCardHolder(final ItemStack parent, final String name) {
        super(parent, name);
    }
    
    public int func_70302_i_() {
        return 54;
    }
    
    @Override
    public boolean func_94041_b(final int index, final ItemStack stack) {
        return this.isItemValid(index, stack);
    }
    
    public boolean isItemValid(final int index, final ItemStack stack) {
        return ItemCardMain.isCard(stack);
    }
}
