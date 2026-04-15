// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.gui;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;

public class SlotLocked extends Slot
{
    public SlotLocked(final IInventory inv, final int index, final int xPos, final int yPos) {
        super(inv, index, xPos, yPos);
    }
    
    public boolean func_82869_a(final EntityPlayer player) {
        return false;
    }
    
    public boolean func_75214_a(final ItemStack stack) {
        return false;
    }
}
