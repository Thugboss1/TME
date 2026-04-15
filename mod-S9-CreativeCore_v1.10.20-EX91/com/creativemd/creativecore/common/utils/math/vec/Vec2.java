// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.math.vec;

public class Vec2 extends Vec
{
    public double x;
    public double y;
    
    public Vec2(final Vec vec) {
        super(vec);
    }
    
    public Vec2(final double x, final double y) {
        this.x = x;
        this.y = y;
    }
    
    @Override
    public double getValueByDim(final int dim) {
        if (dim == 0) {
            return this.x;
        }
        if (dim == 1) {
            return this.y;
        }
        return 0.0;
    }
    
    @Override
    public void setValueByDim(final int dim, final double value) {
        if (dim == 0) {
            this.x = value;
        }
        if (dim == 1) {
            this.y = value;
        }
    }
    
    @Override
    public int getDimensionCount() {
        return 2;
    }
}
