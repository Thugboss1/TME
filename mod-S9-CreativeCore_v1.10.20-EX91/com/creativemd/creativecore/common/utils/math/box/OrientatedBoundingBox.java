// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.math.box;

import java.util.List;
import javax.vecmath.Vector3d;
import com.creativemd.creativecore.common.utils.math.collision.IntersectionHelper;
import javax.vecmath.Vector2d;
import javax.vecmath.Tuple3d;
import com.creativemd.creativecore.common.utils.math.RotationUtils;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.AxisAlignedBB;
import com.creativemd.creativecore.common.utils.math.collision.CollidingPlane;
import com.creativemd.creativecore.common.utils.math.vec.IVecOrigin;

public class OrientatedBoundingBox extends CreativeAxisAlignedBB
{
    public IVecOrigin origin;
    public CollidingPlane.PlaneCache cache;
    public static final float EPSILON = 0.001f;
    
    public void buildCache() {
        this.cache = new CollidingPlane.PlaneCache(this);
    }
    
    public OrientatedBoundingBox(final IVecOrigin origin, final double x1, final double y1, final double z1, final double x2, final double y2, final double z2) {
        super(x1, y1, z1, x2, y2, z2);
        this.origin = origin;
    }
    
    public OrientatedBoundingBox(final IVecOrigin origin, final AxisAlignedBB bb) {
        super(bb.field_72340_a, bb.field_72338_b, bb.field_72339_c, bb.field_72336_d, bb.field_72337_e, bb.field_72334_f);
        this.origin = origin;
    }
    
    public OrientatedBoundingBox setMaxY(final double y2) {
        return new OrientatedBoundingBox(this.origin, this.field_72340_a, this.field_72338_b, this.field_72339_c, this.field_72336_d, y2, this.field_72334_f);
    }
    
    public boolean equals(final Object p_equals_1_) {
        if (this == p_equals_1_) {
            return true;
        }
        if (!(p_equals_1_ instanceof OrientatedBoundingBox)) {
            return false;
        }
        final OrientatedBoundingBox axisalignedbb = (OrientatedBoundingBox)p_equals_1_;
        return axisalignedbb.origin == this.origin && Double.compare(axisalignedbb.field_72340_a, this.field_72340_a) == 0 && Double.compare(axisalignedbb.field_72338_b, this.field_72338_b) == 0 && Double.compare(axisalignedbb.field_72339_c, this.field_72339_c) == 0 && Double.compare(axisalignedbb.field_72336_d, this.field_72336_d) == 0 && Double.compare(axisalignedbb.field_72337_e, this.field_72337_e) == 0 && Double.compare(axisalignedbb.field_72334_f, this.field_72334_f) == 0;
    }
    
    public OrientatedBoundingBox contract(final double x, final double y, final double z) {
        double d0 = this.field_72340_a;
        double d2 = this.field_72338_b;
        double d3 = this.field_72339_c;
        double d4 = this.field_72336_d;
        double d5 = this.field_72337_e;
        double d6 = this.field_72334_f;
        if (x < 0.0) {
            d0 -= x;
        }
        else if (x > 0.0) {
            d4 -= x;
        }
        if (y < 0.0) {
            d2 -= y;
        }
        else if (y > 0.0) {
            d5 -= y;
        }
        if (z < 0.0) {
            d3 -= z;
        }
        else if (z > 0.0) {
            d6 -= z;
        }
        return new OrientatedBoundingBox(this.origin, d0, d2, d3, d4, d5, d6);
    }
    
    public OrientatedBoundingBox expand(final double x, final double y, final double z) {
        double d0 = this.field_72340_a;
        double d2 = this.field_72338_b;
        double d3 = this.field_72339_c;
        double d4 = this.field_72336_d;
        double d5 = this.field_72337_e;
        double d6 = this.field_72334_f;
        if (x < 0.0) {
            d0 += x;
        }
        else if (x > 0.0) {
            d4 += x;
        }
        if (y < 0.0) {
            d2 += y;
        }
        else if (y > 0.0) {
            d5 += y;
        }
        if (z < 0.0) {
            d3 += z;
        }
        else if (z > 0.0) {
            d6 += z;
        }
        return new OrientatedBoundingBox(this.origin, d0, d2, d3, d4, d5, d6);
    }
    
