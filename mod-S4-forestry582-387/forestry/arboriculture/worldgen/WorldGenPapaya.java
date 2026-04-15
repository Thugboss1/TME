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

public class WorldGenPapaya extends WorldGenTree
{
    public WorldGenPapaya(final ITreeGenData tree) {
        super(tree, 7, 2);
    }
    
    @Override
    public Set<BlockPos> generateTrunk(final World world, final Random rand, final TreeBlockTypeLog wood, final BlockPos startPos) {
        WorldGenHelper.generateTreeTrunk(world, rand, wood, startPos, this.height, this.girth, 0, 0.0f, null, 0.0f);
        return WorldGenHelper.generateBranches(world, rand, wood, startPos.func_177982_a(0, this.height - 1, 0), this.girth, 0.15f, 0.25f, this.height / 4, 1, 0.25f);
    }
    
    @Override
    protected void generateLeaves(final World world, final Random rand, final TreeBlockTypeLeaf leaf, final List<BlockPos> branchEnds, final BlockPos startPos) {
        for (final BlockPos branchEnd : branchEnds) {
            WorldGenHelper.generateCylinderFromPos(world, leaf, branchEnd, (float)(1 + this.girth), 1, WorldGenHelper.EnumReplaceMode.AIR);
        }
        int yCenter = this.height - this.girth;
        yCenter = ((yCenter > 3) ? yCenter : 4);
        WorldGenHelper.generateSphereFromTreeStartPos(world, startPos.func_177982_a(0, yCenter, 0), this.girth, Math.round((2 + rand.nextInt(this.girth)) * (this.height / 8.0f)), leaf, WorldGenHelper.EnumReplaceMode.AIR);
    }
}
