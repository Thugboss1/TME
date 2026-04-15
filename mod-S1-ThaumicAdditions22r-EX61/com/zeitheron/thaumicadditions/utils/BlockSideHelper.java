// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.utils;

import net.minecraft.block.state.IBlockState;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.BlockTrapDoor;
import net.minecraft.block.BlockDoor;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class BlockSideHelper
{
    public static boolean isPassable(final World world, final BlockPos pos, final EnumFacing face) {
        if (world.func_175623_d(pos)) {
            return true;
        }
        final IBlockState state = world.func_180495_p(pos);
        if (state.func_177230_c() instanceof BlockDoor || state.func_177230_c() instanceof BlockTrapDoor) {
            return false;
        }
        if (state.func_185913_b() && state.func_185915_l()) {
            return false;
        }
        final BlockFaceShape shape = state.func_193401_d((IBlockAccess)world, pos, face);
        return shape != BlockFaceShape.SOLID && !state.isSideSolid((IBlockAccess)world, pos, face);
    }
}
