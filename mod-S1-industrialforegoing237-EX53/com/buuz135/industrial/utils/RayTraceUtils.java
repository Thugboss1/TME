// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.utils;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.Vec3i;
import java.util.Iterator;
import com.buuz135.industrial.proxy.block.DistanceRayTraceResult;
import java.util.ArrayList;
import net.minecraft.util.math.RayTraceResult;
import com.buuz135.industrial.proxy.block.Cuboid;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public class RayTraceUtils
{
    public static RayTraceResult rayTraceBoxesClosest(final Vec3d start, final Vec3d end, final BlockPos pos, final List<Cuboid> boxes) {
        final List<DistanceRayTraceResult> results = new ArrayList<DistanceRayTraceResult>();
        for (final Cuboid box : boxes) {
            final DistanceRayTraceResult hit = rayTraceBox(pos, start, end, box);
            if (hit != null) {
                results.add(hit);
            }
        }
        RayTraceResult closestHit = null;
        double curClosest = Double.MAX_VALUE;
        for (final DistanceRayTraceResult hit2 : results) {
            if (curClosest > hit2.dist) {
                closestHit = hit2;
                curClosest = hit2.dist;
            }
        }
        return closestHit;
    }
    
    public static DistanceRayTraceResult rayTraceBox(final BlockPos pos, final Vec3d start, final Vec3d end, final Cuboid box) {
        final Vec3d startRay = start.func_178788_d(new Vec3d((Vec3i)pos));
        final Vec3d endRay = end.func_178788_d(new Vec3d((Vec3i)pos));
        final RayTraceResult bbResult = box.aabb().func_72327_a(startRay, endRay);
        if (bbResult != null) {
            final Vec3d hitVec = bbResult.field_72307_f.func_178787_e(new Vec3d((Vec3i)pos));
            final EnumFacing sideHit = bbResult.field_178784_b;
            final double dist = start.func_72436_e(hitVec);
            return new DistanceRayTraceResult(hitVec, pos, sideHit, box, dist);
        }
        return null;
    }
    
    public static RayTraceResult rayTrace(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EntityPlayer player, final double distance, final List<Cuboid> boundingBoxes) {
        final Vec3d vec3d = player.func_174824_e(0.0f);
        final Vec3d vec3d2 = player.func_70676_i(0.0f);
        final Vec3d vec3d3 = vec3d.func_72441_c(vec3d2.field_72450_a * distance, vec3d2.field_72448_b * distance, vec3d2.field_72449_c * distance);
        return rayTraceBoxesClosest(vec3d, vec3d3, pos, boundingBoxes);
    }
    
    public static RayTraceResult rayTraceSimple(final World world, final EntityLivingBase living, final double blockReachDistance, final float partialTicks) {
        final Vec3d vec3d = living.func_174824_e(partialTicks);
        final Vec3d vec3d2 = living.func_70676_i(partialTicks);
        final Vec3d vec3d3 = vec3d.func_72441_c(vec3d2.field_72450_a * blockReachDistance, vec3d2.field_72448_b * blockReachDistance, vec3d2.field_72449_c * blockReachDistance);
        return world.func_147447_a(vec3d, vec3d3, false, false, true);
    }
}
