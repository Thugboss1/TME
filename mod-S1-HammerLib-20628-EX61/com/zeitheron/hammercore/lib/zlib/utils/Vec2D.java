// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.zlib.utils;

import javax.annotation.Nullable;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;

public class Vec2D
{
    public static final Vec2D ZERO;
    public final double x;
    public final double y;
    
    public static boolean isNearlyEqual(final double a, final double b) {
        return Math.abs(a - b) < 1.0E-4;
    }
    
    public Vec2D(double xIn, double yIn) {
        if (xIn == -0.0) {
            xIn = 0.0;
        }
        if (yIn == -0.0) {
            yIn = 0.0;
        }
        this.x = xIn;
        this.y = yIn;
    }
    
    public Vec2D subtractReverse(final Vec2D vec) {
        return new Vec2D(vec.x - this.x, vec.y - this.y);
    }
    
    public Vec2D normalize() {
        final double d0 = MathHelper.func_76133_a(this.x * this.x + this.y * this.y);
        return (d0 < 1.0E-4) ? Vec2D.ZERO : new Vec2D(this.x / d0, this.y / d0);
    }
    
    public double dotProduct(final Vec2D vec) {
        return this.x * vec.x + this.y * vec.y;
    }
    
    public Vec2D subtract(final Vec2D vec) {
        return this.subtract(vec.x, vec.y);
    }
    
    public Vec2D subtract(final double x, final double y) {
        return this.addVector(-x, -y);
    }
    
    public Vec2D add(final Vec2D vec) {
        return this.addVector(vec.x, vec.y);
    }
    
    public Vec2D addVector(final double x, final double y) {
        return new Vec2D(this.x + x, this.y + y);
    }
    
    public double distanceTo(final Vec2D vec) {
        final double d0 = vec.x - this.x;
        final double d2 = vec.y - this.y;
        return MathHelper.func_76133_a(d0 * d0 + d2 * d2);
    }
    
    public double distanceTo(final double x, final double y) {
        final double d0 = x - this.x;
        final double d2 = y - this.y;
        return MathHelper.func_76133_a(d0 * d0 + d2 * d2);
    }
    
    public double squareDistanceTo(final Vec2D vec) {
        final double d0 = vec.x - this.x;
        final double d2 = vec.y - this.y;
        return d0 * d0 + d2 * d2;
    }
    
    public double squareDistanceTo(final double xIn, final double yIn) {
        final double d0 = xIn - this.x;
        final double d2 = yIn - this.y;
        return d0 * d0 + d2 * d2;
    }
    
    public Vec2D scale(final double scale) {
        return new Vec2D(this.x * scale, this.y * scale);
    }
    
    public double lengthVector() {
        return MathHelper.func_76133_a(this.lengthSquared());
    }
    
    public double lengthSquared() {
        return this.x * this.x + this.y * this.y;
    }
    
    @Nullable
    public Vec2D getIntermediateWithXValue(final Vec3d vec, final double x) {
        final double d0 = vec.field_72450_a - this.x;
        final double d2 = vec.field_72448_b - this.y;
        if (d0 * d0 < 1.0000000116860974E-7) {
            return null;
        }
        final double d3 = (x - this.x) / d0;
        return (d3 >= 0.0 && d3 <= 1.0) ? new Vec2D(this.x + d0 * d3, this.y + d2 * d3) : null;
    }
    
    @Nullable
    public Vec2D getIntermediateWithYValue(final Vec3d vec, final double y) {
        final double d0 = vec.field_72450_a - this.x;
        final double d2 = vec.field_72448_b - this.y;
        if (d2 * d2 < 1.0000000116860974E-7) {
            return null;
        }
        final double d3 = (y - this.y) / d2;
        return (d3 >= 0.0 && d3 <= 1.0) ? new Vec2D(this.x + d0 * d3, this.y + d2 * d3) : null;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Vec2D)) {
            return false;
        }
        final Vec2D vec3d = (Vec2D)obj;
        return Double.compare(vec3d.x, this.x) == 0 && Double.compare(vec3d.y, this.y) == 0;
    }
    
    @Override
    public int hashCode() {
        long j = Double.doubleToLongBits(this.x);
        int i = (int)(j ^ j >>> 32);
        j = Double.doubleToLongBits(this.y);
        i = 31 * i + (int)(j ^ j >>> 32);
        return i;
    }
    
    @Override
    public String toString() {
        return "(" + this.x + ", " + this.y + ")";
    }
    
    static {
        ZERO = new Vec2D(0.0, 0.0);
    }
}