    public OrientatedBoundingBox grow(final double x, final double y, final double z) {
        final double d0 = this.field_72340_a - x;
        final double d2 = this.field_72338_b - y;
        final double d3 = this.field_72339_c - z;
        final double d4 = this.field_72336_d + x;
        final double d5 = this.field_72337_e + y;
        final double d6 = this.field_72334_f + z;
        return new OrientatedBoundingBox(this.origin, d0, d2, d3, d4, d5, d6);
    }
    
    public OrientatedBoundingBox grow(final double value) {
        return this.grow(value, value, value);
    }
    
    public AxisAlignedBB func_191500_a(final AxisAlignedBB other) {
        if (!(other instanceof OrientatedBoundingBox)) {
            final AxisAlignedBB box = this.origin.getAxisAlignedBox(this);
            final double d0 = Math.max(box.field_72340_a, other.field_72340_a);
            final double d2 = Math.max(box.field_72338_b, other.field_72338_b);
            final double d3 = Math.max(box.field_72339_c, other.field_72339_c);
            final double d4 = Math.min(box.field_72336_d, other.field_72336_d);
            final double d5 = Math.min(box.field_72337_e, other.field_72337_e);
            final double d6 = Math.min(box.field_72334_f, other.field_72334_f);
            return new AxisAlignedBB(d0, d2, d3, d4, d5, d6);
        }
        final OrientatedBoundingBox otherBB = (OrientatedBoundingBox)other;
        if (otherBB.origin == this.origin) {
            final double d0 = Math.max(this.field_72340_a, other.field_72340_a);
            final double d2 = Math.max(this.field_72338_b, other.field_72338_b);
            final double d3 = Math.max(this.field_72339_c, other.field_72339_c);
            final double d4 = Math.min(this.field_72336_d, other.field_72336_d);
            final double d5 = Math.min(this.field_72337_e, other.field_72337_e);
            final double d6 = Math.min(this.field_72334_f, other.field_72334_f);
            return new OrientatedBoundingBox(this.origin, d0, d2, d3, d4, d5, d6);
        }
        final OrientatedBoundingBox converted = otherBB.origin.getOrientatedBox(this.origin.getAxisAlignedBox(this));
        final double d7 = Math.max(converted.field_72340_a, other.field_72340_a);
        final double d8 = Math.max(converted.field_72338_b, other.field_72338_b);
        final double d9 = Math.max(converted.field_72339_c, other.field_72339_c);
        final double d10 = Math.min(converted.field_72336_d, other.field_72336_d);
        final double d11 = Math.min(converted.field_72337_e, other.field_72337_e);
        final double d12 = Math.min(converted.field_72334_f, other.field_72334_f);
        return new OrientatedBoundingBox(otherBB.origin, d7, d8, d9, d10, d11, d12);
    }
    
