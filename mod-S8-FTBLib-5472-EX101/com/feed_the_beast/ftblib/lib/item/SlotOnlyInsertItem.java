// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.item;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import com.feed_the_beast.ftblib.lib.util.InvUtils;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.inventory.Slot;

public class SlotOnlyInsertItem extends Slot
{
    private final IItemHandler itemHandler;
    
    public SlotOnlyInsertItem(final IItemHandler i, final int index, final int xPosition, final int yPosition) {
        super(InvUtils.EMPTY_INVENTORY, index, xPosition, yPosition);
        this.itemHandler = i;
    }
    
    public boolean func_75214_a(final ItemStack stack) {
        return this.itemHandler.insertItem(0, stack, true) != stack;
    }
    
    public ItemStack func_75211_c() {
        return ItemStack.field_190927_a;
    }
    
    public void func_75215_d(final ItemStack stack) {
        if (this.itemHandler.insertItem(this.getSlotIndex(), stack, false) != stack) {
            this.func_75218_e();
        }
    }
    
    public ItemStack func_190901_a(final EntityPlayer thePlayer, final ItemStack stack) {
        return stack;
    }
    
    public void func_75220_a(final ItemStack stack1, final ItemStack stack2) {
    }
    
    public int func_75219_a() {
        return this.itemHandler.getSlotLimit(this.getSlotIndex());
    }
    
    public boolean func_82869_a(final EntityPlayer playerIn) {
        return false;
    }
    
    public ItemStack func_75209_a(final int amount) {
        return ItemStack.field_190927_a;
    }
    
    public boolean isSameInventory(final Slot other) {
        return other instanceof SlotOnlyInsertItem && ((SlotOnlyInsertItem)other).itemHandler == this.itemHandler;
    }
}
