// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.slots;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.Slot;

public class SlotOutput extends Slot
{
    public ItemStack stack;
    
    public SlotOutput(final IInventory inventory, final int index, final int x, final int y) {
        super(inventory, index, x, y);
    }
    
    public boolean func_82869_a(final EntityPlayer player) {
        if (this.func_75216_d()) {
            this.stack = this.func_75211_c().func_77946_l();
        }
        else {
            this.stack = null;
        }
        return true;
    }
    
    public boolean func_75214_a(final ItemStack stack) {
        return false;
    }
}
