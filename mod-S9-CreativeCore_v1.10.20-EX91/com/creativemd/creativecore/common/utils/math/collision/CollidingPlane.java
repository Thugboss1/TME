// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.math.collision;

import com.creativemd.creativecore.common.utils.math.box.OrientatedBoundingBox;
import com.creativemd.creativecore.common.utils.math.box.BoxFace;
import com.creativemd.creativecore.common.utils.math.BooleanUtils;
import com.creativemd.creativecore.common.utils.math.box.BoxUtils;
import javax.vecmath.Matrix4d;
import javax.vecmath.Tuple3d;
import net.minecraft.util.math.AxisAlignedBB;
import javax.annotation.Nullable;
import com.creativemd.creativecore.common.utils.math.box.BoxCorner;
import javax.vecmath.Vector3d;
import net.minecraft.util.EnumFacing;
import com.creativemd.creativecore.common.utils.math.box.CreativeAxisAlignedBB;

public class CollidingPlane
{
    public final CreativeAxisAlignedBB bb;
    public final EnumFacing facing;
    public final PlaneCache cache;
    protected final Vector3d origin;
    protected final Vector3d normal;
    public static final int accuracySteps = 10;
    
    public CollidingPlane(final CreativeAxisAlignedBB bb, final EnumFacing facing, final PlaneCache cache, final Vector3d[] corners, final BoxCorner[] planeCorners) {
        this.bb = bb;
        this.facing = facing;
        this.cache = cache;
        this.origin = corners[planeCorners[0].ordinal()];
        final Vector3d first = corners[planeCorners[1].ordinal()];
        final Vector3d second = corners[planeCorners[2].ordinal()];
        this.normal = new Vector3d((first.y - this.origin.y) * (second.z - this.origin.z) - (first.z - this.origin.z) * (second.y - this.origin.y), (first.z - this.origin.z) * (second.x - this.origin.x) - (first.x - this.origin.x) * (second.z - this.origin.z), (first.x - this.origin.x) * (second.y - this.origin.y) - (first.y - this.origin.y) * (second.x - this.origin.x));
    }
    
    public Boolean isInFront(final Vector3d vec) {
        final double scalar = (vec.x - this.origin.x) * this.normal.x + (vec.y - this.origin.y) * this.normal.y + (vec.z - this.origin.z) * this.normal.z;
        if (scalar > 0.0) {
            return true;
        }
        if (scalar < 0.0) {
            return false;
        }
        return null;
    }
    
    public Double binarySearch(@Nullable final Double value, final AxisAlignedBB toCheck, final double checkRadiusSquared, final Vector3d center, final CollisionCoordinator coordinator) {
        if (coordinator.isSimple) {
            final Double t = this.searchBetweenSimple(value, center, new Vector3d(center), new Vector3d(), 0.0, 1.0, coordinator, 0);
            if (t != null && this.intersects(toCheck, checkRadiusSquared, center, t, coordinator)) {
                return t;
            }
            return null;
        }
        else {
            if (!coordinator.hasOneRotation || coordinator.hasTranslation) {
                final Vector3d start = new Vector3d(center);
                final Vector3d temp = new Vector3d();
                final int halfRotations = coordinator.getNumberOfHalfRotations();
                final double halfRotationSize = 1.0 / halfRotations;
                for (int i = 0; i < halfRotations; ++i) {
                    final double startT = halfRotationSize * i;
                    final double endT = halfRotationSize * (i + 1);
                    if (startT != 0.0) {
                        start.set((Tuple3d)center);
                        coordinator.transformInverted(start, startT);
                    }
                    if (value != null && value <= startT) {
                        return null;
                    }
                    final Double t2 = this.searchBetweenSimple(value, center, start, temp, startT, endT, coordinator, 0);
                    if (t2 != null && this.intersects(toCheck, checkRadiusSquared, center, t2, coordinator)) {
                        return t2;
                    }
                }
                return null;
            }
            final int halfRotations2 = coordinator.getNumberOfHalfRotations();
            final double halfRotationSize2 = 1.0 / halfRotations2;
            final Vector3d temp2 = new Vector3d();
            final Vector3d start2 = new Vector3d(center);
            Double t3 = this.searchBetweenSimple(value, center, start2, temp2, 0.0, halfRotationSize2, coordinator, 0);
            if (t3 != null && this.intersects(toCheck, checkRadiusSquared, center, t3, coordinator)) {
                return t3;
            }
            start2.set((Tuple3d)center);
            coordinator.transformInverted(start2, halfRotationSize2);
            t3 = this.searchBetweenSimple(value, center, new Vector3d(center), temp2, halfRotationSize2, halfRotationSize2 * 2.0, coordinator, 0);
            if (t3 != null && this.intersects(toCheck, checkRadiusSquared, center, t3, coordinator)) {
                return t3;
            }
            return null;
        }
    }
    
