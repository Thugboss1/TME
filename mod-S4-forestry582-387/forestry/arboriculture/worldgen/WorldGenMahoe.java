// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.worldgen;

import java.util.Iterator;
import java.util.List;
import java.util.Collection;
import net.minecraft.util.EnumFacing;
import forestry.core.worldgen.WorldGenHelper;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import forestry.api.world.ITreeGenData;

public class WorldGenMahoe extends WorldGenTree
{
    public WorldGenMahoe(final ITreeGenData tree) {
        super(tree, 6, 3);
    }
    
    @Override
    public Set<BlockPos> generateTrunk(final World world, final Random rand, final TreeBlockTypeLog wood, final BlockPos startPos) {
        final Set<BlockPos> branchCoords = new HashSet<BlockPos>();
        branchCoords.addAll(WorldGenHelper.generateTreeTrunk(world, rand, wood, startPos, this.height, this.girth, 0, 0.0f, null, 0.0f));
        for (int yBranch = 2; yBranch < this.height - 1; ++yBranch) {
            branchCoords.addAll(WorldGenHelper.generateBranches(world, rand, wood, startPos.func_177982_a(0, yBranch, 0), this.girth, 0.15f, 0.25f, Math.round((this.height - yBranch) * 0.75f), 1, 0.25f));
        }
        return branchCoords;
    }
    
    @Override
    protected void generateLeaves(final World world, final Random rand, final TreeBlockTypeLeaf leaf, final List<BlockPos> branchEnds, final BlockPos startPos) {
        for (final BlockPos branchEnd : branchEnds) {
            WorldGenHelper.generateCylinderFromPos(world, leaf, branchEnd, (float)(2 + this.girth), 2, WorldGenHelper.EnumReplaceMode.AIR);
        }
        int yCenter = this.height - this.girth;
        yCenter = ((yCenter > 3) ? yCenter : 4);
        WorldGenHelper.generateSphereFromTreeStartPos(world, startPos.func_177982_a(0, yCenter, 0), this.girth, 3 + rand.nextInt(this.girth), leaf, WorldGenHelper.EnumReplaceMode.AIR);
    }
}
