// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.core.network;

import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;

public class NetworkWrapper
{
    public final SimpleNetworkWrapper network;
    protected final AbstactPacketHandler handler;
    private int id;
    
    public NetworkWrapper(final String channelName) {
        this.id = 0;
        this.network = NetworkRegistry.INSTANCE.newSimpleChannel(channelName);
        this.handler = new AbstactPacketHandler();
    }
    
    public void registerPacket(final Class<? extends AbstractPacket> packetClazz) {
        this.registerPacketClient(packetClazz);
        this.registerPacketServer(packetClazz);
    }
    
    public void registerPacketClient(final Class<? extends AbstractPacket> packetClazz) {
        this.registerPacketImpl(packetClazz, Side.CLIENT);
    }
    
    public void registerPacketServer(final Class<? extends AbstractPacket> packetClazz) {
        this.registerPacketImpl(packetClazz, Side.SERVER);
    }
    
    private void registerPacketImpl(final Class<? extends AbstractPacket> packetClazz, final Side side) {
        this.network.registerMessage((IMessageHandler)this.handler, (Class)packetClazz, this.id++, side);
    }
    
    public static class AbstactPacketHandler implements IMessageHandler<AbstractPacket, IMessage>
    {
        public IMessage onMessage(final AbstractPacket packet, final MessageContext ctx) {
            if (ctx.side == Side.SERVER) {
                return packet.handleServer(ctx.getServerHandler());
            }
            return packet.handleClient(ctx.getClientHandler());
        }
    }
}