    protected Double searchBetweenSimple(@Nullable final Double value, final Vector3d center, final Vector3d start, final Vector3d temp, final double startT, final double endT, final CollisionCoordinator coordinator, int steps) {
        if (value != null && value < startT) {
            return null;
        }
        final Boolean beforeFront = this.isInFront(start);
        if (beforeFront == null) {
            return startT;
        }
        temp.set((Tuple3d)center);
        coordinator.transformInverted(temp, endT);
        final Boolean afterFront = this.isInFront(temp);
        if (afterFront == null) {
            return (value != null) ? Math.min(value, endT) : endT;
        }
        if (beforeFront == afterFront) {
            return null;
        }
        if (steps >= 10) {
            return startT;
        }
        ++steps;
        final double halfT = (startT + endT) / 2.0;
        temp.set((Tuple3d)center);
        coordinator.transformInverted(temp, halfT);
        final Boolean halfFront = this.isInFront(temp);
        if (halfFront == null) {
            return (value != null) ? Math.min(value, halfT) : halfT;
        }
        if (beforeFront != halfFront) {
            return this.searchBetweenSimple(value, center, start, temp, startT, halfT, coordinator, steps);
        }
        return this.searchBetweenSimple(value, center, temp, start, halfT, endT, coordinator, steps);
    }
    
    public boolean intersects(final AxisAlignedBB toCheck, final double checkRadiusSquared, final Vector3d center, final double t, final CollisionCoordinator coordinator) {
        final Vector3d cachedCenter = new Vector3d(this.cache.center);
        coordinator.origin.transformPointToWorld(cachedCenter);
        coordinator.transform(cachedCenter, t);
        cachedCenter.sub((Tuple3d)center);
        if (cachedCenter.lengthSquared() >= checkRadiusSquared + this.cache.radiusSquared) {
            return false;
        }
        final Matrix4d matrix = coordinator.getInverted(t);
        double minX = Double.MAX_VALUE;
        double minY = Double.MAX_VALUE;
        double minZ = Double.MAX_VALUE;
        double maxX = -1.7976931348623157E308;
        double maxY = -1.7976931348623157E308;
        double maxZ = -1.7976931348623157E308;
        for (int i = 0; i < BoxCorner.values().length; ++i) {
            final Vector3d corner = BoxCorner.values()[i].getVector(toCheck);
            coordinator.transform(matrix, corner);
            coordinator.origin.transformPointToFakeWorld(corner);
            if (this.bb.contains(corner)) {
                return true;
            }
            minX = Math.min(minX, corner.x);
            minY = Math.min(minY, corner.y);
            minZ = Math.min(minZ, corner.z);
            maxX = Math.max(maxX, corner.x);
            maxY = Math.max(maxY, corner.y);
            maxZ = Math.max(maxZ, corner.z);
        }
        return this.bb.field_72340_a < maxX && this.bb.field_72336_d > minX && this.bb.field_72338_b < maxY && this.bb.field_72337_e > minY && this.bb.field_72339_c < maxZ && this.bb.field_72334_f > minZ;
    }
    
