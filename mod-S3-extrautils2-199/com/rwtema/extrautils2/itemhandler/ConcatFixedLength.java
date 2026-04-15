// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.itemhandler;

import net.minecraftforge.items.IItemHandlerModifiable;
import com.rwtema.extrautils2.utils.ItemStackNonNull;
import net.minecraft.item.ItemStack;
import java.util.Arrays;
import net.minecraftforge.items.IItemHandler;

public class ConcatFixedLength implements IItemHandlerModifiableCompat
{
    final IItemHandler[] handlers;
    final int[] firstSlot;
    final int totalSlots;
    
    public ConcatFixedLength(final IItemHandler... handlers) {
        this.handlers = handlers;
        this.firstSlot = new int[handlers.length];
        int v = 0;
        for (int i = 0; i < handlers.length; ++i) {
            this.firstSlot[i] = v;
            v += handlers[i].getSlots();
        }
        this.totalSlots = v;
    }
    
    public static IItemHandler create(final IItemHandler... handlers) {
        for (final IItemHandler handler : handlers) {
            if (handler.getSlots() != 1) {
                return (IItemHandler)new ConcatFixedLength(handlers);
            }
        }
        return (IItemHandler)new ConcatFixedLengthSingleSlot(handlers);
    }
    
    public int getSlots() {
        return this.totalSlots;
    }
    
    public int getHandlerIndex(final int slot) {
        final int i = Arrays.binarySearch(this.firstSlot, slot);
        return (i >= 0) ? i : (-i - 2);
    }
    
    @ItemStackNonNull
    public ItemStack getStackInSlot(final int slot) {
        final int i = this.getHandlerIndex(slot);
        return this.handlers[i].getStackInSlot(slot - this.firstSlot[i]);
    }
    
    @ItemStackNonNull
    public ItemStack insertItem(final int slot, @ItemStackNonNull final ItemStack stack, final boolean simulate) {
        final int i = this.getHandlerIndex(slot);
        return this.handlers[i].insertItem(slot - this.firstSlot[i], stack, simulate);
    }
    
    @ItemStackNonNull
    public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
        final int i = this.getHandlerIndex(slot);
        return this.handlers[i].extractItem(slot - this.firstSlot[i], amount, simulate);
    }
    
    @Override
    public void setStackInSlot(final int slot, @ItemStackNonNull final ItemStack stack) {
        final int i = this.getHandlerIndex(slot);
        if (this.handlers[i] instanceof IItemHandlerModifiable) {
            ((IItemHandlerModifiable)this.handlers[i]).setStackInSlot(slot - this.firstSlot[i], stack);
            return;
        }
        throw new UnsupportedOperationException();
    }
}