    public AxisAlignedBB func_111270_a(final AxisAlignedBB other) {
        if (!(other instanceof OrientatedBoundingBox)) {
            final AxisAlignedBB box = this.origin.getAxisAlignedBox(this);
            final double d0 = Math.min(box.field_72340_a, other.field_72340_a);
            final double d2 = Math.min(box.field_72338_b, other.field_72338_b);
            final double d3 = Math.min(box.field_72339_c, other.field_72339_c);
            final double d4 = Math.max(box.field_72336_d, other.field_72336_d);
            final double d5 = Math.max(box.field_72337_e, other.field_72337_e);
            final double d6 = Math.max(box.field_72334_f, other.field_72334_f);
            return new AxisAlignedBB(d0, d2, d3, d4, d5, d6);
        }
        final OrientatedBoundingBox otherBB = (OrientatedBoundingBox)other;
        if (otherBB.origin == this.origin) {
            final double d0 = Math.min(this.field_72340_a, other.field_72340_a);
            final double d2 = Math.min(this.field_72338_b, other.field_72338_b);
            final double d3 = Math.min(this.field_72339_c, other.field_72339_c);
            final double d4 = Math.max(this.field_72336_d, other.field_72336_d);
            final double d5 = Math.max(this.field_72337_e, other.field_72337_e);
            final double d6 = Math.max(this.field_72334_f, other.field_72334_f);
            return new OrientatedBoundingBox(this.origin, d0, d2, d3, d4, d5, d6);
        }
        final OrientatedBoundingBox converted = otherBB.origin.getOrientatedBox(this.origin.getAxisAlignedBox(this));
        final double d7 = Math.min(converted.field_72340_a, other.field_72340_a);
        final double d8 = Math.min(converted.field_72338_b, other.field_72338_b);
        final double d9 = Math.min(converted.field_72339_c, other.field_72339_c);
        final double d10 = Math.max(converted.field_72336_d, other.field_72336_d);
        final double d11 = Math.max(converted.field_72337_e, other.field_72337_e);
        final double d12 = Math.max(converted.field_72334_f, other.field_72334_f);
        return new OrientatedBoundingBox(otherBB.origin, d7, d8, d9, d10, d11, d12);
    }
    
    public OrientatedBoundingBox offset(final double x, final double y, final double z) {
        return new OrientatedBoundingBox(this.origin, this.field_72340_a + x, this.field_72338_b + y, this.field_72339_c + z, this.field_72336_d + x, this.field_72337_e + y, this.field_72334_f + z);
    }
    
    public OrientatedBoundingBox offset(final BlockPos pos) {
        return new OrientatedBoundingBox(this.origin, this.field_72340_a + pos.func_177958_n(), this.field_72338_b + pos.func_177956_o(), this.field_72339_c + pos.func_177952_p(), this.field_72336_d + pos.func_177958_n(), this.field_72337_e + pos.func_177956_o(), this.field_72334_f + pos.func_177952_p());
    }
    
    public OrientatedBoundingBox offset(final Vec3d vec) {
        return this.offset(vec.field_72450_a, vec.field_72448_b, vec.field_72449_c);
    }
    
    private static int getCornerOffset(final double value, final double min, final double max) {
        if (value <= min) {
            return -1;
        }
        if (value >= max) {
            return 1;
        }
        return 0;
    }
    
