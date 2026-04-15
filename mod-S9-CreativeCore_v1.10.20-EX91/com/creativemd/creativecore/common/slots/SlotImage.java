// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.slots;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;

public class SlotImage extends Slot
{
    public SlotImage(final IInventory inventory, final int index, final int x, final int y) {
        super(inventory, index, x, y);
    }
    
    public boolean func_75214_a(final ItemStack stack) {
        this.func_75215_d(stack.func_77946_l());
        return false;
    }
    
    public boolean func_82869_a(final EntityPlayer player) {
        this.func_75215_d((ItemStack)null);
        return false;
    }
}
