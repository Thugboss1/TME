// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.ITextComponent;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;

public class InventoryContainerProxy implements IInventory
{
    private IInventory parent;
    private Container container;
    
    public InventoryContainerProxy(final IInventory parentInventory, final Container container) {
        this.parent = parentInventory;
        this.container = container;
    }
    
    public int func_70302_i_() {
        return this.parent.func_70302_i_();
    }
    
    public boolean func_191420_l() {
        return this.parent.func_191420_l();
    }
    
    @Nonnull
    public ItemStack func_70301_a(final int slot) {
        return this.parent.func_70301_a(slot);
    }
    
    @Nonnull
    public ItemStack func_70298_a(final int slot, final int count) {
        final ItemStack stack = this.parent.func_70301_a(slot);
        if (stack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        final int stackCount = stack.func_190916_E();
        final ItemStack result = this.parent.func_70298_a(slot, count);
        final ItemStack stackAfter = this.parent.func_70301_a(slot);
        if (stack != stackAfter || stackCount != stackAfter.func_190916_E()) {
            this.container.func_75130_a((IInventory)this);
        }
        return result;
    }
    
    @Nonnull
    public ItemStack func_70304_b(final int index) {
        final ItemStack stack = this.parent.func_70304_b(index);
        if (stack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        this.container.func_75130_a((IInventory)this);
        return stack;
    }
    
    public void func_70299_a(final int slot, @Nonnull final ItemStack stack) {
        this.parent.func_70299_a(slot, stack);
        this.container.func_75130_a((IInventory)this);
    }
    
    public String func_70005_c_() {
        return this.parent.func_70005_c_();
    }
    
    public ITextComponent func_145748_c_() {
        return this.parent.func_145748_c_();
    }
    
    public boolean func_145818_k_() {
        return this.parent.func_145818_k_();
    }
    
    public int func_70297_j_() {
        return this.parent.func_70297_j_();
    }
    
    public void func_70296_d() {
        this.parent.func_70296_d();
    }
    
    public boolean func_70300_a(final EntityPlayer player) {
        return this.parent.func_70300_a(player);
    }
    
    public void func_174889_b(final EntityPlayer player) {
        this.parent.func_174889_b(player);
    }
    
    public void func_174886_c(final EntityPlayer player) {
        this.parent.func_174886_c(player);
    }
    
    public boolean func_94041_b(final int slot, @Nonnull final ItemStack stack) {
        return this.parent.func_94041_b(slot, stack);
    }
    
    public int func_174887_a_(final int id) {
        return this.parent.func_174887_a_(id);
    }
    
    public void func_174885_b(final int id, final int value) {
        this.parent.func_174885_b(id, value);
    }
    
    public int func_174890_g() {
        return this.parent.func_174890_g();
    }
    
    public void func_174888_l() {
        this.parent.func_174888_l();
    }
}
