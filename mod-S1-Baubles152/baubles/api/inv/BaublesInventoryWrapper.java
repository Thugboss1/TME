// 
// Decompiled by Procyon v0.6.0
// 

package baubles.api.inv;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.player.EntityPlayer;
import baubles.api.cap.IBaublesItemHandler;
import net.minecraft.inventory.IInventory;

public class BaublesInventoryWrapper implements IInventory
{
    final IBaublesItemHandler handler;
    final EntityPlayer player;
    
    public BaublesInventoryWrapper(final IBaublesItemHandler handler) {
        this.handler = handler;
        this.player = null;
    }
    
    public BaublesInventoryWrapper(final IBaublesItemHandler handler, final EntityPlayer player) {
        this.handler = handler;
        this.player = player;
    }
    
    public String func_70005_c_() {
        return "BaublesInventory";
    }
    
    public boolean func_145818_k_() {
        return false;
    }
    
    public ITextComponent func_145748_c_() {
        return (ITextComponent)new TextComponentString(this.func_70005_c_());
    }
    
    public int func_70302_i_() {
        return this.handler.getSlots();
    }
    
    public boolean func_191420_l() {
        return false;
    }
    
    public ItemStack func_70301_a(final int index) {
        return this.handler.getStackInSlot(index);
    }
    
    public ItemStack func_70298_a(final int index, final int count) {
        return this.handler.extractItem(index, count, false);
    }
    
    public ItemStack func_70304_b(final int index) {
        final ItemStack out = this.func_70301_a(index);
        this.handler.setStackInSlot(index, ItemStack.field_190927_a);
        return out;
    }
    
    public void func_70299_a(final int index, final ItemStack stack) {
        this.handler.setStackInSlot(index, stack);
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
    
    public boolean func_94041_b(final int index, final ItemStack stack) {
        return this.handler.isItemValidForSlot(index, stack, (EntityLivingBase)this.player);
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
        for (int i = 0; i < this.func_70302_i_(); ++i) {
            this.func_70299_a(i, ItemStack.field_190927_a);
        }
    }
}
