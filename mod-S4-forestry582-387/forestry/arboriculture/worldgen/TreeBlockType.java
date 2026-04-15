// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.worldgen;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;

public class TreeBlockType implements ITreeBlockType
{
    private final IBlockState blockState;
    
    public TreeBlockType(final IBlockState blockState) {
        this.blockState = blockState;
    }
    
    @Override
    public void setDirection(final EnumFacing facing) {
    }
    
    @Override
    public boolean setBlock(final World world, final BlockPos pos) {
        return world.func_175656_a(pos, this.blockState);
    }
    
    public IBlockState getBlockState() {
        return this.blockState;
    }
}
