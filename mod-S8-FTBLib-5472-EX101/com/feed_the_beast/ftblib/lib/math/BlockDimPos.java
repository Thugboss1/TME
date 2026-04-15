// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.math;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.MathHelper;
import javax.annotation.Nullable;

public final class BlockDimPos
{
    public final int posX;
    public final int posY;
    public final int posZ;
    public final int dim;
    
    @Nullable
    public static BlockDimPos fromIntArray(@Nullable final int[] ai) {
        return (ai == null || ai.length < 3) ? null : new BlockDimPos(ai[0], ai[1], ai[2], (ai.length > 3) ? ai[3] : 0);
    }
    
    public BlockDimPos(final int x, final int y, final int z, final int d) {
        this.posX = x;
        this.posY = y;
        this.posZ = z;
        this.dim = d;
    }
    
    public BlockDimPos(final double x, final double y, final double z, final int d) {
        this(MathHelper.func_76128_c(x), MathHelper.func_76128_c(y), MathHelper.func_76128_c(z), d);
    }
    
    public BlockDimPos(final Vec3i p, final int d) {
        this(p.func_177958_n(), p.func_177956_o(), p.func_177952_p(), d);
    }
    
    public BlockDimPos(final Entity entity) {
        this(entity.field_70165_t, entity.field_70163_u + 0.1, entity.field_70161_v, entity.field_71093_bK);
    }
    
    public BlockDimPos(final ICommandSender sender) {
        this((Vec3i)sender.func_180425_c(), sender.func_130014_f_().field_73011_w.getDimension());
    }
    
    public int[] toIntArray() {
        return new int[] { this.posX, this.posY, this.posZ, this.dim };
    }
    
    @Override
    public String toString() {
        return "[" + this.dim + '@' + this.posX + ',' + this.posY + ',' + this.posZ + ']';
    }
    
    @Override
    public boolean equals(final Object o) {
        return o != null && (o == this || (o instanceof BlockDimPos && this.equalsPos((BlockDimPos)o)));
    }
    
    @Override
    public int hashCode() {
        return 31 * (31 * (31 * this.posX + this.posY) + this.posZ) + this.dim;
    }
    
    public Vec3d toVec() {
        return new Vec3d(this.posX + 0.5, this.posY + 0.5, this.posZ + 0.5);
    }
    
    public ChunkDimPos toChunkPos() {
        return new ChunkDimPos(MathUtils.chunk(this.posX), MathUtils.chunk(this.posZ), this.dim);
    }
    
    public BlockPos getBlockPos() {
        return new BlockPos(this.posX, this.posY, this.posZ);
    }
    
    public BlockDimPos copy() {
        return new BlockDimPos(this.posX, this.posY, this.posZ, this.dim);
    }
    
    public boolean equalsPos(final BlockDimPos p) {
        return p == this || (p.dim == this.dim && p.posX == this.posX && p.posY == this.posY && p.posZ == this.posZ);
    }
    
    public BlockDimPos add(final int x, final int y, final int z) {
        return (x == 0 && y == 0 && z == 0) ? this : new BlockDimPos(this.posX + x, this.posY + y, this.posZ + z, this.dim);
    }
    
    public TeleporterDimPos teleporter() {
        return TeleporterDimPos.of(this.posX + 0.5, this.posY + 0.1, this.posZ + 0.5, this.dim);
    }
}