    public double calculateDistanceRotated(final AxisAlignedBB other, final EnumFacing.Axis axis, final double offset) {
        final boolean positive = offset > 0.0;
        final EnumFacing facing = EnumFacing.func_181076_a(positive ? EnumFacing.AxisDirection.NEGATIVE : EnumFacing.AxisDirection.POSITIVE, axis);
        final double closestValue = CreativeAxisAlignedBB.getValueOfFacing(other, facing.func_176734_d());
        final EnumFacing.Axis one = RotationUtils.getDifferentAxisFirst(axis);
        final EnumFacing.Axis two = RotationUtils.getDifferentAxisSecond(axis);
        final double minOne = CreativeAxisAlignedBB.getMin(other, one);
        final double minTwo = CreativeAxisAlignedBB.getMin(other, two);
        final double maxOne = CreativeAxisAlignedBB.getMax(other, one);
        final double maxTwo = CreativeAxisAlignedBB.getMax(other, two);
        final Vector3d[] corners = BoxUtils.getOuterCorner(facing, this.origin, this, minOne, minTwo, maxOne, maxTwo);
        final Vector3d outerCorner = corners[0];
        final double outerCornerOne = RotationUtils.get(one, (Tuple3d)outerCorner);
        final double outerCornerTwo = RotationUtils.get(two, (Tuple3d)outerCorner);
        final double outerCornerAxis = RotationUtils.get(axis, (Tuple3d)outerCorner);
        final int outerCornerOffsetOne = getCornerOffset(outerCornerOne, minOne, maxOne);
        final int outerCornerOffsetTwo = getCornerOffset(outerCornerTwo, minTwo, maxTwo);
        if (outerCornerOffsetOne == 0 && outerCornerOffsetTwo == 0) {
            if (positive) {
                return RotationUtils.get(axis, (Tuple3d)outerCorner) - closestValue;
            }
            return closestValue - RotationUtils.get(axis, (Tuple3d)outerCorner);
        }
        else {
            final Vector2d[] directions = new Vector2d[3];
            double minDistance = Double.MAX_VALUE;
            final Vector2d[] vectors = { new Vector2d(minOne - outerCornerOne, minTwo - outerCornerTwo), new Vector2d(maxOne - outerCornerOne, minTwo - outerCornerTwo), new Vector2d(maxOne - outerCornerOne, maxTwo - outerCornerTwo), new Vector2d(minOne - outerCornerOne, maxTwo - outerCornerTwo) };
            final Vector2d[] vectorsRelative = { new Vector2d(), new Vector2d(), new Vector2d(), new Vector2d() };
            directions[0] = new Vector2d(RotationUtils.get(one, (Tuple3d)corners[1]) - outerCornerOne, RotationUtils.get(two, (Tuple3d)corners[1]) - outerCornerTwo);
            directions[1] = new Vector2d(RotationUtils.get(one, (Tuple3d)corners[2]) - outerCornerOne, RotationUtils.get(two, (Tuple3d)corners[2]) - outerCornerTwo);
            directions[2] = new Vector2d(RotationUtils.get(one, (Tuple3d)corners[3]) - outerCornerOne, RotationUtils.get(two, (Tuple3d)corners[3]) - outerCornerTwo);
            int i = 0;
        Label_0855_Outer:
            while (i < 3) {
                int indexFirst = i;
                int indexSecond = (i == 2) ? 0 : (i + 1);
                Vector2d first = directions[indexFirst];
                Vector2d second = directions[indexSecond];
                if (first.x == 0.0 || second.y == 0.0) {
                    final int temp = indexFirst;
                    indexFirst = indexSecond;
                    indexSecond = temp;
                    first = directions[indexFirst];
                    second = directions[indexSecond];
                }
                final double firstAxisValue = RotationUtils.get(axis, (Tuple3d)corners[indexFirst + 1]);
                final double secondAxisValue = RotationUtils.get(axis, (Tuple3d)corners[indexSecond + 1]);
                boolean allInside = true;
                int j = 0;
                while (true) {
                    while (j < 4) {
                        final Vector2d vector = vectors[j];
                        final double t = (vector.x * second.y - vector.y * second.x) / (first.x * second.y - first.y * second.x);
                        if (!Double.isNaN(t)) {
                            if (!Double.isInfinite(t)) {
                                final double s = (vector.y - t * first.y) / second.y;
                                if (!Double.isNaN(s)) {
                                    if (!Double.isInfinite(s)) {
                                        if (t <= 0.0 || t >= 1.0 || s <= 0.0 || s >= 1.0) {
                                            allInside = false;
                                        }
                                        vectorsRelative[j].set(t, s);
                                        ++j;
                                        continue Label_0855_Outer;
                                    }
                                }
                            }
                        }
                        ++i;
                        continue Label_0855_Outer;
                    }
                    if (allInside) {
                        for (j = 0; j < vectorsRelative.length; ++j) {
                            final double distance = calculateDistanceFromPlane(positive, closestValue, vectorsRelative[j], firstAxisValue, secondAxisValue, outerCornerAxis);
                            minDistance = Math.min(distance, minDistance);
                        }
                        continue;
                    }
                    final List<Vector2d> points = IntersectionHelper.getIntersectionShape(vectorsRelative);
                    for (int k = 0; k < points.size(); ++k) {
                        final double distance2 = calculateDistanceFromPlane(positive, closestValue, points.get(k), firstAxisValue, secondAxisValue, outerCornerAxis);
                        minDistance = Math.min(distance2, minDistance);
                    }
                    continue;
                }
            }
            if (minDistance == Double.MAX_VALUE) {
                return -1.0;
            }
            return minDistance;
        }
    }
    
