// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.inventory;

import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.brandonscore.blocks.TileBCBase;
import com.brandon3055.brandonscore.inventory.ContainerBCBase;

public class ContainerDummy extends ContainerBCBase
{
    public ContainerDummy(final TileBCBase tile, final EntityPlayer player, final int invX, final int invY) {
        super(player, tile);
        if (invX != -1) {
            this.addPlayerSlots(invX, invY);
        }
    }
    
    public boolean func_75145_c(final EntityPlayer playerIn) {
        return (this.tile instanceof IInventory) ? ((IInventory)this.tile).func_70300_a(playerIn) : (this.tile != null);
    }
}
