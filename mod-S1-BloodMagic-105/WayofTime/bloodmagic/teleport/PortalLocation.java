// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.teleport;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import java.io.Serializable;

public class PortalLocation implements Serializable
{
    private int x;
    private int y;
    private int z;
    private int dimension;
    
    public PortalLocation(final int x, final int y, final int z, final int dimension) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.dimension = dimension;
    }
    
    public PortalLocation(final BlockPos blockPos, final int dimension) {
        this(blockPos.func_177958_n(), blockPos.func_177956_o(), blockPos.func_177952_p(), dimension);
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound tag) {
        final NBTTagCompound locationTag = new NBTTagCompound();
        locationTag.func_74768_a("xCoord", this.x);
        locationTag.func_74768_a("yCoord", this.y);
        locationTag.func_74768_a("zCoord", this.z);
        locationTag.func_74768_a("dimensionId", this.dimension);
        tag.func_74782_a("portalLocation", (NBTBase)locationTag);
        return tag;
    }
    
    public BlockPos getBlockPos() {
        return new BlockPos(this.x, this.y, this.z);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final PortalLocation that = (PortalLocation)o;
        return this.x == that.x && this.y == that.y && this.z == that.z;
    }
    
    @Override
    public int hashCode() {
        int result = this.x;
        result = 31 * result + this.y;
        result = 31 * result + this.z;
        return result;
    }
    
    public int getX() {
        return this.x;
    }
    
    public int getY() {
        return this.y;
    }
    
    public int getZ() {
        return this.z;
    }
    
    public int getDimension() {
        return this.dimension;
    }
    
    public static PortalLocation readFromNBT(final NBTTagCompound tag) {
        if (tag.func_74764_b("portalLocation")) {
            final NBTTagCompound locationTag = tag.func_74775_l("portalLocation");
            return new PortalLocation(locationTag.func_74762_e("xCoord"), locationTag.func_74762_e("yCoord"), locationTag.func_74762_e("zCoord"), locationTag.func_74762_e("dimensionId"));
        }
        return null;
    }
}
