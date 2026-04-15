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

public class WorldGenLemon extends WorldGenTree
{
    public WorldGenLemon(final ITreeGenData tree) {
        super(tree, 6, 3);
    }
    
    @Override
    protected void generateLeaves(final World world, final Random rand, final TreeBlockTypeLeaf leaf, final List<BlockPos> branchEnds, final BlockPos startPos) {
        int yCenter = this.height - this.girth;
        yCenter = ((yCenter > 2) ? yCenter : 3);
        int radius = Math.round((2 + rand.nextInt(this.girth)) * (this.height / 4.0f));
        if (radius > 4) {
            radius = 4;
        }
        WorldGenHelper.generateSphereFromTreeStartPos(world, startPos.func_177982_a(0, yCenter, 0), this.girth, radius, leaf, WorldGenHelper.EnumReplaceMode.AIR);
    }
}
