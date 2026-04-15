// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import net.minecraft.util.math.RayTraceResult;
import java.util.Iterator;
import java.util.function.Predicate;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.util.math.Vec3d;

public class VecDir
{
    public final Vec3d start;
    public final Vec3d direction;
    public final double distance;
    
    public VecDir(final Vec3d start, final Vec3d direction, final double distance) {
        this.start = start;
        this.distance = distance;
        this.direction = direction;
    }
    
    public VecDir(final Vec3d start, final float pitch, final float yaw, final double distance) {
        this.start = start;
        this.distance = distance;
        this.direction = Vec3d.func_189986_a(pitch, yaw);
    }
    
    public Vec3d calcEndVec() {
        return this.start.func_178787_e(this.direction.func_186678_a(this.distance));
    }
    
    public <T extends Entity> List<? extends T> getEntitiesWithinDir(final World world, final Class<? extends T> ent) {
        final Vec3d end = this.calcEndVec();
        final AxisAlignedBB aabb = new AxisAlignedBB(this.start.field_72450_a, this.start.field_72448_b, this.start.field_72449_c, end.field_72450_a, end.field_72448_b, end.field_72449_c).func_72321_a(0.5, 0.5, 0.5);
        return world.func_175647_a((Class)ent, aabb, e -> e.func_174813_aQ().func_72327_a(this.start, end) != null);
    }
    
    public <T extends Entity> List<? extends T> getEntitiesWithinDir(final World world, final Class<? extends T> ent, final Predicate<T> pred) {
        final Vec3d end = this.calcEndVec();
        final AxisAlignedBB aabb = new AxisAlignedBB(this.start.field_72450_a, this.start.field_72448_b, this.start.field_72449_c, end.field_72450_a, end.field_72448_b, end.field_72449_c).func_72321_a(0.5, 0.5, 0.5);
        return world.func_175647_a((Class)ent, aabb, e -> e.func_174813_aQ().func_72327_a(this.start, end) != null && pred.test(e));
    }
    
    public <T extends Entity> T getClosestEntityWithinDir(final World world, final Class<? extends T> ent) {
        final List<? extends T> ts = (List<? extends T>)this.getEntitiesWithinDir(world, (Class<? extends Entity>)ent);
        double min = Double.POSITIVE_INFINITY;
        double curr = 0.0;
        T last = null;
        for (final T t : ts) {
            if ((curr = t.func_70092_e(this.start.field_72450_a, this.start.field_72448_b, this.start.field_72449_c)) < min && (last = t) != null) {
                min = curr;
            }
        }
        return last;
    }
    
    public <T extends Entity> T getClosestEntityWithinDir(final World world, final Class<? extends T> ent, final Predicate<T> pred) {
        final List<? extends T> ts = this.getEntitiesWithinDir(world, ent, pred);
        double min = Double.POSITIVE_INFINITY;
        double curr = 0.0;
        T last = null;
        for (final T t : ts) {
            if ((curr = t.func_70092_e(this.start.field_72450_a, this.start.field_72448_b, this.start.field_72449_c)) < min && (last = t) != null) {
                min = curr;
            }
        }
        return last;
    }
    
    public VecDir calcFromDistanceTillEnd(final double distance) {
        final Vec3d start = this.start.func_178787_e(this.direction.func_186678_a(distance));
        final double nd = this.distance - distance;
        return new VecDir(start, this.direction, nd);
    }
    
    public VecDir calcFromProgressTillEnd(final double progress) {
        return this.calcFromDistanceTillEnd(this.distance * progress);
    }
    
    public VecDir redirect(final double from, final float pitch, final float yaw, final double distance) {
        return new VecDir(this.start.func_178787_e(this.direction.func_186678_a(from)), pitch, yaw, distance);
    }
    
    public VecDir cutTill(final Entity ent) {
        final RayTraceResult res = ent.func_174813_aQ().func_72327_a(this.start, this.calcEndVec());
        if (res != null && res.field_72307_f != null) {
            return new VecDir(this.start, this.direction, res.field_72307_f.func_72438_d(this.start));
        }
        return this;
    }
}
