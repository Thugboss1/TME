// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.util;

import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;

public class InsertOnlyItemHandler implements IItemHandler
{
    private final IItemHandler delegate;
    
    public InsertOnlyItemHandler(final IItemHandler delegate) {
        this.delegate = delegate;
    }
    
    public int getSlots() {
        return this.delegate.getSlots();
    }
    
    public ItemStack getStackInSlot(final int slot) {
        return this.delegate.getStackInSlot(slot);
    }
    
    public ItemStack insertItem(final int slot, final ItemStack stack, final boolean simulate) {
        return this.delegate.insertItem(slot, stack, simulate);
    }
    
    public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
        return ItemStack.field_190927_a;
    }
    
    public int getSlotLimit(final int slot) {
        return this.delegate.getSlotLimit(slot);
    }
    
    public boolean isItemValid(final int slot, final ItemStack stack) {
        return this.delegate.isItemValid(slot, stack);
    }
}
