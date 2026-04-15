// 
// Decompiled by Procyon v0.6.0
// 

package com.prototype.economyutils.common.network.packet;

import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import com.prototype.economyutils.common.network.NetworkManager;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;

public final class PacketResponse extends AbstractPacket
{
    private String clazz;
    
    public PacketResponse() {
        this.clazz = null;
    }
    
    public PacketResponse(final String clazz) {
        this.clazz = clazz;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.clazz = ByteBufUtils.readUTF8String(buf);
    }
    
    public void toBytes(final ByteBuf buf) {
        ByteBufUtils.writeUTF8String(buf, this.clazz);
    }
    
    public String getClazz() {
        return this.clazz;
    }
    
    public static class Handler extends PacketHandler<PacketResponse>
    {
        public Handler() {
        }
        
        public Handler(final NetworkManager networkManager) {
            super(networkManager);
        }
        
        public IMessage onMessage(final PacketResponse message, final MessageContext ctx) {
            return this.getNetworkManager().handleResponse(message, ctx);
        }
    }
}
