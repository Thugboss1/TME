// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.slots;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;

public class SlotLockable extends SlotForestry
{
    private boolean locked;
    
    public SlotLockable(final IInventory inventory, final int slotIndex, final int xPos, final int yPos) {
        super(inventory, slotIndex, xPos, yPos);
    }
    
    public void lock() {
        this.locked = true;
        this.setCanAdjustPhantom(false);
        this.blockShift();
        this.setPhantom();
    }
    
    public ItemStack func_190901_a(final EntityPlayer player, final ItemStack itemStack) {
        if (!this.locked) {
            return super.func_190901_a(player, itemStack);
        }
        return ItemStack.field_190927_a;
    }
    
    public boolean func_75214_a(final ItemStack par1ItemStack) {
        return !this.locked && super.func_75214_a(par1ItemStack);
    }
    
    public ItemStack func_75209_a(final int i) {
        if (!this.locked) {
            return super.func_75209_a(i);
        }
        return ItemStack.field_190927_a;
    }
}
