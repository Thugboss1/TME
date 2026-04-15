// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.capabilities;

import net.minecraft.util.EnumFacing;
import com.jaquadro.minecraft.storagedrawers.StorageDrawers;
import javax.annotation.Nonnull;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawer;
import net.minecraft.item.ItemStack;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawerGroup;
import net.minecraftforge.common.capabilities.CapabilityInject;
import com.jaquadro.minecraft.storagedrawers.api.capabilities.IItemRepository;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.items.IItemHandler;

public class DrawerItemHandler implements IItemHandler
{
    @CapabilityInject(IItemRepository.class)
    public static Capability<IItemRepository> ITEM_REPOSITORY_CAPABILITY;
    private IDrawerGroup group;
    
    public DrawerItemHandler(final IDrawerGroup group) {
        this.group = group;
    }
    
    public int getSlots() {
        return this.group.getDrawerCount() + 1;
    }
    
    @Nonnull
    public ItemStack getStackInSlot(int slot) {
        if (this.slotIsVirtual(slot)) {
            return ItemStack.field_190927_a;
        }
        --slot;
        final int[] order = this.group.getAccessibleDrawerSlots();
        slot = ((slot >= 0 && slot < order.length) ? order[slot] : -1);
        final IDrawer drawer = this.group.getDrawer(slot);
        if (!drawer.isEnabled() || drawer.isEmpty()) {
            return ItemStack.field_190927_a;
        }
        return drawer.getPublicItemStack();
    }
    
    @Nonnull
    public ItemStack insertItem(int slot, @Nonnull final ItemStack stack, final boolean simulate) {
        if (!this.slotIsVirtual(slot)) {
            --slot;
            final int[] order = this.group.getAccessibleDrawerSlots();
            final int orderedSlot = (slot >= 0 && slot < order.length) ? order[slot] : -1;
            final int prevSlot = (slot >= 1 && slot < order.length) ? order[slot - 1] : -1;
            if (StorageDrawers.config.cache.enableItemConversion && orderedSlot > 0) {
                final IDrawer drawer = this.group.getDrawer(orderedSlot);
                if (drawer.isEnabled() && drawer.isEmpty()) {
                    final IDrawer prevDrawer = this.group.getDrawer(prevSlot);
                    if (!prevDrawer.isEnabled() || !prevDrawer.isEmpty()) {
                        return this.insertItemFullScan(stack, simulate);
                    }
                }
            }
            return this.insertItemInternal(orderedSlot, stack, simulate);
        }
        if (StorageDrawers.config.cache.enableItemConversion) {
            return this.insertItemFullScan(stack, simulate);
        }
        return stack;
    }
    
    @Nonnull
    private ItemStack insertItemFullScan(@Nonnull ItemStack stack, final boolean simulate) {
        final IItemRepository itemRepo = this.group.getCapability(DrawerItemHandler.ITEM_REPOSITORY_CAPABILITY, null);
        if (itemRepo != null) {
            return itemRepo.insertItem(stack, simulate);
        }
        for (int i = 0; i < this.group.getDrawerCount(); ++i) {
            stack = this.insertItemInternal(i, stack, simulate);
            if (stack.func_190926_b()) {
                break;
            }
        }
        return stack;
    }
    
    @Nonnull
    private ItemStack insertItemInternal(final int slot, @Nonnull final ItemStack stack, final boolean simulate) {
        IDrawer drawer = this.group.getDrawer(slot);
        if (!drawer.canItemBeStored(stack)) {
            return stack;
        }
        if (drawer.isEmpty() && !simulate) {
            drawer = drawer.setStoredItem(stack);
        }
        final boolean empty = drawer.isEmpty();
        final int remainder = simulate ? Math.max(stack.func_190916_E() - (empty ? drawer.getAcceptingMaxCapacity(stack) : drawer.getAcceptingRemainingCapacity()), 0) : drawer.adjustStoredItemCount(stack.func_190916_E());
        if (remainder == stack.func_190916_E()) {
            return stack;
        }
        if (remainder == 0) {
            return ItemStack.field_190927_a;
        }
        return this.stackResult(stack, remainder);
    }
    
    @Nonnull
    public ItemStack extractItem(int slot, final int amount, final boolean simulate) {
        if (this.slotIsVirtual(slot)) {
            return ItemStack.field_190927_a;
        }
        --slot;
        final int[] order = this.group.getAccessibleDrawerSlots();
        slot = ((slot >= 0 && slot < order.length) ? order[slot] : -1);
        final IDrawer drawer = this.group.getDrawer(slot);
        if (!drawer.isEnabled() || drawer.isEmpty() || drawer.getStoredItemCount() == 0) {
            return ItemStack.field_190927_a;
        }
        final ItemStack prototype = drawer.getStoredItemPrototype();
        final int remaining = simulate ? Math.max(amount - drawer.getStoredItemCount(), 0) : drawer.adjustStoredItemCount(-amount);
        return this.stackResult(prototype, amount - remaining);
    }
    
    public int getSlotLimit(final int slot) {
        if (this.slotIsVirtual(slot)) {
            return Integer.MAX_VALUE;
        }
        final IDrawer drawer = this.group.getDrawer(slot);
        if (!drawer.isEnabled()) {
            return 0;
        }
        if (drawer.isEmpty()) {
            return drawer.getMaxCapacity(ItemStack.field_190927_a);
        }
        return drawer.getMaxCapacity();
    }
    
    private boolean slotIsVirtual(final int slot) {
        return slot == 0;
    }
    
    private ItemStack stackResult(@Nonnull final ItemStack stack, final int amount) {
        final ItemStack result = stack.func_77946_l();
        result.func_190920_e(amount);
        return result;
    }
    
    static {
        DrawerItemHandler.ITEM_REPOSITORY_CAPABILITY = null;
    }
}
