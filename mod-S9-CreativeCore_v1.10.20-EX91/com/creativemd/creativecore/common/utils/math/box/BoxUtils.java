// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.math.box;

import com.creativemd.creativecore.common.utils.math.Rotation;
import com.creativemd.creativecore.common.utils.math.vec.IVecOrigin;
import javax.vecmath.Matrix3d;
import javax.vecmath.Tuple3d;
import com.creativemd.creativecore.common.utils.math.RotationUtils;
import com.creativemd.creativecore.common.utils.math.collision.CollisionCoordinator;
import net.minecraft.util.EnumFacing;
import javax.vecmath.Vector3d;
import net.minecraft.util.math.AxisAlignedBB;

public class BoxUtils
{
    public static boolean equals(final double a, final double b, final double deviation) {
        return a == b || Math.abs(a - b) < deviation;
    }
    
    public static boolean greaterEquals(final double a, final double b, final double deviation) {
        return a >= ((b > 0.0) ? (b - deviation) : (b + deviation));
    }
    
    public static boolean insideRect(final double one, final double two, final double minOne, final double minTwo, final double maxOne, final double maxTwo) {
        return one > minOne && one < maxOne && two > minTwo && two < maxTwo;
    }
    
    public static Vector3d[] getCorners(final AxisAlignedBB box) {
        final Vector3d[] corners = new Vector3d[com.creativemd.creativecore.common.utils.math.box.BoxCorner.values().length];
        for (int i = 0; i < corners.length; ++i) {
            corners[i] = com.creativemd.creativecore.common.utils.math.box.BoxCorner.values()[i].getVector(box);
        }
        return corners;
    }
    
    private static double lengthIgnoreAxis(final Vector3d vec, final EnumFacing.Axis axis) {
        switch (axis) {
            case X: {
                return Math.sqrt(vec.y * vec.y + vec.z * vec.z);
            }
            case Y: {
                return Math.sqrt(vec.x * vec.x + vec.z * vec.z);
            }
            case Z: {
                return Math.sqrt(vec.x * vec.x + vec.y * vec.y);
            }
            default: {
                return 0.0;
            }
        }
    }
    
    private static void includeMaxRotationInBox(final Box box, final Vector3d vec, final EnumFacing.Axis axis, final CollisionCoordinator coordinator) {
        final double rotation = coordinator.getRotationDegree(axis);
        if (rotation == 0.0) {
            return;
        }
        final Matrix3d matrix = coordinator.getRotationMatrix(axis);
        Double length = null;
        RotationUtils.BooleanRotation state = RotationUtils.BooleanRotation.getRotationState(axis, vec);
        final boolean positive = rotation > 0.0;
        int quarterRotation = 90;
        if (rotation >= 90.0) {
            while (quarterRotation <= Math.abs(rotation) && quarterRotation < 360) {
                final EnumFacing facing = positive ? state.clockwiseMaxFacing() : state.counterMaxClockwiseFacing();
                if (length == null) {
                    length = lengthIgnoreAxis(vec, axis);
                }
                box.include(facing, length);
                if (coordinator.translation != null) {
                    box.include(facing, length + RotationUtils.get(facing.func_176740_k(), (Tuple3d)coordinator.translation));
                }
                state = state.clockwise();
                quarterRotation += 90;
            }
        }
        matrix.transform((Tuple3d)vec);
        box.include(vec);
        if (quarterRotation <= 360 && !state.is(vec)) {
            final EnumFacing facing = positive ? state.clockwiseMaxFacing() : state.counterMaxClockwiseFacing();
            if (length == null) {
                length = lengthIgnoreAxis(vec, axis);
            }
            box.include(facing, length);
            if (coordinator.translation != null) {
                box.include(facing, length + RotationUtils.get(facing.func_176740_k(), (Tuple3d)coordinator.translation));
            }
        }
    }
    
