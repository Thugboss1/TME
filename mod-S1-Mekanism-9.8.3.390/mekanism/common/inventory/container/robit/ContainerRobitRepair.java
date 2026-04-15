// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.inventory.container.robit;

import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.InventoryPlayer;
import mekanism.common.entity.EntityRobit;
import net.minecraft.inventory.ContainerRepair;

public class ContainerRobitRepair extends ContainerRepair
{
    public EntityRobit robit;
    
    public ContainerRobitRepair(final InventoryPlayer inventory, final EntityRobit entity) {
        super(inventory, entity.field_70170_p, BlockPos.field_177992_a, inventory.field_70458_d);
        this.robit = entity;
    }
    
    public boolean func_75145_c(@Nonnull final EntityPlayer entityplayer) {
        return !this.robit.field_70128_L;
    }
}
