// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.slots;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;

public class SlotWorking extends SlotForestry
{
    public SlotWorking(final IInventory iinventory, final int i, final int j, final int k) {
        super(iinventory, i, j, k);
        this.blockShift();
    }
    
    public boolean func_75214_a(final ItemStack itemstack) {
        return false;
    }
    
    public ItemStack func_190901_a(final EntityPlayer player, final ItemStack itemStack) {
        return ItemStack.field_190927_a;
    }
    
    @Override
    public boolean func_82869_a(final EntityPlayer stack) {
        return false;
    }
    
    public ItemStack func_75209_a(final int i) {
        return ItemStack.field_190927_a;
    }
}
