// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.handler;

import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import biomesoplenty.api.particle.BOPParticleTypes;
import biomesoplenty.core.BiomesOPlenty;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import biomesoplenty.common.config.MiscConfigurationHandler;
import biomesoplenty.common.remote.TrailManager;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class TrailsEventHandler
{
    @SubscribeEvent(receiveCanceled = true)
    public void onEntityUpdate(final TickEvent.PlayerTickEvent event) {
        if (event.phase == TickEvent.Phase.START) {
            final Minecraft minecraft = Minecraft.func_71410_x();
            final EntityPlayer player = event.player;
            if (minecraft.field_71439_g != null && TrailManager.trailsMap.containsKey(player.func_110124_au())) {
                if (MiscConfigurationHandler.trailVisbilityMode == TrailManager.TrailVisibilityMode.OTHERS && minecraft.field_71439_g.func_110124_au() == player.func_110124_au()) {
                    return;
                }
                final String trailName = TrailManager.trailsMap.get(player.func_110124_au());
                final World world = player.field_70170_p;
                final float groundYOffset = 0.015625f;
                final BlockPos playerPos = player.func_180425_c();
                final double offsetX = 0.3 - world.field_73012_v.nextFloat() * 0.6;
                final double offsetZ = 0.3 - world.field_73012_v.nextFloat() * 0.6;
                final BlockPos groundPos = playerPos.func_177963_a(offsetX, -1.0, offsetZ);
                if (!world.func_175623_d(groundPos) && world.func_180495_p(groundPos).isSideSolid((IBlockAccess)world, groundPos, EnumFacing.UP) && (player.field_70165_t != player.field_70169_q || player.field_70161_v != player.field_70166_s)) {
                    BiomesOPlenty.proxy.spawnParticle(BOPParticleTypes.PLAYER_TRAIL, player.field_70165_t + offsetX, (int)player.field_70163_u + groundYOffset + 0.01, player.field_70161_v + offsetZ, trailName);
                }
            }
        }
    }
    
    @SubscribeEvent
    public void onPlayerLoggedIn(final PlayerEvent.PlayerLoggedInEvent event) {
        final EntityPlayer player = event.player;
        final World world = player.field_70170_p;
        if (world.field_72995_K) {}
    }
}
