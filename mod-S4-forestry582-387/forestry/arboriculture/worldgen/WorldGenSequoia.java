// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.worldgen;

import java.util.Iterator;
import java.util.List;
import java.util.Collection;
import java.util.HashSet;
import net.minecraft.util.EnumFacing;
import forestry.core.worldgen.WorldGenHelper;
import java.util.Set;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import forestry.api.world.ITreeGenData;

public class WorldGenSequoia extends WorldGenTree
{
    public WorldGenSequoia(final ITreeGenData tree) {
        this(tree, 20, 5);
    }
    
    protected WorldGenSequoia(final ITreeGenData tree, final int baseHeight, final int heightVariation) {
        super(tree, baseHeight, heightVariation);
    }
    
    @Override
    public Set<BlockPos> generateTrunk(final World world, final Random rand, final TreeBlockTypeLog wood, final BlockPos startPos) {
        WorldGenHelper.generateTreeTrunk(world, rand, wood, startPos, this.height, this.girth, 0, 0.0f, null, 0.0f);
        WorldGenHelper.generateSupportStems(wood, world, rand, startPos, this.height, this.girth, 0.4f, 0.4f);
        final int topHeight = this.height / 3 + rand.nextInt(this.height / 6);
        final Set<BlockPos> branchCoords = new HashSet<BlockPos>();
        for (int yBranch = topHeight; yBranch < this.height; ++yBranch) {
            int branchLength = Math.round((float)(this.height - yBranch)) / 2;
            if (branchLength > 4) {
                branchLength = 4;
            }
            branchCoords.addAll(WorldGenHelper.generateBranches(world, rand, wood, startPos.func_177982_a(0, yBranch, 0), this.girth, 0.05f, 0.25f, branchLength, 1, 0.5f));
        }
        return branchCoords;
    }
    
    @Override
    protected void generateLeaves(final World world, final Random rand, final TreeBlockTypeLeaf leaf, final List<BlockPos> branchEnds, final BlockPos startPos) {
        for (final BlockPos branchEnd : branchEnds) {
            WorldGenHelper.generateCylinderFromPos(world, leaf, branchEnd, 1.0f + this.girth, 1, WorldGenHelper.EnumReplaceMode.AIR);
        }
        int leafSpawn = this.height + 2;
        WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafSpawn--, 0), this.girth, (float)this.girth, 1, WorldGenHelper.EnumReplaceMode.SOFT);
        WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafSpawn--, 0), this.girth, (float)(1 + this.girth), 1, WorldGenHelper.EnumReplaceMode.SOFT);
        WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafSpawn--, 0), this.girth, (float)(1 + this.girth), 1, WorldGenHelper.EnumReplaceMode.SOFT);
        final int topHeight = this.height / 3 + rand.nextInt(this.height / 6);
        while (leafSpawn > topHeight) {
            WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafSpawn--, 0), this.girth, (float)(1 + this.girth), 1, WorldGenHelper.EnumReplaceMode.SOFT);
        }
        WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafSpawn, 0), this.girth, (float)this.girth, 1, WorldGenHelper.EnumReplaceMode.SOFT);
    }
}
