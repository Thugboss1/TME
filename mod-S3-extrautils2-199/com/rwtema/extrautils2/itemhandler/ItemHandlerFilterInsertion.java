// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.itemhandler;

import com.rwtema.extrautils2.compatibility.StackHelper;
import com.rwtema.extrautils2.utils.ItemStackNonNull;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;

public abstract class ItemHandlerFilterInsertion<T extends IItemHandlerModifiableCompat> implements IItemHandlerModifiableCompat
{
    public final T original;
    
    public ItemHandlerFilterInsertion(final T original) {
        this.original = original;
    }
    
    public abstract boolean isValid(@Nonnull final ItemStack p0);
    
    @Override
    public void setStackInSlot(final int slot, @ItemStackNonNull final ItemStack stack) {
        this.original.setStackInSlot(slot, stack);
    }
    
    public int getSlots() {
        return this.original.getSlots();
    }
    
    public ItemStack getStackInSlot(final int slot) {
        return this.original.getStackInSlot(slot);
    }
    
    @ItemStackNonNull
    public ItemStack insertItem(final int slot, @ItemStackNonNull final ItemStack stack, final boolean simulate) {
        if (StackHelper.isNull(stack) || !this.isValid(stack)) {
            return stack;
        }
        return this.original.insertItem(slot, stack, simulate);
    }
    
    @ItemStackNonNull
    public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
        final ItemStack extractItem = this.original.extractItem(slot, amount, simulate);
        if (StackHelper.isNull(extractItem) || this.isValid(extractItem)) {
            return StackHelper.empty();
        }
        return extractItem;
    }
    
    public int getSlotLimit(final int slot) {
        return this.original.getSlotLimit(slot);
    }
    
    public IItemHandlerModifiableCompat getGUIVariant() {
        return new ItemHandlerFilterInsertion<T>(this.original) {
            @Override
            public boolean isValid(@Nonnull final ItemStack stack) {
                return ItemHandlerFilterInsertion.this.isValid(stack);
            }
            
            @Override
            public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
                return this.original.extractItem(slot, amount, simulate);
            }
        };
    }
}
