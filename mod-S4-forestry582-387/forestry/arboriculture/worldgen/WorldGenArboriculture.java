// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.worldgen;

import forestry.arboriculture.blocks.BlockSapling;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.world.IBlockAccess;
import forestry.core.tiles.TileUtil;
import forestry.arboriculture.tiles.TileTreeContainer;
import java.util.List;
import com.mojang.authlib.GameProfile;
import java.util.Comparator;
import forestry.core.utils.TopDownBlockPosComparator;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraftforge.event.terraingen.TerrainGen;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import forestry.api.world.ITreeGenData;
import forestry.core.worldgen.WorldGenBase;

public abstract class WorldGenArboriculture extends WorldGenBase
{
    protected static final int minPodHeight = 3;
    protected final ITreeGenData tree;
    
    protected WorldGenArboriculture(final ITreeGenData tree) {
        this.tree = tree;
    }
    
    @Override
    public boolean generate(final World world, final Random rand, final BlockPos pos, final boolean forced) {
        if (!TerrainGen.saplingGrowTree(world, rand, pos)) {
            return false;
        }
        final GameProfile owner = getOwner(world, pos);
        final TreeBlockTypeLeaf leaf = new TreeBlockTypeLeaf(this.tree, owner, rand);
        final TreeBlockTypeLog wood = new TreeBlockTypeLog(this.tree);
        this.preGenerate(world, rand, pos);
        BlockPos genPos;
        if (forced) {
            genPos = pos;
        }
        else {
            genPos = this.getValidGrowthPos(world, pos);
        }
        if (genPos != null) {
            this.clearSaplings(world, genPos);
            final List<BlockPos> branchEnds = new ArrayList<BlockPos>(this.generateTrunk(world, rand, wood, genPos));
            branchEnds.sort(TopDownBlockPosComparator.INSTANCE);
            this.generateLeaves(world, rand, leaf, branchEnds, genPos);
            this.generateExtras(world, rand, genPos);
            return true;
        }
        return false;
    }
    
    @Nullable
    private static GameProfile getOwner(final World world, final BlockPos pos) {
        final TileTreeContainer tile = TileUtil.getTile((IBlockAccess)world, pos, TileTreeContainer.class);
        if (tile == null) {
            return null;
        }
        return tile.getOwnerHandler().getOwner();
    }
    
    public void preGenerate(final World world, final Random rand, final BlockPos startPos) {
    }
    
    protected abstract Set<BlockPos> generateTrunk(final World p0, final Random p1, final TreeBlockTypeLog p2, final BlockPos p3);
    
    protected abstract void generateLeaves(final World p0, final Random p1, final TreeBlockTypeLeaf p2, final List<BlockPos> p3, final BlockPos p4);
    
    protected abstract void generateExtras(final World p0, final Random p1, final BlockPos p2);
    
    @Nullable
    public abstract BlockPos getValidGrowthPos(final World p0, final BlockPos p1);
    
    public void clearSaplings(final World world, final BlockPos genPos) {
        for (int treeGirth = this.tree.getGirth(), x = 0; x < treeGirth; ++x) {
            for (int z = 0; z < treeGirth; ++z) {
                final BlockPos saplingPos = genPos.func_177982_a(x, 0, z);
                if (world.func_180495_p(saplingPos).func_177230_c() instanceof BlockSapling) {
                    world.func_175698_g(saplingPos);
                }
            }
        }
    }
    
    public boolean hasPods() {
        return this.tree.allowsFruitBlocks();
    }
}
