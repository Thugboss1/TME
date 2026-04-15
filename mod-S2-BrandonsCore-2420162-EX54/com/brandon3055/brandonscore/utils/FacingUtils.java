// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.utils;

import java.util.List;
import java.util.ArrayList;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;

public class FacingUtils
{
    public static final BlockPos[] AROUND_X;
    public static final BlockPos[] AROUND_Y;
    public static final BlockPos[] AROUND_Z;
    public static final BlockPos[] AROUND_ALL;
    public static final EnumFacing[] FACES_AROUND_X;
    public static final EnumFacing[] FACES_AROUND_Y;
    public static final EnumFacing[] FACES_AROUND_Z;
    
    public static BlockPos[] getAroundAxis(final EnumFacing.Axis axis) {
        if (axis == EnumFacing.Axis.X) {
            return FacingUtils.AROUND_X;
        }
        if (axis == EnumFacing.Axis.Y) {
            return FacingUtils.AROUND_Y;
        }
        return FacingUtils.AROUND_Z;
    }
    
    public static EnumFacing[] getAxisFaces(final EnumFacing.Axis axis) {
        switch (axis) {
            case X: {
                return new EnumFacing[] { EnumFacing.EAST, EnumFacing.WEST };
            }
            case Y: {
                return new EnumFacing[] { EnumFacing.UP, EnumFacing.DOWN };
            }
            case Z: {
                return new EnumFacing[] { EnumFacing.NORTH, EnumFacing.SOUTH };
            }
            default: {
                return new EnumFacing[0];
            }
        }
    }
    
    public static EnumFacing[] getFacingsAroundAxis(final EnumFacing.Axis axis) {
        if (axis == EnumFacing.Axis.X) {
            return FacingUtils.FACES_AROUND_X;
        }
        if (axis == EnumFacing.Axis.Y) {
            return FacingUtils.FACES_AROUND_Y;
        }
        return FacingUtils.FACES_AROUND_Z;
    }
    
    public static EnumFacing rotateAround(final EnumFacing facing, final EnumFacing.Axis axis, final boolean reverse) {
        switch (axis) {
            case X: {
                if (facing != EnumFacing.WEST && facing != EnumFacing.EAST) {
                    return rotateX(facing, reverse);
                }
                return facing;
            }
            case Y: {
                if (facing != EnumFacing.UP && facing != EnumFacing.DOWN) {
                    return rotateY(facing, reverse);
                }
                return facing;
            }
            case Z: {
                if (facing != EnumFacing.NORTH && facing != EnumFacing.SOUTH) {
                    return rotateZ(facing, reverse);
                }
                return facing;
            }
            default: {
                throw new IllegalStateException("Unable to get CW facing for axis " + axis);
            }
        }
    }
    
    private static EnumFacing rotateY(final EnumFacing facing, final boolean reverse) {
        switch (facing) {
            case NORTH: {
                return reverse ? EnumFacing.WEST : EnumFacing.EAST;
            }
            case EAST: {
                return reverse ? EnumFacing.NORTH : EnumFacing.SOUTH;
            }
            case SOUTH: {
                return reverse ? EnumFacing.EAST : EnumFacing.WEST;
            }
            case WEST: {
                return reverse ? EnumFacing.SOUTH : EnumFacing.NORTH;
            }
            default: {
                throw new IllegalStateException("Unable to get Y-rotated facing of " + facing);
            }
        }
    }
    
    private static EnumFacing rotateX(final EnumFacing facing, final boolean reverse) {
        switch (facing) {
            case NORTH: {
                return reverse ? EnumFacing.UP : EnumFacing.DOWN;
            }
            default: {
                throw new IllegalStateException("Unable to get X-rotated facing of " + facing);
            }
            case SOUTH: {
                return reverse ? EnumFacing.DOWN : EnumFacing.UP;
            }
            case UP: {
                return reverse ? EnumFacing.SOUTH : EnumFacing.NORTH;
            }
            case DOWN: {
                return reverse ? EnumFacing.NORTH : EnumFacing.SOUTH;
            }
        }
    }
    
