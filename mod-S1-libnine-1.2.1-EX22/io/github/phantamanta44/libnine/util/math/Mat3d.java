// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.math;

import net.minecraft.util.math.Vec3d;

public class Mat3d
{
    private final double[] values;
    
    public Mat3d(final double a11, final double a12, final double a13, final double a21, final double a22, final double a23, final double a31, final double a32, final double a33) {
        this.values = new double[] { a11, a12, a13, a21, a22, a23, a31, a32, a33 };
    }
    
    public Vec3d multiply(final Vec3d vec) {
        return new Vec3d(vec.field_72450_a * this.values[0] + vec.field_72448_b * this.values[1] + vec.field_72449_c * this.values[2], vec.field_72450_a * this.values[3] + vec.field_72448_b * this.values[4] + vec.field_72449_c * this.values[5], vec.field_72450_a * this.values[6] + vec.field_72448_b * this.values[7] + vec.field_72449_c * this.values[8]);
    }
}
