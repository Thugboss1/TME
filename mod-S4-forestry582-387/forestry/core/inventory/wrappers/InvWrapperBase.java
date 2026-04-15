// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.inventory.wrappers;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;

public abstract class InvWrapperBase implements IInventory
{
    private final IInventory inv;
    private boolean checkItems;
    
    public InvWrapperBase(final IInventory inv) {
        this(inv, true);
    }
    
    public InvWrapperBase(final IInventory inv, final boolean checkItems) {
        this.checkItems = true;
        this.inv = inv;
        this.checkItems = checkItems;
    }
    
    public IInventory getBaseInventory() {
        return this.inv;
    }
    
    public int func_70302_i_() {
        return this.inv.func_70302_i_();
    }
    
    public ItemStack func_70301_a(final int slot) {
        return this.inv.func_70301_a(slot);
    }
    
    public ItemStack func_70298_a(final int slot, final int amount) {
        return this.inv.func_70298_a(slot, amount);
    }
    
    public ItemStack func_70304_b(final int slot) {
        return this.inv.func_70304_b(slot);
    }
    
    public void func_70299_a(final int slot, final ItemStack itemstack) {
        this.inv.func_70299_a(slot, itemstack);
    }
    
    public String func_70005_c_() {
        return this.inv.func_70005_c_();
    }
    
    public ITextComponent func_145748_c_() {
        return this.inv.func_145748_c_();
    }
    
    public int func_70297_j_() {
        return this.inv.func_70297_j_();
    }
    
    public void func_70296_d() {
        this.inv.func_70296_d();
    }
    
    public boolean func_70300_a(final EntityPlayer entityplayer) {
        return this.inv.func_70300_a(entityplayer);
    }
    
    public void func_174889_b(final EntityPlayer player) {
        this.inv.func_174889_b(player);
    }
    
    public void func_174886_c(final EntityPlayer player) {
        this.inv.func_174886_c(player);
    }
    
    public boolean func_145818_k_() {
        return this.inv.func_145818_k_();
    }
    
    public boolean func_94041_b(final int slot, final ItemStack stack) {
        return !this.checkItems || this.inv.func_94041_b(slot, stack);
    }
    
    public int func_174887_a_(final int id) {
        return this.inv.func_174887_a_(id);
    }
    
    public void func_174885_b(final int id, final int value) {
        this.inv.func_174885_b(id, value);
    }
    
    public int func_174890_g() {
        return this.inv.func_174890_g();
    }
    
    public void func_174888_l() {
        this.inv.func_174888_l();
    }
    
    public boolean checkItems() {
        return this.checkItems;
    }
}
