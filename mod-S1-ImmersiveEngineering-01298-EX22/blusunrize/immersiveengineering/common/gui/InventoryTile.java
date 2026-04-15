// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.gui;

import net.minecraft.entity.player.EntityPlayer;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import blusunrize.immersiveengineering.common.util.inventory.IIEInventory;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.inventory.IInventory;

public class InventoryTile implements IInventory
{
    TileEntity tile;
    IIEInventory inv;
    String name;
    
    public InventoryTile(final TileEntity tile) {
        this.tile = tile;
        this.inv = (IIEInventory)tile;
        this.name = tile.getClass().getName();
        this.name = "IE" + this.name.substring(this.name.lastIndexOf("TileEntity") + "TileEntity".length());
    }
    
    public String func_70005_c_() {
        return this.name;
    }
    
    public boolean func_145818_k_() {
        return false;
    }
    
    public ITextComponent func_145748_c_() {
        return (ITextComponent)new TextComponentString(this.name);
    }
    
    public int func_70302_i_() {
        return this.inv.getInventory().size();
    }
    
    public boolean func_191420_l() {
        for (final ItemStack stack : this.inv.getInventory()) {
            if (!stack.func_190926_b()) {
                return false;
            }
        }
        return true;
    }
    
    public ItemStack func_70301_a(final int index) {
        return (ItemStack)this.inv.getInventory().get(index);
    }
    
    public ItemStack func_70298_a(final int index, final int count) {
        ItemStack stack = (ItemStack)this.inv.getInventory().get(index);
        if (!stack.func_190926_b()) {
            if (stack.func_190916_E() <= count) {
                this.inv.getInventory().set(index, (Object)ItemStack.field_190927_a);
            }
            else {
                stack = stack.func_77979_a(count);
                if (stack.func_190916_E() == 0) {
                    this.inv.getInventory().set(index, (Object)ItemStack.field_190927_a);
                }
            }
        }
        return stack;
    }
    
    public ItemStack func_70304_b(final int index) {
        final ItemStack ret = ((ItemStack)this.inv.getInventory().get(index)).func_77946_l();
        this.inv.getInventory().set(index, (Object)ItemStack.field_190927_a);
        return ret;
    }
    
    public void func_70299_a(final int index, final ItemStack stack) {
        this.inv.getInventory().set(index, (Object)stack);
    }
    
    public int func_70297_j_() {
        return 64;
    }
    
    public void func_70296_d() {
        this.tile.func_70296_d();
    }
    
    public boolean func_70300_a(final EntityPlayer player) {
        return !this.tile.func_145837_r() && this.tile.func_145835_a(player.field_70165_t, player.field_70163_u, player.field_70161_v) < 64.0;
    }
    
    public void func_174889_b(final EntityPlayer player) {
    }
    
    public void func_174886_c(final EntityPlayer player) {
        for (int i = 0; i < this.func_70302_i_(); ++i) {
            this.inv.doGraphicalUpdates(i);
        }
    }
    
    public boolean func_94041_b(final int index, final ItemStack stack) {
        return this.inv.isStackValid(index, stack);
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
        for (int i = 0; i < this.inv.getInventory().size(); ++i) {
            this.inv.getInventory().set(i, (Object)ItemStack.field_190927_a);
        }
    }
}
