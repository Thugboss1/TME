// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.worldgen;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import forestry.api.world.ITreeGenData;

public class TreeBlockTypeLog implements ITreeBlockType
{
    private final ITreeGenData tree;
    private EnumFacing facing;
    
    public TreeBlockTypeLog(final ITreeGenData tree) {
        this.facing = EnumFacing.UP;
        this.tree = tree;
    }
    
    @Override
    public void setDirection(final EnumFacing facing) {
        this.facing = facing;
    }
    
    @Override
    public boolean setBlock(final World world, final BlockPos pos) {
        return this.tree.setLogBlock(world, pos, this.facing);
    }
}
