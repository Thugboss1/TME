// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines.base;

import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;

class DefaultInventory implements IInventory
{
    public int func_70302_i_() {
        return 0;
    }
    
    public boolean func_191420_l() {
        return true;
    }
    
    public ItemStack func_70301_a(final int i) {
        return ItemStack.field_190927_a;
    }
    
    public ItemStack func_70298_a(final int i, final int j) {
        return ItemStack.field_190927_a;
    }
    
    public ItemStack func_70304_b(final int index) {
        return ItemStack.field_190927_a;
    }
    
    public void func_70299_a(final int i, final ItemStack itemstack) {
    }
    
    public int func_70297_j_() {
        return 64;
    }
    
    public void func_70296_d() {
    }
    
    public boolean func_70300_a(final EntityPlayer player) {
        return false;
    }
    
    public void func_174889_b(final EntityPlayer player) {
    }
    
    public void func_174886_c(final EntityPlayer player) {
    }
    
    public boolean func_94041_b(final int i, final ItemStack itemstack) {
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
    }
    
    public String func_70005_c_() {
        return "";
    }
    
    public boolean func_145818_k_() {
        return false;
    }
    
    public ITextComponent func_145748_c_() {
        return (ITextComponent)new TextComponentString("");
    }
}
