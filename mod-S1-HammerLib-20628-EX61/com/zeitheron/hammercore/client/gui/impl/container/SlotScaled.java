// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.gui.impl.container;

import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;

public class SlotScaled extends Slot
{
    protected int width;
    protected int height;
    
    public SlotScaled(final IInventory inventoryIn, final int index, final int xPosition, final int yPosition, final int width, final int height) {
        super(inventoryIn, index, xPosition, yPosition);
        this.width = width;
        this.height = height;
    }
    
    public int getWidth() {
        return this.width;
    }
    
    public int getHeight() {
        return this.height;
    }
    
    public boolean func_75214_a(final ItemStack stack) {
        return this.field_75224_c.func_94041_b(this.getSlotIndex(), stack);
    }
}