    private static EnumFacing rotateZ(final EnumFacing facing, final boolean reverse) {
        switch (facing) {
            case EAST: {
                return reverse ? EnumFacing.UP : EnumFacing.DOWN;
            }
            default: {
                throw new IllegalStateException("Unable to get Z-rotated facing of " + facing);
            }
            case WEST: {
                return reverse ? EnumFacing.DOWN : EnumFacing.UP;
            }
            case UP: {
                return reverse ? EnumFacing.WEST : EnumFacing.EAST;
            }
            case DOWN: {
                return reverse ? EnumFacing.EAST : EnumFacing.WEST;
            }
        }
    }
    
    public static int destanceInDirection(final BlockPos fromPos, final BlockPos toPos, final EnumFacing direction) {
        switch (direction) {
            case DOWN: {
                return fromPos.func_177956_o() - toPos.func_177956_o();
            }
            case UP: {
                return toPos.func_177956_o() - fromPos.func_177956_o();
            }
            case NORTH: {
                return fromPos.func_177952_p() - toPos.func_177952_p();
            }
            case SOUTH: {
                return toPos.func_177952_p() - fromPos.func_177952_p();
            }
            case WEST: {
                return fromPos.func_177958_n() - toPos.func_177958_n();
            }
            case EAST: {
                return toPos.func_177958_n() - fromPos.func_177958_n();
            }
            default: {
                return 0;
            }
        }
    }
    
    static {
        AROUND_X = new BlockPos[] { new BlockPos(0, 1, -1), new BlockPos(0, 1, 0), new BlockPos(0, 1, 1), new BlockPos(0, 0, -1), new BlockPos(0, 0, 1), new BlockPos(0, -1, -1), new BlockPos(0, -1, 0), new BlockPos(0, -1, 1) };
        AROUND_Y = new BlockPos[] { new BlockPos(-1, 0, 1), new BlockPos(0, 0, 1), new BlockPos(1, 0, 1), new BlockPos(-1, 0, 0), new BlockPos(1, 0, 0), new BlockPos(-1, 0, -1), new BlockPos(0, 0, -1), new BlockPos(1, 0, -1) };
        AROUND_Z = new BlockPos[] { new BlockPos(1, 1, 0), new BlockPos(0, 1, 0), new BlockPos(-1, 1, 0), new BlockPos(1, 0, 0), new BlockPos(-1, 0, 0), new BlockPos(1, -1, 0), new BlockPos(0, -1, 0), new BlockPos(-1, -1, 0) };
        final List<BlockPos> list = new ArrayList<BlockPos>();
        for (final BlockPos pos : FacingUtils.AROUND_X) {
            if (!list.contains(pos)) {
                list.add(pos);
            }
        }
        for (final BlockPos pos : FacingUtils.AROUND_Y) {
            if (!list.contains(pos)) {
                list.add(pos);
            }
        }
        for (final BlockPos pos : FacingUtils.AROUND_Z) {
            if (!list.contains(pos)) {
                list.add(pos);
            }
        }
        AROUND_ALL = list.toArray(new BlockPos[0]);
        final List<EnumFacing> x = new ArrayList<EnumFacing>();
        final List<EnumFacing> y = new ArrayList<EnumFacing>();
        final List<EnumFacing> z = new ArrayList<EnumFacing>();
        for (final EnumFacing facing : EnumFacing.field_82609_l) {
            if (facing.func_176740_k() != EnumFacing.Axis.X) {
                x.add(facing);
            }
            if (facing.func_176740_k() != EnumFacing.Axis.Y) {
                y.add(facing);
            }
            if (facing.func_176740_k() != EnumFacing.Axis.Z) {
                z.add(facing);
            }
        }
        FACES_AROUND_X = x.toArray(new EnumFacing[1]);
        FACES_AROUND_Y = y.toArray(new EnumFacing[1]);
        FACES_AROUND_Z = z.toArray(new EnumFacing[1]);
    }
}
