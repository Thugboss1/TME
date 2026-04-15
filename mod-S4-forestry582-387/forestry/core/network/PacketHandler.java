// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.network;

import net.minecraft.entity.player.EntityPlayer;
import java.io.IOException;
import forestry.core.utils.Log;
import com.google.common.base.Preconditions;
import net.minecraftforge.fml.common.network.internal.FMLProxyPacket;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.IThreadListener;
import net.minecraft.network.NetHandlerPlayServer;
import net.minecraftforge.fml.common.network.FMLNetworkEvent;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.FMLEventChannel;

public class PacketHandler
{
    public static final String channelId = "FOR";
    private final FMLEventChannel channel;
    
    public PacketHandler() {
        (this.channel = NetworkRegistry.INSTANCE.newEventDrivenChannel("FOR")).register((Object)this);
    }
    
    @SubscribeEvent
    public void onPacket(final FMLNetworkEvent.ServerCustomPacketEvent event) {
        final PacketBufferForestry data = new PacketBufferForestry(event.getPacket().payload());
        final EntityPlayerMP player = ((NetHandlerPlayServer)event.getHandler()).field_147369_b;
        final byte packetIdOrdinal = data.readByte();
        final PacketIdServer packetId = PacketIdServer.VALUES[packetIdOrdinal];
        final IForestryPacketHandlerServer packetHandler = packetId.getPacketHandler();
        checkThreadAndEnqueue(packetHandler, data, player, (IThreadListener)player.func_71121_q());
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void onPacket(final FMLNetworkEvent.ClientCustomPacketEvent event) {
        final PacketBufferForestry data = new PacketBufferForestry(event.getPacket().payload());
        final byte packetIdOrdinal = data.readByte();
        final PacketIdClient packetId = PacketIdClient.VALUES[packetIdOrdinal];
        final IForestryPacketHandlerClient packetHandler = packetId.getPacketHandler();
        checkThreadAndEnqueue(packetHandler, data, (IThreadListener)Minecraft.func_71410_x());
    }
    
    public void sendPacket(final FMLProxyPacket packet, final EntityPlayerMP player) {
        this.channel.sendTo(packet, player);
    }
    
    @SideOnly(Side.CLIENT)
    private static void checkThreadAndEnqueue(final IForestryPacketHandlerClient packet, final PacketBufferForestry data, final IThreadListener threadListener) {
        if (!threadListener.func_152345_ab()) {
            data.retain();
            threadListener.func_152344_a(() -> {
                try {
                    final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
                    Preconditions.checkNotNull((Object)player, (Object)"Tried to send data to client before the player exists.");
                    packet.onPacketData(data, player);
                    data.release();
                }
                catch (final IOException e) {
                    Log.error("Network Error", e);
                }
            });
        }
    }
    
    private static void checkThreadAndEnqueue(final IForestryPacketHandlerServer packet, final PacketBufferForestry data, final EntityPlayerMP player, final IThreadListener threadListener) {
        if (!threadListener.func_152345_ab()) {
            data.retain();
            threadListener.func_152344_a(() -> {
                try {
                    packet.onPacketData(data, player);
                    data.release();
                }
                catch (final IOException e) {
                    Log.error("Network Error", e);
                }
            });
        }
    }
}
