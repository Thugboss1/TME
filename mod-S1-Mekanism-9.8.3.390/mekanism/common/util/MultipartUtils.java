// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.util;

import net.minecraft.util.math.RayTraceResult;
import java.util.Iterator;
import java.util.Collection;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.math.MathHelper;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.AxisAlignedBB;

public final class MultipartUtils
{
    public static AxisAlignedBB rotate(final AxisAlignedBB aabb, final EnumFacing side) {
        final Vec3d v1 = rotate(new Vec3d(aabb.field_72340_a, aabb.field_72338_b, aabb.field_72339_c), side);
        final Vec3d v2 = rotate(new Vec3d(aabb.field_72336_d, aabb.field_72337_e, aabb.field_72334_f), side);
        return new AxisAlignedBB(v1.field_72450_a, v1.field_72448_b, v1.field_72449_c, v2.field_72450_a, v2.field_72448_b, v2.field_72449_c);
    }
    
    public static Vec3d rotate(final Vec3d vec, final EnumFacing side) {
        switch (side) {
            case DOWN: {
                return new Vec3d(vec.field_72450_a, vec.field_72448_b, vec.field_72449_c);
            }
            case UP: {
                return new Vec3d(vec.field_72450_a, -vec.field_72448_b, -vec.field_72449_c);
            }
            case NORTH: {
                return new Vec3d(vec.field_72450_a, -vec.field_72449_c, vec.field_72448_b);
            }
            case SOUTH: {
                return new Vec3d(vec.field_72450_a, vec.field_72449_c, -vec.field_72448_b);
            }
            case WEST: {
                return new Vec3d(vec.field_72448_b, -vec.field_72450_a, vec.field_72449_c);
            }
            case EAST: {
                return new Vec3d(-vec.field_72448_b, vec.field_72450_a, vec.field_72449_c);
            }
            default: {
                return null;
            }
        }
    }
    
    public static Pair<Vec3d, Vec3d> getRayTraceVectors(final EntityPlayer player) {
        final float pitch = player.field_70125_A;
        final float yaw = player.field_70177_z;
        final Vec3d start = new Vec3d(player.field_70165_t, player.field_70163_u + player.func_70047_e(), player.field_70161_v);
        final float f1 = MathHelper.func_76134_b(-yaw * 0.017453292f - 3.1415927f);
        final float f2 = MathHelper.func_76126_a(-yaw * 0.017453292f - 3.1415927f);
        final float f3 = -MathHelper.func_76134_b(-pitch * 0.017453292f);
        final float f4 = MathHelper.func_76126_a(-pitch * 0.017453292f);
        final float f5 = f2 * f3;
        final float f6 = f1 * f3;
        double d3 = 5.0;
        if (player instanceof EntityPlayerMP) {
            d3 = player.func_110148_a(EntityPlayer.REACH_DISTANCE).func_111126_e();
        }
        final Vec3d end = start.func_72441_c(f5 * d3, f4 * d3, f6 * d3);
        return (Pair<Vec3d, Vec3d>)Pair.of((Object)start, (Object)end);
    }
    
    public static AdvancedRayTraceResult collisionRayTrace(final BlockPos pos, final Vec3d start, final Vec3d end, final Collection<AxisAlignedBB> boxes) {
        double minDistance = Double.POSITIVE_INFINITY;
        AdvancedRayTraceResult hit = null;
        int i = -1;
        for (final AxisAlignedBB aabb : boxes) {
            final AdvancedRayTraceResult result = (aabb == null) ? null : collisionRayTrace(pos, start, end, aabb, i, null);
            if (result != null) {
                final double d = result.squareDistanceTo(start);
                if (d < minDistance) {
                    minDistance = d;
                    hit = result;
                }
            }
            ++i;
        }
        return hit;
    }
    
    public static AdvancedRayTraceResult collisionRayTrace(final BlockPos pos, final Vec3d start, final Vec3d end, final AxisAlignedBB bounds, final int subHit, final Object hitInfo) {
        RayTraceResult result = bounds.func_186670_a(pos).func_72327_a(start, end);
        if (result == null) {
            return null;
        }
        result = new RayTraceResult(RayTraceResult.Type.BLOCK, result.field_72307_f, result.field_178784_b, pos);
        result.subHit = subHit;
        result.hitInfo = hitInfo;
        return new AdvancedRayTraceResult(result, bounds);
    }
    
    private static class AdvancedRayTraceResultBase<T extends RayTraceResult>
    {
        public final AxisAlignedBB bounds;
        public final T hit;
        
        public AdvancedRayTraceResultBase(final T mop, final AxisAlignedBB aabb) {
            this.hit = mop;
            this.bounds = aabb;
        }
        
        public boolean valid() {
            return this.hit != null && this.bounds != null;
        }
        
        public double squareDistanceTo(final Vec3d vec) {
            return this.hit.field_72307_f.func_72436_e(vec);
        }
    }
    
    public static class AdvancedRayTraceResult extends AdvancedRayTraceResultBase<RayTraceResult>
    {
        public AdvancedRayTraceResult(final RayTraceResult mop, final AxisAlignedBB bounds) {
            super(mop, bounds);
        }
    }
}
