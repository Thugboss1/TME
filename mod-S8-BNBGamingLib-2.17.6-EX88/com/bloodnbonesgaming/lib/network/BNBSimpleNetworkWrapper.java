// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.lib.network;

import net.minecraft.entity.player.EntityPlayerMP;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.channel.ChannelFutureListener;
import net.minecraftforge.fml.common.network.FMLOutboundHandler;
import net.minecraft.network.Packet;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import io.netty.channel.ChannelHandler;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleIndexedCodec;
import net.minecraftforge.fml.common.network.FMLEmbeddedChannel;
import net.minecraftforge.fml.relauncher.Side;
import java.util.EnumMap;

public class BNBSimpleNetworkWrapper
{
    private final EnumMap<Side, FMLEmbeddedChannel> channels;
    private final SimpleIndexedCodec packetCodec;
    private final BNBSimpleChannelHandler channelHandler;
    
    public BNBSimpleNetworkWrapper(final String channelName, final Side side) {
        this.packetCodec = new SimpleIndexedCodec();
        this.channels = NetworkRegistry.INSTANCE.newChannel(channelName, new ChannelHandler[] { (ChannelHandler)this.packetCodec });
        this.channelHandler = new BNBSimpleChannelHandler(side);
    }
    
    public <REQ extends IMessage, REPLY extends IMessage> void registerMessage(final Class<REQ> requestMessageType, final int discriminator, final Side side) {
        this.packetCodec.addDiscriminator(discriminator, (Class)requestMessageType);
        final FMLEmbeddedChannel channel = this.channels.get(side);
        final String type = channel.findChannelHandlerNameForType((Class)SimpleIndexedCodec.class);
        channel.pipeline().addAfter(type, "BNBLib" + discriminator, (ChannelHandler)this.channelHandler);
    }
    
    public Packet getPacketFrom(final IMessage message) {
        return this.channels.get(Side.SERVER).generatePacketFrom((Object)message);
    }
    
    public void sendToAll(final IMessage message) {
        this.channels.get(Side.SERVER).attr(FMLOutboundHandler.FML_MESSAGETARGET).set((Object)FMLOutboundHandler.OutboundTarget.ALL);
        this.channels.get(Side.SERVER).writeAndFlush((Object)message).addListener((GenericFutureListener)ChannelFutureListener.FIRE_EXCEPTION_ON_FAILURE);
    }
    
    public void sendTo(final IMessage message, final EntityPlayerMP player) {
        this.channels.get(Side.SERVER).attr(FMLOutboundHandler.FML_MESSAGETARGET).set((Object)FMLOutboundHandler.OutboundTarget.PLAYER);
        this.channels.get(Side.SERVER).attr(FMLOutboundHandler.FML_MESSAGETARGETARGS).set((Object)player);
        this.channels.get(Side.SERVER).writeAndFlush((Object)message).addListener((GenericFutureListener)ChannelFutureListener.FIRE_EXCEPTION_ON_FAILURE);
    }
    
    public void sendToAllAround(final IMessage message, final NetworkRegistry.TargetPoint point) {
        this.channels.get(Side.SERVER).attr(FMLOutboundHandler.FML_MESSAGETARGET).set((Object)FMLOutboundHandler.OutboundTarget.ALLAROUNDPOINT);
        this.channels.get(Side.SERVER).attr(FMLOutboundHandler.FML_MESSAGETARGETARGS).set((Object)point);
        this.channels.get(Side.SERVER).writeAndFlush((Object)message).addListener((GenericFutureListener)ChannelFutureListener.FIRE_EXCEPTION_ON_FAILURE);
    }
    
    public void sendToDimension(final IMessage message, final int dimensionId) {
        this.channels.get(Side.SERVER).attr(FMLOutboundHandler.FML_MESSAGETARGET).set((Object)FMLOutboundHandler.OutboundTarget.DIMENSION);
        this.channels.get(Side.SERVER).attr(FMLOutboundHandler.FML_MESSAGETARGETARGS).set((Object)dimensionId);
        this.channels.get(Side.SERVER).writeAndFlush((Object)message).addListener((GenericFutureListener)ChannelFutureListener.FIRE_EXCEPTION_ON_FAILURE);
    }
    
    public void sendToServer(final IMessage message) {
        this.channels.get(Side.CLIENT).attr(FMLOutboundHandler.FML_MESSAGETARGET).set((Object)FMLOutboundHandler.OutboundTarget.TOSERVER);
        this.channels.get(Side.CLIENT).writeAndFlush((Object)message).addListener((GenericFutureListener)ChannelFutureListener.FIRE_EXCEPTION_ON_FAILURE);
    }
}
