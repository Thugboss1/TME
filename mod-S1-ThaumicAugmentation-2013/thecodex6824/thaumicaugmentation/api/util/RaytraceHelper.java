// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.util;

import net.minecraft.world.World;
import java.util.ArrayList;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.Entity;
import com.google.common.base.Predicates;
import net.minecraft.util.EntitySelectors;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.EntityLivingBase;

public class RaytraceHelper
{
    public static Vec3d raytracePosition(final EntityLivingBase user, double maxDistance) {
        final Vec3d eyes = user.func_174824_e(1.0f);
        final Vec3d look = user.func_70676_i(1.0f);
        final Vec3d extended = eyes.func_72441_c(look.field_72450_a * maxDistance, look.field_72448_b * maxDistance, look.field_72449_c * maxDistance);
        final RayTraceResult blockCheck = user.func_130014_f_().func_147447_a(eyes, extended, false, true, true);
        maxDistance = ((blockCheck != null) ? blockCheck.field_72307_f.func_72438_d(eyes) : maxDistance);
        final List<Entity> list = user.func_130014_f_().func_175674_a((Entity)user, user.func_174813_aQ().func_72321_a(look.field_72450_a * maxDistance, look.field_72448_b * maxDistance, look.field_72449_c * maxDistance).func_72314_b(1.0, 1.0, 1.0), Predicates.and(EntitySelectors.field_180132_d, entity -> entity != null && entity.func_70067_L()));
        double dist = maxDistance;
        Vec3d ret = (blockCheck != null) ? blockCheck.field_72307_f : extended;
        for (final Entity entity : list) {
            final AxisAlignedBB aabb = entity.func_174813_aQ().func_186662_g((double)entity.func_70111_Y());
            if (aabb.func_72318_a(eyes)) {
                ret = eyes;
                break;
            }
            final RayTraceResult res = aabb.func_72327_a(eyes, extended);
            if (res == null) {
                continue;
            }
            final double newDist = eyes.func_72438_d(res.field_72307_f);
            if (newDist >= dist) {
                continue;
            }
            ret = res.field_72307_f;
            dist = newDist;
        }
        return ret;
    }
    
    public static Vec3d raytracePosition(final EntityLivingBase user, double maxDistance, final float partialTicks) {
        final Vec3d eyes = user.func_174824_e(partialTicks);
        final Vec3d look = user.func_70676_i(partialTicks);
        final Vec3d extended = eyes.func_72441_c(look.field_72450_a * maxDistance, look.field_72448_b * maxDistance, look.field_72449_c * maxDistance);
        final RayTraceResult blockCheck = user.func_130014_f_().func_147447_a(eyes, extended, false, true, true);
        maxDistance = ((blockCheck != null) ? blockCheck.field_72307_f.func_72438_d(eyes) : maxDistance);
        final List<Entity> list = user.func_130014_f_().func_175674_a((Entity)user, user.func_174813_aQ().func_72321_a(look.field_72450_a * maxDistance, look.field_72448_b * maxDistance, look.field_72449_c * maxDistance).func_72314_b(1.0, 1.0, 1.0), Predicates.and(EntitySelectors.field_180132_d, entity -> entity != null && entity.func_70067_L()));
        double dist = maxDistance;
        Vec3d ret = (blockCheck != null) ? blockCheck.field_72307_f : extended;
        for (final Entity entity : list) {
            final AxisAlignedBB aabb = entity.func_174813_aQ().func_186662_g((double)entity.func_70111_Y());
            if (aabb.func_72318_a(eyes)) {
                ret = eyes;
                break;
            }
            final RayTraceResult res = aabb.func_72327_a(eyes, extended);
            if (res == null) {
                continue;
            }
            final double newDist = eyes.func_72438_d(res.field_72307_f);
            if (newDist >= dist) {
                continue;
            }
            ret = res.field_72307_f;
            dist = newDist;
        }
        return ret;
    }
    
    @Nullable
    public static Entity raytraceEntity(final EntityLivingBase user, final double maxDistance) {
        return raytraceEntity(user, maxDistance, e -> true);
    }
    
