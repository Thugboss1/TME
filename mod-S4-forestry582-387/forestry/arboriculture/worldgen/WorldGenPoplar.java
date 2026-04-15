// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.worldgen;

import forestry.core.worldgen.WorldGenHelper;
import net.minecraft.util.math.BlockPos;
import java.util.List;
import java.util.Random;
import net.minecraft.world.World;
import forestry.api.world.ITreeGenData;

public class WorldGenPoplar extends WorldGenTree
{
    public WorldGenPoplar(final ITreeGenData tree) {
        super(tree, 8, 3);
    }
    
    @Override
    protected void generateLeaves(final World world, final Random rand, final TreeBlockTypeLeaf leaf, final List<BlockPos> branchEnds, final BlockPos startPos) {
        int leafSpawn = this.height + 1;
        final float leafRadius = (this.girth - 1.0f) / 2.0f;
        while (leafSpawn > this.girth - 1) {
            WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafSpawn--, 0), this.girth, leafRadius + this.girth, 1, WorldGenHelper.EnumReplaceMode.SOFT);
        }
    }
}
