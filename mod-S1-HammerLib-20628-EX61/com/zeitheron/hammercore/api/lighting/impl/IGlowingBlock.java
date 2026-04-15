// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.lighting.impl;

import com.zeitheron.hammercore.api.lighting.ColoredLight;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface IGlowingBlock
{
    ColoredLight produceColoredLight(final World p0, final BlockPos p1, final IBlockState p2, final float p3);
}
