// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.packet;

import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.client.Minecraft;
import net.minecraft.network.play.INetHandlerPlayServer;
import net.minecraft.entity.player.EntityPlayerMP;

public interface ICustomPacketHandler
{
    public interface IServerPacketHandler extends ICustomPacketHandler
    {
        void handlePacket(final PacketCustom p0, final EntityPlayerMP p1, final INetHandlerPlayServer p2);
    }
    
    public interface IClientPacketHandler extends ICustomPacketHandler
    {
        void handlePacket(final PacketCustom p0, final Minecraft p1, final INetHandlerPlayClient p2);
    }
}
