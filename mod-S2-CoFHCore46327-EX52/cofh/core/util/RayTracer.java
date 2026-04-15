// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.util;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.player.EntityPlayer;

public class RayTracer
{
    public static RayTraceResult retrace(final EntityPlayer player) {
        return retrace(player, getBlockReachDistance(player), true);
    }
    
    public static RayTraceResult retrace(final EntityPlayer player, final double reach) {
        return retrace(player, reach, true);
    }
    
    public static RayTraceResult retrace(final EntityPlayer player, final boolean stopOnFluid) {
        return retrace(player, stopOnFluid, false, true);
    }
    
    public static RayTraceResult retrace(final EntityPlayer player, final double reach, final boolean stopOnFluid) {
        return retrace(player, reach, stopOnFluid, false, true);
    }
    
    public static RayTraceResult retrace(final EntityPlayer player, final boolean stopOnFluid, final boolean ignoreNoBoundingBox, final boolean returnUncollidable) {
        final Vec3d startVec = getStartVec(player);
        final Vec3d endVec = getEndVec(player);
        return player.field_70170_p.func_147447_a(startVec, endVec, stopOnFluid, ignoreNoBoundingBox, returnUncollidable);
    }
    
    public static RayTraceResult retrace(final EntityPlayer player, final double reach, final boolean stopOnFluid, final boolean ignoreNoBoundingBox, final boolean returnUncollidable) {
        final Vec3d startVec = getStartVec(player);
        final Vec3d endVec = getEndVec(player, reach);
        return player.field_70170_p.func_147447_a(startVec, endVec, stopOnFluid, ignoreNoBoundingBox, returnUncollidable);
    }
    
    public static RayTraceResult retraceBlock(final World world, final EntityPlayer player, final BlockPos pos) {
        final Vec3d startVec = getStartVec(player);
        final Vec3d endVec = getEndVec(player);
        return world.func_180495_p(pos).func_185910_a(world, pos, startVec, endVec);
    }
    
    public static Vec3d getStartVec(final EntityPlayer player) {
        return getCorrectedHeadVec(player);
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
    
    public static Vec3d getCorrectedHeadVec(final EntityPlayer player) {
        return new Vec3d(player.field_70165_t, player.field_70163_u + player.func_70047_e(), player.field_70161_v);
    }
    
    public static double getBlockReachDistance(final EntityPlayer player) {
        return player.field_70170_p.field_72995_K ? getBlockReachDistanceClient() : ((player instanceof EntityPlayerMP) ? getBlockReachDistanceServer((EntityPlayerMP)player) : 5.0);
    }
    
    private static double getBlockReachDistanceServer(final EntityPlayerMP player) {
        return player.field_71134_c.getBlockReachDistance();
    }
    
    @SideOnly(Side.CLIENT)
    private static double getBlockReachDistanceClient() {
        return Minecraft.func_71410_x().field_71442_b.func_78757_d();
    }
}