    public static AxisAlignedBB getRotatedSurrounding(final AxisAlignedBB boundingBox, final CollisionCoordinator coordinator) {
        final Vector3d[] corners = getRotatedCorners(boundingBox, coordinator.origin);
        final Box bb = new Box();
        for (int i = 0; i < corners.length; ++i) {
            final Vector3d vec = corners[i];
            bb.include(vec);
            if (coordinator.hasOnlyTranslation()) {
                vec.add((Tuple3d)coordinator.translation);
                bb.include(vec);
            }
            else {
                includeMaxRotationInBox(bb, new Vector3d(vec), EnumFacing.Axis.X, coordinator);
                includeMaxRotationInBox(bb, new Vector3d(vec), EnumFacing.Axis.Y, coordinator);
                includeMaxRotationInBox(bb, new Vector3d(vec), EnumFacing.Axis.Z, coordinator);
                coordinator.transform(vec, 1.0);
                bb.include(vec);
            }
        }
        return bb.getAxisBB();
    }
    
    public static Vector3d[] getRotatedCorners(final AxisAlignedBB box, final IVecOrigin origin) {
        final Vector3d[] corners = getCorners(box);
        for (int i = 0; i < corners.length; ++i) {
            final Vector3d vec = corners[i];
            origin.transformPointToWorld(vec);
        }
        return corners;
    }
    
    public static Vector3d[] getOuterCorner(final EnumFacing facing, final IVecOrigin origin, final AxisAlignedBB box, final double minOne, final double minTwo, final double maxOne, final double maxTwo) {
        final Vector3d[] corners = getCorners(box);
        final boolean positive = facing.func_176743_c() == EnumFacing.AxisDirection.POSITIVE;
        double value = 0.0;
        com.creativemd.creativecore.common.utils.math.box.BoxCorner selected = null;
        final EnumFacing.Axis axis = facing.func_176740_k();
        final EnumFacing.Axis one = RotationUtils.getDifferentAxisFirst(axis);
        final EnumFacing.Axis two = RotationUtils.getDifferentAxisSecond(axis);
        for (int i = 0; i < corners.length; ++i) {
            final Vector3d vec = corners[i];
            origin.transformPointToWorld(vec);
            final double vectorValue = RotationUtils.get(axis, (Tuple3d)vec);
            if (selected != null) {
                if (positive) {
                    if (vectorValue <= value) {
                        continue;
                    }
                }
                else if (vectorValue >= value) {
                    continue;
                }
            }
            selected = com.creativemd.creativecore.common.utils.math.box.BoxCorner.values()[i];
            value = vectorValue;
        }
        return new Vector3d[] { corners[selected.ordinal()], corners[selected.neighborOne.ordinal()], corners[selected.neighborTwo.ordinal()], corners[selected.neighborThree.ordinal()] };
    }
    
    private static class Box
    {
        public double minX;
        public double minY;
        public double minZ;
        public double maxX;
        public double maxY;
        public double maxZ;
        
        public Box() {
            this.minX = Double.MAX_VALUE;
            this.minY = Double.MAX_VALUE;
            this.minZ = Double.MAX_VALUE;
            this.maxX = -1.7976931348623157E308;
            this.maxY = -1.7976931348623157E308;
            this.maxZ = -1.7976931348623157E308;
        }
        
        public void include(final Vector3d vec) {
            this.minX = Math.min(this.minX, vec.x);
            this.minY = Math.min(this.minY, vec.y);
            this.minZ = Math.min(this.minZ, vec.z);
            this.maxX = Math.max(this.maxX, vec.x);
            this.maxY = Math.max(this.maxY, vec.y);
            this.maxZ = Math.max(this.maxZ, vec.z);
        }
        
        public void include(final EnumFacing facing, final double value) {
            switch (facing) {
                case EAST: {
                    this.maxX = Math.max(this.maxX, value);
                    break;
                }
                case WEST: {
                    this.minX = Math.min(this.minX, value);
                    break;
                }
                case UP: {
                    this.maxY = Math.max(this.maxY, value);
                    break;
                }
                case DOWN: {
                    this.minY = Math.min(this.minY, value);
                    break;
                }
                case SOUTH: {
                    this.maxZ = Math.max(this.maxZ, value);
                    break;
                }
                case NORTH: {
                    this.minZ = Math.min(this.minZ, value);
                    break;
                }
            }
        }
        
