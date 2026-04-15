// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.worldgen;

import forestry.core.utils.BlockUtil;
import net.minecraft.block.Block;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import forestry.api.apiculture.hives.IHiveGen;

public abstract class HiveGen implements IHiveGen
{
    public static boolean isTreeBlock(final IBlockState blockState, final World world, final BlockPos pos) {
        final Block block = blockState.func_177230_c();
        return block.isLeaves(blockState, (IBlockAccess)world, pos) || block.isWood((IBlockAccess)world, pos);
    }
    
    @Override
    public boolean canReplace(final IBlockState blockState, final World world, final BlockPos pos) {
        return BlockUtil.canReplace(blockState, world, pos);
    }
}
