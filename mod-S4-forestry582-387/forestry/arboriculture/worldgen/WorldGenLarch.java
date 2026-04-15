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

public class WorldGenLarch extends WorldGenTree
{
    public WorldGenLarch(final ITreeGenData tree) {
        super(tree, 6, 5);
    }
    
    @Override
    protected void generateLeaves(final World world, final Random rand, final TreeBlockTypeLeaf leaf, final List<BlockPos> branchEnds, final BlockPos startPos) {
        int leafSpawn = this.height + 1;
        final float sizeMultiplier = Math.max((float)(this.height / 8), 1.0f);
        WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafSpawn--, 0), this.girth, (float)this.girth, 1, WorldGenHelper.EnumReplaceMode.SOFT);
        WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafSpawn--, 0), this.girth, sizeMultiplier + this.girth, 1, WorldGenHelper.EnumReplaceMode.SOFT);
        while (leafSpawn > 2) {
            WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafSpawn--, 0), this.girth, 2.0f * sizeMultiplier + this.girth, 1, WorldGenHelper.EnumReplaceMode.SOFT);
            WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafSpawn--, 0), this.girth, sizeMultiplier + this.girth, 1, WorldGenHelper.EnumReplaceMode.SOFT);
        }
    }
}
