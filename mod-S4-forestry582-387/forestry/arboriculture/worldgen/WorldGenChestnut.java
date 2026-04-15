// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.worldgen;

import java.util.Iterator;
import java.util.List;
import net.minecraft.util.EnumFacing;
import forestry.core.worldgen.WorldGenHelper;
import java.util.Set;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import forestry.api.world.ITreeGenData;

public class WorldGenChestnut extends WorldGenTree
{
    public WorldGenChestnut(final ITreeGenData tree) {
        super(tree, 7, 3);
    }
    
    @Override
    public Set<BlockPos> generateTrunk(final World world, final Random rand, final TreeBlockTypeLog wood, final BlockPos startPos) {
        WorldGenHelper.generateTreeTrunk(world, rand, wood, startPos, this.height, this.girth, 0, 0.0f, null, 0.0f);
        int branchHeight = 4;
        if (rand.nextBoolean()) {
            --branchHeight;
        }
        final int branchRadius = this.height / 2;
        return WorldGenHelper.generateBranches(world, rand, wood, startPos.func_177982_a(0, branchHeight, 0), this.girth, 0.5f, 0.5f, branchRadius, 2, 1.0f);
    }
    
    @Override
    protected void generateLeaves(final World world, final Random rand, final TreeBlockTypeLeaf leaf, final List<BlockPos> branchEnds, final BlockPos startPos) {
        int leafSpawn = this.height + 1;
        WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafSpawn--, 0), this.girth, (float)this.girth, 1, WorldGenHelper.EnumReplaceMode.SOFT);
        WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafSpawn--, 0), this.girth, 0.5f + this.girth, 1, WorldGenHelper.EnumReplaceMode.SOFT);
        while (leafSpawn > 4) {
            WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafSpawn--, 0), this.girth, 2.0f + this.girth, 1, WorldGenHelper.EnumReplaceMode.SOFT);
        }
        if (rand.nextBoolean()) {
            WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafSpawn--, 0), this.girth, 2.0f + this.girth, 1, WorldGenHelper.EnumReplaceMode.SOFT);
        }
        for (final BlockPos branchEnd : branchEnds) {
            WorldGenHelper.generateCylinderFromPos(world, leaf, branchEnd, 1.0f + this.girth, 2, WorldGenHelper.EnumReplaceMode.AIR);
        }
        WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafSpawn, 0), this.girth, 1.5f + this.girth, 1, WorldGenHelper.EnumReplaceMode.SOFT);
    }
}
