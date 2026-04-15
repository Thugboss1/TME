// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.zlib.tileentities;

import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;

public abstract class TileEntityItemHandler extends TileEntityInventory implements IItemHandler
{
    public TileEntityItemHandler(final String name) {
        super(name);
    }
    
    public int getSlots() {
        return this.func_70302_i_();
    }
    
    public ItemStack insertItem(final int slot, final ItemStack stack, final boolean simulate) {
        if (stack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        if (!this.isItemValid(slot, stack)) {
            return stack;
        }
        final ItemStack existing = this.func_70301_a(slot);
        int limit = Math.min(this.getSlotLimit(slot), stack.func_77976_d());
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
                this.inventory.set(slot, (Object)(reachedLimit ? ItemHandlerHelper.copyStackWithSize(stack, limit) : stack));
            }
            else {
                existing.func_190917_f(reachedLimit ? limit : stack.func_190916_E());
            }
        }
        return reachedLimit ? ItemHandlerHelper.copyStackWithSize(stack, stack.func_190916_E() - limit) : ItemStack.field_190927_a;
    }
    
    public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
        if (amount == 0) {
            return ItemStack.field_190927_a;
        }
        final ItemStack existing = (ItemStack)this.inventory.get(slot);
        if (existing.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        final int toExtract = Math.min(amount, existing.func_77976_d());
        if (existing.func_190916_E() > toExtract) {
            if (!simulate) {
                this.inventory.set(slot, (Object)ItemHandlerHelper.copyStackWithSize(existing, existing.func_190916_E() - toExtract));
            }
            return ItemHandlerHelper.copyStackWithSize(existing, toExtract);
        }
        if (!simulate) {
            this.inventory.set(slot, (Object)ItemStack.field_190927_a);
            return existing;
        }
        return existing.func_77946_l();
    }
    
    public int getSlotLimit(final int slot) {
        return this.func_70297_j_();
    }
    
    public boolean isItemValid(final int slot, final ItemStack stack) {
        return this.func_94041_b(slot, stack);
    }
}
