// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client;

import noppes.npcs.util.CustomNPCsScheduler;
import java.io.IOException;
import net.minecraftforge.fml.common.network.internal.FMLProxyPacket;
import noppes.npcs.CustomNpcs;
import noppes.npcs.LogWriter;
import io.netty.buffer.ByteBuf;
import noppes.npcs.Server;
import net.minecraft.network.PacketBuffer;
import io.netty.buffer.Unpooled;
import noppes.npcs.constants.EnumPacketServer;

public class Client
{
    public static void sendData(final EnumPacketServer type, final Object... obs) {
        CustomNPCsScheduler.runTack(() -> {
            final PacketBuffer buffer = new PacketBuffer(Unpooled.buffer());
            try {
                if (!(!Server.fillBuffer((ByteBuf)buffer, type, obs))) {
                    LogWriter.debug("Send: " + type);
                    CustomNpcs.Channel.sendToServer(new FMLProxyPacket(buffer, "CustomNPCs"));
                }
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
        });
    }
}
