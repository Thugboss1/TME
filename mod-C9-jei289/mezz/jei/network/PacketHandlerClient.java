// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.network;

import net.minecraft.entity.player.EntityPlayer;
import java.io.IOException;
import javax.annotation.Nullable;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import mezz.jei.util.Log;
import net.minecraft.util.IThreadListener;
import net.minecraft.client.Minecraft;
import net.minecraft.network.PacketBuffer;
import net.minecraftforge.fml.common.network.FMLNetworkEvent;
import mezz.jei.network.packets.PacketCheatPermission;
import mezz.jei.network.packets.IPacketJeiHandler;
import java.util.EnumMap;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class PacketHandlerClient extends PacketHandler
{
    public final EnumMap<PacketIdClient, IPacketJeiHandler> clientHandlers;
    
    public PacketHandlerClient() {
        (this.clientHandlers = new EnumMap<PacketIdClient, IPacketJeiHandler>(PacketIdClient.class)).put(PacketIdClient.CHEAT_PERMISSION, PacketCheatPermission::readPacketData);
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void onPacket(final FMLNetworkEvent.ClientCustomPacketEvent event) {
        final PacketBuffer packetBuffer = new PacketBuffer(event.getPacket().payload());
        final Minecraft minecraft = Minecraft.func_71410_x();
        try {
            final byte packetIdOrdinal = packetBuffer.readByte();
            final PacketIdClient packetId = PacketIdClient.VALUES[packetIdOrdinal];
            final IPacketJeiHandler packetHandler = this.clientHandlers.get(packetId);
            checkThreadAndEnqueue(packetHandler, packetBuffer, (IThreadListener)minecraft);
        }
        catch (final Exception ex) {
            Log.get().error("Packet error", (Throwable)ex);
        }
    }
    
    private static void checkThreadAndEnqueue(final IPacketJeiHandler packetHandler, final PacketBuffer packetBuffer, @Nullable final IThreadListener threadListener) {
        if (threadListener != null && !threadListener.func_152345_ab()) {
            packetBuffer.retain();
            threadListener.func_152344_a(() -> {
                try {
                    final Minecraft minecraft = Minecraft.func_71410_x();
                    final EntityPlayer player = (EntityPlayer)minecraft.field_71439_g;
                    if (player != null) {
                        packetHandler.readPacketData(packetBuffer, player);
                    }
                    packetBuffer.release();
                }
                catch (final IOException e) {
                    Log.get().error("Network Error", (Throwable)e);
                }
            });
        }
    }
}
