// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.model;

import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;

final class AutoRotatingCacheKey
{
    private final IBlockState blockState;
    private final EnumFacing forward;
    private final EnumFacing up;
    private final EnumFacing side;
    
    AutoRotatingCacheKey(final IBlockState blockState, final EnumFacing forward, final EnumFacing up, final EnumFacing side) {
        this.blockState = blockState;
        this.forward = forward;
        this.up = up;
        this.side = side;
    }
    
    public IBlockState getBlockState() {
        return this.blockState;
    }
    
    public EnumFacing getForward() {
        return this.forward;
    }
    
    public EnumFacing getUp() {
        return this.up;
    }
    
    public EnumFacing getSide() {
        return this.side;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final AutoRotatingCacheKey cacheKey = (AutoRotatingCacheKey)o;
        return this.blockState.equals(cacheKey.blockState) && this.forward == cacheKey.forward && this.up == cacheKey.up && this.side == cacheKey.side;
    }
    
    @Override
    public int hashCode() {
        int result = this.blockState.hashCode();
        result = 31 * result + this.forward.hashCode();
        result = 31 * result + this.up.hashCode();
        result = 31 * result + ((this.side != null) ? this.side.hashCode() : 0);
        return result;
    }
}
