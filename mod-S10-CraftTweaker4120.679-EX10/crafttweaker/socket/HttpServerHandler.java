// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.socket;

import java.net.URISyntaxException;
import io.netty.handler.codec.http.websocketx.WebSocketServerHandshaker;
import io.netty.handler.codec.http.websocketx.WebSocketServerHandshakerFactory;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.channel.ChannelHandler;
import io.netty.handler.codec.http.HttpRequest;
import crafttweaker.CraftTweakerAPI;
import io.netty.handler.codec.http.FullHttpMessage;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;

public class HttpServerHandler extends ChannelInboundHandlerAdapter
{
    public void channelRead(final ChannelHandlerContext ctx, final Object msg) throws Exception {
        if (msg instanceof FullHttpMessage) {
            CraftTweakerAPI.logInfo("Full HTTP Message Received");
        }
        else if (msg instanceof HttpRequest) {
            final HttpRequest httpRequest = (HttpRequest)msg;
            CraftTweakerAPI.logInfo("Http Request Received");
            final HttpHeaders headers = httpRequest.headers();
            CraftTweakerAPI.logInfo("Connection : " + headers.get("Connection"));
            CraftTweakerAPI.logInfo("Upgrade : " + headers.get("Upgrade"));
            if (headers.get("Connection").equalsIgnoreCase("Upgrade") || headers.get("Upgrade").equalsIgnoreCase("WebSocket")) {
                ctx.pipeline().replace((ChannelHandler)this, "websocketHandler", (ChannelHandler)new CrTWebSocketHandler());
                CraftTweakerAPI.logInfo("CrTWebSocketHandler added to the pipeline");
                CraftTweakerAPI.logInfo("Opened Channel : " + ctx.channel());
                CraftTweakerAPI.logInfo("Handshaking....");
                this.handleHandshake(ctx, httpRequest);
                CraftTweakerAPI.logInfo("Handshake is done");
            }
        }
        else {
            CraftTweakerAPI.logWarning("Incoming request is unknown");
        }
    }
    
    protected void handleHandshake(final ChannelHandlerContext ctx, final HttpRequest req) throws URISyntaxException {
        final WebSocketServerHandshakerFactory wsFactory = new WebSocketServerHandshakerFactory(this.getWebSocketURL(req), "zslint", true);
        final WebSocketServerHandshaker handshaker = wsFactory.newHandshaker(req);
        if (handshaker == null) {
            WebSocketServerHandshakerFactory.sendUnsupportedVersionResponse(ctx.channel());
        }
        else {
            handshaker.handshake(ctx.channel(), req);
        }
    }
    
    protected String getWebSocketURL(final HttpRequest req) {
        CraftTweakerAPI.logInfo("Req URI : " + req.uri());
        final String url = "ws://" + req.headers().get("Host") + req.uri();
        CraftTweakerAPI.logInfo("Constructed URL : " + url);
        return url;
    }
}
