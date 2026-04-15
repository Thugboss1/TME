// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.math.interpolation;

import com.creativemd.creativecore.common.utils.math.vec.Vec;

public class LinearInterpolation<T extends Vec> extends Interpolation<T>
{
    public LinearInterpolation(final double[] times, final T[] points) {
        super(times, points);
    }
    
    public LinearInterpolation(final T... points) {
        super(points);
    }
    
    @Override
    public double valueAt(final double mu, final int pointIndex, final int pointIndexNext, final int dim) {
        return (this.getValue(pointIndexNext, dim) - this.getValue(pointIndex, dim)) * mu + this.getValue(pointIndex, dim);
    }
}
