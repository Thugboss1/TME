// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.ISidedInventory;
import net.minecraft.inventory.IInventory;

public interface IInventoryMachine extends IInventory, ISidedInventory
{
    IInventory getInventory();
    
    default int func_70302_i_() {
        return this.getInventory().func_70302_i_();
    }
    
    default ItemStack func_70301_a(final int index) {
        return this.getInventory().func_70301_a(index);
    }
    
    default ItemStack func_70298_a(final int index, final int amount) {
        return this.getInventory().func_70298_a(index, amount);
    }
    
    default ItemStack func_70304_b(final int index) {
        return this.getInventory().func_70304_b(index);
    }
    
    default void func_70299_a(final int index, final ItemStack itemStack) {
        this.getInventory().func_70299_a(index, itemStack);
    }
    
    default boolean func_191420_l() {
        return this.getInventory().func_191420_l();
    }
    
    default String func_70005_c_() {
        return this.getInventory().func_70005_c_();
    }
    
    default int func_70297_j_() {
        return this.getInventory().func_70297_j_();
    }
    
    default void func_174889_b(final EntityPlayer player) {
        this.getInventory().func_174889_b(player);
    }
    
    default void func_174886_c(final EntityPlayer player) {
        this.getInventory().func_174886_c(player);
    }
    
    default boolean func_145818_k_() {
        return this.getInventory().func_145818_k_();
    }
    
    default boolean func_94041_b(final int slot, final ItemStack itemStack) {
        return this.getInventory().func_94041_b(slot, itemStack);
    }
    
    default int func_174887_a_(final int id) {
        return this.getInventory().func_174887_a_(id);
    }
    
    default void func_174885_b(final int id, final int value) {
        this.getInventory().func_174885_b(id, value);
    }
    
    default int func_174890_g() {
        return this.getInventory().func_174890_g();
    }
    
    default void func_174888_l() {
        this.getInventory().func_174888_l();
    }
}
