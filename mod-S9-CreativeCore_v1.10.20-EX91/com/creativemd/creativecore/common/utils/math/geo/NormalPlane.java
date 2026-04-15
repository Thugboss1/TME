// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.math.geo;

import com.creativemd.creativecore.common.utils.math.vec.VectorFan;
import javax.vecmath.Tuple3f;
import com.creativemd.creativecore.common.utils.math.RotationUtils;
import net.minecraft.util.EnumFacing;
import javax.vecmath.Vector3f;

public class NormalPlane
{
    public final Vector3f normal;
    public final Vector3f origin;
    
    public NormalPlane(final Vector3f origin, final Vector3f normal) {
        this.origin = origin;
        (this.normal = new Vector3f(normal)).normalize();
    }
    
    public NormalPlane(final EnumFacing.Axis axis, final float value, final EnumFacing facing) {
        RotationUtils.setValue((Tuple3f)(this.origin = new Vector3f()), value, axis);
        RotationUtils.setValue((Tuple3f)(this.normal = new Vector3f()), (float)facing.func_176743_c().func_179524_a(), facing.func_176740_k());
    }
    
    public Boolean isInFront(final Vector3f vec) {
        final Vector3f temp = new Vector3f(vec);
        temp.sub((Tuple3f)this.origin);
        final float result = this.normal.dot(temp);
        if (result < 0.0f) {
            if (result <= -1.0E-5f) {
                return result > 0.0f;
            }
        }
        else if (result >= 1.0E-5f) {
            return result > 0.0f;
        }
        return null;
    }
    
    public boolean cuts(final VectorFan strip) {
        boolean front = false;
        boolean back = false;
        for (int i = 0; i < strip.count(); ++i) {
            final Boolean result = this.isInFront(strip.get(i));
            if (result == null) {
                return true;
            }
            if (result) {
                front = true;
            }
            if (!result) {
                back = true;
            }
            if (front && back) {
                return true;
            }
        }
        return false;
    }
    
    public Vector3f intersect(final Vector3f start, final Vector3f end) {
        final Vector3f lineOrigin = start;
        final Vector3f lineDirection = new Vector3f(end);
        lineDirection.sub((Tuple3f)lineOrigin);
        lineDirection.normalize();
        if (this.normal.dot(lineDirection) == 0.0f) {
            return null;
        }
        final float t = (this.normal.dot(this.origin) - this.normal.dot(lineOrigin)) / this.normal.dot(lineDirection);
        final Vector3f point = new Vector3f(lineDirection);
        point.scale(t);
        point.add((Tuple3f)lineOrigin);
        return point;
    }
    
    public Vector3f intersect(final Ray3d ray) {
        if (this.normal.dot(ray.direction) == 0.0f) {
            return null;
        }
        final float t = (this.normal.dot(this.origin) - this.normal.dot(ray.origin)) / this.normal.dot(ray.direction);
        final Vector3f point = new Vector3f(ray.direction);
        point.scale(t);
        point.add((Tuple3f)ray.origin);
        return point;
    }
    
    @Override
    public String toString() {
        return "[o:" + this.origin + ",n:" + this.normal + "]";
    }
}
