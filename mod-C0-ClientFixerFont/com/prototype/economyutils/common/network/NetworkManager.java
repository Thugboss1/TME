// 
// Decompiled by Procyon v0.6.0
// 

package com.prototype.economyutils.common.network;

import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import com.prototype.economyutils.common.network.packet.PacketResponse;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.relauncher.Side;
import com.prototype.economyutils.common.network.packet.PacketRequest;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;

public abstract class NetworkManager
{
    private SimpleNetworkWrapper channel;
    
    public void initialize() {
        (this.channel = NetworkRegistry.INSTANCE.newSimpleChannel("economyutils")).registerMessage((IMessageHandler)new PacketRequest.Handler(this), (Class)PacketRequest.class, 0, Side.CLIENT);
        this.channel.registerMessage((IMessageHandler)new PacketResponse.Handler(this), (Class)PacketResponse.class, 1, Side.SERVER);
    }
    
    public SimpleNetworkWrapper getChannel() {
        return this.channel;
    }
    
    public IMessage handleRequest(final PacketRequest message, final MessageContext ctx) {
        return null;
    }
    
    public IMessage handleResponse(final PacketResponse message, final MessageContext ctx) {
        return null;
    }
}
