// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.math.vec;

public class Vec1 extends Vec<Vec1>
{
    public double x;
    
    public Vec1(final Vec vec) {
        super(vec);
    }
    
    public Vec1(final double x) {
        this.x = x;
    }
    
    @Override
    public double getValueByDim(final int dim) {
        if (dim == 0) {
            return this.x;
        }
        return 0.0;
    }
    
    @Override
    public void setValueByDim(final int dim, final double value) {
        if (dim == 0) {
            this.x = value;
        }
    }
    
    @Override
    public int getDimensionCount() {
        return 1;
    }
}
