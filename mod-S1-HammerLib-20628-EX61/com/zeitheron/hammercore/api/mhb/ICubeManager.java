// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.mhb;

import com.zeitheron.hammercore.utils.math.vec.Cuboid6;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface ICubeManager
{
    Cuboid6[] getCuboids(final World p0, final BlockPos p1, final IBlockState p2);
}
