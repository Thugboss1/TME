// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.gui.impl.container;

import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Container;
import java.util.Iterator;
import net.minecraft.inventory.Slot;
import net.minecraft.entity.player.EntityPlayer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.minecraft.item.ItemStack;
import java.util.function.Predicate;
import java.util.Map;
import com.zeitheron.hammercore.lib.zlib.tuple.TwoTuple;

public class ItemTransferHelper
{
    public final TransferableContainer container;
    private TwoTuple<Integer, Integer> inventory;
    private Map<Integer, Predicate<Integer>> outHandlers;
    private Map<Integer, Predicate<ItemStack>> inHandlers;
    private List<Integer> toInventory;
    
    public ItemTransferHelper(final TransferableContainer container) {
        this.inventory = new TwoTuple<Integer, Integer>(0, 0);
        this.outHandlers = new HashMap<Integer, Predicate<Integer>>();
        this.inHandlers = new HashMap<Integer, Predicate<ItemStack>>();
        this.toInventory = new ArrayList<Integer>();
        this.container = container;
    }
    
    public ItemTransferHelper addInTransferRule(final int targetSlot, final Predicate<ItemStack> valid) {
        this.inHandlers.put(targetSlot, valid);
        return this;
    }
    
    public ItemTransferHelper addOutTransferRule(final int targetSlot, final Predicate<Integer> slots) {
        this.outHandlers.put(targetSlot, slots);
        return this;
    }
    
    public ItemTransferHelper setInventorySlots(final int start, final int end) {
        this.inventory = new TwoTuple<Integer, Integer>(start, end);
        return this;
    }
    
    public ItemTransferHelper toInventory(final int slot) {
        if (!this.toInventory.contains(slot)) {
            this.toInventory.add(slot);
        }
        return this;
    }
    
    public boolean isInventorySlot(final int slot) {
        return slot >= this.inventory.get1() && slot < this.inventory.get2();
    }
    
    public ItemStack handleTransfer(final EntityPlayer playerIn, final int index) {
        ItemStack itemstack = ItemStack.field_190927_a;
        final Slot slot = this.container.field_75151_b.get(index);
        if (slot != null && slot.func_75216_d()) {
            final ItemStack itemstack2 = slot.func_75211_c();
            itemstack = itemstack2.func_77946_l();
            final Predicate<Integer> slots = this.outHandlers.get(index);
            if (slots != null) {
                for (int i = 0; i < this.container.field_75151_b.size(); ++i) {
                    if (i != index) {
                        if (slots.test(i)) {
                            final Predicate<ItemStack> stacks = this.inHandlers.get(i);
                            if (stacks == null || !stacks.test(itemstack)) {
                                if (!this.container.func_75135_a(itemstack2, i, i + 1, true)) {
                                    return ItemStack.field_190927_a;
                                }
                                slot.func_75220_a(itemstack2, itemstack);
                            }
                        }
                    }
                }
            }
            else if (this.toInventory.contains(index)) {
                if (!this.container.func_75135_a(itemstack2, this.inventory.get1(), this.inventory.get2(), false)) {
                    return ItemStack.field_190927_a;
                }
                slot.func_75220_a(itemstack2, itemstack);
            }
            else if (index != 0) {
                boolean functioned = false;
                for (final Integer j : this.inHandlers.keySet()) {
                    final Predicate<ItemStack> stacks2 = this.inHandlers.get(j);
                    if (!stacks2.test(itemstack)) {
                        continue;
                    }
                    functioned = true;
                    if (!this.container.func_75135_a(itemstack2, j, j + 1, false)) {
                        return ItemStack.field_190927_a;
                    }
                    break;
                }
                if (!functioned) {
                    final int start = this.inventory.get1();
                    final int end = this.inventory.get2();
                    if (index >= start + 9 && index < end && !this.container.func_75135_a(itemstack2, start, start + 9, false)) {
                        return ItemStack.field_190927_a;
                    }
                    if (index >= start && index < start + 9 && !this.container.func_75135_a(itemstack2, start + 9, end, false)) {
                        return ItemStack.field_190927_a;
                    }
                }
            }
            if (itemstack2.func_190926_b()) {
                slot.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                slot.func_75218_e();
            }
            if (itemstack2.func_190916_E() == itemstack.func_190916_E()) {
                return ItemStack.field_190927_a;
            }
            slot.func_190901_a(playerIn, itemstack2);
        }
        return itemstack;
    }
    
    public abstract static class TransferableContainer<T> extends Container
    {
        public final ItemTransferHelper transfer;
        public final T t;
        public final EntityPlayer player;
        
        public TransferableContainer(final EntityPlayer player, final T t, final int invX, final int invY) {
            this.transfer = new ItemTransferHelper(this);
            this.t = t;
            this.player = player;
            this.addCustomSlots();
            this.addInventorySlots(player, invX, invY);
            this.addTransfer();
        }
        
        protected void addCustomSlots() {
        }
        
        protected void addTransfer() {
        }
        
        protected void addInventorySlots(final EntityPlayer player, final int x, final int y) {
            final int start = this.field_75151_b.size();
            for (int i = 0; i < 9; ++i) {
                this.func_75146_a(new Slot((IInventory)player.field_71071_by, i, x + i * 18, 58 + y));
            }
            for (int i = 0; i < 3; ++i) {
                for (int j = 0; j < 9; ++j) {
                    this.func_75146_a(new Slot((IInventory)player.field_71071_by, 9 + j + i * 9, x + 18 * j, y + i * 18));
                }
            }
            this.transfer.setInventorySlots(start, this.field_75151_b.size());
        }
        
        public ItemStack func_82846_b(final EntityPlayer playerIn, final int index) {
            return this.transfer.handleTransfer(playerIn, index);
        }
        
        public boolean func_75145_c(final EntityPlayer playerIn) {
            return true;
        }
        
        protected boolean func_75135_a(final ItemStack stack, final int startIndex, final int endIndex, final boolean reverseDirection) {
            try {
                return super.func_75135_a(stack, startIndex, endIndex, reverseDirection);
            }
            catch (final Throwable t) {
                return false;
            }
        }
    }
}
