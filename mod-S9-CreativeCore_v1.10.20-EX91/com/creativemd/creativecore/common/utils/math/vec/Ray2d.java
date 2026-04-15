// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.math.vec;

import javax.vecmath.Tuple3d;
import com.creativemd.creativecore.common.utils.math.RotationUtils;
import javax.vecmath.Vector3d;
import net.minecraft.util.EnumFacing;

public class Ray2d
{
    public double originOne;
    public double originTwo;
    public double directionOne;
    public double directionTwo;
    public EnumFacing.Axis one;
    public EnumFacing.Axis two;
    
    public Ray2d(final EnumFacing.Axis one, final EnumFacing.Axis two, final Vector3d origin, final double directionOne, final double directionTwo) {
        this.one = one;
        this.two = two;
        this.originOne = RotationUtils.get(one, (Tuple3d)origin);
        this.originTwo = RotationUtils.get(two, (Tuple3d)origin);
        this.directionOne = directionOne;
        this.directionTwo = directionTwo;
    }
    
    public Ray2d(final EnumFacing.Axis one, final EnumFacing.Axis two, final IVecInt origin, final double directionOne, final double directionTwo) {
        this.one = one;
        this.two = two;
        this.originOne = origin.get(one);
        this.originTwo = origin.get(two);
        this.directionOne = directionOne;
        this.directionTwo = directionTwo;
    }
    
    public double getOrigin(final EnumFacing.Axis axis) {
        if (this.one == axis) {
            return this.originOne;
        }
        return this.originTwo;
    }
    
    public double getDirection(final EnumFacing.Axis axis) {
        if (this.one == axis) {
            return this.directionOne;
        }
        return this.directionTwo;
    }
    
    public EnumFacing.Axis getOther(final EnumFacing.Axis axis) {
        if (this.one == axis) {
            return this.two;
        }
        return this.one;
    }
    
    public double get(final EnumFacing.Axis axis, final double value) {
        final EnumFacing.Axis other = this.getOther(axis);
        return this.getOrigin(other) + this.getDirection(other) * (value - this.getOrigin(axis)) / this.getDirection(axis);
    }
    
    public Double getWithLimits(final EnumFacing.Axis axis, final double value) {
        return this.getWithLimits(axis, value, 0.0, 1.0);
    }
    
    public Double getWithLimits(final EnumFacing.Axis axis, final double value, final double min, final double max) {
        final EnumFacing.Axis other = this.getOther(axis);
        final double position = (value - this.getOrigin(axis)) / this.getDirection(axis);
        if (position < min || position > max) {
            return null;
        }
        return this.getOrigin(other) + this.getDirection(other) * position;
    }
    
    public boolean isCoordinateOnLine(final int one, final int two) {
        return this.get(this.one, one) == two;
    }
    
    public boolean isCoordinateToTheRight(final int one, final int two) {
        final double tempOne = one - this.originOne;
        final double tempTwo = two - this.originTwo;
        return this.directionOne * tempTwo - this.directionTwo * tempOne < 0.0;
    }
    
    public Vector3d intersect(final Ray2d line, final int thirdValue) {
        if (this.directionOne * line.directionTwo - this.directionTwo * line.directionOne == 0.0) {
            return null;
        }
        final Vector3d vec = new Vector3d((double)thirdValue, (double)thirdValue, (double)thirdValue);
        final double t = ((line.originTwo - this.originTwo) * line.directionOne + this.originOne * line.directionTwo - line.originOne * line.directionTwo) / (line.directionOne * this.directionTwo - this.directionOne * line.directionTwo);
        RotationUtils.setValue((Tuple3d)vec, this.originOne + t * this.directionOne, this.one);
        RotationUtils.setValue((Tuple3d)vec, this.originTwo + t * this.directionTwo, this.two);
        return vec;
    }
}