    public static double calculateDistanceFromPlane(final boolean positive, final double closestValue, final Vector2d vec, final double firstAxisValue, final double secondAxisValue, final double outerCornerAxis) {
        final double valueAxis = outerCornerAxis + (firstAxisValue - outerCornerAxis) * vec.x + (secondAxisValue - outerCornerAxis) * vec.y;
        return positive ? (valueAxis - closestValue) : (closestValue - valueAxis);
    }
    
    public double calculateOffsetRotated(final AxisAlignedBB other, final EnumFacing.Axis axis, final double offset) {
        if (offset == 0.0) {
            return offset;
        }
        final double distance = this.calculateDistanceRotated(other, axis, offset);
        if (distance < 0.0 && !equals(distance, 0.0)) {
            return offset;
        }
        if (offset > 0.0) {
            if (distance < offset) {
                return distance;
            }
            return offset;
        }
        else {
            if (offset >= 0.0) {
                return offset;
            }
            if (-distance > offset) {
                return -distance;
            }
            return offset;
        }
    }
    
    public static boolean smallerThanAndEquals(final double a, final double b) {
        return a < b || equals(a, b);
    }
    
    public static boolean greaterThanAndEquals(final double a, final double b) {
        return a > b || equals(a, b);
    }
    
    public static boolean equals(final double a, final double b) {
        return a == b || Math.abs(a - b) < 0.0010000000474974513;
    }
    
    @Override
    public double calculateYOffsetStepUp(final AxisAlignedBB other, final AxisAlignedBB otherY, final double offset) {
        final double newOffset = this.func_72323_b(otherY, offset);
        if (offset > 0.0) {
            if (newOffset < offset) {
                return newOffset / 2.0;
            }
        }
        else if (newOffset > offset) {
            return newOffset / 2.0;
        }
        return newOffset;
    }
    
    public double getMaxTranslated(final EnumFacing.Axis axis) {
        return this.getMax(axis) + this.origin.translationCombined(axis);
    }
    
    public double getMinTranslated(final EnumFacing.Axis axis) {
        return this.getMin(axis) + this.origin.translationCombined(axis);
    }
    
    public double calculateOffset(AxisAlignedBB other, final EnumFacing.Axis axis, double offset) {
        if (other instanceof OrientatedBoundingBox) {
            if (((OrientatedBoundingBox)other).origin == this.origin) {
                switch (axis) {
                    case X: {
                        return super.func_72316_a(other, offset);
                    }
                    case Y: {
                        return super.func_72323_b(other, offset);
                    }
                    case Z: {
                        return super.func_72322_c(other, offset);
                    }
                }
            }
            other = ((OrientatedBoundingBox)other).origin.getAxisAlignedBox(other);
        }
        if (this.origin.isRotated()) {
            return this.calculateOffsetRotated(other, axis, offset);
        }
        final EnumFacing.Axis one = RotationUtils.getDifferentAxisFirst(axis);
        final EnumFacing.Axis two = RotationUtils.getDifferentAxisSecond(axis);
        if (CreativeAxisAlignedBB.getMax(other, one) > this.getMinTranslated(one) && CreativeAxisAlignedBB.getMin(other, one) < this.getMaxTranslated(one) && CreativeAxisAlignedBB.getMax(other, two) > this.getMinTranslated(two) && CreativeAxisAlignedBB.getMin(other, two) < this.getMaxTranslated(two)) {
            if (offset > 0.0 && CreativeAxisAlignedBB.getMax(other, axis) <= this.getMinTranslated(axis)) {
                final double d1 = this.getMinTranslated(axis) - CreativeAxisAlignedBB.getMax(other, axis);
                if (d1 < offset) {
                    offset = d1;
                }
            }
            else if (offset < 0.0 && CreativeAxisAlignedBB.getMin(other, axis) >= this.getMaxTranslated(axis)) {
                final double d2 = this.getMaxTranslated(axis) - CreativeAxisAlignedBB.getMin(other, axis);
                if (d2 > offset) {
                    offset = d2;
                }
            }
            return offset;
        }
        return offset;
    }
    
