// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.api;

import net.minecraft.entity.player.EntityPlayerMP;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.entity.player.EntityPlayer;

public class Range4D
{
    public int dimensionId;
    public int xMin;
    public int yMin;
    public int zMin;
    public int xMax;
    public int yMax;
    public int zMax;
    
    public Range4D(final int minX, final int minY, final int minZ, final int maxX, final int maxY, final int maxZ, final int dimension) {
        this.xMin = minX;
        this.yMin = minY;
        this.zMin = minZ;
        this.xMax = maxX;
        this.yMax = maxY;
        this.zMax = maxZ;
        this.dimensionId = dimension;
    }
    
    public Range4D(final Chunk3D chunk) {
        this.xMin = chunk.x * 16;
        this.yMin = 0;
        this.zMin = chunk.z * 16;
        this.xMax = this.xMin + 16;
        this.yMax = 255;
        this.zMax = this.zMin + 16;
        this.dimensionId = chunk.dimensionId;
    }
    
    public Range4D(final Coord4D coord) {
        this(coord.x, coord.y, coord.z, coord.x + 1, coord.y + 1, coord.z + 1, coord.dimensionId);
    }
    
    public static Range4D getChunkRange(final EntityPlayer player) {
        final int radius = FMLCommonHandler.instance().getMinecraftServerInstance().func_184103_al().func_72395_o();
        return new Range4D(new Chunk3D((Entity)player)).expandChunks(radius);
    }
    
    public Range4D expandChunks(final int chunks) {
        this.xMin -= chunks * 16;
        this.xMax += chunks * 16;
        this.zMin -= chunks * 16;
        this.zMax += chunks * 16;
        return this;
    }
    
    public Range4D expandFromCenter(final int radius) {
        this.xMin -= radius;
        this.xMax += radius;
        this.zMin -= radius;
        this.zMax += radius;
        return this;
    }
    
    public Set<Chunk3D> getIntersectingChunks() {
        final Set<Chunk3D> set = new HashSet<Chunk3D>();
        for (int chunkX = this.xMin >> 4; chunkX <= this.xMax - 1 >> 4; ++chunkX) {
            for (int chunkZ = this.zMin >> 4; chunkZ <= this.zMax - 1 >> 4; ++chunkZ) {
                set.add(new Chunk3D(chunkX, chunkZ, this.dimensionId));
            }
        }
        return set;
    }
    
    public boolean intersects(final Range4D range) {
        return this.xMax + 0.99999 > range.xMin && range.xMax + 0.99999 > this.xMin && this.yMax + 0.99999 > range.yMin && range.yMax + 0.99999 > this.yMin && this.zMax + 0.99999 > range.zMin && range.zMax + 0.99999 > this.zMin;
    }
    
    public boolean hasPlayerInRange(final EntityPlayerMP player) {
        if (player.field_71093_bK != this.dimensionId) {
            return false;
        }
        final int radius = player.field_71133_b.func_184103_al().func_72395_o() * 16;
        final int playerX = (int)player.field_70165_t;
        final int playerZ = (int)player.field_70161_v;
        return playerX + radius + 1.99999 > this.xMin && this.xMax + 0.99999 > playerX - radius && playerZ + radius + 1.99999 > this.zMin && this.zMax + 0.99999 > playerZ - radius;
    }
    
    public Range4D clone() {
        return new Range4D(this.xMin, this.yMin, this.zMin, this.xMax, this.yMax, this.zMax, this.dimensionId);
    }
    
    @Override
    public String toString() {
        return "[Range4D: " + this.xMin + ", " + this.yMin + ", " + this.zMin + ", " + this.xMax + ", " + this.yMax + ", " + this.zMax + ", dim=" + this.dimensionId + "]";
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj instanceof Range4D && ((Range4D)obj).xMin == this.xMin && ((Range4D)obj).yMin == this.yMin && ((Range4D)obj).zMin == this.zMin && ((Range4D)obj).xMax == this.xMax && ((Range4D)obj).yMax == this.yMax && ((Range4D)obj).zMax == this.zMax && ((Range4D)obj).dimensionId == this.dimensionId;
    }
    
    @Override
    public int hashCode() {
        int code = 1;
        code = 31 * code + this.xMin;
        code = 31 * code + this.yMin;
        code = 31 * code + this.zMin;
        code = 31 * code + this.xMax;
        code = 31 * code + this.yMax;
        code = 31 * code + this.zMax;
        code = 31 * code + this.dimensionId;
        return code;
    }
}
