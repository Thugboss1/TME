// 
// Decompiled by Procyon v0.6.0
// 

package lain.mods.cos.network;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import net.minecraftforge.fml.common.network.FMLIndexedMessageToMessageCodec;

public class NetworkPacketCodec extends FMLIndexedMessageToMessageCodec<NetworkPacket>
{
    public void decodeInto(final ChannelHandlerContext ctx, final ByteBuf source, final NetworkPacket msg) {
        msg.readFromBuffer(source);
    }
    
    public void encodeInto(final ChannelHandlerContext ctx, final NetworkPacket msg, final ByteBuf target) throws Exception {
        msg.writeToBuffer(target);
    }
}
