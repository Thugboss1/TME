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

public class WorldGenJungle extends WorldGenTreeVanilla
{
    public WorldGenJungle(final ITreeGenData tree) {
        super(tree);
    }
    
    @Override
    public Set<BlockPos> generateTrunk(final World world, final Random rand, final TreeBlockTypeLog wood, final BlockPos startPos) {
        int height = this.height;
        float vinesChance = 0.0f;
        if (this.girth >= 2) {
            height *= (int)1.5f;
            vinesChance = 0.8f;
        }
        WorldGenHelper.generateTreeTrunk(world, rand, wood, startPos, height, this.girth, 0, vinesChance, null, 0.0f);
        final Set<BlockPos> branchCoords = new HashSet<BlockPos>();
        if (height > 10) {
            for (int branchSpawn = 6; branchSpawn < height - 2; branchSpawn += rand.nextInt(4)) {
                branchCoords.addAll(WorldGenHelper.generateBranches(world, rand, wood, startPos.func_177982_a(0, branchSpawn, 0), this.girth, 0.5f, 0.0f, 2, 1, 0.25f));
            }
        }
        return branchCoords;
    }
    
    @Override
    protected void generateLeaves(final World world, final Random rand, final TreeBlockTypeLeaf leaf, final List<BlockPos> branchEnds, final BlockPos startPos) {
        int height = this.height;
        if (this.girth >= 2) {
            height *= (int)1.5f;
        }
        for (final BlockPos branchEnd : branchEnds) {
            WorldGenHelper.generateCylinderFromPos(world, leaf, branchEnd, (float)this.girth, 1, WorldGenHelper.EnumReplaceMode.AIR);
        }
        int leafSpawn = height + 1;
        final float canopyRadiusMultiplier = height / 7.0f;
        WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafSpawn--, 0), this.girth, (float)this.girth, 1, WorldGenHelper.EnumReplaceMode.SOFT);
        WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafSpawn--, 0), this.girth, 0.5f * canopyRadiusMultiplier + this.girth, 1, WorldGenHelper.EnumReplaceMode.SOFT);
        WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafSpawn--, 0), this.girth, 1.9f * canopyRadiusMultiplier + this.girth, 1, WorldGenHelper.EnumReplaceMode.SOFT);
        WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafSpawn, 0), this.girth, 1.9f * canopyRadiusMultiplier + this.girth, 1, WorldGenHelper.EnumReplaceMode.SOFT);
    }
}
