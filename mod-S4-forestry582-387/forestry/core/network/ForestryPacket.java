// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.network;

import net.minecraft.network.PacketBuffer;
import io.netty.buffer.Unpooled;
import net.minecraftforge.fml.common.network.internal.FMLProxyPacket;

public abstract class ForestryPacket implements IForestryPacket
{
    @Override
    public final FMLProxyPacket getPacket() {
        final PacketBufferForestry data = new PacketBufferForestry(Unpooled.buffer());
        final IPacketId id = this.getPacketId();
        data.writeByte(id.ordinal());
        this.writeData(data);
        return new FMLProxyPacket((PacketBuffer)data, "FOR");
    }
    
    protected abstract void writeData(final PacketBufferForestry p0);
}
