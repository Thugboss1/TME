// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.sync.packets;

import appeng.container.AEBaseContainer;
import net.minecraft.entity.player.EntityPlayer;
import appeng.core.sync.network.INetworkInfo;
import io.netty.buffer.Unpooled;
import io.netty.buffer.ByteBuf;
import appeng.core.sync.AppEngPacket;

public class PacketSwapSlots extends AppEngPacket
{
    private final int slotA;
    private final int slotB;
    
    public PacketSwapSlots(final ByteBuf stream) {
        this.slotA = stream.readInt();
        this.slotB = stream.readInt();
    }
    
    public PacketSwapSlots(final int slotA, final int slotB) {
        final ByteBuf data = Unpooled.buffer();
        data.writeInt(this.getPacketID());
        data.writeInt(this.slotA = slotA);
        data.writeInt(this.slotB = slotB);
        this.configureWrite(data);
    }
    
    @Override
    public void serverPacketData(final INetworkInfo manager, final AppEngPacket packet, final EntityPlayer player) {
        if (player != null && player.field_71070_bA instanceof AEBaseContainer) {
            ((AEBaseContainer)player.field_71070_bA).swapSlotContents(this.slotA, this.slotB);
        }
    }
}
