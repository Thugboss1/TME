// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.itemhandler;

import com.rwtema.extrautils2.utils.ItemStackNonNull;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;

public class ConcatFixedLengthSingleSlot implements IItemHandlerCompat
{
    IItemHandler[] slotHandlers;
    
    public ConcatFixedLengthSingleSlot(final IItemHandler... handlers) {
        this.slotHandlers = handlers;
    }
    
    @Override
    public int getSlots() {
        return this.slotHandlers.length;
    }
    
    @ItemStackNonNull
    @Override
    public ItemStack getStackInSlot(final int slot) {
        return this.slotHandlers[slot].getStackInSlot(0);
    }
    
    @ItemStackNonNull
    @Override
    public ItemStack insertItem(final int slot, @ItemStackNonNull final ItemStack stack, final boolean simulate) {
        return this.slotHandlers[slot].insertItem(0, stack, simulate);
    }
    
    @ItemStackNonNull
    @Override
    public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
        return this.slotHandlers[slot].extractItem(0, amount, simulate);
    }
}
