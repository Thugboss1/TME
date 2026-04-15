// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.waila.part;

import net.minecraft.util.math.Vec3d;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.world.World;

public final class Tracer
{
    public RayTraceResult retraceBlock(final World world, final EntityPlayerMP player, final BlockPos pos) {
        final IBlockState blockState = world.func_180495_p(pos);
        final Vec3d headVec = this.getCorrectedHeadVec((EntityPlayer)player);
        final Vec3d lookVec = player.func_70676_i(1.0f);
        final double reach = this.getBlockReachDistance_server(player);
        final Vec3d endVec = headVec.func_72441_c(lookVec.field_72450_a * reach, lookVec.field_72448_b * reach, lookVec.field_72449_c * reach);
        return blockState.func_185910_a(world, pos, headVec, endVec);
    }
    
    private Vec3d getCorrectedHeadVec(final EntityPlayer player) {
        final double x = player.field_70165_t;
        double y = player.field_70163_u;
        final double z = player.field_70161_v;
        if (player.field_70170_p.field_72995_K) {
            y += player.func_70047_e() - player.getDefaultEyeHeight();
        }
        else {
            y += player.func_70047_e();
            if (player instanceof EntityPlayerMP && player.func_70093_af()) {
                y -= 0.08;
            }
        }
        return new Vec3d(x, y, z);
    }
    
    private double getBlockReachDistance_server(final EntityPlayerMP player) {
        return player.field_71134_c.getBlockReachDistance();
    }
}
