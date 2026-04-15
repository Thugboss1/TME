// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.raytracer;

import net.minecraft.util.math.AxisAlignedBB;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.zeitheron.hammercore.HammerCore;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.math.Vec3d;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.RayTraceResult;
import java.util.ArrayList;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import java.util.Iterator;
import java.util.List;
import com.zeitheron.hammercore.utils.math.MathHelper;
import com.zeitheron.hammercore.utils.math.vec.Cuboid6;
import com.zeitheron.hammercore.utils.math.vec.Vector3;

public class RayTracer
{
    private Vector3 vec;
    private Vector3 vec2;
    private Vector3 s_vec;
    private double s_dist;
    private int s_side;
    private IndexedCuboid6 c_cuboid;
    private static ThreadLocal<RayTracer> t_inst;
    
    public RayTracer() {
        this.vec = new Vector3();
        this.vec2 = new Vector3();
        this.s_vec = new Vector3();
    }
    
    public static RayTracer instance() {
        RayTracer inst = RayTracer.t_inst.get();
        if (inst == null) {
            RayTracer.t_inst.set(inst = new RayTracer());
        }
        return inst;
    }
    
    private void traceSide(final int side, final Vector3 start, final Vector3 end, final Cuboid6 cuboid) {
        this.vec.set(start);
        Vector3 hit = null;
        switch (side) {
            case 0: {
                hit = this.vec.XZintercept(end, cuboid.min.y);
                break;
            }
            case 1: {
                hit = this.vec.XZintercept(end, cuboid.max.y);
                break;
            }
            case 2: {
                hit = this.vec.XYintercept(end, cuboid.min.z);
                break;
            }
            case 3: {
                hit = this.vec.XYintercept(end, cuboid.max.z);
                break;
            }
            case 4: {
                hit = this.vec.YZintercept(end, cuboid.min.x);
                break;
            }
            case 5: {
                hit = this.vec.YZintercept(end, cuboid.max.x);
                break;
            }
        }
        if (hit == null) {
            return;
        }
        switch (side) {
            case 0:
            case 1: {
                if (!MathHelper.between(cuboid.min.x, hit.x, cuboid.max.x) || !MathHelper.between(cuboid.min.z, hit.z, cuboid.max.z)) {
                    return;
                }
                break;
            }
            case 2:
            case 3: {
                if (!MathHelper.between(cuboid.min.x, hit.x, cuboid.max.x) || !MathHelper.between(cuboid.min.y, hit.y, cuboid.max.y)) {
                    return;
                }
                break;
            }
            case 4:
            case 5: {
                if (!MathHelper.between(cuboid.min.y, hit.y, cuboid.max.y) || !MathHelper.between(cuboid.min.z, hit.z, cuboid.max.z)) {
                    return;
                }
                break;
            }
        }
        final double dist = this.vec2.set(hit).subtract(start).magSquared();
        if (dist < this.s_dist) {
            this.s_side = side;
            this.s_dist = dist;
            this.s_vec.set(this.vec);
        }
    }
    
    public boolean rayTraceCuboid(final Vector3 start, final Vector3 end, final Cuboid6 cuboid) {
        this.s_dist = Double.MAX_VALUE;
        this.s_side = -1;
        for (int i = 0; i < 6; ++i) {
            this.traceSide(i, start, end, cuboid);
        }
        return this.s_side >= 0;
    }
    
    public IndexedCuboid6 rayTraceCuboids(final Vector3 start, final Vector3 end, final List<IndexedCuboid6> cuboids) {
        double c_dist = Double.MAX_VALUE;
        int c_side = 0;
        Vector3 c_vec = Vector3.zero;
        IndexedCuboid6 c_hit = null;
        for (final IndexedCuboid6 cuboid : cuboids) {
            if (this.rayTraceCuboid(start, end, cuboid) && this.s_dist < c_dist) {
                c_dist = this.s_dist;
                c_side = this.s_side;
                c_vec = this.s_vec;
                c_hit = cuboid;
            }
        }
        if (c_hit != null) {
            this.s_dist = c_dist;
            this.s_side = c_side;
            this.s_vec = c_vec;
        }
        return c_hit;
    }
    
    public ExtendedRayTraceResult rayTraceCuboid(final Vector3 start, final Vector3 end, final Cuboid6 cuboid, final BlockPos pos, final Object data) {
        return (this.rayTraceCuboid(start, end, cuboid) && this.s_side != -1) ? new ExtendedRayTraceResult(this.s_vec, this.s_side, pos, data, this.s_dist) : null;
    }
    
