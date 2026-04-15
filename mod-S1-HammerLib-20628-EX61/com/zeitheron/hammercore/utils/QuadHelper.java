// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import com.zeitheron.hammercore.utils.math.MathHelper;
import com.zeitheron.hammercore.utils.math.vec.Vector3;

public class QuadHelper
{
    public double x;
    public double y;
    public double z;
    public double angle;
    
    public QuadHelper(final double ang, final double xx, final double yy, final double zz) {
        this.x = xx;
        this.y = yy;
        this.z = zz;
        this.angle = ang;
    }
    
    public static QuadHelper setAxis(final Vector3 vec, double angle) {
        angle *= 0.5;
        final double d4 = MathHelper.sin((float)angle);
        return new QuadHelper(MathHelper.cos((float)angle), vec.x * d4, vec.y * d4, vec.z * d4);
    }
    
    public void rotate(final Vector3 vec) {
        final double d = -this.x * vec.x - this.y * vec.y - this.z * vec.z;
        final double d2 = this.angle * vec.x + this.y * vec.z - this.z * vec.y;
        final double d3 = this.angle * vec.y - this.x * vec.z + this.z * vec.x;
        final double d4 = this.angle * vec.z + this.x * vec.y - this.y * vec.x;
        vec.x = d2 * this.angle - d * this.x - d3 * this.z + d4 * this.y;
        vec.y = d3 * this.angle - d * this.y + d2 * this.z - d4 * this.x;
        vec.z = d4 * this.angle - d * this.z - d2 * this.y + d3 * this.x;
    }
}
