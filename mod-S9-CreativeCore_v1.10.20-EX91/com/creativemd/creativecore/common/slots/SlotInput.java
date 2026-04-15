// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.slots;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import com.creativemd.creativecore.common.utils.stack.InfoStack;
import net.minecraft.inventory.Slot;

public class SlotInput extends Slot
{
    public InfoStack input;
    
    public SlotInput(final IInventory inventory, final int index, final int x, final int y, final InfoStack input) {
        super(inventory, index, x, y);
        this.input = input;
    }
    
    public boolean func_82869_a(final EntityPlayer player) {
        return true;
    }
    
    public boolean func_75214_a(final ItemStack stack) {
        return this.input != null && this.input.isInstanceIgnoreSize(stack);
    }
}
