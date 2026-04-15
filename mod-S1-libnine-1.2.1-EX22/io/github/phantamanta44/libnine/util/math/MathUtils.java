// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.math;

import java.util.Iterator;
import io.github.phantamanta44.libnine.util.tuple.IPair;
import net.minecraft.util.math.Vec3i;

public class MathUtils
{
    public static final double R2D_D = 57.29577951308232;
    public static final double D2R_D = 0.017453292519943295;
    public static final float PI_F = 3.1415927f;
    public static final float R2D_F = 57.295776f;
    public static final float D2R_F = 0.017453292f;
    public static final float EPS_F = 1.0E-15f;
    public static final double EPS_D = 1.0E-24;
    
    public static boolean fpEquals(final float a, final float b) {
        return Math.abs(a - b) <= 1.0E-15f;
    }
    
    public static boolean fpEquals(final double a, final double b) {
        return Math.abs(a - b) <= 1.0E-24;
    }
    
    public static int clamp(final int n, final int lower, final int upper) {
        return Math.max(Math.min(n, upper), lower);
    }
    
    public static float clamp(final float n, final float lower, final float upper) {
        return Math.max(Math.min(n, upper), lower);
    }
    
    public static double clamp(final double n, final double lower, final double upper) {
        return Math.max(Math.min(n, upper), lower);
    }
    
    public static long clamp(final long n, final long lower, final long upper) {
        return Math.max(Math.min(n, upper), lower);
    }
    
    public static IPair<Vec3i, Vec3i> computeCuboid(final Iterable<Vec3i> points) {
        int minX = 0;
        int minY = 0;
        int minZ = 0;
        int maxX = 0;
        int maxY = 0;
        int maxZ = 0;
        for (final Vec3i point : points) {
            final int x = point.func_177958_n();
            final int y = point.func_177956_o();
            final int z = point.func_177952_p();
            if (x < minX) {
                minX = x;
            }
            else if (x > maxX) {
                maxX = x;
            }
            if (y < minY) {
                minY = y;
            }
            else if (y > maxY) {
                maxY = y;
            }
            if (z < minZ) {
                minZ = z;
            }
            else {
                if (z <= maxZ) {
                    continue;
                }
                maxZ = z;
            }
        }
        return IPair.of(new Vec3i(minX, minY, minZ), new Vec3i(maxX, maxY, maxZ));
    }
    
    public static Vec3i add(final Vec3i a, final int x, final int y, final int z) {
        return new Vec3i(a.func_177958_n() + x, a.func_177956_o() + y, a.func_177952_p() + z);
    }
    
    public static Vec3i add(final Vec3i a, final Vec3i b) {
        return add(a, b.func_177958_n(), b.func_177956_o(), b.func_177952_p());
    }
    
    public static Vec3i subtract(final Vec3i a, final int x, final int y, final int z) {
        return new Vec3i(a.func_177958_n() - x, a.func_177956_o() - y, a.func_177952_p() - z);
    }
    
    public static Vec3i subtract(final Vec3i a, final Vec3i b) {
        return subtract(a, b.func_177958_n(), b.func_177956_o(), b.func_177952_p());
    }
}