    public ExtendedRayTraceResult rayTraceCuboid(final Vector3 start, final Vector3 end, final Cuboid6 cuboid, final Entity entity, final Object data) {
        return this.rayTraceCuboid(start, end, cuboid) ? new ExtendedRayTraceResult(entity, this.s_vec, data, this.s_dist) : null;
    }
    
    public ExtendedRayTraceResult rayTraceCuboids(final Vector3 start, final Vector3 end, final List<IndexedCuboid6> cuboids, final BlockPos pos) {
        final IndexedCuboid6 hit = this.rayTraceCuboids(start, end, cuboids);
        return (hit != null && this.s_side != -1) ? new ExtendedRayTraceResult(this.s_vec, this.s_side, pos, hit.data, this.s_dist) : null;
    }
    
    public ExtendedRayTraceResult rayTraceCuboids(final Vector3 start, final Vector3 end, final List<IndexedCuboid6> cuboids, final Entity entity) {
        final IndexedCuboid6 hit = this.rayTraceCuboids(start, end, cuboids);
        return (hit != null) ? new ExtendedRayTraceResult(entity, this.s_vec, hit.data, this.s_dist) : null;
    }
    
    public static CuboidRayTraceResult rayTraceCuboidsClosest(final Vector3 start, final Vector3 end, final BlockPos pos, final List<IndexedCuboid6> cuboids) {
        final List<CuboidRayTraceResult> results = new ArrayList<CuboidRayTraceResult>();
        for (final IndexedCuboid6 cuboid6 : cuboids) {
            final CuboidRayTraceResult hit = rayTrace(pos, start, end, cuboid6);
            if (hit != null) {
                hit.setData(cuboid6.data);
            }
            results.add(hit);
        }
        CuboidRayTraceResult closestHit = null;
        double curClosest = Double.MAX_VALUE;
        for (final CuboidRayTraceResult hit2 : results) {
            if (hit2 != null && curClosest > hit2.dist) {
                closestHit = hit2;
                curClosest = hit2.dist;
            }
        }
        return closestHit;
    }
    
    public static CuboidRayTraceResult rayTrace(final BlockPos pos, final Vector3 start, final Vector3 end, final IndexedCuboid6 cuboid) {
        final Vector3 posvec = new Vector3(pos);
        final Vector3 startRay = start.copy().subtract(posvec);
        final Vector3 endRay = end.copy().subtract(posvec);
        final RayTraceResult bbResult = cuboid.aabb().func_72327_a(startRay.vec3(), endRay.vec3());
        if (bbResult != null) {
            final Vector3 hitVec = new Vector3(bbResult.field_72307_f).add(posvec);
            final EnumFacing sideHit = bbResult.field_178784_b;
            final double dist = hitVec.copy().subtract(start).magSquared();
            return new CuboidRayTraceResult(hitVec, pos, sideHit, cuboid, dist);
        }
        return null;
    }
    
    public static RayTraceResult retraceBlock(final World world, final EntityPlayer player, final BlockPos pos) {
        final IBlockState b = world.func_180495_p(pos);
        final Vec3d headVec = getCorrectedHeadVec((EntityLivingBase)player);
        final Vec3d lookVec = player.func_70676_i(1.0f);
        final double reach = getBlockReachDistance(player);
        final Vec3d endVec = headVec.func_72441_c(lookVec.field_72450_a * reach, lookVec.field_72448_b * reach, lookVec.field_72449_c * reach);
        return b.func_185910_a(world, pos, headVec, endVec);
    }
    
    private static double getBlockReachDistance_server(final EntityPlayerMP player) {
        return player.field_71134_c.getBlockReachDistance();
    }
    
    @SideOnly(Side.CLIENT)
    private static double getBlockReachDistance_client() {
        return HammerCore.renderProxy.getBlockReachDistance_client();
    }
    
    public static RayTraceResult retraceFully(final EntityPlayer player) {
        return retraceFully(player, getBlockReachDistance(player));
    }
    
    public static RayTraceResult retrace(final EntityPlayer player) {
        return retrace(player, getBlockReachDistance(player));
    }
    
    public static RayTraceResult retrace_stopOnLiquid(final EntityPlayer player) {
        return retrace_stopOnLiquid(player, getBlockReachDistance(player));
    }
    
    public static Entity retraceEntity(final EntityPlayer player) {
        return retraceEntity((EntityLivingBase)player, getBlockReachDistance(player));
    }
    
