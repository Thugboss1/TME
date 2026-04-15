// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.slots;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;

public class SlotPreview extends Slot
{
    public SlotPreview(final IInventory inventory, final int index, final int x, final int y) {
        super(inventory, index, x, y);
    }
    
    public boolean func_75214_a(final ItemStack stack) {
        return false;
    }
    
    public boolean func_82869_a(final EntityPlayer player) {
        return false;
    }
}
