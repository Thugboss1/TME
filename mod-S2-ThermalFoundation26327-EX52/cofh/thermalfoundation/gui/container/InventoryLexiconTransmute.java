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

public class InventoryLexiconTransmute implements IInventory
{
    public static final byte INPUT = 0;
    protected ItemStack[] stackList;
    ContainerLexiconTransmute eventHandler;
    
    public InventoryLexiconTransmute(final ContainerLexiconTransmute container) {
        this.eventHandler = container;
        Arrays.fill(this.stackList = new ItemStack[3], ItemStack.field_190927_a);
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
        if (this.stackList[slot].func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        if (this.stackList[slot].func_190916_E() <= amount) {
            final ItemStack stack = this.stackList[slot];
            this.stackList[slot] = ItemStack.field_190927_a;
            this.eventHandler.func_75130_a((IInventory)this);
            return stack;
        }
        final ItemStack stack = this.stackList[slot].func_77979_a(amount);
        if (this.stackList[slot].func_190916_E() == 0) {
            this.stackList[slot] = ItemStack.field_190927_a;
        }
        this.eventHandler.func_75130_a((IInventory)this);
        return stack;
    }
    
    public ItemStack func_70304_b(final int slot) {
        if (slot != 2 && !this.stackList[slot].func_190926_b()) {
            final ItemStack stack = this.stackList[slot];
            this.stackList[slot] = ItemStack.field_190927_a;
            return stack;
        }
        return ItemStack.field_190927_a;
    }
    
    public void func_70299_a(final int slot, final ItemStack stack) {
        this.stackList[slot] = stack;
        if (slot == 0) {
            this.eventHandler.func_75130_a((IInventory)this);
        }
    }
    
    public int func_70297_j_() {
        return 64;
    }
    
    public void func_70296_d() {
        this.eventHandler.func_75130_a((IInventory)this);
    }
    
    public boolean func_70300_a(final EntityPlayer player) {
        return true;
    }
    
    public void func_174886_c(final EntityPlayer player) {
    }
    
    public void func_174889_b(final EntityPlayer player) {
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
