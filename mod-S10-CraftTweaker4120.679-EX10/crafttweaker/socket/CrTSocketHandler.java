// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.socket;

import io.netty.channel.Channel;
import io.netty.handler.logging.LoggingHandler;
import io.netty.handler.logging.LogLevel;
import io.netty.channel.ChannelOption;
import io.netty.channel.ChannelHandler;
import io.netty.channel.socket.nio.NioServerSocketChannel;
import io.netty.channel.EventLoopGroup;
import io.netty.bootstrap.ServerBootstrap;
import crafttweaker.CraftTweakerAPI;
import io.netty.channel.nio.NioEventLoopGroup;

public class CrTSocketHandler
{
    public static final int PORT = 24532;
    public static CrTSocketHandler INSTANCE;
    private NioEventLoopGroup bossGroup;
    private NioEventLoopGroup workerGroup;
    
    public CrTSocketHandler() {
        new Thread(this::handleServerSocket).start();
    }
    
    public static void enableSocket() {
        if (CrTSocketHandler.INSTANCE == null) {
            CrTSocketHandler.INSTANCE = new CrTSocketHandler();
            CraftTweakerAPI.logInfo("Started ZsLint Socket lint on Port 24532");
        }
    }
    
    private void handleServerSocket() {
        try {
            this.bossGroup = new NioEventLoopGroup(1);
            this.workerGroup = new NioEventLoopGroup();
            final ServerBootstrap b = new ServerBootstrap();
            ((ServerBootstrap)((ServerBootstrap)((ServerBootstrap)b.group((EventLoopGroup)this.bossGroup, (EventLoopGroup)this.workerGroup).channel((Class)NioServerSocketChannel.class)).childHandler((ChannelHandler)new CrTSocketInitializer()).option(ChannelOption.SO_BACKLOG, (Object)512)).handler((ChannelHandler)new LoggingHandler(LogLevel.INFO))).childOption(ChannelOption.SO_KEEPALIVE, (Object)true);
            final Channel ch = b.bind(24532).sync().channel();
            ch.closeFuture().sync();
        }
        catch (final InterruptedException e) {
            CraftTweakerAPI.logError("Error while in Socket Thread", e);
        }
        finally {
            this.bossGroup.shutdownGracefully();
            this.workerGroup.shutdownGracefully();
        }
    }
    
    static {
        CrTSocketHandler.INSTANCE = null;
    }
}
