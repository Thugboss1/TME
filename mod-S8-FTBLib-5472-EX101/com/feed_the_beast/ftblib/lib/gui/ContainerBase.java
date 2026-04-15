// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.gui;

import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;

public abstract class ContainerBase extends Container
{
    public final EntityPlayer player;
    
    public ContainerBase(final EntityPlayer ep) {
        this.player = ep;
    }
    
    public abstract int getNonPlayerSlots();
    
    public boolean func_75145_c(final EntityPlayer player) {
        return true;
    }
    
    public void addPlayerSlots(final int posX, final int posY, final boolean ignoreCurrent) {
        for (int y = 0; y < 3; ++y) {
            for (int x = 0; x < 9; ++x) {
                this.func_75146_a(new Slot((IInventory)this.player.field_71071_by, x + y * 9 + 9, posX + x * 18, posY + y * 18));
            }
        }
        final int i = ignoreCurrent ? this.player.field_71071_by.field_70461_c : -1;
        for (int x = 0; x < 9; ++x) {
            if (x != i) {
                this.func_75146_a(new Slot((IInventory)this.player.field_71071_by, x, posX + x * 18, posY + 58));
            }
            else {
                this.func_75146_a((Slot)new Slot(this.player.field_71071_by, x, posX + x * 18, posY + 58) {
                    public boolean func_82869_a(final EntityPlayer ep) {
                        return false;
                    }
                });
            }
        }
    }
    
    public void addPlayerSlots(final int posX, final int posY) {
        this.addPlayerSlots(posX, posY, false);
    }
    
    public ItemStack func_82846_b(final EntityPlayer player, final int index) {
        final int nonPlayerSlots = this.getNonPlayerSlots();
        if (nonPlayerSlots <= 0) {
            return ItemStack.field_190927_a;
        }
        ItemStack stack = ItemStack.field_190927_a;
        final Slot slot = this.field_75151_b.get(index);
        if (slot != null && slot.func_75216_d()) {
            final ItemStack stack2 = slot.func_75211_c();
            stack = stack2.func_77946_l();
            if (index < nonPlayerSlots) {
                if (!this.func_75135_a(stack2, nonPlayerSlots, this.field_75151_b.size(), true)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (!this.func_75135_a(stack2, 0, nonPlayerSlots, false)) {
                return ItemStack.field_190927_a;
            }
            if (stack2.func_190926_b()) {
                slot.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                slot.func_75218_e();
            }
        }
        return stack;
    }
}
