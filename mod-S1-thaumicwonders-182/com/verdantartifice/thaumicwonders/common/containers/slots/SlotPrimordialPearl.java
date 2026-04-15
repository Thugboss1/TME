// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.containers.slots;

import thaumcraft.api.items.ItemsTC;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;

public class SlotPrimordialPearl extends Slot
{
    public SlotPrimordialPearl(final IInventory tileEntity, final int index, final int xPosition, final int yPosition) {
        super(tileEntity, index, xPosition, yPosition);
    }
    
    public boolean func_75214_a(final ItemStack stack) {
        return stack != null && !stack.func_190926_b() && stack.func_77973_b() == ItemsTC.primordialPearl && stack.func_77952_i() < 7;
    }
    
    public int func_75219_a() {
        return 1;
    }
}
