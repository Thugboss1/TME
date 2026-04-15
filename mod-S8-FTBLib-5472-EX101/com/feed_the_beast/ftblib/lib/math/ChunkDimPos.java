// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.math;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;

public final class ChunkDimPos
{
    public final int posX;
    public final int posZ;
    public final int dim;
    
    public ChunkDimPos(final int x, final int z, final int d) {
        this.posX = x;
        this.posZ = z;
        this.dim = d;
    }
    
    public ChunkDimPos(final ChunkPos pos, final int d) {
        this(pos.field_77276_a, pos.field_77275_b, d);
    }
    
    public ChunkDimPos(final BlockPos pos, final int d) {
        this(MathUtils.chunk(pos.func_177958_n()), MathUtils.chunk(pos.func_177952_p()), d);
    }
    
    public ChunkDimPos(final Entity entity) {
        this(MathUtils.chunk(entity.field_70165_t), MathUtils.chunk(entity.field_70161_v), entity.field_70170_p.field_73011_w.getDimension());
    }
    
    @Override
    public boolean equals(final Object o) {
        return o != null && (o == this || (o instanceof ChunkDimPos && this.equalsChunkDimPos((ChunkDimPos)o)));
    }
    
    public boolean equalsChunkDimPos(final ChunkDimPos p) {
        return p == this || (p.dim == this.dim && p.posX == this.posX && p.posZ == this.posZ);
    }
    
    @Override
    public String toString() {
        return "[" + this.dim + '@' + this.posX + ',' + this.posZ + ']';
    }
    
    @Override
    public int hashCode() {
        return 31 * (31 * this.posX + this.posZ) + this.dim;
    }
    
    public ChunkPos getChunkPos() {
        return new ChunkPos(this.posX, this.posZ);
    }
    
    public int getBlockX() {
        return (this.posX << 4) + 8;
    }
    
    public int getBlockZ() {
        return (this.posZ << 4) + 8;
    }
    
    public BlockDimPos getBlockPos(final int y) {
        return new BlockDimPos(this.getBlockX(), y, this.getBlockZ(), this.dim);
    }
}
