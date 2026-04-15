// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.math.box;

import javax.vecmath.Tuple3d;
import com.creativemd.creativecore.common.utils.math.RotationUtils;
import net.minecraft.util.EnumFacing;
import javax.vecmath.Vector3d;

public class BoxPlane
{
    public final BoxFace face;
    public final Vector3d normal;
    public final Vector3d origin;
    
    public BoxPlane(final Vector3d[] corners, final BoxFace face) {
        this.face = face;
        this.origin = face.first(corners);
        this.normal = face.normal(corners);
    }
    
    public double getIntersectingScale(final Vector3d rayOrigin, final Vector3d ray) {
        final Double result = linePlaneIntersection(ray, rayOrigin, this.normal, this.origin);
        if (result == null || result < 0.0) {
            return Double.MAX_VALUE;
        }
        return result;
    }
    
    public static Double linePlaneIntersection(final Vector3d ray, final Vector3d rayOrigin, final Vector3d normal, final Vector3d origin) {
        final Double d = normal.dot(origin);
        if (normal.dot(ray) == 0.0) {
            return null;
        }
        return (d - normal.dot(rayOrigin)) / normal.dot(ray);
    }
    
    public static BoxPlane createPlane(final EnumFacing.Axis axis, final Vector3d direction, final Vector3d[] corners) {
        final double value = RotationUtils.get(axis, (Tuple3d)direction);
        if (value == 0.0) {
            return null;
        }
        return new BoxPlane(corners, BoxFace.get(axis, value > 0.0));
    }
    
    public static BoxPlane createOppositePlane(final EnumFacing.Axis axis, final Vector3d direction, final Vector3d[] corners) {
        final double value = RotationUtils.get(axis, (Tuple3d)direction);
        if (value == 0.0) {
            return null;
        }
        return new BoxPlane(corners, BoxFace.get(axis, value < 0.0));
    }
}
