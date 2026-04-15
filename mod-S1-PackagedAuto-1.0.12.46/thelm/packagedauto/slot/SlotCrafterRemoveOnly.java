// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.slot;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import thelm.packagedauto.tile.TileCrafter;

public class SlotCrafterRemoveOnly extends SlotBase
{
    public final TileCrafter tile;
    
    public SlotCrafterRemoveOnly(final TileCrafter tile, final int index, final int x, final int y) {
        super((IInventory)tile.getInventory(), index, x, y);
        this.tile = tile;
    }
    
    public boolean func_82869_a(final EntityPlayer playerIn) {
        return !this.tile.isWorking;
    }
    
    @Override
    public boolean func_75214_a(final ItemStack stack) {
        return false;
    }
}
