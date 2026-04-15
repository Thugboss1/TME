// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import com.brandon3055.draconicevolution.blocks.tileentity.TileDraconiumChest;
import net.minecraft.inventory.InventoryCraftResult;

public class InventoryCraftingChestResult extends InventoryCraftResult
{
    private TileDraconiumChest tile;
    
    public InventoryCraftingChestResult(final TileDraconiumChest tile) {
        this.tile = tile;
    }
    
    public int func_70302_i_() {
        return 1;
    }
    
    public ItemStack func_70301_a(final int par1) {
        return this.tile.getStackInCraftingSlot(0);
    }
    
    public String getInvName() {
        return "";
    }
    
    public boolean isInvNameLocalized() {
        return false;
    }
    
    public ItemStack func_70298_a(final int par1, final int par2) {
        final ItemStack stack = this.tile.getStackInCraftingSlot(0);
        if (!stack.func_190926_b()) {
            this.tile.setInventoryCraftingSlotContents(0, ItemStack.field_190927_a);
            return stack;
        }
        return ItemStack.field_190927_a;
    }
    
    public ItemStack func_70304_b(final int par1) {
        return ItemStack.field_190927_a;
    }
    
    public void func_70299_a(final int par1, final ItemStack par2ItemStack) {
        this.tile.setInventoryCraftingSlotContents(0, par2ItemStack);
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
