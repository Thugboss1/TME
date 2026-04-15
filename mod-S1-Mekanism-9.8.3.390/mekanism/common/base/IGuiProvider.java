// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.base;

import net.minecraft.inventory.Container;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;

public interface IGuiProvider
{
    Container getServerGui(final int p0, final EntityPlayer p1, final World p2, final BlockPos p3);
    
    Object getClientGui(final int p0, final EntityPlayer p1, final World p2, final BlockPos p3);
}
