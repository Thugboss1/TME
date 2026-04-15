// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.inventory.container;

import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.entity.player.EntityPlayer;
import com.zeitheron.thaumicadditions.entity.EntityChester;
import net.minecraft.inventory.Container;

public class ContainerChester extends Container
{
    public final EntityChester chester;
    
    public ContainerChester(final EntityChester chester, final EntityPlayer player) {
        this.chester = chester;
        for (int l = 0; l < 9; ++l) {
            this.func_75146_a(new Slot((IInventory)player.field_71071_by, l, 8 + l * 18, 168));
        }
        for (int k = 0; k < 3; ++k) {
            for (int j1 = 0; j1 < 9; ++j1) {
                this.func_75146_a(new Slot((IInventory)player.field_71071_by, j1 + k * 9 + 9, 8 + j1 * 18, 110 + k * 18));
            }
        }
        for (int i = 0; i < chester.inventory.func_70302_i_() / 9; ++i) {
            for (int i2 = 0; i2 < 9; ++i2) {
                this.func_75146_a(new Slot((IInventory)chester.inventory, i2 + i * 9, 8 + i2 * 18, 17 + i * 18));
            }
        }
    }
    
    public boolean func_75145_c(final EntityPlayer playerIn) {
        return this.chester.inventory.isUsableByPlayer(playerIn, this.chester.func_180425_c());
    }
    
    public ItemStack func_82846_b(final EntityPlayer playerIn, final int index) {
        ItemStack itemstack = ItemStack.field_190927_a;
        final Slot slot = this.func_75139_a(index);
        if (slot != null) {
            final ItemStack itemstack2 = slot.func_75211_c();
            itemstack = itemstack2.func_77946_l();
            if (index >= 0 && index < 36 && !this.func_75135_a(itemstack2, 36, this.field_75151_b.size(), false)) {
                return ItemStack.field_190927_a;
            }
            if (index >= 36 && !this.func_75135_a(itemstack2, 0, 36, false)) {
                return ItemStack.field_190927_a;
            }
            if (!itemstack2.func_190926_b()) {
                slot.func_75218_e();
            }
            if (itemstack2.func_190916_E() == itemstack.func_190916_E()) {
                return ItemStack.field_190927_a;
            }
            slot.func_75215_d(itemstack2);
        }
        return itemstack;
    }
}
