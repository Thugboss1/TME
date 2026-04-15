// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.inventory;

import net.minecraft.inventory.IContainerListener;
import java.util.List;
import com.brandon3055.brandonscore.blocks.TileBCBase;
import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.draconicevolution.blocks.energynet.tileentity.TileCrystalBase;
import com.brandon3055.brandonscore.inventory.ContainerBCBase;

public class ContainerEnergyCrystal extends ContainerBCBase<TileCrystalBase>
{
    public ContainerEnergyCrystal(final EntityPlayer player, final TileCrystalBase tile) {
        super(player, (TileBCBase)tile);
    }
    
    public void func_75142_b() {
        super.func_75142_b();
        ((TileCrystalBase)this.tile).detectAndSendContainerChanges(this.field_75149_d);
    }
}
