// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.item;

import net.minecraftforge.items.ItemHandlerHelper;
import java.util.Arrays;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandlerModifiable;

public class ItemStackArrayHandler implements IItemHandlerModifiable
{
    public final ItemStack[] items;
    
    public ItemStackArrayHandler(final int size) {
        Arrays.fill(this.items = new ItemStack[size], ItemStack.field_190927_a);
    }
    
    public int getSlots() {
        return this.items.length;
    }
    
    public ItemStack getStackInSlot(final int slot) {
        return this.items[slot];
    }
    
    public void setStackInSlot(final int slot, final ItemStack stack) {
        this.items[slot] = stack;
    }
    
    public ItemStack insertItem(final int slot, final ItemStack stack, final boolean simulate) {
        if (stack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        if (!this.isItemValid(slot, stack)) {
            return stack;
        }
        final ItemStack existing = this.items[slot];
        int limit = this.getStackLimit(slot, stack);
        if (!existing.func_190926_b()) {
            if (!ItemHandlerHelper.canItemStacksStack(stack, existing)) {
                return stack;
            }
            limit -= existing.func_190916_E();
        }
        if (limit <= 0) {
            return stack;
        }
        final boolean reachedLimit = stack.func_190916_E() > limit;
        if (!simulate) {
            if (existing.func_190926_b()) {
                this.items[slot] = (reachedLimit ? ItemHandlerHelper.copyStackWithSize(stack, limit) : stack);
            }
            else {
                existing.func_190917_f(reachedLimit ? limit : stack.func_190916_E());
            }
            this.markDirty(slot);
        }
        return reachedLimit ? ItemHandlerHelper.copyStackWithSize(stack, stack.func_190916_E() - limit) : ItemStack.field_190927_a;
    }
    
    public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
        if (amount == 0) {
            return ItemStack.field_190927_a;
        }
        final ItemStack existing = this.items[slot];
        if (existing.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        final int toExtract = Math.min(amount, existing.func_77976_d());
        if (existing.func_190916_E() <= toExtract) {
            if (!simulate) {
                this.items[slot] = ItemStack.field_190927_a;
                this.markDirty(slot);
            }
            return existing;
        }
        if (!simulate) {
            this.items[slot] = ItemHandlerHelper.copyStackWithSize(existing, existing.func_190916_E() - toExtract);
            this.markDirty(slot);
        }
        return ItemHandlerHelper.copyStackWithSize(existing, toExtract);
    }
    
    protected int getStackLimit(final int slot, final ItemStack stack) {
        return Math.min(this.getSlotLimit(slot), stack.func_77976_d());
    }
    
    public int getSlotLimit(final int slot) {
        return 64;
    }
    
    public boolean isItemValid(final int slot, final ItemStack stack) {
        return true;
    }
    
    public void markDirty(final int slot) {
    }
}
