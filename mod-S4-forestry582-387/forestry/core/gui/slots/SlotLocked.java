// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.slots;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;

public class SlotLocked extends SlotForestry
{
    public SlotLocked(final IInventory inventory, final int slotIndex, final int xPos, final int yPos) {
        super(inventory, slotIndex, xPos, yPos);
        this.setCanAdjustPhantom(false);
        this.blockShift();
        this.setPhantom();
    }
    
    public ItemStack func_190901_a(final EntityPlayer player, final ItemStack itemStack) {
        return ItemStack.field_190927_a;
    }
    
    public boolean func_75214_a(final ItemStack par1ItemStack) {
        return false;
    }
    
    public ItemStack func_75209_a(final int i) {
        return ItemStack.field_190927_a;
    }
}
