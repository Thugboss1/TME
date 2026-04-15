// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.math.box;

import javax.vecmath.Tuple3f;
import javax.vecmath.Vector3f;
import javax.vecmath.Tuple3d;
import javax.vecmath.Vector3d;
import com.creativemd.creativecore.common.utils.math.RotationUtils;
import net.minecraft.util.EnumFacing;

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
    private final EnumFacing.Axis one;
    private final EnumFacing.Axis two;
    private final BoxTriangle triangleFirst;
    private final BoxTriangle triangleFirstInv;
    private final BoxTriangle triangleSecond;
    private final BoxTriangle triangleSecondInv;
    
    private BoxFace(final EnumFacing facing, final BoxCorner[] corners) {
        this.facing = facing;
        this.corners = corners;
        this.one = RotationUtils.getDifferentAxisFirst(facing.func_176740_k());
        this.two = RotationUtils.getDifferentAxisSecond(facing.func_176740_k());
        this.triangleFirst = new BoxTriangle(new BoxCorner[] { corners[0], corners[1], corners[2] });
        this.triangleFirstInv = new BoxTriangle(new BoxCorner[] { corners[0], corners[1], corners[3] });
        this.triangleSecond = new BoxTriangle(new BoxCorner[] { corners[0], corners[2], corners[3] });
        this.triangleSecondInv = new BoxTriangle(new BoxCorner[] { corners[1], corners[2], corners[3] });
    }
    
    private BoxTriangle getTriangle(final boolean first, final boolean inverted) {
        if (first) {
            if (inverted) {
                return this.triangleFirstInv;
            }
            return this.triangleFirst;
        }
        else {
            if (inverted) {
                return this.triangleSecondInv;
            }
            return this.triangleSecond;
        }
    }
    
    public BoxCorner[] getTriangleFirst(final boolean inverted) {
        return this.getTriangle(true, inverted).corners;
    }
    
    public BoxCorner[] getTriangleSecond(final boolean inverted) {
        return this.getTriangle(false, inverted).corners;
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
    
    public Boolean isFacingOutwards(final boolean first, final boolean inverted, final Vector3f normal) {
        final BoxTriangle triangle = this.getTriangle(first, inverted);
        final float valueOne = RotationUtils.get(this.one, (Tuple3f)normal);
        final float valueTwo = RotationUtils.get(this.two, (Tuple3f)normal);
        final Boolean outwardOne = (valueOne == 0.0f) ? null : Boolean.valueOf(valueOne > 0.0f);
        final Boolean outwardTwo = (valueTwo == 0.0f) ? null : Boolean.valueOf(valueTwo > 0.0f);
        if (outwardOne == outwardTwo) {
            return outwardOne;
        }
        if (outwardOne != null && outwardTwo == null) {
            return outwardOne;
        }
        if (outwardOne == null && outwardTwo != null) {
            return outwardTwo;
        }
        if (valueOne == valueTwo) {
            return null;
        }
        if (valueOne > valueTwo) {
            return outwardOne;
        }
        return outwardTwo;
    }
    
    public static Vector3f getTraingleNormal(final BoxCorner[] triangle, final Vector3f[] corners) {
        final Vector3f a = new Vector3f(corners[triangle[0].ordinal()]);
        a.sub((Tuple3f)corners[triangle[1].ordinal()]);
        final Vector3f b = new Vector3f(corners[triangle[2].ordinal()]);
        b.sub((Tuple3f)corners[triangle[1].ordinal()]);
        final Vector3f normal = new Vector3f();
        normal.cross(b, a);
        return normal;
    }
    
    public static void ensureSameLength(final Vector3f one, final Vector3f two) {
        final float normVecOne = one.x * one.x + one.y * one.y + one.z * one.z;
        final float normVecTwo = two.x * two.x + two.y * two.y + two.z * two.z;
        one.scale(normVecTwo);
        two.scale(normVecOne);
    }
    
    public static BoxFace get(final EnumFacing facing) {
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
    
    public static BoxFace get(final EnumFacing.Axis axis, final boolean direction) {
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
    
    public static Vector3f[] getVecArray(final BoxCorner[] corners, final Vector3f[] vecs) {
        final Vector3f[] result = new Vector3f[corners.length];
        for (int i = 0; i < result.length; ++i) {
            result[i] = vecs[corners[i].ordinal()];
        }
        return result;
    }
    
    private class BoxTriangle
    {
        private final BoxCorner[] corners;
        private final boolean outwardDirectionOne;
        private final boolean outwardDirectionTwo;
        
        public BoxTriangle(final BoxCorner[] corners) {
            this.corners = corners;
            this.outwardDirectionOne = (corners[1].getFacing(BoxFace.this.one).func_176743_c() == EnumFacing.AxisDirection.POSITIVE);
            this.outwardDirectionTwo = (corners[1].getFacing(BoxFace.this.two).func_176743_c() == EnumFacing.AxisDirection.POSITIVE);
        }
    }
}
