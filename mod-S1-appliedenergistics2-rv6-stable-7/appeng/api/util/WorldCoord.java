// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.util;

import net.minecraft.util.math.BlockPos;
import net.minecraft.tileentity.TileEntity;

public class WorldCoord
{
    public int x;
    public int y;
    public int z;
    
    public WorldCoord(final TileEntity s) {
        this(s.func_174877_v());
    }
    
    public WorldCoord(final int _x, final int _y, final int _z) {
        this.x = _x;
        this.y = _y;
        this.z = _z;
    }
    
    public WorldCoord(final BlockPos pos) {
        this.x = pos.func_177958_n();
        this.y = pos.func_177956_o();
        this.z = pos.func_177952_p();
    }
    
    public WorldCoord subtract(final AEPartLocation direction, final int length) {
        this.x -= direction.xOffset * length;
        this.y -= direction.yOffset * length;
        this.z -= direction.zOffset * length;
        return this;
    }
    
    public WorldCoord add(final int _x, final int _y, final int _z) {
        this.x += _x;
        this.y += _y;
        this.z += _z;
        return this;
    }
    
    public WorldCoord subtract(final int _x, final int _y, final int _z) {
        this.x -= _x;
        this.y -= _y;
        this.z -= _z;
        return this;
    }
    
    public WorldCoord multiple(final int _x, final int _y, final int _z) {
        this.x *= _x;
        this.y *= _y;
        this.z *= _z;
        return this;
    }
    
    public WorldCoord divide(final int _x, final int _y, final int _z) {
        this.x /= _x;
        this.y /= _y;
        this.z /= _z;
        return this;
    }
    
    public AEPartLocation directionTo(final WorldCoord loc) {
        final int ox = this.x - loc.x;
        final int oy = this.y - loc.y;
        final int oz = this.z - loc.z;
        final int xlen = Math.abs(ox);
        final int ylen = Math.abs(oy);
        final int zlen = Math.abs(oz);
        if (loc.isEqual(this.copy().add(AEPartLocation.EAST, xlen))) {
            return AEPartLocation.EAST;
        }
        if (loc.isEqual(this.copy().add(AEPartLocation.WEST, xlen))) {
            return AEPartLocation.WEST;
        }
        if (loc.isEqual(this.copy().add(AEPartLocation.NORTH, zlen))) {
            return AEPartLocation.NORTH;
        }
        if (loc.isEqual(this.copy().add(AEPartLocation.SOUTH, zlen))) {
            return AEPartLocation.SOUTH;
        }
        if (loc.isEqual(this.copy().add(AEPartLocation.UP, ylen))) {
            return AEPartLocation.UP;
        }
        if (loc.isEqual(this.copy().add(AEPartLocation.DOWN, ylen))) {
            return AEPartLocation.DOWN;
        }
        return null;
    }
    
    public boolean isEqual(final WorldCoord c) {
        return this.x == c.x && this.y == c.y && this.z == c.z;
    }
    
    public WorldCoord add(final AEPartLocation direction, final int length) {
        this.x += direction.xOffset * length;
        this.y += direction.yOffset * length;
        this.z += direction.zOffset * length;
        return this;
    }
    
    public WorldCoord copy() {
        return new WorldCoord(this.x, this.y, this.z);
    }
    
    @Override
    public int hashCode() {
        return this.y << 24 ^ this.x ^ this.z;
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj instanceof WorldCoord && this.isEqual((WorldCoord)obj);
    }
    
    public BlockPos getPos() {
        return new BlockPos(this.x, this.y, this.z);
    }
    
    @Override
    public String toString() {
        return "x=" + this.x + ", y=" + this.y + ", z=" + this.z;
    }
}
