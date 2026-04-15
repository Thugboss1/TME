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

public class WorldGenPadauk extends WorldGenTree
{
    public WorldGenPadauk(final ITreeGenData tree) {
        super(tree, 6, 6);
    }
    
    @Override
    public Set<BlockPos> generateTrunk(final World world, final Random rand, final TreeBlockTypeLog wood, final BlockPos startPos) {
        WorldGenHelper.generateTreeTrunk(world, rand, wood, startPos, this.height, this.girth, 0, 0.0f, null, 0.0f);
        final int branchSpawn = this.height - 2;
        int count = 0;
        final int max = 3;
        final int min = 1;
        final int canopyHeight = rand.nextInt(max - min + 1) + min;
        while (branchSpawn > 3 && count < canopyHeight) {
            ++count;
            for (int i = 0; i < this.girth * 4; ++i) {
                if (rand.nextBoolean()) {
                    final int[] offset = { -1, 1 };
                    final int offsetValue = offset[new Random().nextInt(offset.length)];
                    final int maxBranchLength = 3;
                    final int branchLength = new Random().nextInt(maxBranchLength + 1);
                    final EnumFacing[] direction = { EnumFacing.NORTH, EnumFacing.EAST };
                    final EnumFacing directionValue = direction[new Random().nextInt(direction.length)];
                    int branchSpawnY = branchSpawn;
                    for (int j = 1; j < branchLength + 1; ++j) {
                        if (j == branchLength && rand.nextBoolean()) {
                            ++branchSpawnY;
                        }
                        wood.setDirection(directionValue);
                        if (directionValue == EnumFacing.NORTH) {
                            WorldGenHelper.addBlock(world, startPos.func_177982_a(0, branchSpawnY, j * offsetValue), wood, WorldGenHelper.EnumReplaceMode.ALL);
                        }
                        else if (directionValue == EnumFacing.EAST) {
                            WorldGenHelper.addBlock(world, startPos.func_177982_a(j * offsetValue, branchSpawnY, 0), wood, WorldGenHelper.EnumReplaceMode.ALL);
                        }
                    }
                }
            }
        }
        return Collections.emptySet();
    }
    
    @Override
    protected void generateLeaves(final World world, final Random rand, final TreeBlockTypeLeaf leaf, final List<BlockPos> branchEnds, final BlockPos startPos) {
        int leafSpawn = this.height + 1;
        WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafSpawn--, 0), this.girth, (float)this.girth, 1, WorldGenHelper.EnumReplaceMode.SOFT);
        WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafSpawn--, 0), this.girth, 1.5f + this.girth, 1, WorldGenHelper.EnumReplaceMode.SOFT);
        WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafSpawn--, 0), this.girth, 3.0f + this.girth, 1, WorldGenHelper.EnumReplaceMode.SOFT);
        int count = 0;
        final int max = 3;
        final int min = 1;
        for (int canopyHeight = rand.nextInt(max - min + 1) + min; leafSpawn > 3 && count < canopyHeight; ++count) {
            final int yCenter = leafSpawn--;
            WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, yCenter, 0), this.girth, 4.5f + this.girth, 1, WorldGenHelper.EnumReplaceMode.SOFT);
        }
    }
}
