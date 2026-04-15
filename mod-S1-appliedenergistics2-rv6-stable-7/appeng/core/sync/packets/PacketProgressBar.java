// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.sync.packets;

import net.minecraft.inventory.Container;
import appeng.container.AEBaseContainer;
import net.minecraft.entity.player.EntityPlayer;
import appeng.core.sync.network.INetworkInfo;
import io.netty.buffer.Unpooled;
import io.netty.buffer.ByteBuf;
import appeng.core.sync.AppEngPacket;

public class PacketProgressBar extends AppEngPacket
{
    private final short id;
    private final long value;
    
    public PacketProgressBar(final ByteBuf stream) {
        this.id = stream.readShort();
        this.value = stream.readLong();
    }
    
    public PacketProgressBar(final int shortID, final long value) {
        this.id = (short)shortID;
        this.value = value;
        final ByteBuf data = Unpooled.buffer();
        data.writeInt(this.getPacketID());
        data.writeShort(shortID);
        data.writeLong(value);
        this.configureWrite(data);
    }
    
    @Override
    public void serverPacketData(final INetworkInfo manager, final AppEngPacket packet, final EntityPlayer player) {
        final Container c = player.field_71070_bA;
        if (c instanceof AEBaseContainer) {
            ((AEBaseContainer)c).updateFullProgressBar(this.id, this.value);
        }
    }
    
    @Override
    public void clientPacketData(final INetworkInfo network, final AppEngPacket packet, final EntityPlayer player) {
        final Container c = player.field_71070_bA;
        if (c instanceof AEBaseContainer) {
            ((AEBaseContainer)c).updateFullProgressBar(this.id, this.value);
        }
    }
}
