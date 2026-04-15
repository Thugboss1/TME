// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packageddraconic.slot;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import thelm.packageddraconic.tile.TileFusionCrafter;
import thelm.packagedauto.slot.SlotBase;

public class SlotFusionCrafterRemoveOnly extends SlotBase
{
    public final TileFusionCrafter tile;
    
    public SlotFusionCrafterRemoveOnly(final TileFusionCrafter tile, final int index, final int x, final int y) {
        super((IInventory)tile.getInventory(), index, x, y);
        this.tile = tile;
    }
    
    public boolean func_82869_a(final EntityPlayer playerIn) {
        return !this.tile.isWorking;
    }
    
    public boolean func_75214_a(final ItemStack stack) {
        return false;
    }
}