    public static RayTraceResult retraceFully(final EntityPlayer player, final double reach) {
        final Entity entity = retraceEntity((EntityLivingBase)player, reach);
        final RayTraceResult block = retrace(player, reach);
        if (entity != null && (block == null || entity.func_70068_e((Entity)player) <= player.func_174818_b(block.func_178782_a()))) {
            return new RayTraceResult(entity);
        }
        return block;
    }
    
    public static RayTraceResult retrace(final EntityPlayer player, final double reach) {
        final Vec3d headVec = getCorrectedHeadVec((EntityLivingBase)player);
        final Vec3d lookVec = player.func_70676_i(1.0f);
        final Vec3d endVec = headVec.func_72441_c(lookVec.field_72450_a * reach, lookVec.field_72448_b * reach, lookVec.field_72449_c * reach);
        return player.field_70170_p.func_147447_a(headVec, endVec, false, true, true);
    }
    
    public static RayTraceResult retrace(final EntityPlayer player, final double reach, final boolean entities) {
        if (entities) {
            final Entity entityResult = retraceEntity((EntityLivingBase)player, reach);
            if (entityResult != null) {
                return new RayTraceResult(entityResult);
            }
        }
        final Vec3d headVec = getCorrectedHeadVec((EntityLivingBase)player);
        final Vec3d lookVec = player.func_70676_i(1.0f);
        final Vec3d endVec = headVec.func_72441_c(lookVec.field_72450_a * reach, lookVec.field_72448_b * reach, lookVec.field_72449_c * reach);
        return player.field_70170_p.func_147447_a(headVec, endVec, false, true, true);
    }
    
    public static RayTraceResult retrace_stopOnLiquid(final EntityPlayer player, final double reach) {
        final Vec3d headVec = getCorrectedHeadVec((EntityLivingBase)player);
        final Vec3d lookVec = player.func_70676_i(1.0f);
        final Vec3d endVec = headVec.func_72441_c(lookVec.field_72450_a * reach, lookVec.field_72448_b * reach, lookVec.field_72449_c * reach);
        return player.field_70170_p.func_147447_a(headVec, endVec, true, true, true);
    }
    
    public static Entity retraceEntity(final EntityLivingBase ent, final double reach) {
        final Vec3d begin = getStartVec(ent);
        final Vec3d lookVec = ent.func_70676_i(1.0f);
        final Vec3d end = begin.func_72441_c(lookVec.field_72450_a * reach, lookVec.field_72448_b * reach, lookVec.field_72449_c * reach);
        final List<Entity> tracedList = ent.field_70170_p.func_175647_a((Class)Entity.class, new AxisAlignedBB(begin.field_72450_a, begin.field_72448_b, begin.field_72449_c, end.field_72450_a, end.field_72448_b, end.field_72449_c), t -> t != ent && ent.func_70685_l(t) && t.func_70067_L() && t.func_174813_aQ().func_72327_a(begin, end) != null);
        Entity traced = null;
        for (int i = 0; i < tracedList.size(); ++i) {
            if (traced == null || ent.func_70068_e((Entity)tracedList.get(i)) < ent.func_70068_e(traced)) {
                traced = tracedList.get(i);
            }
        }
        return traced;
    }
    
    public static Vec3d getCorrectedHeadVec(final EntityLivingBase entity) {
        final Vector3 fromEntity;
        final Vector3 v = fromEntity = Vector3.fromEntity((Entity)entity);
        fromEntity.y += entity.func_70047_e();
        return v.vec3();
    }
    
    public static Vec3d getStartVec(final EntityLivingBase entity) {
        return getCorrectedHeadVec(entity);
    }
    
    public static double getBlockReachDistance(final EntityPlayer player) {
        return player.field_70170_p.field_72995_K ? getBlockReachDistance_client() : ((player instanceof EntityPlayerMP) ? getBlockReachDistance_server((EntityPlayerMP)player) : 5.0);
    }
    
    public static Vec3d getEndVec(final EntityPlayer player) {
        final Vec3d headVec = getCorrectedHeadVec((EntityLivingBase)player);
        final Vec3d lookVec = player.func_70676_i(1.0f);
        final double reach = getBlockReachDistance(player);
        return headVec.func_72441_c(lookVec.field_72450_a * reach, lookVec.field_72448_b * reach, lookVec.field_72449_c * reach);
    }
    
    static {
        RayTracer.t_inst = new ThreadLocal<RayTracer>();
    }
}
