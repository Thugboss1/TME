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

public class WorldGenKapok extends WorldGenTree
{
    public WorldGenKapok(final ITreeGenData tree) {
        super(tree, 10, 8);
    }
    
    @Override
    public Set<BlockPos> generateTrunk(final World world, final Random rand, final TreeBlockTypeLog wood, final BlockPos startPos) {
        WorldGenHelper.generateTreeTrunk(world, rand, wood, startPos, this.height, this.girth, 0, 0.6f, null, 0.0f);
        WorldGenHelper.generateSupportStems(wood, world, rand, startPos, this.height, this.girth, 0.8f, 0.4f);
        final Set<BlockPos> branchCoords = new HashSet<BlockPos>();
        for (int leafSpawn = this.height + 1; leafSpawn > this.height - 4; leafSpawn -= 2) {
            final int radius = Math.round(this.girth * (this.height - leafSpawn) / 1.5f) + 6;
            branchCoords.addAll(WorldGenHelper.generateBranches(world, rand, wood, startPos.func_177982_a(0, leafSpawn, 0), this.girth, 0.3f, 0.25f, radius, 6, 1.0f));
        }
        return branchCoords;
    }
    
    @Override
    protected void generateLeaves(final World world, final Random rand, final TreeBlockTypeLeaf leaf, final List<BlockPos> branchEnds, final BlockPos startPos) {
        int leafSpawn = this.height + 1;
        WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafSpawn--, 0), this.girth, (float)this.girth, 1, WorldGenHelper.EnumReplaceMode.SOFT);
        WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafSpawn--, 0), this.girth, 0.5f + this.girth, 1, WorldGenHelper.EnumReplaceMode.SOFT);
        WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafSpawn, 0), this.girth, 1.9f + this.girth, 1, WorldGenHelper.EnumReplaceMode.SOFT);
        for (final BlockPos branchEnd : branchEnds) {
            WorldGenHelper.generateCylinderFromPos(world, leaf, branchEnd.func_177984_a(), 2.0f + this.girth, 2, WorldGenHelper.EnumReplaceMode.AIR);
        }
        for (int times = 0; times < this.height / 4; ++times) {
            int h = 10 + rand.nextInt(Math.max(1, this.height - 10));
            if (rand.nextBoolean() && h < this.height / 2) {
                h = this.height / 2 + rand.nextInt(this.height / 2);
            }
            final int x_off = -1 + rand.nextInt(3);
            final int y_off = -1 + rand.nextInt(3);
            WorldGenHelper.generateSphere(world, startPos.func_177982_a(x_off, h, y_off), 1 + rand.nextInt(1), leaf, WorldGenHelper.EnumReplaceMode.AIR);
        }
    }
}
