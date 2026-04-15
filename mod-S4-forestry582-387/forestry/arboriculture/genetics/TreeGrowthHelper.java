// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.genetics;

import forestry.api.arboriculture.ITree;
import forestry.core.tiles.TileUtil;
import forestry.arboriculture.tiles.TileSapling;
import java.util.Map;
import java.util.HashMap;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.Vec3i;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import forestry.api.arboriculture.ITreeGenome;
import net.minecraft.world.World;

public class TreeGrowthHelper
{
    @Nullable
    public static BlockPos canGrow(final World world, final ITreeGenome genome, final BlockPos pos, final int expectedGirth, final int expectedHeight) {
        final BlockPos growthPos = hasSufficientSaplingsAroundSapling(genome, world, pos, expectedGirth);
        if (growthPos == null) {
            return null;
        }
        if (!hasRoom(world, growthPos, expectedGirth, expectedHeight)) {
            return null;
        }
        return growthPos;
    }
    
    private static boolean hasRoom(final World world, final BlockPos pos, final int expectedGirth, final int expectedHeight) {
        final Vec3i area = new Vec3i(expectedGirth, expectedHeight + 1, expectedGirth);
        return checkArea(world, pos.func_177984_a(), area);
    }
    
    private static boolean checkArea(final World world, final BlockPos start, final Vec3i area) {
        for (int x = 0; x < area.func_177958_n(); ++x) {
            for (int y = 0; y < area.func_177956_o(); ++y) {
                for (int z = 0; z < area.func_177952_p(); ++z) {
                    final BlockPos pos = start.func_177982_a(x, y, z);
                    final IBlockState blockState = world.func_180495_p(pos);
                    if (!blockState.func_177230_c().func_176200_f((IBlockAccess)world, pos)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
    
    @Nullable
    private static BlockPos hasSufficientSaplingsAroundSapling(final ITreeGenome genome, final World world, final BlockPos saplingPos, final int expectedGirth) {
        final int checkSize = expectedGirth * 2 - 1;
        final int offset = expectedGirth - 1;
        final Map<BlockPos, Boolean> knownSaplings = new HashMap<BlockPos, Boolean>(checkSize * checkSize);
        for (int x = -offset; x <= 0; ++x) {
            for (int z = -offset; z <= 0; ++z) {
                final BlockPos startPos = saplingPos.func_177982_a(x, 0, z);
                if (checkForSaplings(genome, world, startPos, expectedGirth, knownSaplings)) {
                    return startPos;
                }
            }
        }
        return null;
    }
    
    private static boolean checkForSaplings(final ITreeGenome genome, final World world, final BlockPos startPos, final int girth, final Map<BlockPos, Boolean> knownSaplings) {
        for (int x = 0; x < girth; ++x) {
            for (int z = 0; z < girth; ++z) {
                final BlockPos checkPos = startPos.func_177982_a(x, 0, z);
                final Boolean knownSapling = knownSaplings.computeIfAbsent(checkPos, k -> isSapling(genome, world, checkPos));
                if (!knownSapling) {
                    return false;
                }
            }
        }
        return true;
    }
    
    private static boolean isSapling(final ITreeGenome genome, final World world, final BlockPos pos) {
        if (!world.func_175667_e(pos)) {
            return false;
        }
        if (world.func_175623_d(pos)) {
            return false;
        }
        final TileSapling sapling = TileUtil.getTile((IBlockAccess)world, pos, TileSapling.class);
        if (sapling == null) {
            return false;
        }
        final ITree tree = sapling.getTree();
        return tree != null && tree.getGenome().getPrimary().getUID().equals(genome.getPrimary().getUID());
    }
}
