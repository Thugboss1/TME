// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.itemhandler;

import javax.annotation.Nonnull;
import net.minecraftforge.items.ItemHandlerHelper;
import com.rwtema.extrautils2.compatibility.StackHelper;
import com.rwtema.extrautils2.utils.ItemStackNonNull;
import net.minecraft.item.ItemStack;

public abstract class SingleStackHandlerBase implements IItemHandlerModifiableCompat, IItemHandlerUpdate
{
    @ItemStackNonNull
    public abstract ItemStack getStack();
    
    public abstract void setStack(@ItemStackNonNull final ItemStack p0);
    
    @Override
    public void setStackInSlot(final int slot, @ItemStackNonNull final ItemStack stack) {
        if (ItemStack.func_77989_b(this.getStack(), stack)) {
            return;
        }
        this.setStack(stack);
        this.onContentsChanged();
    }
    
    public int getSlots() {
        return 1;
    }
    
    @ItemStackNonNull
    public ItemStack getStackInSlot(final int slot) {
        return this.getStack();
    }
    
    @ItemStackNonNull
    public ItemStack insertItem(final int slot, @ItemStackNonNull ItemStack stack, final boolean simulate) {
        if (StackHelper.isNull(stack) || StackHelper.isEmpty(stack)) {
            return StackHelper.empty();
        }
        int limit = this.getStackLimit(stack);
        if (limit <= 0) {
            return stack;
        }
        final ItemStack curStack = this.getStack();
        if (StackHelper.isNonNull(curStack)) {
            if (!ItemHandlerHelper.canItemStacksStack(stack, curStack)) {
                return stack;
            }
            limit -= StackHelper.getStacksize(curStack);
            if (limit <= 0) {
                return stack;
            }
        }
        final boolean reachedLimit = StackHelper.getStacksize(stack) > limit;
        stack = StackHelper.safeCopy(stack);
        if (!simulate) {
            if (StackHelper.isNull(curStack)) {
                this.setStack(reachedLimit ? ItemHandlerHelper.copyStackWithSize(stack, limit) : stack);
            }
            else {
                StackHelper.increase(curStack, reachedLimit ? limit : StackHelper.getStacksize(stack));
                this.setStack(curStack);
            }
            this.onContentsChanged();
        }
        return reachedLimit ? ItemHandlerHelper.copyStackWithSize(stack, StackHelper.getStacksize(stack) - limit) : StackHelper.empty();
    }
    
    @Override
    public void onChange(final int index) {
        this.onContentsChanged();
    }
    
    @ItemStackNonNull
    public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
        if (amount == 0) {
            return StackHelper.empty();
        }
        final ItemStack existing = this.getStack();
        if (StackHelper.isNull(existing)) {
            return StackHelper.empty();
        }
        final int toExtract = (amount == 1) ? 1 : Math.min(amount, existing.func_77976_d());
        if (StackHelper.getStacksize(existing) <= toExtract) {
            if (!simulate) {
                this.setStack(StackHelper.empty());
                this.onContentsChanged();
            }
            return existing;
        }
        if (!simulate) {
            StackHelper.decrease(existing, toExtract);
            this.setStack(existing);
            this.onContentsChanged();
        }
        return ItemHandlerHelper.copyStackWithSize(existing, toExtract);
    }
    
    protected int getStackLimit(@Nonnull final ItemStack stack) {
        return stack.func_77976_d();
    }
    
    protected void onContentsChanged() {
    }
    
    public boolean canInsertAll(final ItemStack stack) {
        if (StackHelper.isNull(stack)) {
            return false;
        }
        final ItemStack item = this.insertItem(0, stack, true);
        return StackHelper.isNull(item);
    }
    
    public boolean canExtractAll(final int amount) {
        final ItemStack item = this.extractItem(0, amount, true);
        return StackHelper.isNonNull(item) && StackHelper.getStacksize(item) == amount;
    }
    
    public boolean isFull() {
        final ItemStack curStack = this.getStack();
        return StackHelper.isNonNull(curStack) && StackHelper.getStacksize(curStack) >= curStack.func_77976_d();
    }
    
    public boolean isEmpty() {
        final ItemStack curStack = this.getStack();
        return StackHelper.isNull(curStack) || StackHelper.isEmpty(curStack);
    }
    
    public int getStackLevel() {
        final ItemStack curStack = this.getStack();
        return StackHelper.isNull(curStack) ? 0 : StackHelper.getStacksize(curStack);
    }
}
