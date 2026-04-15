// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.worldgen;

import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import java.util.HashSet;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import java.util.Set;

public class HiveGenGround extends HiveGen
{
    private final Set<Material> groundMaterials;
    
    public HiveGenGround(final Block... groundBlocks) {
        this.groundMaterials = new HashSet<Material>();
        for (final Block block : groundBlocks) {
            final IBlockState blockState = block.func_176223_P();
            final Material blockMaterial = blockState.func_185904_a();
            this.groundMaterials.add(blockMaterial);
        }
    }
    
    @Override
    public boolean isValidLocation(final World world, final BlockPos pos) {
        final IBlockState groundBlockState = world.func_180495_p(pos.func_177977_b());
        final Material groundBlockMaterial = groundBlockState.func_185904_a();
        return this.groundMaterials.contains(groundBlockMaterial);
    }
    
    @Override
    public BlockPos getPosForHive(final World world, final int x, final int z) {
        final BlockPos topPos = world.func_175645_m(new BlockPos(x, 0, z));
        if (topPos.func_177956_o() == 0) {
            return null;
        }
        final BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos(topPos);
        for (IBlockState blockState = world.func_180495_p((BlockPos)pos); HiveGen.isTreeBlock(blockState, world, (BlockPos)pos) || this.canReplace(blockState, world, (BlockPos)pos); blockState = world.func_180495_p((BlockPos)pos)) {
            pos.func_189536_c(EnumFacing.DOWN);
            if (pos.func_177956_o() <= 0) {
                return null;
            }
        }
        return pos.func_177984_a();
    }
}
