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

public class WorldGenCherry extends WorldGenTree
{
    public WorldGenCherry(final ITreeGenData tree) {
        super(tree, 4, 4);
    }
    
    @Override
    public Set<BlockPos> generateTrunk(final World world, final Random rand, final TreeBlockTypeLog wood, final BlockPos startPos) {
        WorldGenHelper.generateTreeTrunk(world, rand, wood, startPos, this.height, this.girth, 0, 0.0f, null, 0.0f);
        final Set<BlockPos> branchCoords = new HashSet<BlockPos>();
        for (int branchHeight = this.height - 1, branchWidth = this.height / 2; branchHeight > 2; branchHeight -= 2, ++branchWidth) {
            branchCoords.addAll(WorldGenHelper.generateBranches(world, rand, wood, startPos.func_177982_a(0, branchHeight, 0), this.girth, 0.2f, 0.5f, branchWidth, 1, 1.0f));
        }
        return branchCoords;
    }
    
    @Override
    protected void generateLeaves(final World world, final Random rand, final TreeBlockTypeLeaf leaf, final List<BlockPos> branchEnds, final BlockPos startPos) {
        int leafSpawn = this.height + 2;
        WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafSpawn--, 0), this.girth, (float)this.girth, 1, WorldGenHelper.EnumReplaceMode.SOFT);
        WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafSpawn, 0), this.girth, (float)(1 + this.girth), 1, WorldGenHelper.EnumReplaceMode.SOFT);
        for (final BlockPos branchEnd : branchEnds) {
            WorldGenHelper.generateCircle(world, rand, branchEnd.func_177984_a(), 3.0f, 3, 1, leaf, 1.0f, WorldGenHelper.EnumReplaceMode.AIR);
            WorldGenHelper.generateCircle(world, rand, branchEnd, 4.0f, 3, 1, leaf, 1.0f, WorldGenHelper.EnumReplaceMode.AIR);
        }
    }
}
