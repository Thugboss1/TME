// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.math.vec;

public class Vec3 extends Vec
{
    public double x;
    public double y;
    public double z;
    
    public Vec3(final Vec vec) {
        super(vec);
    }
    
    public Vec3(final double x, final double y, final double z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }
    
    @Override
    public double getValueByDim(final int dim) {
        if (dim == 0) {
            return this.x;
        }
        if (dim == 1) {
            return this.y;
        }
        if (dim == 2) {
            return this.z;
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
        if (dim == 2) {
            this.z = value;
        }
    }
    
    @Override
    public int getDimensionCount() {
        return 3;
    }
}
