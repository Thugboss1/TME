// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container.slot;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;

public class SlotDisabled extends AppEngSlot
{
    public SlotDisabled(final IItemHandler par1iInventory, final int slotIndex, final int x, final int y) {
        super(par1iInventory, slotIndex, x, y);
    }
    
    @Override
    public boolean func_75214_a(final ItemStack par1ItemStack) {
        return false;
    }
    
    @Override
    public boolean func_82869_a(final EntityPlayer par1EntityPlayer) {
        return false;
    }
}
