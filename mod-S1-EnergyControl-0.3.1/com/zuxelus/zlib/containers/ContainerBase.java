// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.zlib.containers;

import net.minecraft.item.ItemStack;
import net.minecraft.inventory.Slot;
import net.minecraft.item.Item;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;

public abstract class ContainerBase<T extends IInventory> extends Container
{
    public final T te;
    
    public ContainerBase(final T te) {
        this.te = te;
    }
    
    protected void addPlayerInventorySlots(final EntityPlayer player, final int height) {
        this.addPlayerInventorySlots(player, 178, height);
    }
    
    protected void addPlayerInventorySlots(final EntityPlayer player, final int width, final int height) {
        this.addPlayerInventorySlots(player, width, height, null);
    }
    
    protected void addPlayerInventorySlots(final EntityPlayer player, final int height, final Item filter) {
        this.addPlayerInventorySlots(player, 178, height, filter);
    }
    
    protected void addPlayerInventorySlots(final EntityPlayer player, final int width, final int height, final Item filter) {
        final int xStart = (width - 162) / 2;
        for (int row = 0; row < 3; ++row) {
            for (int i = 0; i < 9; ++i) {
                this.func_75146_a(new Slot((IInventory)player.field_71071_by, i + row * 9 + 9, xStart + i * 18, height - 82 + row * 18));
            }
        }
        this.addPlayerInventoryTopSlots(player, xStart, height, filter);
    }
    
    protected void addPlayerInventoryTopSlots(final EntityPlayer player, final int width, final int height, final Item filter) {
        for (int col = 0; col < 9; ++col) {
            final ItemStack stack = player.field_71071_by.func_70301_a(col);
            if (!stack.func_190926_b() && stack.func_77973_b() == filter) {
                this.func_75146_a((Slot)new Slot(player.field_71071_by, col, width + col * 18, height - 24) {
                    public boolean func_75214_a(final ItemStack stack) {
                        return false;
                    }
                    
                    public boolean func_82869_a(final EntityPlayer player) {
                        return false;
                    }
                });
            }
            else {
                this.func_75146_a(new Slot((IInventory)player.field_71071_by, col, width + col * 18, height - 24));
            }
        }
    }
    
    public boolean func_75145_c(final EntityPlayer player) {
        return this.te.func_70300_a(player);
    }
    
    public ItemStack func_82846_b(final EntityPlayer player, final int slotId) {
        final Slot slot = this.field_75151_b.get(slotId);
        if (slot == null || !slot.func_75216_d()) {
            return ItemStack.field_190927_a;
        }
        final ItemStack items = slot.func_75211_c();
        final ItemStack stack = items.func_77946_l();
        if (slotId < this.te.func_70302_i_()) {
            if (!this.func_75135_a(items, this.te.func_70302_i_(), this.field_75151_b.size(), true)) {
                return ItemStack.field_190927_a;
            }
        }
        else if (!this.func_75135_a(items, 0, this.te.func_70302_i_(), false)) {
            return ItemStack.field_190927_a;
        }
        if (items.func_190926_b()) {
            slot.func_75215_d(ItemStack.field_190927_a);
        }
        else {
            slot.func_75218_e();
        }
        return stack;
    }
    
    protected boolean func_75135_a(final ItemStack stack, final int startIndex, final int endIndex, final boolean reverseDirection) {
        boolean flag = false;
        int i = startIndex;
        if (reverseDirection) {
            i = endIndex - 1;
        }
        if (stack.func_77985_e()) {
            while (!stack.func_190926_b() && ((!reverseDirection && i < endIndex) || (reverseDirection && i >= startIndex))) {
                final Slot slot = this.field_75151_b.get(i);
                final ItemStack itemstack = slot.func_75211_c();
                if (!itemstack.func_190926_b() && itemstack.func_77973_b() == stack.func_77973_b() && (!stack.func_77981_g() || stack.func_77960_j() == itemstack.func_77960_j()) && ItemStack.func_77970_a(stack, itemstack) && slot.func_75214_a(stack)) {
                    final int j = itemstack.func_190916_E() + stack.func_190916_E();
                    final int maxSize = Math.min(slot.func_75219_a(), stack.func_77976_d());
                    if (j <= maxSize) {
                        stack.func_190920_e(0);
                        itemstack.func_190920_e(j);
                        slot.func_75218_e();
                        flag = true;
                    }
                    else if (itemstack.func_190916_E() < maxSize) {
                        stack.func_190918_g(maxSize - itemstack.func_190916_E());
                        itemstack.func_190920_e(maxSize);
                        slot.func_75218_e();
                        flag = true;
                    }
                }
                if (reverseDirection) {
                    --i;
                }
                else {
                    ++i;
                }
            }
        }
        if (!stack.func_190926_b()) {
            if (reverseDirection) {
                i = endIndex - 1;
            }
            else {
                i = startIndex;
            }
            while ((!reverseDirection && i < endIndex) || (reverseDirection && i >= startIndex)) {
                final Slot slot = this.field_75151_b.get(i);
                final ItemStack itemstack = slot.func_75211_c();
                if (itemstack.func_190926_b() && slot.func_75214_a(stack)) {
                    if (stack.func_190916_E() > slot.func_75219_a()) {
                        slot.func_75215_d(stack.func_77979_a(slot.func_75219_a()));
                    }
                    else {
                        slot.func_75215_d(stack.func_77979_a(stack.func_190916_E()));
                    }
                    slot.func_75218_e();
                    flag = true;
                    break;
                }
                if (reverseDirection) {
                    --i;
                }
                else {
                    ++i;
                }
            }
        }
        return flag;
    }
}
