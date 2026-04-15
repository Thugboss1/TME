// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.worldgen;

import net.minecraft.util.EnumFacing;
import java.util.Random;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import forestry.api.world.ITreeGenData;

public class BlockTypeLog implements WorldGenBlockType
{
    private final ITreeGenData treeGenData;
    
    public BlockTypeLog(final ITreeGenData treeGenData) {
        this.treeGenData = treeGenData;
    }
    
    @Override
    public void setBlock(final World world, final ITreeGenData tree, final BlockPos pos, final Random random) {
        this.treeGenData.setLogBlock(world, pos, EnumFacing.UP);
    }
}