    @Nullable
    public static Entity raytraceEntity(final EntityLivingBase user, double maxDistance, final Predicate<Entity> acceptor) {
        final Vec3d eyes = user.func_174824_e(1.0f);
        final Vec3d look = user.func_70676_i(1.0f);
        final Vec3d extended = eyes.func_72441_c(look.field_72450_a * maxDistance, look.field_72448_b * maxDistance, look.field_72449_c * maxDistance);
        final RayTraceResult blockCheck = user.func_130014_f_().func_147447_a(eyes, extended, false, true, true);
        maxDistance = ((blockCheck != null) ? blockCheck.field_72307_f.func_72438_d(eyes) : maxDistance);
        final List<Entity> list = user.func_130014_f_().func_175674_a((Entity)user, user.func_174813_aQ().func_72321_a(look.field_72450_a * maxDistance, look.field_72448_b * maxDistance, look.field_72449_c * maxDistance).func_72314_b(1.0, 1.0, 1.0), Predicates.and(entity -> entity != null && entity.func_70067_L(), Predicates.and(EntitySelectors.field_180132_d, entity -> acceptor.test(entity))));
        double dist = maxDistance;
        Entity ret = null;
        for (final Entity entity : list) {
            final AxisAlignedBB aabb = entity.func_174813_aQ().func_186662_g((double)entity.func_70111_Y());
            if (aabb.func_72318_a(eyes)) {
                ret = entity;
                break;
            }
            final RayTraceResult res = aabb.func_72327_a(eyes, extended);
            if (res == null) {
                continue;
            }
            final double newDist = eyes.func_72438_d(res.field_72307_f);
            if (newDist >= dist) {
                continue;
            }
            ret = entity;
            dist = newDist;
        }
        return ret;
    }
    
    public static List<Entity> raytraceEntities(final EntityLivingBase user, double maxDistance) {
        final Vec3d eyes = user.func_174824_e(1.0f);
        final Vec3d look = user.func_70676_i(1.0f);
        final Vec3d extended = eyes.func_72441_c(look.field_72450_a * maxDistance, look.field_72448_b * maxDistance, look.field_72449_c * maxDistance);
        final RayTraceResult blockCheck = user.func_130014_f_().func_147447_a(eyes, extended, false, true, true);
        maxDistance = ((blockCheck != null) ? blockCheck.field_72307_f.func_72438_d(eyes) : maxDistance);
        final List<Entity> list = user.func_130014_f_().func_175674_a((Entity)user, user.func_174813_aQ().func_72321_a(look.field_72450_a * maxDistance, look.field_72448_b * maxDistance, look.field_72449_c * maxDistance).func_72314_b(1.0, 1.0, 1.0), Predicates.and(EntitySelectors.field_180132_d, entity -> entity != null && entity.func_70067_L()));
        final ArrayList<Entity> ret = new ArrayList<Entity>();
        for (final Entity entity : list) {
            final AxisAlignedBB aabb = entity.func_174813_aQ().func_186662_g((double)entity.func_70111_Y());
            if (aabb.func_72318_a(eyes) || aabb.func_72327_a(eyes, extended) != null) {
                ret.add(entity);
            }
        }
        ret.sort((e1, e2) -> Double.compare(e1.func_70068_e((Entity)user), e2.func_70068_e((Entity)user)));
        return ret;
    }
    
    public static List<Entity> raytraceEntities(final World world, final Vec3d start, final Vec3d end) {
        final List<Entity> list = world.func_175647_a((Class)Entity.class, new AxisAlignedBB(start.field_72450_a, start.field_72448_b, start.field_72449_c, end.field_72450_a, end.field_72448_b, end.field_72449_c), Predicates.and(EntitySelectors.field_180132_d, entity -> entity != null && entity.func_70067_L()));
        final ArrayList<Entity> ret = new ArrayList<Entity>();
        for (final Entity entity : list) {
            final AxisAlignedBB aabb = entity.func_174813_aQ().func_186662_g((double)entity.func_70111_Y());
            if (aabb.func_72318_a(start) || aabb.func_72327_a(start, end) != null) {
                ret.add(entity);
            }
        }
        ret.sort((e1, e2) -> Double.compare(e1.func_70092_e(start.field_72450_a, start.field_72448_b, start.field_72449_c), e2.func_70092_e(start.field_72450_a, start.field_72448_b, start.field_72449_c)));
        return ret;
    }
}
