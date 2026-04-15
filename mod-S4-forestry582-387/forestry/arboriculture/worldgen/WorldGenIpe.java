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

public class WorldGenIpe extends WorldGenTree
{
    public WorldGenIpe(final ITreeGenData tree) {
        super(tree, 6, 4);
    }
    
    @Override
    public Set<BlockPos> generateTrunk(final World world, final Random rand, final TreeBlockTypeLog wood, final BlockPos startPos) {
        WorldGenHelper.generateTreeTrunk(world, rand, wood, startPos, this.height, this.girth, 0, 0.0f, null, 0.0f);
        int trunkSpawn = this.height - 2;
        final float adjustedGirth = this.girth * 0.65f;
        final Set<BlockPos> branchCoords = new HashSet<BlockPos>();
        while (trunkSpawn > 2) {
            final int radius = Math.round(adjustedGirth * (this.height - trunkSpawn) / 1.5f);
            branchCoords.addAll(WorldGenHelper.generateBranches(world, rand, wood, startPos.func_177982_a(0, trunkSpawn, 0), this.girth, 0.25f, 0.25f, radius, 2, 1.0f));
            trunkSpawn -= 2;
        }
        return branchCoords;
    }
    
    @Override
    protected void generateLeaves(final World world, final Random rand, final TreeBlockTypeLeaf leaf, final List<BlockPos> branchEnds, final BlockPos startPos) {
        int leafSpawn = this.height + 1;
        final float adjustedGirth = this.girth * 0.65f;
        WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafSpawn--, 0), this.girth, (float)this.girth, 1, WorldGenHelper.EnumReplaceMode.SOFT);
        WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafSpawn--, 0), this.girth, 0.2f * adjustedGirth + this.girth, 1, WorldGenHelper.EnumReplaceMode.SOFT);
        WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafSpawn, 0), this.girth, 0.2f * adjustedGirth + this.girth, 1, WorldGenHelper.EnumReplaceMode.SOFT);
        for (final BlockPos branchEnd : branchEnds) {
            WorldGenHelper.generateCylinderFromPos(world, leaf, branchEnd, 2.0f + this.girth, 2, WorldGenHelper.EnumReplaceMode.AIR);
        }
    }
}
