// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.worldgen;

import java.util.List;
import java.util.Iterator;
import java.util.HashSet;
import java.util.Collection;
import forestry.core.worldgen.WorldGenHelper;
import java.util.Set;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import forestry.api.world.ITreeGenData;

public class WorldGenAcacia extends WorldGenTree
{
    public WorldGenAcacia(final ITreeGenData tree) {
        super(tree, 5, 2);
    }
    
    @Override
    public Set<BlockPos> generateTrunk(final World world, final Random rand, final TreeBlockTypeLog wood, final BlockPos startPos) {
        final WorldGenHelper.Direction leanDirection = WorldGenHelper.Direction.getRandom(rand);
        final float leanAmount = this.height / 4.0f;
        final Set<BlockPos> treeTops = WorldGenHelper.generateTreeTrunk(world, rand, wood, startPos, this.height, this.girth, 0, 0.0f, leanDirection.facing, leanAmount);
        if (this.height > 5 && rand.nextBoolean()) {
            final WorldGenHelper.Direction branchDirection = WorldGenHelper.Direction.getRandomOther(rand, leanDirection);
            final Set<BlockPos> treeTops2 = WorldGenHelper.generateTreeTrunk(world, rand, wood, startPos, Math.round(this.height * 0.66f), this.girth, 0, 0.0f, branchDirection.facing, leanAmount);
            treeTops.addAll(treeTops2);
        }
        final Set<BlockPos> branchEnds = new HashSet<BlockPos>();
        for (final BlockPos treeTop : treeTops) {
            final int xOffset = treeTop.func_177958_n();
            int yOffset = treeTop.func_177956_o() - startPos.func_177956_o() + 1;
            final int zOffset = treeTop.func_177952_p();
            final float canopyMultiplier = (1.5f * this.height - yOffset + 2.0f) / 4.0f;
            final int canopyThickness = Math.max(1, Math.round(yOffset / 10.0f));
            branchEnds.add(new BlockPos(xOffset, startPos.func_177956_o() + yOffset--, zOffset));
            --yOffset;
            final float canopyWidth = rand.nextBoolean() ? 3.0f : 2.5f;
            final int radius = Math.round(canopyMultiplier * canopyWidth - 4.0f);
            final BlockPos pos = new BlockPos(xOffset, startPos.func_177956_o() + yOffset - canopyThickness, zOffset);
            branchEnds.addAll(WorldGenHelper.generateBranches(world, rand, wood, pos, this.girth, 0.0f, 0.1f, radius, 2, 1.0f));
        }
        return branchEnds;
    }
    
    @Override
    protected void generateLeaves(final World world, final Random rand, final TreeBlockTypeLeaf leaf, final List<BlockPos> branchEnds, final BlockPos startPos) {
        for (final BlockPos branchEnd : branchEnds) {
            final int leafSpawn = branchEnd.func_177956_o() - startPos.func_177956_o();
            final int canopyThickness = Math.max(1, Math.round(leafSpawn / 10.0f));
            final float canopyMultiplier = (1.5f * this.height - leafSpawn + 2.0f) / 4.0f;
            final float canopyWidth = rand.nextBoolean() ? 1.0f : 1.5f;
            final BlockPos center = new BlockPos(branchEnd.func_177958_n(), leafSpawn - canopyThickness + 1 + startPos.func_177956_o(), branchEnd.func_177952_p());
            final float radius = Math.max(1.0f, canopyMultiplier * canopyWidth + this.girth);
            WorldGenHelper.generateCylinderFromPos(world, leaf, center, radius, canopyThickness, WorldGenHelper.EnumReplaceMode.AIR);
        }
    }
}
