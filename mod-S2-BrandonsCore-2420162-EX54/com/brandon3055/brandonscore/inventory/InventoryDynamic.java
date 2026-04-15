// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.inventory;

import java.util.function.Predicate;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import java.util.LinkedList;
import net.minecraft.inventory.IInventory;

public class InventoryDynamic implements IInventory
{
    private LinkedList<ItemStack> stacks;
    public int xp;
    
    public InventoryDynamic() {
        this.stacks = new LinkedList<ItemStack>();
        this.xp = 0;
    }
    
    public void func_70299_a(final int index, final ItemStack stack) {
        if (index < 0) {
            return;
        }
        if (stack.func_190926_b()) {
            if (index < this.stacks.size()) {
                this.stacks.remove(index);
            }
        }
        else if (index < this.stacks.size()) {
            this.stacks.set(index, stack);
        }
        else {
            this.stacks.add(stack);
        }
    }
    
    public int func_70302_i_() {
        return this.stacks.size() + 1;
    }
    
    public boolean func_191420_l() {
        return this.stacks.size() == 0;
    }
    
    public ItemStack func_70301_a(final int index) {
        return (index >= 0 && index < this.stacks.size()) ? this.stacks.get(index) : ItemStack.field_190927_a;
    }
    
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
    
    public ItemStack func_70304_b(final int index) {
        final ItemStack stack = this.func_70301_a(index);
        if (!stack.func_190926_b()) {
            this.func_70299_a(index, ItemStack.field_190927_a);
        }
        return stack;
    }
    
    public int func_70297_j_() {
        return 64;
    }
    
    public void func_70296_d() {
        this.stacks.removeIf(ItemStack::func_190926_b);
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
        this.stacks.clear();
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
    
    public void writeToNBT(final NBTTagCompound compound) {
        final NBTTagList list = new NBTTagList();
        for (final ItemStack stack : this.stacks) {
            if (!stack.func_190926_b() && stack.func_190916_E() > 0) {
                final NBTTagCompound tag = new NBTTagCompound();
                stack.func_77955_b(tag);
                list.func_74742_a((NBTBase)tag);
            }
        }
        compound.func_74782_a("InvItems", (NBTBase)list);
    }
    
    public void readFromNBT(final NBTTagCompound compound) {
        final NBTTagList list = compound.func_150295_c("InvItems", 10);
        this.stacks.clear();
        for (int i = 0; i < list.func_74745_c(); ++i) {
            this.stacks.add(new ItemStack(list.func_150305_b(i)));
        }
    }
    
    public void removeIf(final Predicate<ItemStack> filter) {
        this.stacks.removeIf(filter);
    }
}
