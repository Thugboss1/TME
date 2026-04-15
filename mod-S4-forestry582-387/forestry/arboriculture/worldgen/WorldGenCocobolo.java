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

public class WorldGenCocobolo extends WorldGenTree
{
    public WorldGenCocobolo(final ITreeGenData tree) {
        super(tree, 8, 8);
    }
    
    @Override
    public Set<BlockPos> generateTrunk(final World world, final Random rand, final TreeBlockTypeLog wood, final BlockPos startPos) {
        return WorldGenHelper.generateTreeTrunk(world, rand, wood, startPos, this.height, this.girth, 0, 0.0f, null, 0.0f);
    }
    
    @Override
    protected void generateLeaves(final World world, final Random rand, final TreeBlockTypeLeaf leaf, final List<BlockPos> branchEnds, final BlockPos startPos) {
        int leafSpawn = this.height;
        for (final BlockPos treeTop : branchEnds) {
            WorldGenHelper.addBlock(world, treeTop.func_177984_a(), leaf, WorldGenHelper.EnumReplaceMode.AIR);
        }
        --leafSpawn;
        WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafSpawn--, 0), this.girth, (float)(1 + this.girth), 1, WorldGenHelper.EnumReplaceMode.SOFT);
        if (this.height > 10) {
            WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafSpawn--, 0), this.girth, (float)(2 + this.girth), 1, WorldGenHelper.EnumReplaceMode.SOFT);
        }
        WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(0, leafSpawn, 0), this.girth, (float)this.girth, 1, WorldGenHelper.EnumReplaceMode.SOFT);
        --leafSpawn;
        while (leafSpawn > 4) {
            int offset = 1;
            if (rand.nextBoolean()) {
                offset = -1;
            }
            final float radius = (leafSpawn % 2 == 0) ? ((float)(2 + this.girth)) : ((float)this.girth);
            WorldGenHelper.generateCylinderFromTreeStartPos(world, leaf, startPos.func_177982_a(offset, leafSpawn, offset), this.girth, radius, 1, WorldGenHelper.EnumReplaceMode.AIR);
            --leafSpawn;
        }
    }
}
