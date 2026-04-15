// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import com.brandon3055.draconicevolution.blocks.tileentity.TileDraconiumChest;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.InventoryCrafting;

public class InventoryCraftingChest extends InventoryCrafting
{
    private int inventoryWidth;
    private Container eventHandler;
    private TileDraconiumChest tile;
    
    public InventoryCraftingChest(final Container par1Container, final int size, final int height, final TileDraconiumChest tile) {
        super(par1Container, size, height);
        this.eventHandler = par1Container;
        this.inventoryWidth = size;
        this.tile = tile;
    }
    
    public int func_70302_i_() {
        return 9;
    }
    
    public ItemStack func_70301_a(final int slot) {
        return (slot >= this.func_70302_i_()) ? ItemStack.field_190927_a : this.tile.getStackInCraftingSlot(slot + 1);
    }
    
    public ItemStack func_70463_b(final int row, final int column) {
        if (row >= 0 && row < this.inventoryWidth) {
            final int k = row + column * this.inventoryWidth;
            return this.func_70301_a(k);
        }
        return ItemStack.field_190927_a;
    }
    
    public String getInvName() {
        return "";
    }
    
    public boolean isInvNameLocalized() {
        return false;
    }
    
    public ItemStack func_70304_b(final int par1) {
        return ItemStack.field_190927_a;
    }
    
    public ItemStack func_70298_a(final int slotID, final int par2) {
        ItemStack stack = this.tile.getStackInCraftingSlot(slotID + 1);
        if (stack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        if (stack.func_190916_E() <= par2) {
            final ItemStack itemstack = stack.func_77946_l();
            stack = ItemStack.field_190927_a;
            this.tile.setInventoryCraftingSlotContents(slotID + 1, ItemStack.field_190927_a);
            this.eventHandler.func_75130_a((IInventory)this);
            return itemstack;
        }
        final ItemStack itemstack = stack.func_77979_a(par2);
        if (stack.func_190916_E() == 0) {
            stack = ItemStack.field_190927_a;
        }
        this.eventHandler.func_75130_a((IInventory)this);
        return itemstack;
    }
    
    public void func_70299_a(final int slot, final ItemStack itemstack) {
        this.tile.setInventoryCraftingSlotContents(slot + 1, itemstack);
        this.eventHandler.func_75130_a((IInventory)this);
    }
    
    public int func_70297_j_() {
        return 64;
    }
    
    public void func_70296_d() {
    }
    
    public boolean func_70300_a(final EntityPlayer par1EntityPlayer) {
        return true;
    }
    
    public void openChest() {
    }
    
    public void closeChest() {
    }
    
    public boolean isStackValidForSlot(final int par1, final ItemStack par2ItemStack) {
        return true;
    }
}
