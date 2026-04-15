// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.network;

import java.io.IOException;
import javax.annotation.Nullable;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.player.EntityPlayerMP;
import mezz.jei.util.Log;
import net.minecraft.util.IThreadListener;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.NetHandlerPlayServer;
import net.minecraft.network.PacketBuffer;
import net.minecraftforge.fml.common.network.FMLNetworkEvent;
import mezz.jei.network.packets.PacketRequestCheatPermission;
import mezz.jei.network.packets.PacketSetHotbarItemStack;
import mezz.jei.network.packets.PacketGiveItemStack;
import mezz.jei.network.packets.PacketDeletePlayerItem;
import mezz.jei.network.packets.PacketRecipeTransfer;
import mezz.jei.network.packets.IPacketJeiHandler;
import java.util.EnumMap;

public class PacketHandler
{
    public static final String CHANNEL_ID = "jei";
    public final EnumMap<PacketIdServer, IPacketJeiHandler> serverHandlers;
    
    public PacketHandler() {
        (this.serverHandlers = new EnumMap<PacketIdServer, IPacketJeiHandler>(PacketIdServer.class)).put(PacketIdServer.RECIPE_TRANSFER, PacketRecipeTransfer::readPacketData);
        this.serverHandlers.put(PacketIdServer.DELETE_ITEM, PacketDeletePlayerItem::readPacketData);
        this.serverHandlers.put(PacketIdServer.GIVE_ITEM, PacketGiveItemStack::readPacketData);
        this.serverHandlers.put(PacketIdServer.SET_HOTBAR_ITEM, PacketSetHotbarItemStack::readPacketData);
        this.serverHandlers.put(PacketIdServer.CHEAT_PERMISSION_REQUEST, PacketRequestCheatPermission::readPacketData);
    }
    
    @SubscribeEvent
    public void onPacket(final FMLNetworkEvent.ServerCustomPacketEvent event) {
        final PacketBuffer packetBuffer = new PacketBuffer(event.getPacket().payload());
        final EntityPlayerMP player = ((NetHandlerPlayServer)event.getHandler()).field_147369_b;
        try {
            final byte packetIdOrdinal = packetBuffer.readByte();
            final PacketIdServer packetId = PacketIdServer.VALUES[packetIdOrdinal];
            final IPacketJeiHandler packetHandler = this.serverHandlers.get(packetId);
            checkThreadAndEnqueue(packetHandler, packetBuffer, (EntityPlayer)player, (IThreadListener)player.func_184102_h());
        }
        catch (final RuntimeException ex) {
            Log.get().error("Packet error", (Throwable)ex);
        }
    }
    
    private static void checkThreadAndEnqueue(final IPacketJeiHandler packetHandler, final PacketBuffer packetBuffer, final EntityPlayer player, @Nullable final IThreadListener threadListener) {
        if (threadListener != null && !threadListener.func_152345_ab()) {
            packetBuffer.retain();
            threadListener.func_152344_a(() -> {
                try {
                    packetHandler.readPacketData(packetBuffer, player);
                    packetBuffer.release();
                }
                catch (final IOException e) {
                    Log.get().error("Network Error", (Throwable)e);
                }
            });
        }
    }
}
