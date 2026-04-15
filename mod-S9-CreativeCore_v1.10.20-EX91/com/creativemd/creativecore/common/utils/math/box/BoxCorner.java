// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.math.box;

import com.creativemd.creativecore.common.utils.math.Rotation;
import javax.vecmath.Vector3d;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.EnumFacing;

public enum BoxCorner
{
    EUN(EnumFacing.EAST, EnumFacing.UP, EnumFacing.NORTH), 
    EUS(EnumFacing.EAST, EnumFacing.UP, EnumFacing.SOUTH), 
    EDN(EnumFacing.EAST, EnumFacing.DOWN, EnumFacing.NORTH), 
    EDS(EnumFacing.EAST, EnumFacing.DOWN, EnumFacing.SOUTH), 
    WUN(EnumFacing.WEST, EnumFacing.UP, EnumFacing.NORTH), 
    WUS(EnumFacing.WEST, EnumFacing.UP, EnumFacing.SOUTH), 
    WDN(EnumFacing.WEST, EnumFacing.DOWN, EnumFacing.NORTH), 
    WDS(EnumFacing.WEST, EnumFacing.DOWN, EnumFacing.SOUTH);
    
    public final EnumFacing x;
    public final EnumFacing y;
    public final EnumFacing z;
    public BoxCorner neighborOne;
    public BoxCorner neighborTwo;
    public BoxCorner neighborThree;
    
    private BoxCorner(final EnumFacing x, final EnumFacing y, final EnumFacing z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }
    
    private void init() {
        this.neighborOne = getCorner(this.x.func_176734_d(), this.y, this.z);
        this.neighborTwo = getCorner(this.x, this.y.func_176734_d(), this.z);
        this.neighborThree = getCorner(this.x, this.y, this.z.func_176734_d());
    }
    
    public Vector3d getVector(final AxisAlignedBB box) {
        return new Vector3d(CreativeAxisAlignedBB.getCornerX(box, this), CreativeAxisAlignedBB.getCornerY(box, this), CreativeAxisAlignedBB.getCornerZ(box, this));
    }
    
    public boolean isFacingPositive(final EnumFacing.Axis axis) {
        return this.getFacing(axis).func_176743_c() == EnumFacing.AxisDirection.POSITIVE;
    }
    
    public EnumFacing getFacing(final EnumFacing.Axis axis) {
        switch (axis) {
            case X: {
                return this.x;
            }
            case Y: {
                return this.y;
            }
            case Z: {
                return this.z;
            }
            default: {
                return null;
            }
        }
    }
    
    public BoxCorner flip(final EnumFacing.Axis axis) {
        switch (axis) {
            case X: {
                return getCorner(this.x.func_176734_d(), this.y, this.z);
            }
            case Y: {
                return getCorner(this.x, this.y.func_176734_d(), this.z);
            }
            case Z: {
                return getCorner(this.x, this.y, this.z.func_176734_d());
            }
            default: {
                return null;
            }
        }
    }
    
    public BoxCorner rotate(final Rotation rotation) {
        final int normalX = this.x.func_176743_c().func_179524_a();
        final int normalY = this.y.func_176743_c().func_179524_a();
        final int normalZ = this.z.func_176743_c().func_179524_a();
        return getCorner(EnumFacing.func_181076_a((rotation.getMatrix().getX(normalX, normalY, normalZ) > 0) ? EnumFacing.AxisDirection.POSITIVE : EnumFacing.AxisDirection.NEGATIVE, EnumFacing.Axis.X), EnumFacing.func_181076_a((rotation.getMatrix().getY(normalX, normalY, normalZ) > 0) ? EnumFacing.AxisDirection.POSITIVE : EnumFacing.AxisDirection.NEGATIVE, EnumFacing.Axis.Y), EnumFacing.func_181076_a((rotation.getMatrix().getZ(normalX, normalY, normalZ) > 0) ? EnumFacing.AxisDirection.POSITIVE : EnumFacing.AxisDirection.NEGATIVE, EnumFacing.Axis.Z));
    }
    
    public static BoxCorner getCornerUnsorted(final EnumFacing facing, final EnumFacing facing2, final EnumFacing facing3) {
        return getCorner((facing.func_176740_k() != EnumFacing.Axis.X) ? ((facing2.func_176740_k() != EnumFacing.Axis.X) ? facing3 : facing2) : facing, (facing.func_176740_k() != EnumFacing.Axis.Y) ? ((facing2.func_176740_k() != EnumFacing.Axis.Y) ? facing3 : facing2) : facing, (facing.func_176740_k() != EnumFacing.Axis.Z) ? ((facing2.func_176740_k() != EnumFacing.Axis.Z) ? facing3 : facing2) : facing);
    }
    
    public static BoxCorner getCorner(final EnumFacing x, final EnumFacing y, final EnumFacing z) {
        for (final BoxCorner corner : values()) {
            if (corner.x == x && corner.y == y && corner.z == z) {
                return corner;
            }
        }
        return null;
    }
    
    static {
        for (final BoxCorner corner : values()) {
            corner.init();
        }
    }
}
