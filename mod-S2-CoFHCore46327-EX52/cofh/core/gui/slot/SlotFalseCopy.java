// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.slot;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;

public class SlotFalseCopy extends Slot
{
    public int field_75225_a;
    
    public SlotFalseCopy(final IInventory inventory, final int index, final int x, final int y) {
        super(inventory, index, x, y);
        this.field_75225_a = index;
    }
    
    public boolean func_82869_a(final EntityPlayer player) {
        return false;
    }
    
    public boolean func_75214_a(final ItemStack stack) {
        return true;
    }
    
    public void func_75215_d(final ItemStack stack) {
        if (!this.func_75214_a(stack)) {
            return;
        }
        if (!stack.func_190926_b()) {
            stack.func_190920_e(1);
        }
        this.field_75224_c.func_70299_a(this.field_75225_a, stack);
        this.func_75218_e();
    }
}
