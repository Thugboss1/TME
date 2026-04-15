// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.slot;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;

public class SlotFalseCopy extends SlotBase
{
    public int slotIndex;
    
    public SlotFalseCopy(final IInventory inventory, final int index, final int x, final int y) {
        super(inventory, index, x, y);
        this.slotIndex = index;
    }
    
    public boolean func_82869_a(final EntityPlayer player) {
        return false;
    }
    
    public void func_75215_d(final ItemStack stack) {
        if (!this.func_75214_a(stack)) {
            return;
        }
        this.inventory.func_70299_a(this.slotIndex, stack);
        this.func_75218_e();
    }
}
