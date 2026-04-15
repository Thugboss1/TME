// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.net;

import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleChannelHandlerWrapper;
import java.util.Map;
import net.minecraftforge.fml.relauncher.Side;
import io.netty.channel.ChannelHandler;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.FMLEmbeddedChannel;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleIndexedCodec;

public class NetworkWrapper
{
    private final SimpleIndexedCodec packetCodec;
    private final FMLEmbeddedChannel serverChannels;
    private final FMLEmbeddedChannel clientChannels;
    private int nextDiscriminator;
    
    private NetworkWrapper(final String s) {
        this.nextDiscriminator = 0;
        this.packetCodec = new SimpleIndexedCodec();
        final Map<Side, FMLEmbeddedChannel> channels = NetworkRegistry.INSTANCE.newChannel(s, new ChannelHandler[] { (ChannelHandler)this.packetCodec });
        this.serverChannels = channels.get(Side.SERVER);
        this.clientChannels = channels.get(Side.CLIENT);
    }
    
    public static NetworkWrapper newWrapper(final String id) {
        if (id.length() > 20) {
            throw new IllegalArgumentException("Network wrapper " + id + " id isn't valid, must be <= 20 characters!");
        }
        return new NetworkWrapper(id);
    }
    
    public FMLEmbeddedChannel getChannel(final Side s) {
        return s.isServer() ? this.serverChannels : this.clientChannels;
    }
    
    public void registerBlank() {
        ++this.nextDiscriminator;
    }
    
    public void register(final MessageToClient m) {
        this.registerBlank();
        final Class<? extends MessageToClient> clazz = m.getClass();
        this.packetCodec.addDiscriminator(this.nextDiscriminator, (Class)clazz);
        final FMLEmbeddedChannel channel = this.getChannel(Side.CLIENT);
        final String type = channel.findChannelHandlerNameForType((Class)SimpleIndexedCodec.class);
        channel.pipeline().addAfter(type, clazz.getName(), (ChannelHandler)new SimpleChannelHandlerWrapper((IMessageHandler)MessageToClientHandler.INSTANCE, Side.CLIENT, (Class)clazz));
    }
    
    public void register(final MessageToServer m) {
        this.registerBlank();
        final Class<? extends MessageToServer> clazz = m.getClass();
        this.packetCodec.addDiscriminator(this.nextDiscriminator, (Class)clazz);
        final FMLEmbeddedChannel channel = this.getChannel(Side.SERVER);
        final String type = channel.findChannelHandlerNameForType((Class)SimpleIndexedCodec.class);
        channel.pipeline().addAfter(type, clazz.getName(), (ChannelHandler)new SimpleChannelHandlerWrapper((IMessageHandler)MessageToServerHandler.INSTANCE, Side.SERVER, (Class)clazz));
    }
}
