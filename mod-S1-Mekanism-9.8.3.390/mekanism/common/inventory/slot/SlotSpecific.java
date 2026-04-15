// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.inventory.slot;

import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.Item;
import net.minecraft.inventory.Slot;

public class SlotSpecific extends Slot
{
    private Class<? extends Item> itemClass;
    
    public SlotSpecific(final IInventory inventory, final int index, final int x, final int y, final Class<? extends Item> c) {
        super(inventory, index, x, y);
        this.itemClass = c;
    }
    
    public boolean func_75214_a(final ItemStack itemstack) {
        return this.itemClass.equals(itemstack.func_77973_b().getClass()) || this.itemClass.isInstance(itemstack.func_77973_b());
    }
}
