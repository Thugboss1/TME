// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util.inv;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import appeng.util.helpers.ItemHandlerUtil;
import net.minecraft.util.text.ITextComponent;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.inventory.IInventory;

public class WrapperInvItemHandler implements IInventory
{
    private final IItemHandler inv;
    
    public WrapperInvItemHandler(final IItemHandler inv) {
        this.inv = inv;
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
    
    public int func_70302_i_() {
        return this.inv.getSlots();
    }
    
    public boolean func_191420_l() {
        return ItemHandlerUtil.isEmpty(this.inv);
    }
    
    public ItemStack func_70301_a(final int index) {
        return this.inv.getStackInSlot(index);
    }
    
    public ItemStack func_70298_a(final int index, final int count) {
        return this.inv.extractItem(index, count, false);
    }
    
    public ItemStack func_70304_b(final int index) {
        return this.inv.extractItem(index, this.inv.getSlotLimit(index), false);
    }
    
    public void func_70299_a(final int index, final ItemStack stack) {
        ItemHandlerUtil.setStackInSlot(this.inv, index, stack);
    }
    
    public int func_70297_j_() {
        int max = 0;
        for (int i = 0; i < this.inv.getSlots(); ++i) {
            max = Math.max(max, this.inv.getSlotLimit(i));
        }
        return max;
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
    
    public boolean func_94041_b(final int index, final ItemStack stack) {
        return this.inv.isItemValid(index, stack);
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
        ItemHandlerUtil.clear(this.inv);
    }
}
