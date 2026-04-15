// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.sync;

import net.minecraft.network.INetHandler;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import appeng.core.AELog;
import appeng.core.features.AEFeature;
import appeng.core.AEConfig;
import appeng.core.sync.network.NetworkHandler;
import net.minecraftforge.fml.common.network.internal.FMLProxyPacket;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayer;
import appeng.core.sync.network.INetworkInfo;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.Packet;

public abstract class AppEngPacket implements Packet
{
    private PacketBuffer p;
    private PacketCallState caller;
    
    public void serverPacketData(final INetworkInfo manager, final AppEngPacket packet, final EntityPlayer player) {
        throw new UnsupportedOperationException("This packet ( " + this.getPacketID() + " does not implement a server side handler.");
    }
    
    public final int getPacketID() {
        return AppEngPacketHandlerBase.PacketTypes.getID(this.getClass()).ordinal();
    }
    
    public void clientPacketData(final INetworkInfo network, final AppEngPacket packet, final EntityPlayer player) {
        throw new UnsupportedOperationException("This packet ( " + this.getPacketID() + " does not implement a client side handler.");
    }
    
    protected void configureWrite(final ByteBuf data) {
        data.capacity(data.readableBytes());
        this.p = new PacketBuffer(data);
    }
    
    public FMLProxyPacket getProxy() {
        if (this.p.array().length > 2097152) {
            throw new IllegalArgumentException("Sorry AE2 made a " + this.p.array().length + " byte packet by accident!");
        }
        final FMLProxyPacket pp = new FMLProxyPacket(this.p, NetworkHandler.instance().getChannel());
        if (AEConfig.instance().isFeatureEnabled(AEFeature.PACKET_LOGGING)) {
            AELog.info(this.getClass().getName() + " : " + pp.payload().readableBytes(), new Object[0]);
        }
        return pp;
    }
    
    public void func_148837_a(final PacketBuffer buf) throws IOException {
        throw new RuntimeException("Not Implemented");
    }
    
    public void func_148840_b(final PacketBuffer buf) throws IOException {
        throw new RuntimeException("Not Implemented");
    }
    
    public ByteArrayInputStream getPacketByteArray(final ByteBuf stream, final int readerIndex, final int readableBytes) {
        ByteArrayInputStream bytes;
        if (stream.hasArray()) {
            bytes = new ByteArrayInputStream(stream.array(), readerIndex, readableBytes);
        }
        else {
            final byte[] data = new byte[stream.capacity()];
            stream.getBytes(readerIndex, data, 0, readableBytes);
            bytes = new ByteArrayInputStream(data);
        }
        return bytes;
    }
    
    public ByteArrayInputStream getPacketByteArray(final ByteBuf stream) {
        return this.getPacketByteArray(stream, 0, stream.readableBytes());
    }
    
    public void setCallParam(final PacketCallState call) {
        this.caller = call;
    }
    
    public void func_148833_a(final INetHandler handler) {
        this.caller.call(this);
    }
}
