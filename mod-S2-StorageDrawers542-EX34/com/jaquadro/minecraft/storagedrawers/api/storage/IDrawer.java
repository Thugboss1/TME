// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.api.storage;

import com.jaquadro.minecraft.storagedrawers.item.ItemBasicDrawers;
import java.util.function.Predicate;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;

public interface IDrawer
{
    @Nonnull
    ItemStack getStoredItemPrototype();
    
    @Nonnull
    default ItemStack getPublicItemStack() {
        final ItemStack stack = this.getStoredItemPrototype().func_77946_l();
        stack.func_190920_e(this.getStoredItemCount());
        return stack;
    }
    
    @Nonnull
    IDrawer setStoredItem(@Nonnull final ItemStack p0);
    
    @Nonnull
    default IDrawer setStoredItem(@Nonnull final ItemStack itemPrototype, final int amount) {
        final IDrawer drawer = this.setStoredItem(itemPrototype);
        drawer.setStoredItemCount(amount);
        return drawer;
    }
    
    int getStoredItemCount();
    
    void setStoredItemCount(final int p0);
    
    default int adjustStoredItemCount(final int amount) {
        if (amount > 0) {
            final int insert = Math.min(amount, this.getRemainingCapacity());
            this.setStoredItemCount(this.getStoredItemCount() + insert);
            return amount - insert;
        }
        if (amount < 0) {
            final int stored = this.getStoredItemCount();
            final int destroy = Math.min(Math.abs(amount), this.getStoredItemCount());
            this.setStoredItemCount(stored - destroy);
            return Math.abs(amount + destroy);
        }
        return 0;
    }
    
    default int getMaxCapacity() {
        return this.getMaxCapacity(this.getStoredItemPrototype());
    }
    
    int getMaxCapacity(@Nonnull final ItemStack p0);
    
    default int getAcceptingMaxCapacity(@Nonnull final ItemStack itemPrototype) {
        return this.getMaxCapacity(itemPrototype);
    }
    
    int getRemainingCapacity();
    
    default int getAcceptingRemainingCapacity() {
        return this.getRemainingCapacity();
    }
    
    default int getStoredItemStackSize() {
        final ItemStack protoStack = this.getStoredItemPrototype();
        if (protoStack.func_190926_b()) {
            return 0;
        }
        return protoStack.func_77973_b().getItemStackLimit(protoStack);
    }
    
    boolean canItemBeStored(@Nonnull final ItemStack p0, final Predicate<ItemStack> p1);
    
    default boolean canItemBeStored(@Nonnull final ItemStack itemPrototype) {
        return !(itemPrototype.func_77973_b() instanceof ItemBasicDrawers) && this.canItemBeStored(itemPrototype, null);
    }
    
    boolean canItemBeExtracted(@Nonnull final ItemStack p0, final Predicate<ItemStack> p1);
    
    default boolean canItemBeExtracted(@Nonnull final ItemStack itemPrototype) {
        return this.canItemBeExtracted(itemPrototype, null);
    }
    
    boolean isEmpty();
    
    default boolean isEnabled() {
        return true;
    }
    
    default Object getExtendedData(final String key) {
        return null;
    }
    
    default void setExtendedData(final String key, final Object data) {
    }
}
