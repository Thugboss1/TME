// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.slots;

import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;

public class SlotStackLimit extends Slot
{
    public int stackLimit;
    
    public SlotStackLimit(final IInventory inventoryIn, final int index, final int xPosition, final int yPosition, final int stackLimit) {
        super(inventoryIn, index, xPosition, yPosition);
        this.stackLimit = stackLimit;
    }
    
    public int func_75219_a() {
        return Math.min(super.func_75219_a(), this.stackLimit);
    }
}
