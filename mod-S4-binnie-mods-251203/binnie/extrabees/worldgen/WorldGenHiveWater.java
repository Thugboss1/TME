// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.worldgen;

import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import forestry.api.apiculture.hives.IHiveGen;

public class WorldGenHiveWater implements IHiveGen
{
    @Nullable
    public BlockPos getPosForHive(final World world, final int x, final int z) {
        final BlockPos topPos = world.func_175645_m(new BlockPos(x, 0, z));
        final int maxHeight = topPos.func_177956_o();
        if (topPos.func_177956_o() <= 0) {
            return null;
        }
        final BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos(topPos);
        for (int i = 0; i < 10; ++i) {
            pos.func_185336_p(world.field_73012_v.nextInt(maxHeight));
            if (this.isValidLocation(world, (BlockPos)pos)) {
                return (BlockPos)pos;
            }
        }
        return null;
    }
    
    public boolean isValidLocation(final World world, final BlockPos pos) {
        if (world.func_180495_p(pos).func_177230_c() != Blocks.field_150355_j) {
            return false;
        }
        final Material materialBelow = world.func_180495_p(pos.func_177977_b()).func_185904_a();
        return materialBelow == Material.field_151595_p || materialBelow == Material.field_151571_B || materialBelow == Material.field_151578_c || materialBelow == Material.field_151576_e;
    }
    
    public boolean canReplace(final IBlockState blockState, final World world, final BlockPos pos) {
        return world.func_180495_p(pos).func_177230_c() == Blocks.field_150355_j;
    }
}
