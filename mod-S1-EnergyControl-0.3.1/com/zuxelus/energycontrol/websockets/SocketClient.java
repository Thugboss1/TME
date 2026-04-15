// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.websockets;

import io.netty.handler.codec.http.websocketx.WebSocketFrame;
import io.netty.handler.codec.http.websocketx.TextWebSocketFrame;
import io.netty.channel.ChannelPipeline;
import io.netty.handler.codec.http.websocketx.extensions.compression.WebSocketClientCompressionHandler;
import io.netty.handler.codec.http.HttpObjectAggregator;
import io.netty.handler.codec.http.HttpClientCodec;
import io.netty.channel.ChannelHandler;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.socket.nio.NioSocketChannel;
import io.netty.bootstrap.Bootstrap;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.websocketx.WebSocketClientHandshakerFactory;
import io.netty.handler.codec.http.DefaultHttpHeaders;
import io.netty.handler.codec.http.websocketx.WebSocketVersion;
import java.net.URI;
import com.zuxelus.energycontrol.EnergyControlConfig;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.Channel;
import io.netty.channel.EventLoopGroup;

public class SocketClient
{
    private static EventLoopGroup group;
    private static Channel channel;
    
    public static void connect(final String host, final int port) {
        if (SocketClient.group == null) {
            SocketClient.group = (EventLoopGroup)new NioEventLoopGroup();
        }
        try {
            final SocketClientHandler handler = new SocketClientHandler(WebSocketClientHandshakerFactory.newHandshaker(new URI(String.format("ws://%s:%s/?token=%s&id=%s", host, port, EnergyControlConfig.webSocket.wsToken, EnergyControlConfig.webSocket.wsServerID)), WebSocketVersion.V13, (String)null, true, (HttpHeaders)new DefaultHttpHeaders()));
            final Bootstrap bootstrap = (Bootstrap)((Bootstrap)((Bootstrap)new Bootstrap().group(SocketClient.group)).channel((Class)NioSocketChannel.class)).handler((ChannelHandler)new ChannelInitializer<SocketChannel>() {
                protected void initChannel(final SocketChannel ch) {
                    final ChannelPipeline p = ch.pipeline();
                    p.addLast(new ChannelHandler[] { (ChannelHandler)new HttpClientCodec(), (ChannelHandler)new HttpObjectAggregator(8192), (ChannelHandler)WebSocketClientCompressionHandler.INSTANCE, (ChannelHandler)handler });
                }
            });
            SocketClient.channel = bootstrap.connect(host, port).sync().channel();
            handler.handshakeFuture().sync();
        }
        catch (final Throwable t) {}
    }
    
    public static void sendMessage(final String message) {
        if (SocketClient.channel == null) {
            return;
        }
        final WebSocketFrame frame = (WebSocketFrame)new TextWebSocketFrame(message);
        SocketClient.channel.writeAndFlush((Object)frame);
    }
    
    public static void close() {
        if (SocketClient.group == null) {
            return;
        }
        if (!SocketClient.group.isShuttingDown()) {
            SocketClient.group.shutdownGracefully();
        }
    }
}
