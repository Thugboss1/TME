// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.ctgui.client;

import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.player.EntityPlayer;
import java.util.List;
import net.minecraft.inventory.ItemStackHelper;
import javax.annotation.Nullable;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.inventory.IInventory;

public class InventoryFake implements IInventory
{
    private final int size;
    private NonNullList<ItemStack> items;
    
    public InventoryFake(final int size) {
        this.size = size;
        this.items = (NonNullList<ItemStack>)NonNullList.func_191197_a(size, (Object)ItemStack.field_190927_a);
    }
    
    public int func_70302_i_() {
        return this.size;
    }
    
    public boolean func_191420_l() {
        for (final ItemStack itemstack : this.items) {
            if (!itemstack.func_190926_b()) {
                return false;
            }
        }
        return true;
    }
    
    @Nullable
    public ItemStack func_70301_a(final int index) {
        if (index < 0 || index >= this.func_70302_i_()) {
            return ItemStack.field_190927_a;
        }
        return (ItemStack)this.items.get(index);
    }
    
    @Nullable
    public ItemStack func_70298_a(final int index, final int count) {
        return ItemStackHelper.func_188382_a((List)this.items, index, count);
    }
    
    @Nullable
    public ItemStack func_70304_b(final int index) {
        return ItemStackHelper.func_188383_a((List)this.items, index);
    }
    
    public void func_70299_a(final int index, final ItemStack stack) {
        this.items.set(index, (Object)stack);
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
        return true;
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
        this.items.clear();
    }
    
    public String func_70005_c_() {
        return "Fake Inventory";
    }
    
    public boolean func_145818_k_() {
        return false;
    }
    
    public ITextComponent func_145748_c_() {
        return null;
    }
}
