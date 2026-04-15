// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.datastructures;

import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import net.minecraft.util.math.BlockPos;

public class PosFacing
{
    @Nonnull
    final BlockPos pos;
    @Nonnull
    final EnumFacing side;
    
    public PosFacing(@Nonnull final BlockPos pos, @Nonnull final EnumFacing side) {
        this.pos = pos;
        this.side = side;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PosFacing)) {
            return false;
        }
        final PosFacing posFacing = (PosFacing)o;
        return this.pos.equals((Object)posFacing.pos) && this.side == posFacing.side;
    }
    
    @Override
    public int hashCode() {
        int result = this.pos.hashCode();
        result = 31 * result + this.side.hashCode();
        return result;
    }
    
    @Nonnull
    public BlockPos getPos() {
        return this.pos;
    }
    
    @Nonnull
    public EnumFacing getSide() {
        return this.side;
    }
}
