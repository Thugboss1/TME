// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.itemhandler;

import com.rwtema.extrautils2.compatibility.StackHelper;
import com.rwtema.extrautils2.utils.ItemStackNonNull;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;

public class ItemHandlerReadOnly implements IItemHandlerCompat
{
    IItemHandler handler;
    
    @Override
    public int getSlots() {
        return this.handler.getSlots();
    }
    
    @ItemStackNonNull
    @Override
    public ItemStack getStackInSlot(final int slot) {
        return this.handler.getStackInSlot(slot);
    }
    
    @ItemStackNonNull
    @Override
    public ItemStack insertItem(final int slot, @ItemStackNonNull final ItemStack stack, final boolean simulate) {
        return stack;
    }
    
    @ItemStackNonNull
    @Override
    public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
        return StackHelper.empty();
    }
}