        public void translate(final Vector3d translation) {
            this.minX += translation.x;
            this.minY += translation.y;
            this.minZ += translation.z;
            this.maxX += translation.x;
            this.maxY += translation.y;
            this.maxZ += translation.z;
        }
        
        public AxisAlignedBB getAxisBB() {
            return new AxisAlignedBB(this.minX, this.minY, this.minZ, this.maxX, this.maxY, this.maxZ);
        }
    }
    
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
        
        private void initCorner() {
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
        
        public static BoxCorner getCornerUnsorted(final EnumFacing facing) {
            switch (facing.func_176740_k()) {
                case X: {
                    return getCorner(facing, EnumFacing.UP, EnumFacing.SOUTH);
                }
                case Y: {
                    return getCorner(EnumFacing.EAST, facing, EnumFacing.SOUTH);
                }
                case Z: {
                    return getCorner(EnumFacing.EAST, EnumFacing.UP, facing);
                }
                default: {
                    return null;
                }
            }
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
        
        private static void initCorners() {
            for (final BoxCorner corner : values()) {
                corner.initCorner();
            }
        }
    }
    
    public enum BoxFace
    {
        EAST(EnumFacing.EAST, new BoxCorner[] { BoxCorner.EUS, BoxCorner.EDS, BoxCorner.EDN, BoxCorner.EUN }), 
        WEST(EnumFacing.WEST, new BoxCorner[] { BoxCorner.WUN, BoxCorner.WDN, BoxCorner.WDS, BoxCorner.WUS }), 
        UP(EnumFacing.UP, new BoxCorner[] { BoxCorner.WUN, BoxCorner.WUS, BoxCorner.EUS, BoxCorner.EUN }), 
        DOWN(EnumFacing.DOWN, new BoxCorner[] { BoxCorner.WDS, BoxCorner.WDN, BoxCorner.EDN, BoxCorner.EDS }), 
        SOUTH(EnumFacing.SOUTH, new BoxCorner[] { BoxCorner.WUS, BoxCorner.WDS, BoxCorner.EDS, BoxCorner.EUS }), 
        NORTH(EnumFacing.NORTH, new BoxCorner[] { BoxCorner.EUN, BoxCorner.EDN, BoxCorner.WDN, BoxCorner.WUN });
        
        public final EnumFacing facing;
        public final BoxCorner[] corners;
        
        private BoxFace(final EnumFacing facing, final BoxCorner[] corners) {
            this.facing = facing;
            this.corners = corners;
        }
        
        public Vector3d first(final Vector3d[] corners) {
            return corners[this.corners[0].ordinal()];
        }
        
        public Vector3d normal(final Vector3d[] corners) {
            final Vector3d origin = this.first(corners);
            final Vector3d first = new Vector3d(corners[this.corners[1].ordinal()]);
            final Vector3d second = new Vector3d(corners[this.corners[2].ordinal()]);
            first.sub((Tuple3d)origin);
            second.sub((Tuple3d)origin);
            return new Vector3d(first.y * second.z - first.z * second.y, first.z * second.x - first.x * second.z, first.x * second.y - first.y * second.x);
        }
        
        public static BoxFace getFace(final EnumFacing facing) {
            switch (facing) {
                case EAST: {
                    return BoxFace.EAST;
                }
                case WEST: {
                    return BoxFace.WEST;
                }
                case UP: {
                    return BoxFace.UP;
                }
                case DOWN: {
                    return BoxFace.DOWN;
                }
                case SOUTH: {
                    return BoxFace.SOUTH;
                }
                case NORTH: {
                    return BoxFace.NORTH;
                }
                default: {
                    return null;
                }
            }
        }
        
        public static BoxFace getFace(final EnumFacing.Axis axis, final boolean direction) {
            switch (axis) {
                case X: {
                    return direction ? BoxFace.EAST : BoxFace.WEST;
                }
                case Y: {
                    return direction ? BoxFace.UP : BoxFace.DOWN;
                }
                case Z: {
                    return direction ? BoxFace.SOUTH : BoxFace.NORTH;
                }
                default: {
                    return null;
                }
            }
        }
    }
}
