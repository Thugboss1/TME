// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.worldgen;

import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class HiveGenTree extends HiveGen
{
    @Override
    public boolean isValidLocation(final World world, final BlockPos pos) {
        final BlockPos posAbove = pos.func_177984_a();
        final IBlockState blockStateAbove = world.func_180495_p(posAbove);
        if (!HiveGen.isTreeBlock(blockStateAbove, world, posAbove)) {
            return false;
        }
        final BlockPos posBelow = pos.func_177977_b();
        final IBlockState blockStateBelow = world.func_180495_p(posBelow);
        return this.canReplace(blockStateBelow, world, posBelow);
    }
    
    @Override
    public BlockPos getPosForHive(final World world, final int x, final int z) {
        final BlockPos topPos = world.func_175645_m(new BlockPos(x, 0, z)).func_177977_b();
        if (topPos.func_177956_o() <= 0) {
            return null;
        }
        IBlockState blockState = world.func_180495_p(topPos);
        if (!HiveGen.isTreeBlock(blockState, world, topPos)) {
            return null;
        }
        final BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos(topPos);
        do {
            pos.func_189536_c(EnumFacing.DOWN);
            blockState = world.func_180495_p((BlockPos)pos);
        } while (HiveGen.isTreeBlock(blockState, world, (BlockPos)pos));
        return pos.func_185334_h();
    }
}
