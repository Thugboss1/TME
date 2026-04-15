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

public class WorldGenWenge extends WorldGenTree
{
    public WorldGenWenge(final ITreeGenData tree) {
        super(tree, 6, 2);
    }
    
    @Override
    public Set<BlockPos> generateTrunk(final World world, final Random rand, final TreeBlockTypeLog wood, final BlockPos startPos) {
        WorldGenHelper.generateTreeTrunk(world, rand, wood, startPos, this.height, this.girth, 0, 0.0f, null, 0.0f);
        final Set<BlockPos> branchEnds = new HashSet<BlockPos>();
        float branchSize = 3.0f;
        for (int branchHeight = this.height + 1; branchHeight > 1; --branchHeight, branchSize += 0.5f) {
            branchEnds.addAll(WorldGenHelper.generateBranches(world, rand, wood, startPos.func_177982_a(0, branchHeight, 0), this.girth, 0.2f, 0.2f, (int)branchSize, 2, 0.75f));
        }
        return branchEnds;
    }
    
    @Override
    protected void generateLeaves(final World world, final Random rand, final TreeBlockTypeLeaf leaf, final List<BlockPos> branchEnds, final BlockPos startPos) {
        int leafSpawn = this.height + 1;
        WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafSpawn--, 0), this.girth, (float)this.girth, 1, WorldGenHelper.EnumReplaceMode.SOFT);
        WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafSpawn--, 0), this.girth, 0.5f + this.girth, 1, WorldGenHelper.EnumReplaceMode.SOFT);
        WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafSpawn--, 0), this.girth, 1.5f + this.girth, 1, WorldGenHelper.EnumReplaceMode.SOFT);
        WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafSpawn--, 0), this.girth, 2.0f + this.girth, 1, WorldGenHelper.EnumReplaceMode.SOFT);
        while (leafSpawn > 1) {
            WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafSpawn--, 0), this.girth, 3.0f + this.girth, 1, WorldGenHelper.EnumReplaceMode.SOFT);
            --leafSpawn;
        }
        for (final BlockPos branchEnd : branchEnds) {
            WorldGenHelper.generateCircle(world, rand, branchEnd, 3.0f, 3, 2, leaf, 1.0f, WorldGenHelper.EnumReplaceMode.SOFT);
        }
    }
}
