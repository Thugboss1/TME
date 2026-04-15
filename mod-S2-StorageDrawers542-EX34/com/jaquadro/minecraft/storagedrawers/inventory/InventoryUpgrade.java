// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.ITextComponent;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import com.jaquadro.minecraft.storagedrawers.block.tile.TileEntityDrawers;
import net.minecraft.inventory.IInventory;

public class InventoryUpgrade implements IInventory
{
    private static final int upgradeCapacity = 7;
    private TileEntityDrawers tile;
    
    public InventoryUpgrade(final TileEntityDrawers tileEntity) {
        this.tile = tileEntity;
    }
    
    public int func_70302_i_() {
        return 7;
    }
    
    public boolean func_191420_l() {
        for (int i = 0; i < 7; ++i) {
            if (!this.tile.upgrades().getUpgrade(i).func_190926_b()) {
                return false;
            }
        }
        return true;
    }
    
    @Nonnull
    public ItemStack func_70301_a(final int slot) {
        return this.tile.upgrades().getUpgrade(slot);
    }
    
    @Nonnull
    public ItemStack func_70298_a(final int slot, final int count) {
        final ItemStack stack = this.tile.upgrades().getUpgrade(slot);
        if (count > 0) {
            this.tile.upgrades().setUpgrade(slot, ItemStack.field_190927_a);
        }
        return stack;
    }
    
    @Nonnull
    public ItemStack func_70304_b(final int slot) {
        return ItemStack.field_190927_a;
    }
    
    public void func_70299_a(final int slot, @Nonnull final ItemStack item) {
        this.tile.upgrades().setUpgrade(slot, item);
    }
    
    public String func_70005_c_() {
        return this.tile.func_70005_c_();
    }
    
    public boolean func_145818_k_() {
        return this.tile.func_145818_k_();
    }
    
    public ITextComponent func_145748_c_() {
        return this.tile.func_145748_c_();
    }
    
    public int func_70297_j_() {
        return 1;
    }
    
    public void func_70296_d() {
        this.tile.func_70296_d();
    }
    
    public boolean func_70300_a(final EntityPlayer player) {
        return true;
    }
    
    public void func_174889_b(final EntityPlayer player) {
    }
    
    public void func_174886_c(final EntityPlayer player) {
    }
    
    public boolean func_94041_b(final int slot, @Nonnull final ItemStack item) {
        return this.tile.upgrades().canAddUpgrade(item);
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
    }
    
    public boolean canAddUpgrade(@Nonnull final ItemStack item) {
        return this.tile.upgrades().canAddUpgrade(item);
    }
    
    public boolean canRemoveStorageUpgrade(final int slot) {
        return this.tile.upgrades().canRemoveUpgrade(slot);
    }
}
