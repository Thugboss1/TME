// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.worldgen;

import net.minecraft.block.state.IBlockState;
import com.google.common.base.Predicate;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.pattern.BlockStateMatcher;
import net.minecraft.init.Blocks;
import javax.annotation.Nullable;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.Block;
import net.minecraft.world.World;
import forestry.api.apiculture.hives.IHiveGen;

public class WorldGenHiveNether implements IHiveGen
{
    private boolean embedInWall(final World world, final Block blockID, final BlockPos pos) {
        if (world.func_180495_p(pos).func_177230_c() != blockID) {
            return false;
        }
        for (final EnumFacing facing : EnumFacing.field_82609_l) {
            if (facing.func_176740_k() == EnumFacing.Axis.Y && world.func_180495_p(pos.func_177984_a()).func_177230_c() != blockID) {
                return false;
            }
            if (world.func_175623_d(pos.func_177972_a(facing))) {
                return true;
            }
        }
        return false;
    }
    
    @Nullable
    public BlockPos getPosForHive(final World world, final int x, final int z) {
        final Biome biome = world.func_180494_b(new BlockPos(x, 0, z));
        if (!BiomeDictionary.hasType(biome, BiomeDictionary.Type.NETHER)) {
            return null;
        }
        final int maxHeight = world.func_72800_K();
        final BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos(new BlockPos(x, maxHeight, z));
        for (int i = 0; i < 10; ++i) {
            pos.func_185336_p(world.field_73012_v.nextInt(maxHeight));
            if (this.isValidLocation(world, (BlockPos)pos)) {
                return (BlockPos)pos;
            }
        }
        return null;
    }
    
    public boolean isValidLocation(final World world, final BlockPos pos) {
        final Biome biome = world.func_180494_b(pos);
        if (!BiomeDictionary.hasType(biome, BiomeDictionary.Type.NETHER)) {
            return false;
        }
        final IBlockState blockState = world.func_180495_p(pos);
        final Block block = blockState.func_177230_c();
        return block.isReplaceableOreGen(blockState, (IBlockAccess)world, pos, (Predicate)BlockStateMatcher.func_177638_a(Blocks.field_150424_aL)) && this.embedInWall(world, Blocks.field_150424_aL, pos);
    }
    
    public boolean canReplace(final IBlockState state, final World world, final BlockPos pos) {
        final Block block = state.func_177230_c();
        return block.isReplaceableOreGen(state, (IBlockAccess)world, pos, (Predicate)BlockStateMatcher.func_177638_a(Blocks.field_150424_aL));
    }
}
