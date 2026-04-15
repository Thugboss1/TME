// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.gui;

import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.inventory.Slot;

public class SlotArmor extends Slot
{
    EntityEquipmentSlot type;
    
    public SlotArmor(final IInventory inv, final int index, final int xPos, final int yPos, final EntityEquipmentSlot type) {
        super(inv, index, xPos, yPos);
        this.type = type;
    }
    
    public boolean func_75214_a(final ItemStack stack) {
        if (stack.func_77973_b() instanceof ItemArmor) {
            final ItemArmor armor = (ItemArmor)stack.func_77973_b();
            if (armor.field_77881_a == this.type) {
                return true;
            }
        }
        return false;
    }
}
