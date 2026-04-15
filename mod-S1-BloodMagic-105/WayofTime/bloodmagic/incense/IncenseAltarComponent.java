// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.incense;

import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;

public class IncenseAltarComponent
{
    public final BlockPos offsetPos;
    public final Block block;
    public final IBlockState state;
    
    public IncenseAltarComponent(final BlockPos offsetPos, final Block block, final IBlockState state) {
        this.offsetPos = offsetPos;
        this.block = block;
        this.state = state;
    }
    
    public boolean doesBlockMatch(final Block block, final IBlockState state) {
        return this.block == block && block.func_176201_c(state) == this.block.func_176201_c(this.state);
    }
    
    public BlockPos getOffset(final EnumFacing rotation) {
        return new BlockPos(this.getX(rotation), this.offsetPos.func_177956_o(), this.getZ(rotation));
    }
    
    public int getX(final EnumFacing direction) {
        switch (direction) {
            case EAST: {
                return -this.offsetPos.func_177952_p();
            }
            case SOUTH: {
                return -this.offsetPos.func_177958_n();
            }
            case WEST: {
                return this.offsetPos.func_177952_p();
            }
            default: {
                return this.offsetPos.func_177958_n();
            }
        }
    }
    
    public int getZ(final EnumFacing direction) {
        switch (direction) {
            case EAST: {
                return this.offsetPos.func_177958_n();
            }
            case SOUTH: {
                return -this.offsetPos.func_177952_p();
            }
            case WEST: {
                return -this.offsetPos.func_177958_n();
            }
            default: {
                return this.offsetPos.func_177952_p();
            }
        }
    }
}
