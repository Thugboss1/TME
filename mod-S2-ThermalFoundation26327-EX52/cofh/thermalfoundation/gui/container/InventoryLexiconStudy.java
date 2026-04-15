// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.gui.container;

import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.player.EntityPlayer;
import cofh.core.util.helpers.InventoryHelper;
import java.util.Arrays;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;

public class InventoryLexiconStudy implements IInventory
{
    protected ItemStack[] stackList;
    
    public InventoryLexiconStudy() {
        Arrays.fill(this.stackList = new ItemStack[1], ItemStack.field_190927_a);
    }
    
    public int func_70302_i_() {
        return this.stackList.length;
    }
    
    public boolean func_191420_l() {
        return InventoryHelper.isEmpty(this.stackList);
    }
    
    public ItemStack func_70301_a(final int slot) {
        return this.stackList[slot];
    }
    
    public ItemStack func_70298_a(final int slot, final int amount) {
        return ItemStack.field_190927_a;
    }
    
    public ItemStack func_70304_b(final int slot) {
        return ItemStack.field_190927_a;
    }
    
    public void func_70299_a(final int slot, final ItemStack stack) {
        this.stackList[slot] = stack;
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
    
    public boolean func_94041_b(final int slot, final ItemStack stack) {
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
}
