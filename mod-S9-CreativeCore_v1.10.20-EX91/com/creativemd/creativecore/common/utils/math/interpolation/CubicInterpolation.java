// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.math.interpolation;

import com.creativemd.creativecore.common.utils.math.vec.Vec;

public class CubicInterpolation<T extends Vec> extends Interpolation<T>
{
    public T beginVec;
    public T endVec;
    
    public CubicInterpolation(final double[] times, final T[] points) {
        super(times, points);
        this.beginVec = points[0].add(points[0].sub(points[1]));
        this.endVec = points[points.length - 1].add(points[points.length - 1].sub(points[points.length - 2]));
    }
    
    public CubicInterpolation(final T... points) {
        super(points);
        this.beginVec = points[0].add(points[0].sub(points[1]));
        this.endVec = points[points.length - 1].add(points[points.length - 1].sub(points[points.length - 2]));
    }
    
    @Override
    protected double getValue(final int index, final int dim) {
        if (index < 0) {
            return this.beginVec.getValueByDim(dim);
        }
        if (index >= this.points.size()) {
            return this.endVec.getValueByDim(dim);
        }
        return this.pointVecs.get(index).getValueByDim(dim);
    }
    
    @Override
    public double valueAt(final double mu, final int pointIndex, final int pointIndexNext, final int dim) {
        final double v0 = this.getValue(pointIndex - 1, dim);
        final double v2 = this.getValue(pointIndex, dim);
        final double v3 = this.getValue(pointIndexNext, dim);
        final double v4 = this.getValue(pointIndexNext + 1, dim);
        final double mu2 = mu * mu;
        final double a0 = v4 - v3 - v0 + v2;
        final double a2 = v0 - v2 - a0;
        final double a3 = v3 - v0;
        final double a4 = v2;
        return a0 * mu * mu2 + a2 * mu2 + a3 * mu + a4;
    }
}
