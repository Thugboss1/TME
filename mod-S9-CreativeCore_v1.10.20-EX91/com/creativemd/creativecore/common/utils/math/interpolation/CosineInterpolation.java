// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.math.interpolation;

import com.creativemd.creativecore.common.utils.math.vec.Vec;

public class CosineInterpolation<T extends Vec> extends Interpolation<T>
{
    public CosineInterpolation(final T... points) {
        super(points);
    }
    
    @Override
    public double valueAt(final double mu, final int pointIndex, final int pointIndexNext, final int dim) {
        final double mu2 = (1.0 - Math.cos(mu * 3.141592653589793)) / 2.0;
        return this.getValue(pointIndex, dim) * (1.0 - mu2) + this.getValue(pointIndexNext, dim) * mu2;
    }
}