    public static CollidingPlane[] getPlanes(final CreativeAxisAlignedBB box, final PlaneCache cache, final CollisionCoordinator coordinator) {
        final Vector3d[] corners = BoxUtils.getRotatedCorners(box, coordinator.origin);
        boolean east = coordinator.offX > 0.0;
        boolean west = coordinator.offY < 0.0;
        boolean up = coordinator.offY > 0.0;
        boolean down = coordinator.offY < 0.0;
        boolean south = coordinator.offZ > 0.0;
        boolean north = coordinator.offZ < 0.0;
        if (coordinator.hasRotY || coordinator.hasRotZ) {
            west = (east = true);
        }
        if (coordinator.hasRotX || coordinator.hasRotZ) {
            down = (up = true);
        }
        if (coordinator.hasRotX || coordinator.hasRotY) {
            north = (south = true);
        }
        final CollidingPlane[] planes = new CollidingPlane[BooleanUtils.countTrue(east, west, up, down, south, north)];
        int index = 0;
        if (east) {
            planes[index] = new CollidingPlane(box, EnumFacing.EAST, cache, corners, BoxFace.get(EnumFacing.EAST).corners);
            ++index;
        }
        if (west) {
            planes[index] = new CollidingPlane(box, EnumFacing.WEST, cache, corners, BoxFace.get(EnumFacing.WEST).corners);
            ++index;
        }
        if (up) {
            planes[index] = new CollidingPlane(box, EnumFacing.UP, cache, corners, BoxFace.get(EnumFacing.UP).corners);
            ++index;
        }
        if (down) {
            planes[index] = new CollidingPlane(box, EnumFacing.DOWN, cache, corners, BoxFace.get(EnumFacing.DOWN).corners);
            ++index;
        }
        if (south) {
            planes[index] = new CollidingPlane(box, EnumFacing.SOUTH, cache, corners, BoxFace.get(EnumFacing.SOUTH).corners);
            ++index;
        }
        if (north) {
            planes[index] = new CollidingPlane(box, EnumFacing.NORTH, cache, corners, BoxFace.get(EnumFacing.NORTH).corners);
            ++index;
        }
        return planes;
    }
    
    public static EnumFacing getDirection(final CollisionCoordinator coordinator, final OrientatedBoundingBox box, final Vector3d center) {
        final double x = (center.x - box.cache.center.x) / (box.field_72336_d - box.field_72340_a);
        final double y = (center.y - box.cache.center.y) / (box.field_72337_e - box.field_72338_b);
        final double z = (center.z - box.cache.center.z) / (box.field_72334_f - box.field_72339_c);
        final boolean xy = Math.abs(x) > Math.abs(y);
        final boolean xz = Math.abs(x) > Math.abs(z);
        final boolean yz = Math.abs(y) > Math.abs(z);
        if (xy && xz) {
            return (x > 0.0) ? EnumFacing.EAST : EnumFacing.WEST;
        }
        if (!xz && !yz) {
            return (z > 0.0) ? EnumFacing.SOUTH : EnumFacing.NORTH;
        }
        return (y > 0.0) ? EnumFacing.UP : EnumFacing.DOWN;
    }
    
    public static class PlaneCache
    {
        public CollidingPlane[] planes;
        public final Vector3d center;
        public final double radiusSquared;
        
        public PlaneCache(final AxisAlignedBB box) {
            this.radiusSquared = (box.field_72340_a * box.field_72336_d + box.field_72338_b * box.field_72337_e + box.field_72339_c * box.field_72334_f) * 0.5;
            this.center = new Vector3d(box.field_72340_a + (box.field_72336_d - box.field_72340_a) * 0.5, box.field_72338_b + (box.field_72337_e - box.field_72338_b) * 0.5, box.field_72339_c + (box.field_72334_f - box.field_72339_c) * 0.5);
        }
        
        public boolean isCached() {
            return this.planes != null;
        }
        
        public void reset() {
            this.planes = null;
        }
    }
    
    public static class PushCache
    {
        public EnumFacing facing;
        public OrientatedBoundingBox pushBox;
        public AxisAlignedBB entityBox;
        public OrientatedBoundingBox entityBoxOrientated;
    }
}
