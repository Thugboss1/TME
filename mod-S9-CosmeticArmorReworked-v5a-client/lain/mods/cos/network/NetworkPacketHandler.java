// 
// Decompiled by Procyon v0.6.0
// 

package lain.mods.cos.network;

import net.minecraft.network.NetHandlerPlayServer;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.relauncher.Side;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelHandler;
import io.netty.channel.SimpleChannelInboundHandler;

@ChannelHandler.Sharable
public class NetworkPacketHandler extends SimpleChannelInboundHandler<NetworkPacket>
{
    protected void channelRead0(final ChannelHandlerContext ctx, final NetworkPacket msg) throws Exception {
        if (((Side)ctx.channel().attr(NetworkRegistry.CHANNEL_SOURCE).get()).isServer()) {
            msg.handlePacketServer(((NetHandlerPlayServer)ctx.channel().attr(NetworkRegistry.NET_HANDLER).get()).field_147369_b);
        }
        else {
            msg.handlePacketClient();
        }
    }
}
