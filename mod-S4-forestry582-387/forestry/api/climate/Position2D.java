// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.climate;

import com.google.common.base.MoreObjects;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.Vec3i;
import javax.annotation.concurrent.Immutable;
import forestry.api.core.INbtWritable;

@Immutable
public class Position2D implements Comparable<Position2D>, INbtWritable
{
    public static final Position2D NULL_POSITION;
    private final int x;
    private final int z;
    
    public Position2D(final Vec3i pos) {
        this(pos.func_177958_n(), pos.func_177952_p());
    }
    
    public Position2D(final Position2D pos) {
        this(pos.getX(), pos.getZ());
    }
    
    public Position2D(final int xIn, final int zIn) {
        this.x = xIn;
        this.z = zIn;
    }
    
    public Position2D(final NBTTagCompound nbtTagCompound) {
        this.x = nbtTagCompound.func_74762_e("xPosition");
        this.z = nbtTagCompound.func_74762_e("zPosition");
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o instanceof Vec3i) {
            final Vec3i position = (Vec3i)o;
            return this.getX() == position.func_177958_n() && this.getZ() == position.func_177952_p();
        }
        if (!(o instanceof Position2D)) {
            return false;
        }
        final Position2D position2 = (Position2D)o;
        return this.getX() == position2.getX() && this.getZ() == position2.getZ();
    }
    
    public Position2D clamp(final Position2D min, final Position2D max) {
        final int x = MathHelper.func_76125_a(this.x, min.getX(), max.getX());
        final int z = MathHelper.func_76125_a(this.z, min.getZ(), max.getZ());
        return new Position2D(x, z);
    }
    
    public Position2D add(final int x, final int z) {
        return (x == 0 && z == 0) ? this : new Position2D(this.getX() + x, this.getZ() + z);
    }
    
    @Override
    public int hashCode() {
        return this.getZ() + this.getX() * 31;
    }
    
    @Override
    public int compareTo(final Position2D o) {
        return (this.getZ() == o.getZ()) ? (this.getX() - o.getX()) : (this.getZ() - o.getZ());
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        nbt.func_74768_a("xPosition", this.x);
        nbt.func_74768_a("zPosition", this.z);
        return nbt;
    }
    
    public int getX() {
        return this.x;
    }
    
    public int getZ() {
        return this.z;
    }
    
    public double getDistance(final int xIn, final int zIn) {
        final double d0 = this.getX() - xIn;
        final double d2 = this.getZ() - zIn;
        return Math.sqrt(d0 * d0 + d2 * d2);
    }
    
    public double getDistance(final Position2D pos) {
        return this.getDistance(pos.getX(), pos.getZ());
    }
    
    public double getDistance(final BlockPos pos) {
        return this.getDistance(pos.func_177958_n(), pos.func_177952_p());
    }
    
    public double distanceSq(final double toX, final double toZ) {
        final double d0 = this.getX() - toX;
        final double d2 = this.getZ() - toZ;
        return d0 * d0 + d2 * d2;
    }
    
    public double distanceSqToCenter(final double xIn, final double zIn) {
        final double d0 = this.getX() + 0.5 - xIn;
        final double d2 = this.getZ() + 0.5 - zIn;
        return d0 * d0 + d2 * d2;
    }
    
    public double distanceSq(final Position2D to) {
        return this.distanceSq(to.getX(), to.getZ());
    }
    
    public double distanceSq(final BlockPos to) {
        return this.distanceSq(to.func_177958_n(), to.func_177952_p());
    }
    
    @Override
    public String toString() {
        return MoreObjects.toStringHelper((Object)this).add("x", this.getX()).add("z", this.getZ()).toString();
    }
    
    static {
        NULL_POSITION = new Position2D(0, 0);
    }
}
