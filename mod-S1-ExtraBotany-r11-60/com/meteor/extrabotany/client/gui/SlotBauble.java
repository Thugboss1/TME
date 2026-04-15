// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.gui;

import baubles.api.IBauble;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;

public class SlotBauble extends Slot
{
    public SlotBauble(final IInventory inv, final int index, final int xPos, final int yPos) {
        super(inv, index, xPos, yPos);
    }
    
    public boolean func_75214_a(final ItemStack stack) {
        return stack.func_77973_b() instanceof IBauble;
    }
}
