// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.network.packets;

import net.minecraft.network.PacketBuffer;
import io.netty.buffer.Unpooled;
import net.minecraftforge.fml.common.network.internal.FMLProxyPacket;
import mezz.jei.network.IPacketId;

public abstract class PacketJei
{
    private final IPacketId id;
    
    public PacketJei() {
        this.id = this.getPacketId();
    }
    
    public final FMLProxyPacket getPacket() {
        final PacketBuffer packetBuffer = new PacketBuffer(Unpooled.buffer());
        packetBuffer.writeByte(this.id.ordinal());
        this.writePacketData(packetBuffer);
        return new FMLProxyPacket(packetBuffer, "jei");
    }
    
    public abstract IPacketId getPacketId();
    
    public abstract void writePacketData(final PacketBuffer p0);
}
