// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.tile;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;

public interface ITileDroppable
{
    void createDrop(final EntityPlayer p0, final World p1, final BlockPos p2);
}
