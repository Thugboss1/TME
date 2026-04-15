// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.sync.packets;

import appeng.hooks.TickHandler;
import net.minecraft.entity.player.EntityPlayer;
import appeng.core.sync.network.INetworkInfo;
import io.netty.buffer.Unpooled;
import io.netty.buffer.ByteBuf;
import appeng.api.util.AEColor;
import appeng.core.sync.AppEngPacket;

public class PacketPaintedEntity extends AppEngPacket
{
    private final AEColor myColor;
    private final int entityId;
    private int ticks;
    
    public PacketPaintedEntity(final ByteBuf stream) {
        this.entityId = stream.readInt();
        this.myColor = AEColor.values()[stream.readByte()];
        this.ticks = stream.readInt();
    }
    
    public PacketPaintedEntity(final int myEntity, final AEColor myColor, final int ticksLeft) {
        final ByteBuf data = Unpooled.buffer();
        data.writeInt(this.getPacketID());
        data.writeInt(this.entityId = myEntity);
        final ByteBuf byteBuf = data;
        this.myColor = myColor;
        byteBuf.writeByte(myColor.ordinal());
        data.writeInt(ticksLeft);
        this.configureWrite(data);
    }
    
    @Override
    public void clientPacketData(final INetworkInfo network, final AppEngPacket packet, final EntityPlayer player) {
        final TickHandler.PlayerColor pc = new TickHandler.PlayerColor(this.entityId, this.myColor, this.ticks);
        TickHandler.INSTANCE.getPlayerColors().put(this.entityId, pc);
    }
}
