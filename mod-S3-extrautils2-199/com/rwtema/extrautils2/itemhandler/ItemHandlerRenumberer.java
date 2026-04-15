// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.itemhandler;

import com.rwtema.extrautils2.utils.ItemStackNonNull;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;

public abstract class ItemHandlerRenumberer implements IItemHandlerCompat
{
    final IItemHandler base;
    
    protected ItemHandlerRenumberer(final IItemHandler base) {
        this.base = base;
    }
    
    public abstract int getRenumberedSlots(final int p0, final int p1);
    
    public int getRenumberedSlot(final int slot) {
        return this.getRenumberedSlots(slot, this.getSlots());
    }
    
    @Override
    public int getSlots() {
        return this.base.getSlots();
    }
    
    @Nonnull
    @ItemStackNonNull
    @Override
    public ItemStack getStackInSlot(final int slot) {
        return this.base.getStackInSlot(this.getRenumberedSlot(slot));
    }
    
    @Nonnull
    @ItemStackNonNull
    @Override
    public ItemStack insertItem(final int slot, @Nonnull final ItemStack stack, final boolean simulate) {
        return this.base.insertItem(this.getRenumberedSlot(slot), stack, simulate);
    }
    
    @Nonnull
    @ItemStackNonNull
    @Override
    public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
        return this.base.extractItem(this.getRenumberedSlot(slot), amount, simulate);
    }
}
