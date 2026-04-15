// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.math.interpolation;

import com.creativemd.creativecore.common.utils.math.vec.Vec;

public class HermiteInterpolation<T extends Vec> extends CubicInterpolation<T>
{
    public Tension tension;
    public double bias;
    
    public HermiteInterpolation(final double[] times, final T[] points, final double bias, final Tension tension) {
        super(times, points);
        this.bias = bias;
        this.tension = tension;
    }
    
    public HermiteInterpolation(final double[] times, final T[] points, final Tension tension) {
        this(times, points, 0.0, tension);
    }
    
    public HermiteInterpolation(final double[] times, final T[] points) {
        this(times, points, Tension.Normal);
    }
    
    public HermiteInterpolation(final double bias, final Tension tension, final T... points) {
        super(points);
        this.bias = bias;
        this.tension = tension;
    }
    
    public HermiteInterpolation(final Tension tension, final T... points) {
        this(0.0, tension, (Vec[])points);
    }
    
    public HermiteInterpolation(final T... points) {
        this(Tension.Normal, (Vec[])points);
    }
    
    @Override
    public double valueAt(final double mu, final int pointIndex, final int pointIndexNext, final int dim) {
        final double v0 = this.getValue(pointIndex - 1, dim);
        final double v2 = this.getValue(pointIndex, dim);
        final double v3 = this.getValue(pointIndexNext, dim);
        final double v4 = this.getValue(pointIndexNext + 1, dim);
        final double mu2 = mu * mu;
        final double mu3 = mu2 * mu;
        double m0 = (v2 - v0) * (1.0 + this.bias) * (1 - this.tension.value) / 2.0;
        m0 += (v3 - v2) * (1.0 - this.bias) * (1 - this.tension.value) / 2.0;
        double m2 = (v3 - v2) * (1.0 + this.bias) * (1 - this.tension.value) / 2.0;
        m2 += (v4 - v3) * (1.0 - this.bias) * (1 - this.tension.value) / 2.0;
        final double a0 = 2.0 * mu3 - 3.0 * mu2 + 1.0;
        final double a2 = mu3 - 2.0 * mu2 + mu;
        final double a3 = mu3 - mu2;
        final double a4 = -2.0 * mu3 + 3.0 * mu2;
        return a0 * v2 + a2 * m0 + a3 * m2 + a4 * v3;
    }
    
    public enum Tension
    {
        High(1), 
        Normal(0), 
        Low(-1);
        
        public final int value;
        
        private Tension(final int value) {
            this.value = value;
        }
    }
}
