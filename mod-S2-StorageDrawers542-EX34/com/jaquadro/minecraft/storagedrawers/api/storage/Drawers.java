// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.api.storage;

import java.util.function.Predicate;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;

public class Drawers
{
    public static final IDrawer DISABLED;
    public static final IFractionalDrawer DISABLED_FRACTIONAL;
    
    static {
        DISABLED = new DisabledDrawer();
        DISABLED_FRACTIONAL = new DisabledFractionalDrawer();
    }
    
    private static class DisabledDrawer implements IDrawer
    {
        @Nonnull
        @Override
        public ItemStack getStoredItemPrototype() {
            return ItemStack.field_190927_a;
        }
        
        @Nonnull
        @Override
        public IDrawer setStoredItem(@Nonnull final ItemStack itemPrototype) {
            return this;
        }
        
        @Override
        public int getStoredItemCount() {
            return 0;
        }
        
        @Override
        public void setStoredItemCount(final int amount) {
        }
        
        @Override
        public int getMaxCapacity(@Nonnull final ItemStack itemPrototype) {
            return 0;
        }
        
        @Override
        public int getRemainingCapacity() {
            return 0;
        }
        
        @Override
        public boolean canItemBeStored(@Nonnull final ItemStack itemPrototype, final Predicate<ItemStack> matchPredicate) {
            return false;
        }
        
        @Override
        public boolean canItemBeExtracted(@Nonnull final ItemStack itemPrototype, final Predicate<ItemStack> matchPredicate) {
            return false;
        }
        
        @Override
        public boolean isEmpty() {
            return true;
        }
        
        @Override
        public boolean isEnabled() {
            return false;
        }
    }
    
    private static class DisabledFractionalDrawer extends DisabledDrawer implements IFractionalDrawer
    {
        @Override
        public int getConversionRate() {
            return 0;
        }
        
        @Override
        public int getStoredItemRemainder() {
            return 0;
        }
        
        @Override
        public boolean isSmallestUnit() {
            return false;
        }
    }
}
