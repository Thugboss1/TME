// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.worldgen;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import com.google.common.base.Predicate;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.pattern.BlockStateMatcher;
import net.minecraft.init.Blocks;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import forestry.api.apiculture.hives.IHiveGen;

public class WorldGenHiveRock implements IHiveGen
{
    private boolean hasAirOnOneSide(final World world, final BlockPos pos) {
        for (final EnumFacing facing : EnumFacing.field_176754_o) {
            final BlockPos sidePos = pos.func_177972_a(facing);
            if (world.func_175667_e(sidePos) && world.func_175623_d(sidePos)) {
                return true;
            }
        }
        return false;
    }
    
    @Nullable
    public BlockPos getPosForHive(final World world, final int x, final int z) {
        final BlockPos topPos = world.func_175645_m(new BlockPos(x, 0, z));
        final int worldHeight = topPos.func_177956_o();
        if (topPos.func_177956_o() <= 0) {
            return null;
        }
        final BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos(topPos);
        for (int i = 0; i < 10; ++i) {
            pos.func_185336_p(world.field_73012_v.nextInt(worldHeight));
            if (this.isValidLocation(world, (BlockPos)pos)) {
                return (BlockPos)pos;
            }
        }
        return null;
    }
    
    public boolean isValidLocation(final World world, final BlockPos pos) {
        final IBlockState blockState = world.func_180495_p(pos);
        final Block block = blockState.func_177230_c();
        return block.isReplaceableOreGen(blockState, (IBlockAccess)world, pos, (Predicate)BlockStateMatcher.func_177638_a(Blocks.field_150348_b)) && this.hasAirOnOneSide(world, pos);
    }
    
    public boolean canReplace(final IBlockState blockState, final World world, final BlockPos pos) {
        final Block block = blockState.func_177230_c();
        return block.isReplaceableOreGen(blockState, (IBlockAccess)world, pos, (Predicate)BlockStateMatcher.func_177638_a(Blocks.field_150348_b));
    }
}
