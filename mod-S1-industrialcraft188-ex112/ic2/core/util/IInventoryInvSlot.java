// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.util;

import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import ic2.core.block.invslot.InvSlot;
import net.minecraft.inventory.IInventory;

public class IInventoryInvSlot implements IInventory
{
    public final InvSlot slot;
    
    public IInventoryInvSlot(final InvSlot slot) {
        this.slot = slot;
    }
    
    public int func_70302_i_() {
        return this.slot.size();
    }
    
    public int func_70297_j_() {
        return this.slot.getStackSizeLimit();
    }
    
    public boolean func_191420_l() {
        return this.slot.isEmpty();
    }
    
    public boolean func_94041_b(final int index, final ItemStack stack) {
        return this.slot.accepts(stack);
    }
    
    public ItemStack func_70301_a(final int index) {
        return this.slot.get(index);
    }
    
    public ItemStack func_70298_a(final int index, final int count) {
        final ItemStack stack = this.func_70301_a(index);
        if (!StackUtil.isEmpty(stack)) {
            final int amount = Math.min(StackUtil.getSize(stack), count);
            final ItemStack out = StackUtil.copyWithSize(stack, amount);
            this.func_70299_a(index, StackUtil.decSize(stack, amount));
            return out;
        }
        return StackUtil.emptyStack;
    }
    
    public void func_70299_a(final int index, final ItemStack stack) {
        this.slot.put(index, stack);
    }
    
    public ItemStack func_70304_b(final int index) {
        final ItemStack stack = this.func_70301_a(index);
        this.func_70299_a(index, StackUtil.emptyStack);
        return stack;
    }
    
    public void func_174888_l() {
        this.slot.clear();
    }
    
    public void func_70296_d() {
        this.slot.onChanged();
    }
    
    public boolean func_70300_a(final EntityPlayer player) {
        return true;
    }
    
    public void func_174889_b(final EntityPlayer player) {
    }
    
    public void func_174886_c(final EntityPlayer player) {
    }
    
    public boolean func_145818_k_() {
        return this.slot.base.func_145818_k_();
    }
    
    public String func_70005_c_() {
        return this.slot.base.func_70005_c_();
    }
    
    public ITextComponent func_145748_c_() {
        return this.slot.base.func_145748_c_();
    }
    
    public int func_174890_g() {
        return this.slot.base.func_174890_g();
    }
    
    public int func_174887_a_(final int id) {
        return this.slot.base.func_174887_a_(id);
    }
    
    public void func_174885_b(final int id, final int value) {
        this.slot.base.func_174885_b(id, value);
    }
}
