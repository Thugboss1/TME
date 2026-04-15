// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.api.capabilities;

import java.util.function.Predicate;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import net.minecraft.util.NonNullList;

public interface IItemRepository
{
    @Nonnull
    NonNullList<ItemRecord> getAllItems();
    
    @Nonnull
    ItemStack insertItem(@Nonnull final ItemStack p0, final boolean p1, final Predicate<ItemStack> p2);
    
    @Nonnull
    default ItemStack insertItem(@Nonnull final ItemStack stack, final boolean simulate) {
        return this.insertItem(stack, simulate, null);
    }
    
    @Nonnull
    ItemStack extractItem(@Nonnull final ItemStack p0, final int p1, final boolean p2, final Predicate<ItemStack> p3);
    
    @Nonnull
    default ItemStack extractItem(@Nonnull final ItemStack stack, final int amount, final boolean simulate) {
        return this.extractItem(stack, amount, simulate, null);
    }
    
    default int getStoredItemCount(@Nonnull final ItemStack stack, final Predicate<ItemStack> predicate) {
        final ItemStack amount = this.extractItem(stack, Integer.MAX_VALUE, true, predicate);
        return amount.func_190916_E();
    }
    
    default int getStoredItemCount(@Nonnull final ItemStack stack) {
        return this.getStoredItemCount(stack, null);
    }
    
    default int getRemainingItemCapacity(@Nonnull ItemStack stack, final Predicate<ItemStack> predicate) {
        stack = stack.func_77946_l();
        stack.func_190920_e(Integer.MAX_VALUE);
        final ItemStack remainder = this.insertItem(stack, true, predicate);
        return Integer.MAX_VALUE - remainder.func_190916_E();
    }
    
    default int getRemainingItemCapacity(@Nonnull final ItemStack stack) {
        return this.getRemainingItemCapacity(stack, null);
    }
    
    default int getItemCapacity(@Nonnull final ItemStack stack, final Predicate<ItemStack> predicate) {
        final long capacity = this.getStoredItemCount(stack, predicate) + this.getRemainingItemCapacity(stack, predicate);
        if (capacity > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int)capacity;
    }
    
    default int getItemCapacity(@Nonnull final ItemStack stack) {
        return this.getItemCapacity(stack, null);
    }
    
    public static class ItemRecord
    {
        @Nonnull
        public final ItemStack itemPrototype;
        public final int count;
        
        public ItemRecord(@Nonnull final ItemStack itemPrototype, final int count) {
            this.itemPrototype = itemPrototype;
            this.count = count;
        }
    }
    
    public interface DefaultPredicate<T> extends Predicate<T>
    {
    }
}
