// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.raytracer;

import net.minecraft.entity.Entity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.RayTraceResult;
import java.util.Collection;
import java.util.Collections;
import codechicken.lib.vec.Cuboid6;
import java.util.LinkedList;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.Iterator;
import java.util.ArrayList;
import codechicken.lib.vec.Vector3;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public class RayTracer
{
    public static CuboidRayTraceResult rayTraceCuboidsClosest(final Vec3d start, final Vec3d end, final BlockPos pos, final List<IndexedCuboid6> cuboids) {
        return rayTraceCuboidsClosest(new Vector3(start), new Vector3(end), pos, cuboids);
    }
    
    public static CuboidRayTraceResult rayTraceCuboidsClosest(final Vector3 start, final Vector3 end, final BlockPos pos, final List<IndexedCuboid6> cuboids) {
        final List<CuboidRayTraceResult> results = new ArrayList<CuboidRayTraceResult>();
        for (final IndexedCuboid6 cuboid6 : cuboids) {
            final CuboidRayTraceResult hit = rayTrace(pos, start, end, cuboid6);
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
    
    public static CuboidRayTraceResult rayTraceCuboidsClosest(final Vector3 start, final Vector3 end, final BlockPos pos, final AxisAlignedBB... boxes) {
        final List<IndexedCuboid6> cuboidList = new LinkedList<IndexedCuboid6>();
        if (boxes != null) {
            for (final AxisAlignedBB box : boxes) {
                cuboidList.add(new IndexedCuboid6(0, box));
            }
        }
        return rayTraceCuboidsClosest(start, end, pos, cuboidList);
    }
    
    public static CuboidRayTraceResult rayTraceCuboidsClosest(final Vec3d start, final Vec3d end, final BlockPos pos, final AxisAlignedBB... boxes) {
        final List<IndexedCuboid6> cuboidList = new LinkedList<IndexedCuboid6>();
        if (boxes != null) {
            for (final AxisAlignedBB box : boxes) {
                cuboidList.add(new IndexedCuboid6(0, box));
            }
        }
        return rayTraceCuboidsClosest(start, end, pos, cuboidList);
    }
    
    public static CuboidRayTraceResult rayTraceCuboidsClosest(final Vector3 start, final Vector3 end, final BlockPos pos, final Cuboid6... cuboids) {
        final List<IndexedCuboid6> cuboidList = new LinkedList<IndexedCuboid6>();
        if (cuboids != null) {
            for (final Cuboid6 cuboid : cuboids) {
                cuboidList.add(new IndexedCuboid6(0, cuboid));
            }
        }
        return rayTraceCuboidsClosest(start, end, pos, cuboidList);
    }
    
    public static CuboidRayTraceResult rayTraceCuboidsClosest(final Vec3d start, final Vec3d end, final BlockPos pos, final Cuboid6... cuboids) {
        final List<IndexedCuboid6> cuboidList = new LinkedList<IndexedCuboid6>();
        if (cuboids != null) {
            for (final Cuboid6 cuboid : cuboids) {
                cuboidList.add(new IndexedCuboid6(0, cuboid));
            }
        }
        return rayTraceCuboidsClosest(start, end, pos, cuboidList);
    }
    
    public static CuboidRayTraceResult rayTraceCuboidsClosest(final Vector3 start, final Vector3 end, final BlockPos pos, final IndexedCuboid6... cuboids) {
        final List<IndexedCuboid6> cuboidList = new LinkedList<IndexedCuboid6>();
        if (cuboids != null) {
            Collections.addAll(cuboidList, cuboids);
        }
        return rayTraceCuboidsClosest(start, end, pos, cuboidList);
    }
    
    public static CuboidRayTraceResult rayTraceCuboidsClosest(final Vec3d start, final Vec3d end, final BlockPos pos, final IndexedCuboid6... cuboids) {
        final List<IndexedCuboid6> cuboidList = new LinkedList<IndexedCuboid6>();
        if (cuboids != null) {
            Collections.addAll(cuboidList, cuboids);
        }
        return rayTraceCuboidsClosest(start, end, pos, cuboidList);
    }
    
    public static CuboidRayTraceResult rayTrace(final BlockPos pos, final Vector3 start, final Vector3 end, final IndexedCuboid6 cuboid) {
        final Vector3 startRay = start.copy().subtract(pos);
        final Vector3 endRay = end.copy().subtract(pos);
        final RayTraceResult bbResult = cuboid.aabb().func_72327_a(startRay.vec3(), endRay.vec3());
        if (bbResult != null) {
            final Vector3 hitVec = new Vector3(bbResult.field_72307_f).add(pos);
            final EnumFacing sideHit = bbResult.field_178784_b;
            final double dist = hitVec.copy().subtract(start).magSquared();
            return new CuboidRayTraceResult(hitVec, pos, sideHit, cuboid, dist);
        }
        return null;
    }
    
    public static RayTraceResult retraceBlock(final World world, final EntityPlayer player, final BlockPos pos) {
        final Vec3d startVec = getStartVec(player);
        final Vec3d endVec = getEndVec(player);
        return world.func_180495_p(pos).func_185910_a(world, pos, startVec, endVec);
    }
    
    private static double getBlockReachDistance_server(final EntityPlayerMP player) {
        return player.field_71134_c.getBlockReachDistance();
    }
    
    @SideOnly(Side.CLIENT)
    private static double getBlockReachDistance_client() {
        return Minecraft.func_71410_x().field_71442_b.func_78757_d();
    }
    
    public static RayTraceResult retrace(final EntityPlayer player) {
        return retrace(player, getBlockReachDistance(player));
    }
    
    public static RayTraceResult retrace(final EntityPlayer player, final boolean stopOnFluid) {
        final Vec3d startVec = getStartVec(player);
        final Vec3d endVec = getEndVec(player);
        return player.field_70170_p.func_147447_a(startVec, endVec, stopOnFluid, false, true);
    }
    
    public static RayTraceResult retrace(final EntityPlayer player, final double reach, final boolean stopOnFluids) {
        final Vec3d startVec = getStartVec(player);
        final Vec3d endVec = getEndVec(player, reach);
        return player.field_70170_p.func_147447_a(startVec, endVec, stopOnFluids, false, true);
    }
    
    public static RayTraceResult retrace(final EntityPlayer player, final double reach) {
        return retrace(player, reach, true);
    }
    
    public static Vec3d getCorrectedHeadVec(final EntityPlayer player) {
        final Vector3 v = Vector3.fromEntity((Entity)player).add(0.0, player.func_70047_e(), 0.0);
        return v.vec3();
    }
    
    public static Vec3d getStartVec(final EntityPlayer player) {
        return getCorrectedHeadVec(player);
    }
    
    public static double getBlockReachDistance(final EntityPlayer player) {
        return player.field_70170_p.field_72995_K ? getBlockReachDistance_client() : ((player instanceof EntityPlayerMP) ? getBlockReachDistance_server((EntityPlayerMP)player) : 5.0);
    }
    
    public static Vec3d getEndVec(final EntityPlayer player) {
        final Vec3d headVec = getCorrectedHeadVec(player);
        final Vec3d lookVec = player.func_70676_i(1.0f);
        final double reach = getBlockReachDistance(player);
        return headVec.func_72441_c(lookVec.field_72450_a * reach, lookVec.field_72448_b * reach, lookVec.field_72449_c * reach);
    }
    
    public static Vec3d getEndVec(final EntityPlayer player, final double reach) {
        final Vec3d headVec = getCorrectedHeadVec(player);
        final Vec3d lookVec = player.func_70676_i(1.0f);
        return headVec.func_72441_c(lookVec.field_72450_a * reach, lookVec.field_72448_b * reach, lookVec.field_72449_c * reach);
    }
}
