// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.itemhandler;

import com.rwtema.extrautils2.compatibility.StackHelper;
import com.rwtema.extrautils2.utils.ItemStackNonNull;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandlerModifiable;

public abstract class PublicWrapper implements IItemHandlerModifiableCompat
{
    public final IItemHandlerModifiable handler;
    
    public PublicWrapper(final IItemHandlerModifiable handler) {
        this.handler = handler;
    }
    
    @Override
    public void setStackInSlot(final int slot, @ItemStackNonNull final ItemStack stack) {
        this.handler.setStackInSlot(slot, stack);
    }
    
    public int getSlots() {
        return this.handler.getSlots();
    }
    
    @ItemStackNonNull
    public ItemStack getStackInSlot(final int slot) {
        return this.handler.getStackInSlot(slot);
    }
    
    @ItemStackNonNull
    public ItemStack insertItem(final int slot, @ItemStackNonNull final ItemStack stack, final boolean simulate) {
        return this.handler.insertItem(slot, stack, simulate);
    }
    
    @ItemStackNonNull
    public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
        return this.handler.extractItem(slot, amount, simulate);
    }
    
    public static class Extract extends PublicWrapper
    {
        public Extract(final IItemHandlerModifiable handler) {
            super(handler);
        }
        
        @ItemStackNonNull
        @Override
        public ItemStack insertItem(final int slot, @ItemStackNonNull final ItemStack stack, final boolean simulate) {
            return stack;
        }
    }
    
    public static class Insert extends PublicWrapper
    {
        public Insert(final IItemHandlerModifiable handler) {
            super(handler);
        }
        
        @ItemStackNonNull
        @Override
        public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
            return StackHelper.empty();
        }
    }
}
