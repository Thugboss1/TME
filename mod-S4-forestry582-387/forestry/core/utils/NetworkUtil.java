// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.utils;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.network.Packet;
import com.google.common.base.Preconditions;
import net.minecraft.client.Minecraft;
import forestry.core.network.IForestryPacketServer;
import forestry.Forestry;
import net.minecraftforge.common.util.FakePlayer;
import java.util.Iterator;
import net.minecraft.server.management.PlayerChunkMap;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.world.WorldServer;
import forestry.core.network.IForestryPacketClient;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;

public class NetworkUtil
{
    public static <P extends IForestryPacketClient> void sendNetworkPacket(final P packet, final BlockPos pos, final World world) {
        if (!(world instanceof WorldServer)) {
            return;
        }
        final WorldServer worldServer = (WorldServer)world;
        final PlayerChunkMap playerManager = worldServer.func_184164_w();
        final int chunkX = pos.func_177958_n() >> 4;
        final int chunkZ = pos.func_177952_p() >> 4;
        for (final Object playerObj : world.field_73010_i) {
            if (playerObj instanceof EntityPlayerMP) {
                final EntityPlayerMP player = (EntityPlayerMP)playerObj;
                if (!playerManager.func_72694_a(player, chunkX, chunkZ)) {
                    continue;
                }
                sendToPlayer(packet, (EntityPlayer)player);
            }
        }
    }
    
    public static void sendToPlayer(final IForestryPacketClient packet, final EntityPlayer entityplayer) {
        if (!(entityplayer instanceof EntityPlayerMP) || entityplayer instanceof FakePlayer) {
            return;
        }
        final EntityPlayerMP player = (EntityPlayerMP)entityplayer;
        Forestry.getPacketHandler().sendPacket(packet.getPacket(), player);
    }
    
    public static void inventoryChangeNotify(final EntityPlayer player) {
        if (player instanceof EntityPlayerMP) {
            ((EntityPlayerMP)player).func_71120_a(player.field_71069_bz);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public static void sendToServer(final IForestryPacketServer packet) {
        final NetHandlerPlayClient netHandler = Minecraft.func_71410_x().func_147114_u();
        Preconditions.checkNotNull((Object)netHandler, (Object)"Tried to send packet before netHandler (client world) exists.");
        netHandler.func_147297_a((Packet)packet.getPacket());
    }
}
