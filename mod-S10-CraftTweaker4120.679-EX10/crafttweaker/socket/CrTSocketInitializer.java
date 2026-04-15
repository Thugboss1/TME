// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.socket;

import io.netty.channel.Channel;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.ChannelHandler;
import io.netty.handler.codec.http.HttpServerCodec;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.ChannelInitializer;

public class CrTSocketInitializer extends ChannelInitializer<SocketChannel>
{
    protected void initChannel(final SocketChannel ch) {
        final ChannelPipeline pipeline = ch.pipeline();
        pipeline.addLast("httpServerCodec", (ChannelHandler)new HttpServerCodec());
        pipeline.addLast("httpHandler", (ChannelHandler)new HttpServerHandler());
    }
}
