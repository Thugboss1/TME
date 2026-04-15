// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.core.helper;

import java.util.Formatter;
import java.util.Locale;
import java.util.Arrays;

public final class Quat
{
    public static final Quat IDENTITY;
    public final double x;
    public final double y;
    public final double z;
    public final double s;
    private final int hashCode;
    
    public Quat(final double d, final double d1, final double d2, final double d3) {
        this.x = d1;
        this.y = d2;
        this.z = d3;
        this.s = d;
        this.hashCode = Arrays.hashCode(new double[] { d, d1, d2, d3 });
    }
    
    public static Quat aroundAxis(final double ax, final double ay, final double az, double angle) {
        angle *= 0.5;
        final double d4 = Math.sin(angle);
        return new Quat(Math.cos(angle), ax * d4, ay * d4, az * d4);
    }
    
    public Quat multiply(final Quat quat) {
        final double d = this.s * quat.s - this.x * quat.x - this.y * quat.y - this.z * quat.z;
        final double d2 = this.s * quat.x + this.x * quat.s - this.y * quat.z + this.z * quat.y;
        final double d3 = this.s * quat.y + this.x * quat.z + this.y * quat.s - this.z * quat.x;
        final double d4 = this.s * quat.z - this.x * quat.y + this.y * quat.x + this.z * quat.s;
        return new Quat(d2, d3, d4, d);
    }
    
    public Quat rightMultiply(final Quat quat) {
        final double d = this.s * quat.s - this.x * quat.x - this.y * quat.y - this.z * quat.z;
        final double d2 = this.s * quat.x + this.x * quat.s + this.y * quat.z - this.z * quat.y;
        final double d3 = this.s * quat.y - this.x * quat.z + this.y * quat.s + this.z * quat.x;
        final double d4 = this.s * quat.z + this.x * quat.y - this.y * quat.x + this.z * quat.s;
        return new Quat(d2, d3, d4, d);
    }
    
    public double mag() {
        return Math.sqrt(this.x * this.x + this.y * this.y + this.z * this.z + this.s * this.s);
    }
    
    public Quat normalize() {
        double d = this.mag();
        if (d == 0.0) {
            return this;
        }
        d = 1.0 / d;
        return new Quat(this.x * d, this.y * d, this.z * d, this.s * d);
    }
    
    public Vector3 rotate(final Vector3 vec) {
        final double d = -this.x * vec.x - this.y * vec.y - this.z * vec.z;
        final double d2 = this.s * vec.x + this.y * vec.z - this.z * vec.y;
        final double d3 = this.s * vec.y - this.x * vec.z + this.z * vec.x;
        final double d4 = this.s * vec.z + this.x * vec.y - this.y * vec.x;
        final double vx = d2 * this.s - d * this.x - d3 * this.z + d4 * this.y;
        final double vy = d3 * this.s - d * this.y + d2 * this.z - d4 * this.x;
        final double vz = d4 * this.s - d * this.z - d2 * this.y + d3 * this.x;
        return new Vector3(vx, vy, vz);
    }
    
    @Override
    public int hashCode() {
        return this.hashCode;
    }
    
    @Override
    public boolean equals(final Object o) {
        return o instanceof Quat && ((Quat)o).x == this.x && ((Quat)o).y == this.y && ((Quat)o).z == this.z && ((Quat)o).s == this.s;
    }
    
    @Override
    public String toString() {
        final StringBuilder stringbuilder = new StringBuilder();
        final Formatter formatter = new Formatter(stringbuilder, Locale.US);
        formatter.format("Quaternion:%n", new Object[0]);
        formatter.format("  < %f %f %f %f >%n", this.s, this.x, this.y, this.z);
        formatter.close();
        return stringbuilder.toString();
    }
    
    public static Quat aroundAxis(final Vector3 axis, final double angle) {
        return aroundAxis(axis.x, axis.y, axis.z, angle);
    }
    
    static {
        IDENTITY = new Quat(0.0, 0.0, 0.0, 1.0);
    }
}
