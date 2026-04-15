// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.websockets;

import io.netty.channel.Channel;
import io.netty.handler.codec.http.websocketx.CloseWebSocketFrame;
import io.netty.handler.codec.http.websocketx.PongWebSocketFrame;
import io.netty.handler.codec.http.websocketx.TextWebSocketFrame;
import io.netty.handler.codec.http.websocketx.WebSocketFrame;
import io.netty.util.CharsetUtil;
import io.netty.handler.codec.http.websocketx.WebSocketHandshakeException;
import io.netty.handler.codec.http.FullHttpResponse;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker;
import io.netty.channel.SimpleChannelInboundHandler;

public class SocketClientHandler extends SimpleChannelInboundHandler<Object>
{
    private final WebSocketClientHandshaker handshaker;
    private ChannelPromise handshakeFuture;
    
    public SocketClientHandler(final WebSocketClientHandshaker handshaker) {
        this.handshaker = handshaker;
    }
    
    public ChannelFuture handshakeFuture() {
        return (ChannelFuture)this.handshakeFuture;
    }
    
    public void handlerAdded(final ChannelHandlerContext ctx) {
        this.handshakeFuture = ctx.newPromise();
    }
    
    public void channelActive(final ChannelHandlerContext ctx) {
        this.handshaker.handshake(ctx.channel());
    }
    
    public void channelInactive(final ChannelHandlerContext ctx) {
        System.out.println("WebSocket Client disconnected!");
    }
    
    public void channelRead0(final ChannelHandlerContext ctx, final Object msg) throws Exception {
        final Channel ch = ctx.channel();
        if (!this.handshaker.isHandshakeComplete()) {
            try {
                this.handshaker.finishHandshake(ch, (FullHttpResponse)msg);
                System.out.println("WebSocket Client connected!");
                this.handshakeFuture.setSuccess();
            }
            catch (final WebSocketHandshakeException e) {
                System.out.println("WebSocket Client failed to connect");
                this.handshakeFuture.setFailure((Throwable)e);
            }
            return;
        }
        if (msg instanceof FullHttpResponse) {
            final FullHttpResponse response = (FullHttpResponse)msg;
            throw new IllegalStateException("Unexpected FullHttpResponse (getStatus=" + response.status() + ", content=" + response.content().toString(CharsetUtil.UTF_8) + ')');
        }
        final WebSocketFrame frame = (WebSocketFrame)msg;
        if (frame instanceof TextWebSocketFrame) {
            final TextWebSocketFrame textFrame = (TextWebSocketFrame)frame;
            System.out.println("WebSocket Client received message: " + textFrame.text());
        }
        else if (frame instanceof PongWebSocketFrame) {
            System.out.println("WebSocket Client received pong");
        }
        else if (frame instanceof CloseWebSocketFrame) {
            System.out.println("WebSocket Client received closing");
            ch.close();
        }
    }
    
    public void exceptionCaught(final ChannelHandlerContext ctx, final Throwable cause) {
        cause.printStackTrace();
        if (!this.handshakeFuture.isDone()) {
            this.handshakeFuture.setFailure(cause);
        }
        ctx.close();
    }
}