    public double func_72316_a(final AxisAlignedBB other, final double offsetX) {
        return this.calculateOffset(other, EnumFacing.Axis.X, offsetX);
    }
    
    public double func_72323_b(final AxisAlignedBB other, final double offsetY) {
        return this.calculateOffset(other, EnumFacing.Axis.Y, offsetY);
    }
    
    public double func_72322_c(final AxisAlignedBB other, final double offsetZ) {
        return this.calculateOffset(other, EnumFacing.Axis.Z, offsetZ);
    }
    
    public boolean func_72326_a(final AxisAlignedBB other) {
        if (!(other instanceof OrientatedBoundingBox)) {
            return this.func_186668_a(other.field_72340_a, other.field_72338_b, other.field_72339_c, other.field_72336_d, other.field_72337_e, other.field_72334_f);
        }
        if (((OrientatedBoundingBox)other).origin == this.origin) {
            return this.field_72340_a < other.field_72336_d && this.field_72336_d > other.field_72340_a && this.field_72338_b < other.field_72337_e && this.field_72337_e > other.field_72338_b && this.field_72339_c < other.field_72334_f && this.field_72334_f > other.field_72339_c;
        }
        final OrientatedBoundingBox converted = ((OrientatedBoundingBox)other).origin.getOrientatedBox(this.origin.getAxisAlignedBox(this));
        return converted.field_72340_a < other.field_72336_d && converted.field_72336_d > other.field_72340_a && converted.field_72338_b < other.field_72337_e && converted.field_72337_e > other.field_72338_b && converted.field_72339_c < other.field_72334_f && converted.field_72334_f > other.field_72339_c;
    }
    
    public boolean func_186668_a(final double minX, final double minY, final double minZ, final double maxX, final double maxY, final double maxZ) {
        final AxisAlignedBB box = this.origin.getAxisAlignedBox(this);
        return box.field_72340_a < maxX && box.field_72336_d > minX && box.field_72338_b < maxY && box.field_72337_e > minY && box.field_72339_c < maxZ && box.field_72334_f > minZ;
    }
    
    public String toString() {
        return "box[" + this.field_72340_a + ", " + this.field_72338_b + ", " + this.field_72339_c + " -> " + this.field_72336_d + ", " + this.field_72337_e + ", " + this.field_72334_f + "]";
    }
    
    public Vector3d getCenter3d() {
        return new Vector3d(this.field_72340_a + (this.field_72336_d - this.field_72340_a) * 0.5, this.field_72338_b + (this.field_72337_e - this.field_72338_b) * 0.5, this.field_72339_c + (this.field_72334_f - this.field_72339_c) * 0.5);
    }
    
    public double getPushOutScale(final double minScale, final OrientatedBoundingBox fakeBox, final Vector3d pushVec) {
        double scale = Double.MAX_VALUE;
        final boolean pushX = pushVec.x != 0.0;
        final boolean pushY = pushVec.y != 0.0;
        final boolean pushZ = pushVec.z != 0.0;
        if (pushX) {
            if (pushVec.x > 0.0) {
                scale = Math.min(scale, Math.abs((this.field_72336_d - fakeBox.field_72340_a) / pushVec.x));
            }
            else {
                scale = Math.min(scale, Math.abs((this.field_72340_a - fakeBox.field_72336_d) / pushVec.x));
            }
        }
        if (pushY) {
            if (pushVec.y > 0.0) {
                scale = Math.min(scale, Math.abs((this.field_72337_e - fakeBox.field_72338_b) / pushVec.y));
            }
            else {
                scale = Math.min(scale, Math.abs((this.field_72338_b - fakeBox.field_72337_e) / pushVec.y));
            }
        }
        if (pushZ) {
            if (pushVec.z > 0.0) {
                scale = Math.min(scale, Math.abs((this.field_72334_f - fakeBox.field_72339_c) / pushVec.z));
            }
            else {
                scale = Math.min(scale, Math.abs((this.field_72339_c - fakeBox.field_72334_f) / pushVec.z));
            }
        }
        if (scale <= minScale) {
            return minScale;
        }
        return scale;
    }
}
