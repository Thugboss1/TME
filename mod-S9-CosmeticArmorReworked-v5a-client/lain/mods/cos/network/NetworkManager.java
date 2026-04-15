// 
// Decompiled by Procyon v0.6.0
// 

package lain.mods.cos.network;

import net.minecraftforge.fml.common.network.FMLOutboundHandler;
import net.minecraft.entity.player.EntityPlayerMP;
import java.util.Iterator;
import io.netty.channel.ChannelHandler;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.FMLEmbeddedChannel;
import net.minecraftforge.fml.relauncher.Side;
import java.util.EnumMap;

public class NetworkManager
{
    private final NetworkPacketCodec codec;
    private final NetworkPacketHandler handler;
    private EnumMap<Side, FMLEmbeddedChannel> channels;
    
    public NetworkManager(final String channelName) {
        this.codec = new NetworkPacketCodec();
        this.handler = new NetworkPacketHandler();
        this.channels = NetworkRegistry.INSTANCE.newChannel(channelName, new ChannelHandler[] { (ChannelHandler)this.codec });
        for (final FMLEmbeddedChannel channel : this.channels.values()) {
            channel.pipeline().addAfter(channel.findChannelHandlerNameForType((Class)this.codec.getClass()), "NetworkPacketHandler", (ChannelHandler)this.handler);
        }
    }
    
    public void registerPacket(final int discriminator, final Class<? extends NetworkPacket> packetClass) {
        if (discriminator < 0 || discriminator > 255) {
            throw new IllegalArgumentException("Invalid discriminator, valid range: 0-255.");
        }
        this.codec.addDiscriminator(discriminator, (Class)packetClass);
    }
    
    public void sendTo(final NetworkPacket packet, final EntityPlayerMP player) {
        if (packet != null && player != null) {
            this.channels.get(Side.SERVER).attr(FMLOutboundHandler.FML_MESSAGETARGET).set((Object)FMLOutboundHandler.OutboundTarget.PLAYER);
            this.channels.get(Side.SERVER).attr(FMLOutboundHandler.FML_MESSAGETARGETARGS).set((Object)player);
            this.channels.get(Side.SERVER).writeAndFlush((Object)packet);
        }
    }
    
    public void sendToAll(final NetworkPacket packet) {
        if (packet != null) {
            this.channels.get(Side.SERVER).attr(FMLOutboundHandler.FML_MESSAGETARGET).set((Object)FMLOutboundHandler.OutboundTarget.ALL);
            this.channels.get(Side.SERVER).writeAndFlush((Object)packet);
        }
    }
    
    public void sendToAllAround(final NetworkPacket packet, final NetworkRegistry.TargetPoint point) {
        if (packet != null && point != null) {
            this.channels.get(Side.SERVER).attr(FMLOutboundHandler.FML_MESSAGETARGET).set((Object)FMLOutboundHandler.OutboundTarget.ALLAROUNDPOINT);
            this.channels.get(Side.SERVER).attr(FMLOutboundHandler.FML_MESSAGETARGETARGS).set((Object)point);
            this.channels.get(Side.SERVER).writeAndFlush((Object)packet);
        }
    }
    
    public void sendToDimension(final NetworkPacket packet, final int dimensionId) {
        if (packet != null) {
            this.channels.get(Side.SERVER).attr(FMLOutboundHandler.FML_MESSAGETARGET).set((Object)FMLOutboundHandler.OutboundTarget.DIMENSION);
            this.channels.get(Side.SERVER).attr(FMLOutboundHandler.FML_MESSAGETARGETARGS).set((Object)dimensionId);
            this.channels.get(Side.SERVER).writeAndFlush((Object)packet);
        }
    }
    
    public void sendToServer(final NetworkPacket packet) {
        if (packet != null) {
            this.channels.get(Side.CLIENT).attr(FMLOutboundHandler.FML_MESSAGETARGET).set((Object)FMLOutboundHandler.OutboundTarget.TOSERVER);
            this.channels.get(Side.CLIENT).writeAndFlush((Object)packet);
        }
    }
}
