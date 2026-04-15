// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.api;

import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;

public class Chunk3D
{
    public int dimensionId;
    public int x;
    public int z;
    
    public Chunk3D(final int x, final int z, final int dimension) {
        this.x = x;
        this.z = z;
        this.dimensionId = dimension;
    }
    
    public Chunk3D(final Entity entity) {
        this.x = (int)entity.field_70165_t >> 4;
        this.z = (int)entity.field_70161_v >> 4;
        this.dimensionId = entity.field_71093_bK;
    }
    
    public Chunk3D(final Coord4D coord) {
        this.x = coord.x >> 4;
        this.z = coord.z >> 4;
        this.dimensionId = coord.dimensionId;
    }
    
    public boolean exists(final World world) {
        return world.func_72863_F().func_186026_b(this.x, this.z) != null;
    }
    
    public Chunk getChunk(final World world) {
        return world.func_72964_e(this.x, this.z);
    }
    
    public ChunkPos getPos() {
        return new ChunkPos(this.x, this.z);
    }
    
    public Chunk3D clone() {
        return new Chunk3D(this.x, this.z, this.dimensionId);
    }
    
    @Override
    public String toString() {
        return "[Chunk3D: " + this.x + ", " + this.z + ", dim=" + this.dimensionId + "]";
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj instanceof Chunk3D && ((Chunk3D)obj).x == this.x && ((Chunk3D)obj).z == this.z && ((Chunk3D)obj).dimensionId == this.dimensionId;
    }
    
    @Override
    public int hashCode() {
        int code = 1;
        code = 31 * code + this.x;
        code = 31 * code + this.z;
        code = 31 * code + this.dimensionId;
        return code;
    }
}
