// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import io.netty.util.concurrent.GenericFutureListener;
import io.netty.channel.ChannelFutureListener;
import net.minecraftforge.fml.common.network.FMLOutboundHandler;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleChannelHandlerWrapper;
import net.minecraft.network.INetHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import io.netty.channel.ChannelPipeline;
import com.google.common.collect.Maps;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import com.google.common.base.Throwables;
import net.minecraftforge.fml.common.FMLLog;
import org.apache.logging.log4j.Level;
import io.netty.channel.ChannelHandler;
import java.lang.reflect.Method;
import net.minecraftforge.fml.common.network.FMLEmbeddedChannel;
import net.minecraftforge.fml.relauncher.Side;
import java.util.EnumMap;

public class A
{
    private EnumMap<Side, FMLEmbeddedChannel> a;
    private y b;
    private static Class<?> c;
    private static Method d;
    
    public A(final String channelName) {
        try {
            A.c = Class.forName("io.netty.channel.DefaultChannelPipeline");
            (A.d = A.c.getDeclaredMethod("generateName", ChannelHandler.class)).setAccessible(true);
        }
        catch (final Exception e) {
            FMLLog.log(Level.FATAL, (Throwable)e, "What? Netty isn't installed, what magic is this?", new Object[0]);
            throw Throwables.propagate((Throwable)e);
        }
        this.b = new y();
        if (NetworkRegistry.INSTANCE.hasChannel(channelName, Side.CLIENT) || NetworkRegistry.INSTANCE.hasChannel(channelName, Side.SERVER)) {
            final FMLEmbeddedChannel serverChanel = NetworkRegistry.INSTANCE.getChannel(channelName, Side.SERVER);
            final FMLEmbeddedChannel clientChanel = NetworkRegistry.INSTANCE.getChannel(channelName, Side.CLIENT);
            final ChannelPipeline serverPipeline = serverChanel.pipeline();
            synchronized (serverPipeline) {
                final ChannelHandler lastHandler = serverPipeline.first();
                final String type = serverChanel.findChannelHandlerNameForType((Class)lastHandler.getClass());
                final String name = this.a(serverChanel.pipeline(), (ChannelHandler)this.b);
                serverPipeline.addAfter(type, name, (ChannelHandler)this.b);
            }
            final ChannelPipeline clientPipeline = clientChanel.pipeline();
            synchronized (clientPipeline) {
                final ChannelHandler lastHandler2 = clientPipeline.first();
                final String type2 = serverChanel.findChannelHandlerNameForType((Class)lastHandler2.getClass());
                final String name2 = this.a(clientChanel.pipeline(), (ChannelHandler)this.b);
                clientPipeline.addAfter(type2, name2, (ChannelHandler)this.b);
            }
            (this.a = Maps.newEnumMap((Class)Side.class)).put(Side.SERVER, serverChanel);
            this.a.put(Side.CLIENT, clientChanel);
        }
        else {
            this.a = NetworkRegistry.INSTANCE.newChannel(channelName, new ChannelHandler[] { (ChannelHandler)this.b });
        }
    }
    
    private String a(final ChannelPipeline pipeline, final ChannelHandler handler) {
        try {
            return (String)A.d.invoke(A.c.cast(pipeline), handler);
        }
        catch (final Exception e) {
            FMLLog.log(Level.FATAL, (Throwable)e, "It appears we somehow have a not-standard pipeline. Huh", new Object[0]);
            throw Throwables.propagate((Throwable)e);
        }
    }
    
    public <REQ extends IMessage, REPLY extends IMessage> void a(final Class<? extends IMessageHandler<REQ, REPLY>> messageHandler, final Class<REQ> requestMessageType, final Side side) {
        this.a((net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler<? super REQ, ? extends IMessage>)a((Class<? extends net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler<? super IMessage, ? extends IMessage>>)messageHandler), requestMessageType, side);
    }
    
    static <REQ extends IMessage, REPLY extends IMessage> IMessageHandler<? super REQ, ? extends REPLY> a(final Class<? extends IMessageHandler<? super REQ, ? extends REPLY>> handler) {
        try {
            return (IMessageHandler<? super REQ, ? extends REPLY>)handler.newInstance();
        }
        catch (final Exception e) {
            throw Throwables.propagate((Throwable)e);
        }
    }
    
    public <REQ extends IMessage, REPLY extends IMessage> void a(final IMessageHandler<? super REQ, ? extends REPLY> messageHandler, final Class<REQ> requestMessageType, final Side side) {
        this.b.a(requestMessageType);
        final FMLEmbeddedChannel channel = this.a.get(side);
        final String type = channel.findChannelHandlerNameForType((Class)y.class);
        if (side == Side.SERVER) {
            this.a(channel, type, (net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler<? super REQ, ? extends IMessage>)messageHandler, requestMessageType);
        }
        else {
            this.b(channel, type, (net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler<? super REQ, ? extends IMessage>)messageHandler, requestMessageType);
        }
    }
    
    private <REQ extends IMessage, REPLY extends IMessage, NH extends INetHandler> void a(final FMLEmbeddedChannel channel, final String type, final IMessageHandler<? super REQ, ? extends REPLY> messageHandler, final Class<REQ> requestType) {
        final SimpleChannelHandlerWrapper<REQ, REPLY> handler = this.a(messageHandler, Side.SERVER, requestType);
        channel.pipeline().addAfter(type, this.a(channel.pipeline(), (ChannelHandler)handler), (ChannelHandler)handler);
    }
    
    private <REQ extends IMessage, REPLY extends IMessage, NH extends INetHandler> void b(final FMLEmbeddedChannel channel, final String type, final IMessageHandler<? super REQ, ? extends REPLY> messageHandler, final Class<REQ> requestType) {
        final SimpleChannelHandlerWrapper<REQ, REPLY> handler = this.a(messageHandler, Side.CLIENT, requestType);
        channel.pipeline().addAfter(type, this.a(channel.pipeline(), (ChannelHandler)handler), (ChannelHandler)handler);
    }
    
    private <REPLY extends IMessage, REQ extends IMessage> SimpleChannelHandlerWrapper<REQ, REPLY> a(final IMessageHandler<? super REQ, ? extends REPLY> messageHandler, final Side side, final Class<REQ> requestType) {
        return (SimpleChannelHandlerWrapper<REQ, REPLY>)new SimpleChannelHandlerWrapper((IMessageHandler)messageHandler, side, (Class)requestType);
    }
    
    public void a(final IMessage message) {
        this.a.get(Side.CLIENT).attr(FMLOutboundHandler.FML_MESSAGETARGET).set((Object)FMLOutboundHandler.OutboundTarget.TOSERVER);
        this.a.get(Side.CLIENT).writeAndFlush((Object)message).addListener((GenericFutureListener)ChannelFutureListener.FIRE_EXCEPTION_ON_FAILURE);
    }
}
