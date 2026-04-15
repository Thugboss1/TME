// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.capabilities;

import java.util.function.Predicate;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawer;
import net.minecraft.util.NonNullList;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawerGroup;
import com.jaquadro.minecraft.storagedrawers.api.capabilities.IItemRepository;

public class DrawerItemRepository implements IItemRepository
{
    protected IDrawerGroup group;
    
    public DrawerItemRepository(final IDrawerGroup group) {
        this.group = group;
    }
    
    @Nonnull
    @Override
    public NonNullList<ItemRecord> getAllItems() {
        final NonNullList<ItemRecord> records = (NonNullList<ItemRecord>)NonNullList.func_191196_a();
        if (this.group == null) {
            return records;
        }
        for (final int slot : this.group.getAccessibleDrawerSlots()) {
            final IDrawer drawer = this.group.getDrawer(slot);
            if (!drawer.isEmpty()) {
                final ItemStack stack = drawer.getStoredItemPrototype();
                records.add((Object)new ItemRecord(stack, drawer.getStoredItemCount()));
            }
        }
        return records;
    }
    
    @Nonnull
    @Override
    public ItemStack insertItem(@Nonnull final ItemStack stack, final boolean simulate, final Predicate<ItemStack> predicate) {
        int amount = stack.func_190916_E();
        for (final int slot : this.group.getAccessibleDrawerSlots()) {
            IDrawer drawer = this.group.getDrawer(slot);
            if (drawer.isEnabled()) {
                if (this.testPredicateInsert(drawer, stack, predicate)) {
                    final boolean empty = drawer.isEmpty();
                    if (empty && !simulate) {
                        drawer = drawer.setStoredItem(stack);
                    }
                    amount = (simulate ? Math.max(amount - (empty ? drawer.getAcceptingMaxCapacity(stack) : drawer.getAcceptingRemainingCapacity()), 0) : drawer.adjustStoredItemCount(amount));
                    if (amount == 0) {
                        return ItemStack.field_190927_a;
                    }
                }
            }
        }
        return this.stackResult(stack, amount);
    }
    
    @Nonnull
    @Override
    public ItemStack extractItem(@Nonnull final ItemStack stack, final int amount, final boolean simulate, final Predicate<ItemStack> predicate) {
        int remaining = amount;
        for (final int slot : this.group.getAccessibleDrawerSlots()) {
            final IDrawer drawer = this.group.getDrawer(slot);
            if (drawer.isEnabled()) {
                if (this.testPredicateExtract(drawer, stack, predicate)) {
                    remaining = (simulate ? Math.max(remaining - drawer.getStoredItemCount(), 0) : drawer.adjustStoredItemCount(-remaining));
                    if (remaining == 0) {
                        return this.stackResult(stack, amount);
                    }
                }
            }
        }
        return (amount == remaining) ? ItemStack.field_190927_a : this.stackResult(stack, amount - remaining);
    }
    
    @Override
    public int getStoredItemCount(@Nonnull final ItemStack stack, final Predicate<ItemStack> predicate) {
        long count = 0L;
        for (final int slot : this.group.getAccessibleDrawerSlots()) {
            final IDrawer drawer = this.group.getDrawer(slot);
            if (this.testPredicateInsert(drawer, stack, predicate)) {
                count += drawer.getStoredItemCount();
                if (count >= 2147483647L) {
                    return Integer.MAX_VALUE;
                }
            }
        }
        return (int)count;
    }
    
    @Override
    public int getRemainingItemCapacity(@Nonnull final ItemStack stack, final Predicate<ItemStack> predicate) {
        long remainder = 0L;
        for (final int slot : this.group.getAccessibleDrawerSlots()) {
            final IDrawer drawer = this.group.getDrawer(slot);
            if (this.testPredicateInsert(drawer, stack, predicate)) {
                remainder += drawer.getRemainingCapacity();
                if (remainder >= 2147483647L) {
                    return Integer.MAX_VALUE;
                }
            }
        }
        return (int)remainder;
    }
    
    @Override
    public int getItemCapacity(@Nonnull final ItemStack stack, final Predicate<ItemStack> predicate) {
        long capacity = 0L;
        for (final int slot : this.group.getAccessibleDrawerSlots()) {
            final IDrawer drawer = this.group.getDrawer(slot);
            if (this.testPredicateInsert(drawer, stack, predicate)) {
                capacity += drawer.getMaxCapacity();
                if (capacity >= 2147483647L) {
                    return Integer.MAX_VALUE;
                }
            }
        }
        return (int)capacity;
    }
    
    protected boolean testPredicateInsert(final IDrawer drawer, @Nonnull final ItemStack stack, final Predicate<ItemStack> predicate) {
        if (predicate instanceof DefaultPredicate) {
            if (!drawer.canItemBeStored(stack) && !predicate.test(drawer.getStoredItemPrototype())) {
                return false;
            }
        }
        else if (!drawer.canItemBeStored(stack, predicate)) {
            return false;
        }
        return true;
    }
    
    protected boolean testPredicateExtract(final IDrawer drawer, @Nonnull final ItemStack stack, final Predicate<ItemStack> predicate) {
        if (predicate instanceof DefaultPredicate) {
            if (!drawer.canItemBeExtracted(stack) && !predicate.test(drawer.getStoredItemPrototype())) {
                return false;
            }
        }
        else if (!drawer.canItemBeStored(stack, predicate)) {
            return false;
        }
        return true;
    }
    
    protected ItemStack stackResult(@Nonnull final ItemStack stack, final int amount) {
        final ItemStack result = stack.func_77946_l();
        result.func_190920_e(amount);
        return result;
    }
}
