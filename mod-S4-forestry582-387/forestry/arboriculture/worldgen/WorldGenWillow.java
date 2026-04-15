// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.worldgen;

import java.util.List;
import java.util.Collections;
import net.minecraft.util.EnumFacing;
import forestry.core.worldgen.WorldGenHelper;
import java.util.Set;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import forestry.api.world.ITreeGenData;

public class WorldGenWillow extends WorldGenTree
{
    public WorldGenWillow(final ITreeGenData tree) {
        super(tree, 5, 2);
    }
    
    @Override
    public Set<BlockPos> generateTrunk(final World world, final Random rand, final TreeBlockTypeLog wood, final BlockPos startPos) {
        WorldGenHelper.generateTreeTrunk(world, rand, wood, startPos, this.height, this.girth, 0, 0.8f, null, 0.0f);
        WorldGenHelper.generateSupportStems(wood, world, rand, startPos, this.height, this.girth, 0.2f, 0.2f);
        for (int leafSpawn = this.height - 4; leafSpawn > 2; --leafSpawn) {
            if ((leafSpawn - 3) % 6 == 0) {
                WorldGenHelper.generateBranches(world, rand, wood, startPos.func_177982_a(0, leafSpawn, 0), this.girth, 0.0f, 0.0f, 2, 1, 1.0f);
            }
        }
        return Collections.emptySet();
    }
    
    @Override
    protected void generateLeaves(final World world, final Random rand, final TreeBlockTypeLeaf leaf, final List<BlockPos> branchEnds, final BlockPos startPos) {
        int leafSpawn = this.height + 1;
        WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafSpawn--, 0), this.girth, (float)this.girth, 1, WorldGenHelper.EnumReplaceMode.SOFT);
        WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafSpawn--, 0), this.girth, 1.5f + this.girth, 1, WorldGenHelper.EnumReplaceMode.SOFT);
        WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafSpawn--, 0), this.girth, 2.5f + this.girth, 1, WorldGenHelper.EnumReplaceMode.SOFT);
        WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafSpawn--, 0), this.girth, 3.0f + this.girth, 1, WorldGenHelper.EnumReplaceMode.SOFT);
        WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafSpawn--, 0), this.girth, 3.0f + this.girth, 1, WorldGenHelper.EnumReplaceMode.SOFT);
        while (leafSpawn > 2) {
            WorldGenHelper.generateCircleFromTreeStartPos(world, rand, startPos.func_177982_a(0, leafSpawn--, 0), this.girth, 4.0f, 2, 1, leaf, 1.0f, WorldGenHelper.EnumReplaceMode.AIR);
        }
        WorldGenHelper.generateCircleFromTreeStartPos(world, rand, startPos.func_177982_a(0, leafSpawn--, 0), this.girth, 4.0f, 1, 1, leaf, 1.0f, WorldGenHelper.EnumReplaceMode.AIR);
        WorldGenHelper.generateCircleFromTreeStartPos(world, rand, startPos.func_177982_a(0, leafSpawn--, 0), this.girth, 4.0f, 1, 1, leaf, 1.0f, WorldGenHelper.EnumReplaceMode.AIR);
        WorldGenHelper.generateCircleFromTreeStartPos(world, rand, startPos.func_177982_a(0, leafSpawn, 0), this.girth, 4.0f, 1, 1, leaf, 0.4f, WorldGenHelper.EnumReplaceMode.AIR);
    }
}
