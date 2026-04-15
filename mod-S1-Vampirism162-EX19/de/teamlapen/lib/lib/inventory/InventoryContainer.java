// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.lib.lib.inventory;

import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;

public class InventoryContainer extends Container
{
    protected InventorySlot.IInventorySlotInventory tile;
    
    public InventoryContainer(final InventoryPlayer invPlayer, final InventorySlot.IInventorySlotInventory te) {
        this.tile = te;
        final InventorySlot[] slots = this.tile.getSlots();
        for (int i = 0; i < slots.length; ++i) {
            this.func_75146_a((Slot)new FilterSlot((IInventory)this.tile, i, slots[i].xDisplay, slots[i].yDisplay, slots[i].itemSelector));
        }
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.func_75146_a(new Slot((IInventory)invPlayer, j + i * 9 + 9, 8 + j * 18, 84 + i * 18));
            }
        }
        for (int i = 0; i < 9; ++i) {
            this.func_75146_a(new Slot((IInventory)invPlayer, i, 8 + i * 18, 142));
        }
        this.onInventoryChanged();
    }
    
    public boolean func_75145_c(final EntityPlayer player) {
        return this.tile.func_70300_a(player);
    }
    
    public void onInventoryChanged() {
    }
    
    @Nonnull
    public ItemStack func_82846_b(final EntityPlayer player, final int slot) {
        ItemStack stack = ItemStack.field_190927_a;
        final Slot slotObject = this.field_75151_b.get(slot);
        final ItemStack stackInSlot;
        if (slotObject != null && !(stackInSlot = slotObject.func_75211_c()).func_190926_b()) {
            stack = stackInSlot.func_77946_l();
            if (slot < this.tile.getSlots().length) {
                if (!this.func_75135_a(stackInSlot, this.tile.getSlots().length, this.tile.getSlots().length + 36, true)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (!this.func_75135_a(stackInSlot, 0, this.tile.getSlots().length, false)) {
                return ItemStack.field_190927_a;
            }
            if (stack.func_190916_E() == 0) {
                slotObject.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                slotObject.func_75218_e();
            }
            if (stackInSlot.func_190916_E() == stack.func_190916_E()) {
                return ItemStack.field_190927_a;
            }
            slotObject.func_190901_a(player, stackInSlot);
        }
        return stack;
    }
    
    protected boolean func_75135_a(final ItemStack stack, final int startIndex, final int endIndex, final boolean reverseDirection) {
        final boolean result = super.func_75135_a(stack, startIndex, endIndex, reverseDirection);
        this.onInventoryChanged();
        return result;
    }
    
    public static class FilterSlot extends Slot
    {
        InventorySlot.IItemSelector selector;
        
        public FilterSlot(final IInventory inventory, final int index, final int xPosition, final int yPosition, final InventorySlot.IItemSelector selector) {
            super(inventory, index, xPosition, yPosition);
            this.selector = selector;
        }
        
        public boolean func_75214_a(@Nullable final ItemStack stack) {
            return this.selector == null || stack == null || this.selector.isItemAllowed(stack);
        }
    }
}
