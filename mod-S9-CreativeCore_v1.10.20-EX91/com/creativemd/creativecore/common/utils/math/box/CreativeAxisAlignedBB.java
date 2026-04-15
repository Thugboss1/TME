// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.math.box;

import javax.annotation.Nullable;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumFacing;
import javax.vecmath.Vector3d;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.AxisAlignedBB;

public class CreativeAxisAlignedBB extends AxisAlignedBB
{
    public CreativeAxisAlignedBB(final double x1, final double y1, final double z1, final double x2, final double y2, final double z2) {
        super(x1, y1, z1, x2, y2, z2);
    }
    
    public CreativeAxisAlignedBB(final BlockPos pos) {
        super(pos);
    }
    
    public CreativeAxisAlignedBB(final BlockPos pos1, final BlockPos pos2) {
        super(pos1, pos2);
    }
    
    public boolean contains(final Vector3d vec) {
        return vec.x > this.field_72340_a && vec.x < this.field_72336_d && (vec.y > this.field_72338_b && vec.y < this.field_72337_e) && vec.z > this.field_72339_c && vec.z < this.field_72334_f;
    }
    
    public double calculateYOffsetStepUp(final AxisAlignedBB other, final AxisAlignedBB otherY, final double offset) {
        return this.func_72323_b(other, offset);
    }
    
    protected double getValueOfFacing(final EnumFacing facing) {
        switch (facing) {
            case EAST: {
                return this.field_72336_d;
            }
            case WEST: {
                return this.field_72340_a;
            }
            case UP: {
                return this.field_72337_e;
            }
            case DOWN: {
                return this.field_72338_b;
            }
            case SOUTH: {
                return this.field_72334_f;
            }
            case NORTH: {
                return this.field_72339_c;
            }
            default: {
                return 0.0;
            }
        }
    }
    
    public Vec3d getCorner(final BoxCorner corner) {
        return new Vec3d(this.getCornerX(corner), this.getCornerY(corner), this.getCornerZ(corner));
    }
    
    public Vector3d getCornerVector3d(final BoxCorner corner) {
        return new Vector3d(this.getCornerX(corner), this.getCornerY(corner), this.getCornerZ(corner));
    }
    
    public double getCornerValue(final BoxCorner corner, final EnumFacing.Axis axis) {
        return this.getValueOfFacing(corner.getFacing(axis));
    }
    
    public double getCornerX(final BoxCorner corner) {
        return this.getValueOfFacing(corner.x);
    }
    
    public double getCornerY(final BoxCorner corner) {
        return this.getValueOfFacing(corner.y);
    }
    
    public double getCornerZ(final BoxCorner corner) {
        return this.getValueOfFacing(corner.z);
    }
    
    public Vec3d getSize() {
        return new Vec3d(this.field_72336_d - this.field_72340_a, this.field_72337_e - this.field_72338_b, this.field_72334_f - this.field_72339_c);
    }
    
    public Vector3d getSize3d() {
        return new Vector3d(this.field_72336_d - this.field_72340_a, this.field_72337_e - this.field_72338_b, this.field_72334_f - this.field_72339_c);
    }
    
    public double getVolume() {
        return (this.field_72336_d - this.field_72340_a) * (this.field_72337_e - this.field_72338_b) * (this.field_72334_f - this.field_72339_c);
    }
    
    public double getIntersectionVolume(final AxisAlignedBB other) {
        final double d0 = Math.max(this.field_72340_a, other.field_72340_a);
        final double d2 = Math.max(this.field_72338_b, other.field_72338_b);
        final double d3 = Math.max(this.field_72339_c, other.field_72339_c);
        final double d4 = Math.min(this.field_72336_d, other.field_72336_d);
        final double d5 = Math.min(this.field_72337_e, other.field_72337_e);
        final double d6 = Math.min(this.field_72334_f, other.field_72334_f);
        if (d0 < d4 && d2 < d5 && d3 < d6) {
            return Math.abs((d4 - d0) * (d5 - d2) * (d6 - d3));
        }
        return 0.0;
    }
    
    public double getSize(final EnumFacing.Axis axis) {
        switch (axis) {
            case X: {
                return this.field_72336_d - this.field_72340_a;
            }
            case Y: {
                return this.field_72337_e - this.field_72338_b;
            }
            case Z: {
                return this.field_72334_f - this.field_72339_c;
            }
            default: {
                return 0.0;
            }
        }
    }
    
    public double getMin(final EnumFacing.Axis axis) {
        switch (axis) {
            case X: {
                return this.field_72340_a;
            }
            case Y: {
                return this.field_72338_b;
            }
            case Z: {
                return this.field_72339_c;
            }
            default: {
                return 0.0;
            }
        }
    }
    
    public double getMax(final EnumFacing.Axis axis) {
        switch (axis) {
            case X: {
                return this.field_72336_d;
            }
            case Y: {
                return this.field_72337_e;
            }
            case Z: {
                return this.field_72334_f;
            }
            default: {
                return 0.0;
            }
        }
    }
    
    public static double getValueOfFacing(final AxisAlignedBB bb, final EnumFacing facing) {
        switch (facing) {
            case EAST: {
                return bb.field_72336_d;
            }
            case WEST: {
                return bb.field_72340_a;
            }
            case UP: {
                return bb.field_72337_e;
            }
            case DOWN: {
                return bb.field_72338_b;
            }
            case SOUTH: {
                return bb.field_72334_f;
            }
            case NORTH: {
                return bb.field_72339_c;
            }
            default: {
                return 0.0;
            }
        }
    }
    
    public static double getMin(final AxisAlignedBB bb, final EnumFacing.Axis axis) {
        switch (axis) {
            case X: {
                return bb.field_72340_a;
            }
            case Y: {
                return bb.field_72338_b;
            }
            case Z: {
                return bb.field_72339_c;
            }
            default: {
                return 0.0;
            }
        }
    }
    
    public static double getMax(final AxisAlignedBB bb, final EnumFacing.Axis axis) {
        switch (axis) {
            case X: {
                return bb.field_72336_d;
            }
            case Y: {
                return bb.field_72337_e;
            }
            case Z: {
                return bb.field_72334_f;
            }
            default: {
                return 0.0;
            }
        }
    }
    
    public static Vec3d getCorner(final AxisAlignedBB bb, final BoxCorner corner) {
        return new Vec3d(getCornerX(bb, corner), getCornerY(bb, corner), getCornerZ(bb, corner));
    }
    
    public static double getCornerValue(final AxisAlignedBB bb, final BoxCorner corner, final EnumFacing.Axis axis) {
        return getValueOfFacing(bb, corner.getFacing(axis));
    }
    
    public static double getCornerX(final AxisAlignedBB bb, final BoxCorner corner) {
        return getValueOfFacing(bb, corner.x);
    }
    
    public static double getCornerY(final AxisAlignedBB bb, final BoxCorner corner) {
        return getValueOfFacing(bb, corner.y);
    }
    
    public static double getCornerZ(final AxisAlignedBB bb, final BoxCorner corner) {
        return getValueOfFacing(bb, corner.z);
    }
    
    public static boolean isClosest(final Vec3d p_186661_1_, @Nullable final Vec3d p_186661_2_, final Vec3d p_186661_3_) {
        return p_186661_2_ == null || p_186661_1_.func_72436_e(p_186661_3_) < p_186661_1_.func_72436_e(p_186661_2_);
    }
}
