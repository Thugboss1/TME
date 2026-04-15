// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.worldgen;

import net.minecraft.util.EnumFacing;
import forestry.core.worldgen.WorldGenHelper;
import net.minecraft.util.math.BlockPos;
import java.util.List;
import java.util.Random;
import net.minecraft.world.World;
import forestry.api.world.ITreeGenData;

public class WorldGenBalsa extends WorldGenTree
{
    public WorldGenBalsa(final ITreeGenData tree) {
        super(tree, 6, 6);
    }
    
    @Override
    protected void generateLeaves(final World world, final Random rand, final TreeBlockTypeLeaf leaf, final List<BlockPos> branchEnds, final BlockPos startPos) {
        final BlockPos topPos = startPos.func_177982_a(0, this.height + 1, 0);
        final BlockPos.MutableBlockPos leafCenter = new BlockPos.MutableBlockPos(topPos);
        final float leafRadius = (this.girth - 1.0f) / 2.0f;
        WorldGenHelper.addBlock(world, (BlockPos)leafCenter, leaf, WorldGenHelper.EnumReplaceMode.AIR);
        leafCenter.func_189536_c(EnumFacing.DOWN);
        WorldGenHelper.generateCylinderFromPos(world, leaf, (BlockPos)leafCenter, leafRadius + this.girth, 1, WorldGenHelper.EnumReplaceMode.SOFT);
        leafCenter.func_189536_c(EnumFacing.DOWN);
        if (this.height > 10) {
            WorldGenHelper.generateCylinderFromPos(world, leaf, (BlockPos)leafCenter, leafRadius + this.girth, 1, WorldGenHelper.EnumReplaceMode.SOFT);
            leafCenter.func_189536_c(EnumFacing.DOWN);
        }
        while (leafCenter.func_177956_o() > topPos.func_177956_o() - 6) {
            WorldGenHelper.generateCylinderFromPos(world, leaf, (BlockPos)leafCenter, leafRadius + this.girth, 1, WorldGenHelper.EnumReplaceMode.SOFT);
            leafCenter.func_189536_c(EnumFacing.DOWN);
        }
    }
}
