// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.inventory;

import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import codechicken.lib.util.ArrayUtils;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;

public class InventoryCache implements IInventory
{
    private ItemStack[] inventoryStacks;
    
    public InventoryCache(final int inventorySize) {
        this.inventoryStacks = new ItemStack[inventorySize];
    }
    
    public int func_70302_i_() {
        return this.inventoryStacks.length;
    }
    
    public boolean func_191420_l() {
        return ArrayUtils.isEmpty((Object[])this.inventoryStacks);
    }
    
    @Nonnull
    public ItemStack func_70301_a(final int index) {
        return (this.inventoryStacks[index] == null) ? ItemStack.field_190927_a : this.inventoryStacks[index];
    }
    
    @Nullable
    public ItemStack func_70298_a(final int index, final int count) {
        ItemStack itemstack = this.func_70301_a(index);
        if (!itemstack.func_190926_b()) {
            if (itemstack.func_190916_E() <= count) {
                this.func_70299_a(index, ItemStack.field_190927_a);
            }
            else {
                itemstack = itemstack.func_77979_a(count);
                if (itemstack.func_190916_E() == 0) {
                    this.func_70299_a(index, ItemStack.field_190927_a);
                }
            }
        }
        return itemstack;
    }
    
    @Nullable
    public ItemStack func_70304_b(final int index) {
        final ItemStack item = this.func_70301_a(index);
        if (!item.func_190926_b()) {
            this.func_70299_a(index, ItemStack.field_190927_a);
        }
        return item;
    }
    
    public void func_70299_a(final int index, @Nonnull final ItemStack stack) {
        if (index < 0 || index >= this.inventoryStacks.length) {
            return;
        }
        this.inventoryStacks[index] = stack;
        if (!stack.func_190926_b() && stack.func_190916_E() > this.func_70297_j_()) {
            stack.func_190920_e(this.func_70297_j_());
        }
    }
    
    public int func_70297_j_() {
        return 64;
    }
    
    public void func_70296_d() {
    }
    
    public boolean func_70300_a(final EntityPlayer player) {
        return true;
    }
    
    public void func_174889_b(final EntityPlayer player) {
    }
    
    public void func_174886_c(final EntityPlayer player) {
    }
    
    public boolean func_94041_b(final int index, final ItemStack stack) {
        return false;
    }
    
    public int func_174887_a_(final int id) {
        return 0;
    }
    
    public void func_174885_b(final int id, final int value) {
    }
    
    public int func_174890_g() {
        return 0;
    }
    
    public void func_174888_l() {
        for (int i = 0; i < this.inventoryStacks.length; ++i) {
            this.inventoryStacks[i] = ItemStack.field_190927_a;
        }
    }
    
    public String func_70005_c_() {
        return null;
    }
    
    public boolean func_145818_k_() {
        return false;
    }
    
    public ITextComponent func_145748_c_() {
        return null;
    }
}
