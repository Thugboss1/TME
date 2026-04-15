// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.blocks;

import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.brandonscore.utils.DataUtils;
import net.minecraft.util.EnumFacing;
import net.minecraft.inventory.ISidedInventory;
import net.minecraftforge.items.wrapper.InvWrapper;
import net.minecraftforge.items.wrapper.SidedInvWrapper;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.inventory.IInventory;

public class TileInventoryBase extends TileBCBase implements IInventory
{
    protected NonNullList<ItemStack> inventoryStacks;
    protected int stackLimit;
    protected IItemHandler itemHandler;
    protected SidedInvWrapper[] sidedHandlers;
    
    public TileInventoryBase() {
        this.inventoryStacks = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        this.stackLimit = 64;
        this.itemHandler = (IItemHandler)new InvWrapper((IInventory)this);
        this.sidedHandlers = new SidedInvWrapper[6];
        if (this instanceof ISidedInventory) {
            for (final EnumFacing facing : EnumFacing.values()) {
                this.sidedHandlers[facing.func_176745_a()] = new SidedInvWrapper((ISidedInventory)this, facing);
            }
        }
    }
    
    protected void setInventorySize(final int size) {
        this.inventoryStacks = (NonNullList<ItemStack>)NonNullList.func_191197_a(size, (Object)ItemStack.field_190927_a);
    }
    
    public int func_70302_i_() {
        return this.inventoryStacks.size();
    }
    
    public boolean func_191420_l() {
        return DataUtils.count((Iterable<ItemStack>)this.inventoryStacks, stack -> !stack.func_190926_b()) <= 0;
    }
    
    public ItemStack func_70301_a(final int index) {
        return (ItemStack)this.inventoryStacks.get(index);
    }
    
    public ItemStack func_70298_a(final int index, final int count) {
        ItemStack stack;
        if (index >= 0 && index < this.inventoryStacks.size() && !((ItemStack)this.inventoryStacks.get(index)).func_190926_b() && count > 0) {
            stack = ((ItemStack)this.inventoryStacks.get(index)).func_77979_a(count);
        }
        else {
            stack = ItemStack.field_190927_a;
        }
        this.func_70296_d();
        return stack;
    }
    
    public ItemStack func_70304_b(final int index) {
        ItemStack stack;
        if (index >= 0 && index < this.inventoryStacks.size()) {
            stack = (ItemStack)this.inventoryStacks.set(index, (Object)ItemStack.field_190927_a);
        }
        else {
            stack = ItemStack.field_190927_a;
        }
        this.func_70296_d();
        return stack;
    }
    
    public void func_70299_a(final int index, final ItemStack stack) {
        this.inventoryStacks.set(index, (Object)stack);
        if (stack.func_190916_E() > this.func_70297_j_()) {
            stack.func_190920_e(this.func_70297_j_());
        }
        this.func_70296_d();
    }
    
    public int func_70297_j_() {
        return this.stackLimit;
    }
    
    public boolean func_70300_a(final EntityPlayer player) {
        return this.field_145850_b != null && this.field_145850_b.func_175625_s(this.field_174879_c) == this && player.func_174818_b(this.field_174879_c.func_177963_a(0.5, 0.5, 0.5)) < 64.0;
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
        this.inventoryStacks.clear();
    }
    
    public String func_70005_c_() {
        return "";
    }
    
    public boolean func_145818_k_() {
        return false;
    }
    
    public ITextComponent func_145748_c_() {
        return (ITextComponent)new TextComponentTranslation(this.func_70005_c_(), new Object[0]);
    }
    
    protected void writeInventoryToNBT(final NBTTagCompound compound) {
        final NBTTagList nbttaglist = new NBTTagList();
        for (int i = 0; i < this.inventoryStacks.size(); ++i) {
            final ItemStack itemstack = (ItemStack)this.inventoryStacks.get(i);
            if (!itemstack.func_190926_b()) {
                final NBTTagCompound nbttagcompound = new NBTTagCompound();
                if (this.inventoryStacks.size() > 255) {
                    nbttagcompound.func_74777_a("Slot", (short)i);
                }
                else {
                    nbttagcompound.func_74774_a("Slot", (byte)i);
                }
                itemstack.func_77955_b(nbttagcompound);
                nbttaglist.func_74742_a((NBTBase)nbttagcompound);
            }
        }
        if (!nbttaglist.func_82582_d()) {
            compound.func_74782_a("Items", (NBTBase)nbttaglist);
        }
    }
    
    protected void readInventoryFromNBT(final NBTTagCompound compound) {
        this.inventoryStacks.clear();
        final NBTTagList nbttaglist = compound.func_150295_c("Items", 10);
        for (int i = 0; i < nbttaglist.func_74745_c(); ++i) {
            final NBTTagCompound nbttagcompound = nbttaglist.func_150305_b(i);
            int j;
            if (this.inventoryStacks.size() > 255) {
                j = nbttagcompound.func_74765_d("Slot");
            }
            else {
                j = (nbttagcompound.func_74771_c("Slot") & 0xFF);
            }
            if (j >= 0 && j < this.inventoryStacks.size()) {
                this.inventoryStacks.set(j, (Object)new ItemStack(nbttagcompound));
            }
        }
    }
    
    @Override
    public void writeExtraNBT(final NBTTagCompound compound) {
        super.writeExtraNBT(compound);
        this.writeInventoryToNBT(compound);
    }
    
    @Override
    public void readExtraNBT(final NBTTagCompound compound) {
        super.readExtraNBT(compound);
        this.readInventoryFromNBT(compound);
    }
    
    @Override
    public void writeToItemStack(final NBTTagCompound tileCompound, final boolean willHarvest) {
        super.writeToItemStack(tileCompound, willHarvest);
        if (!this.func_191420_l()) {
            this.writeInventoryToNBT(tileCompound);
        }
    }
    
    @Override
    public void readFromItemStack(final NBTTagCompound tileCompound) {
        super.readFromItemStack(tileCompound);
        this.readInventoryFromNBT(tileCompound);
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || super.hasCapability((Capability)capability, facing);
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return (T)this.getItemHandler((net.minecraftforge.common.capabilities.Capability<Object>)capability, facing);
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    protected <T> T getItemHandler(final Capability<T> capability, final EnumFacing facing) {
        if (this instanceof ISidedInventory && facing != null) {
            return (T)CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast((Object)this.sidedHandlers[facing.func_176745_a()]);
        }
        return (T)CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast((Object)this.itemHandler);
    }
}
