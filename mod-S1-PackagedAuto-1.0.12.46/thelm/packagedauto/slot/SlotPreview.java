// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.slot;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;

public class SlotPreview extends SlotBase
{
    public SlotPreview(final IInventory inventory, final int index, final int xPosition, final int yPosition) {
        super(inventory, index, xPosition, yPosition);
    }
    
    public boolean func_82869_a(final EntityPlayer playerIn) {
        return false;
    }
    
    @Override
    public boolean func_75214_a(final ItemStack stack) {
        return false;
    }
}
