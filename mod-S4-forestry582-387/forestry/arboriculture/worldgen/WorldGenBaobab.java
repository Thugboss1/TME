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

public class WorldGenBaobab extends WorldGenTree
{
    public WorldGenBaobab(final ITreeGenData tree) {
        super(tree, 6, 6);
    }
    
    @Override
    public Set<BlockPos> generateTrunk(final World world, final Random rand, final TreeBlockTypeLog wood, final BlockPos startPos) {
        WorldGenHelper.generateTreeTrunk(world, rand, wood, startPos, this.height - 1, this.girth, 0, 0.0f, null, 0.0f);
        if (rand.nextFloat() < 0.3f) {
            WorldGenHelper.generateCylinderFromTreeStartPos(world, wood, startPos.func_177982_a(0, this.height - 1, 0), this.girth, (float)this.girth, 1, WorldGenHelper.EnumReplaceMode.SOFT);
        }
        else if (rand.nextBoolean()) {
            WorldGenHelper.generateCylinderFromTreeStartPos(world, wood, startPos.func_177982_a(0, this.height - 1, this.girth / 2), this.girth, (float)(this.girth - 1), 1, WorldGenHelper.EnumReplaceMode.SOFT);
        }
        return WorldGenHelper.generateBranches(world, rand, wood, startPos.func_177982_a(0, this.height - 2, 0), this.girth, 0.0f, 0.5f, 4, 6, 1.0f);
    }
    
    @Override
    protected void generateLeaves(final World world, final Random rand, final TreeBlockTypeLeaf leaf, final List<BlockPos> branchEnds, final BlockPos startPos) {
        for (final BlockPos branchEnd : branchEnds) {
            WorldGenHelper.generateCylinderFromPos(world, leaf, branchEnd, (float)this.girth, 2, WorldGenHelper.EnumReplaceMode.AIR);
        }
        int leafSpawn = this.height + 1;
        WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafSpawn--, 0), this.girth, 2.0f + this.girth, 1, WorldGenHelper.EnumReplaceMode.SOFT);
        WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafSpawn--, 0), this.girth, 1.5f + this.girth, 1, WorldGenHelper.EnumReplaceMode.SOFT);
        WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafSpawn, 0), this.girth, 1.0f + this.girth, 1, WorldGenHelper.EnumReplaceMode.SOFT);
        for (int times = 0; times < this.height / 2; ++times) {
            int h = this.height - 1 + rand.nextInt(4);
            if (rand.nextBoolean() && h < this.height / 2) {
                h = this.height / 2 + rand.nextInt(this.height / 2);
            }
            final int x_off = -this.girth + rand.nextInt(2 * this.girth);
            final int y_off = -this.girth + rand.nextInt(2 * this.girth);
            final BlockPos center = startPos.func_177982_a(x_off, h, y_off);
            int radius = 1;
            if (this.girth > 1) {
                radius += rand.nextInt(this.girth - 1);
            }
            WorldGenHelper.generateSphere(world, center, radius, leaf, WorldGenHelper.EnumReplaceMode.AIR);
        }
        for (int times = 0; times < this.height / 4; ++times) {
            final int delim = this.modifyByHeight(world, 6, 0, this.height);
            int h2 = delim + ((delim < this.height) ? rand.nextInt(this.height - delim) : 0);
            if (rand.nextBoolean() && h2 < this.height / 2) {
                h2 = this.height / 2 + rand.nextInt(this.height / 2);
            }
            final int x_off2 = -1 + rand.nextInt(3);
            final int y_off2 = -1 + rand.nextInt(3);
            final BlockPos center2 = startPos.func_177982_a(x_off2, h2, y_off2);
            final int radius2 = 1 + rand.nextInt(2);
            WorldGenHelper.generateSphere(world, center2, radius2, leaf, WorldGenHelper.EnumReplaceMode.AIR);
        }
    }
}
