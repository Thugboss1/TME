// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.itemhandler;

import net.minecraftforge.items.ItemHandlerHelper;
import com.rwtema.extrautils2.compatibility.StackHelper;
import com.rwtema.extrautils2.utils.ItemStackNonNull;
import net.minecraft.item.ItemStack;

public abstract class ItemStackHandlerBase implements IItemHandlerCompat, IItemHandlerModifiableCompat
{
    @ItemStackNonNull
    public abstract ItemStack getStack(final int p0);
    
    public abstract void setStack(final int p0, final ItemStack p1);
    
    @Override
    public void setStackInSlot(final int slot, @ItemStackNonNull final ItemStack stack) {
        if (ItemStack.func_77989_b(this.getStack(slot), stack)) {
            return;
        }
        this.setStack(slot, stack);
        this.onContentsChanged(slot);
    }
    
    @ItemStackNonNull
    @Override
    public ItemStack getStackInSlot(final int slot) {
        return this.getStack(slot);
    }
    
    @ItemStackNonNull
    @Override
    public ItemStack insertItem(final int slot, @ItemStackNonNull final ItemStack stack, final boolean simulate) {
        if (StackHelper.isNull(stack) || StackHelper.isEmpty(stack)) {
            return StackHelper.empty();
        }
        final ItemStack existing = this.getStack(slot);
        int limit = this.getStackLimit(slot, stack);
        if (StackHelper.isNonNull(existing)) {
            if (!ItemHandlerHelper.canItemStacksStack(stack, existing)) {
                return stack;
            }
            limit -= StackHelper.getStacksize(existing);
        }
        if (limit <= 0) {
            return stack;
        }
        final boolean reachedLimit = StackHelper.getStacksize(stack) > limit;
        if (!simulate) {
            if (StackHelper.isNull(existing)) {
                this.setStack(slot, reachedLimit ? ItemHandlerHelper.copyStackWithSize(stack, limit) : stack);
            }
            else {
                StackHelper.increase(existing, reachedLimit ? limit : StackHelper.getStacksize(stack));
                this.setStack(slot, existing);
            }
            this.onContentsChanged(slot);
        }
        return reachedLimit ? ItemHandlerHelper.copyStackWithSize(stack, StackHelper.getStacksize(stack) - limit) : StackHelper.empty();
    }
    
    @ItemStackNonNull
    @Override
    public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
        if (amount == 0) {
            return StackHelper.empty();
        }
        final ItemStack existing = this.getStack(slot);
        if (StackHelper.isNull(existing)) {
            return StackHelper.empty();
        }
        final int toExtract = Math.min(amount, existing.func_77976_d());
        if (StackHelper.getStacksize(existing) <= toExtract) {
            if (!simulate) {
                this.setStack(slot, null);
                this.onContentsChanged(slot);
            }
            return existing;
        }
        if (!simulate) {
            this.setStack(slot, ItemHandlerHelper.copyStackWithSize(existing, StackHelper.getStacksize(existing) - toExtract));
            this.onContentsChanged(slot);
        }
        return ItemHandlerHelper.copyStackWithSize(existing, toExtract);
    }
    
    protected int getStackLimit(final int slot, final ItemStack stack) {
        return stack.func_77976_d();
    }
    
    protected void onContentsChanged(final int slot) {
    }
}
