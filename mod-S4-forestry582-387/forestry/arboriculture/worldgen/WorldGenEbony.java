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

public class WorldGenEbony extends WorldGenTree
{
    public WorldGenEbony(final ITreeGenData tree) {
        super(tree, 10, 4);
    }
    
    @Override
    public Set<BlockPos> generateTrunk(final World world, final Random rand, final TreeBlockTypeLog wood, final BlockPos startPos) {
        int trunksGenerated = 0;
        for (int x = 0; x < this.girth; ++x) {
            for (int z = 0; z < this.girth; ++z) {
                if (rand.nextFloat() < 0.6f) {
                    for (int y = 0; y < this.height; ++y) {
                        WorldGenHelper.addBlock(world, startPos.func_177982_a(x, y, z), wood, WorldGenHelper.EnumReplaceMode.ALL);
                        if (y > this.height / 2 && rand.nextFloat() < 0.1f * (10 / this.height)) {
                            break;
                        }
                    }
                    ++trunksGenerated;
                }
                else {
                    for (int i = 0; i < 1; ++i) {
                        world.func_175698_g(new BlockPos(x, i, z));
                    }
                }
            }
        }
        if (trunksGenerated <= 0) {
            WorldGenHelper.generateTreeTrunk(world, rand, wood, startPos, this.height, 1, 0, 0.6f, null, 0.0f);
        }
        return Collections.emptySet();
    }
    
    @Override
    protected void generateLeaves(final World world, final Random rand, final TreeBlockTypeLeaf leaf, final List<BlockPos> branchEnds, final BlockPos startPos) {
        for (int times = 0; times < 2 * this.height; ++times) {
            int h = 2 * this.girth + rand.nextInt(this.height - this.girth);
            if (rand.nextBoolean() && h < this.height / 2) {
                h = this.height / 2 + rand.nextInt(this.height / 2);
            }
            final int x_off = rand.nextInt(this.girth);
            final int y_off = rand.nextInt(this.girth);
            final BlockPos center = startPos.func_177982_a(x_off, h, y_off);
            final int radius = 1 + rand.nextInt(this.girth);
            WorldGenHelper.generateSphere(world, center, radius, leaf, WorldGenHelper.EnumReplaceMode.AIR);
        }
    }
}
