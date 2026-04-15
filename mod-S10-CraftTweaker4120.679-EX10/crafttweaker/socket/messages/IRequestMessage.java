// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.socket.messages;

import io.netty.channel.ChannelHandlerContext;

public interface IRequestMessage<T extends SocketMessage<T>>
{
    T handleReceive(final ChannelHandlerContext p0);
}
