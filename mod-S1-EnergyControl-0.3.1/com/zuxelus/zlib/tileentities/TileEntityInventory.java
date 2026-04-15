// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.zlib.tileentities;

import java.util.ArrayList;
import net.minecraftforge.items.wrapper.SidedInvWrapper;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.entity.player.EntityPlayer;
import java.util.List;
import java.util.Iterator;
import net.minecraft.inventory.ItemStackHelper;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.util.EnumFacing;
import java.util.HashMap;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.inventory.ISidedInventory;

public abstract class TileEntityInventory extends TileEntityFacing implements ISidedInventory
{
    protected NonNullList<ItemStack> inventory;
    private HashMap<EnumFacing, IItemHandler> itemHandlers;
    protected String customName;
    
    public TileEntityInventory(final String name) {
        this.itemHandlers = new HashMap<EnumFacing, IItemHandler>();
        this.customName = name;
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(this.func_70302_i_(), (Object)ItemStack.field_190927_a);
    }
    
    @Override
    protected void readProperties(final NBTTagCompound tag) {
        super.readProperties(tag);
        ItemStackHelper.func_191283_b(tag, (NonNullList)(this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(this.func_70302_i_(), (Object)ItemStack.field_190927_a)));
    }
    
    @Override
    protected NBTTagCompound writeProperties(NBTTagCompound tag) {
        tag = super.writeProperties(tag);
        ItemStackHelper.func_191282_a(tag, (NonNullList)this.inventory);
        return tag;
    }
    
    public String func_70005_c_() {
        return this.customName;
    }
    
    public boolean func_145818_k_() {
        return false;
    }
    
    public boolean func_191420_l() {
        for (final ItemStack stack : this.inventory) {
            if (!stack.func_190926_b()) {
                return false;
            }
        }
        return true;
    }
    
    public ItemStack func_70301_a(final int slot) {
        return (ItemStack)((slot >= 0 && slot < this.func_70302_i_()) ? this.inventory.get(slot) : ItemStack.field_190927_a);
    }
    
    public ItemStack func_70298_a(final int index, final int count) {
        final ItemStack stack = ItemStackHelper.func_188382_a((List)this.inventory, index, count);
        return stack;
    }
    
    public ItemStack func_70304_b(final int slot) {
        final ItemStack stack = this.func_70301_a(slot);
        if (stack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        this.inventory.set(slot, (Object)ItemStack.field_190927_a);
        return stack;
    }
    
    public void func_70299_a(final int slot, final ItemStack stack) {
        this.inventory.set(slot, (Object)stack);
        if (!stack.func_190926_b() && stack.func_190916_E() > this.func_70297_j_()) {
            stack.func_190920_e(this.func_70297_j_());
        }
        this.func_70296_d();
    }
    
    public int func_70297_j_() {
        return 64;
    }
    
    public boolean func_70300_a(final EntityPlayer player) {
        return this.field_145850_b.func_175625_s(this.field_174879_c) == this && player.func_70092_e(this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 0.5, this.field_174879_c.func_177952_p() + 0.5) <= 64.0;
    }
    
    public void func_174889_b(final EntityPlayer player) {
    }
    
    public void func_174886_c(final EntityPlayer player) {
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
        this.inventory.clear();
    }
    
    public boolean hasCapability(final Capability<?> cap, final EnumFacing side) {
        return cap == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || super.hasCapability((Capability)cap, side);
    }
    
    public <T> T getCapability(final Capability<T> cap, final EnumFacing side) {
        if (cap == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            IItemHandler handler = this.itemHandlers.get(side);
            if (handler == null) {
                handler = (IItemHandler)new SidedInvWrapper((ISidedInventory)this, side);
                this.itemHandlers.put(side, handler);
            }
            return (T)CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast((Object)handler);
        }
        return (T)super.getCapability((Capability)cap, side);
    }
    
    public List<ItemStack> getDrops(final int fortune) {
        final List<ItemStack> list = new ArrayList<ItemStack>();
        for (int i = 0; i < this.func_70302_i_(); ++i) {
            final ItemStack stack = this.func_70301_a(i);
            if (!stack.func_190926_b()) {
                list.add(stack);
            }
        }
        return list;
    }
    
    public int[] func_180463_a(final EnumFacing side) {
        return new int[0];
    }
    
    public boolean func_180462_a(final int slot, final ItemStack stack, final EnumFacing side) {
        return false;
    }
    
    public boolean func_180461_b(final int slot, final ItemStack stack, final EnumFacing side) {
        return false;
    }
}
