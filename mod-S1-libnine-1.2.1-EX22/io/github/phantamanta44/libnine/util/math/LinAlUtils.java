// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.math;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import net.minecraft.util.math.AxisAlignedBB;
import javax.annotation.Nullable;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.EnumFacing;
import java.util.EnumMap;
import net.minecraft.util.math.Vec3d;

public class LinAlUtils
{
    public static final Vec3d X_POS;
    public static final Vec3d X_NEG;
    public static final Vec3d Y_POS;
    public static final Vec3d Y_NEG;
    public static final Vec3d Z_POS;
    public static final Vec3d Z_NEG;
    private static final EnumMap<EnumFacing, Vec3d> FACE_VEC_MAPPING;
    
    public static Vec3d findOrthogonal(final Vec3d vec) {
        if (vec.field_72450_a == 0.0) {
            return LinAlUtils.X_POS;
        }
        if (vec.field_72448_b == 0.0) {
            return LinAlUtils.Y_POS;
        }
        if (vec.field_72449_c == 0.0) {
            return LinAlUtils.Z_POS;
        }
        return new Vec3d(vec.field_72450_a, -vec.field_72448_b, (vec.field_72448_b * vec.field_72448_b - vec.field_72450_a * vec.field_72450_a) / vec.field_72449_c);
    }
    
    public static Vec3d rotate(final Vec3d vec, final Vec3d axis, final float angle) {
        final double cos = MathHelper.func_76134_b(angle);
        final double uncos = 1.0 - cos;
        final double sin = MathHelper.func_76126_a(angle);
        final double dot = vec.func_72430_b(axis);
        final Vec3d cross = vec.func_72431_c(axis);
        return new Vec3d(cos * vec.field_72450_a + sin * cross.field_72450_a + uncos * dot * axis.field_72450_a, cos * vec.field_72448_b + sin * cross.field_72448_b + uncos * dot * axis.field_72448_b, cos * vec.field_72449_c + sin * cross.field_72449_c + uncos * dot * axis.field_72449_c);
    }
    
    public static Vec3d project(final Vec3d from, final Vec3d onto) {
        final Vec3d normBasis = onto.func_72432_b();
        return normBasis.func_186678_a(from.func_72430_b(normBasis));
    }
    
    public static Vec3d reflect2D(final Vec3d target, final Vec3d symmetry) {
        return project(target, symmetry).func_186678_a(2.0).func_178788_d(target);
    }
    
    @Nullable
    public static Vec3d castOntoPlane(final Vec3d origin, final Vec3d dir, final Vec3d planarPoint, final Vec3d planeNormal) {
        final double a = planeNormal.func_72430_b(dir);
        if (a == 0.0) {
            return null;
        }
        final double scale = planeNormal.func_72430_b(planarPoint.func_178788_d(origin)) / a;
        return (scale > 0.0) ? origin.func_178787_e(dir.func_186678_a(scale)) : null;
    }
    
    public static boolean intersectsLine(final AxisAlignedBB prism, final Vec3d lineMin, final Vec3d lineMax) {
        final double x1 = lineMin.field_72450_a;
        final double x2 = lineMax.field_72450_a;
        final double dx = x2 - x1;
        final double y1 = lineMin.field_72448_b;
        final double y2 = lineMax.field_72448_b;
        final double dy = y2 - y1;
        final double z1 = lineMin.field_72449_c;
        final double z2 = lineMax.field_72449_c;
        final double dz = z2 - z1;
        final double dydx = dy / dx;
        final double dzdx = dz / dx;
        final double dzdy = dz / dy;
        double inter1 = (prism.field_72340_a - x1) * dydx + y1;
        double inter2 = (prism.field_72336_d - x1) * dydx + y1;
        if (Math.min(inter1, inter2) > prism.field_72337_e || Math.max(inter1, inter2) < prism.field_72338_b) {
            return false;
        }
        inter1 = (prism.field_72340_a - x1) * dzdx + z1;
        inter2 = (prism.field_72336_d - x1) * dzdx + z1;
        if (Math.min(inter1, inter2) > prism.field_72334_f || Math.max(inter1, inter2) < prism.field_72339_c) {
            return false;
        }
        inter1 = (prism.field_72338_b - y1) * dzdy + z1;
        inter2 = (prism.field_72337_e - y1) * dzdy + z1;
        return Math.min(inter1, inter2) <= prism.field_72334_f && Math.max(inter1, inter2) >= prism.field_72339_c;
    }
    
    public static Vec3d getDir(final EnumFacing dir) {
        return LinAlUtils.FACE_VEC_MAPPING.get(dir);
    }
    
    static {
        X_POS = new Vec3d(1.0, 0.0, 0.0);
        X_NEG = new Vec3d(-1.0, 0.0, 0.0);
        Y_POS = new Vec3d(0.0, 1.0, 0.0);
        Y_NEG = new Vec3d(0.0, -1.0, 0.0);
        Z_POS = new Vec3d(0.0, 0.0, 1.0);
        Z_NEG = new Vec3d(0.0, 0.0, -1.0);
        FACE_VEC_MAPPING = Arrays.stream(EnumFacing.field_82609_l).collect((Collector<? super EnumFacing, ?, EnumMap<EnumFacing, Vec3d>>)Collectors.toMap(d -> d, d -> new Vec3d(d.func_176730_m()), (a, b) -> b, () -> new EnumMap((Class<Enum>)EnumFacing.class)));
    }
}
