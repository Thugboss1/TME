// 
// Decompiled by Procyon v0.6.0
// 

package com.prototype.economyutils.common.network.packet;

import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import com.prototype.economyutils.common.network.NetworkManager;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;

public final class PacketRequest extends AbstractPacket
{
    private String[] classes;
    private int timeout;
    
    public PacketRequest() {
    }
    
    public PacketRequest(final String[] classes, final int timeout) {
        this.classes = classes;
        this.timeout = timeout;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.timeout = buf.readInt();
        this.classes = new String[buf.readInt()];
        for (int i = 0; i < this.classes.length; ++i) {
            this.classes[i] = ByteBufUtils.readUTF8String(buf);
        }
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.timeout);
        buf.writeInt(this.classes.length);
        for (int i = 0; i < this.classes.length; ++i) {
            ByteBufUtils.writeUTF8String(buf, this.classes[i]);
        }
    }
    
    public String[] getClasses() {
        return this.classes;
    }
    
    public int getTimeout() {
        return this.timeout;
    }
    
    public static class Handler extends PacketHandler<PacketRequest>
    {
        public Handler() {
        }
        
        public Handler(final NetworkManager networkManager) {
            super(networkManager);
        }
        
        public IMessage onMessage(final PacketRequest message, final MessageContext ctx) {
            return this.getNetworkManager().handleRequest(message, ctx);
        }
    }
}
