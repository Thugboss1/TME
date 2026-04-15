// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.sync.packets;

import appeng.core.worlddata.WorldData;
import appeng.api.util.DimensionalCoord;
import appeng.core.sync.network.INetworkInfo;
import net.minecraft.entity.player.EntityPlayerMP;
import appeng.core.sync.network.NetworkHandler;
import io.netty.buffer.Unpooled;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayer;
import appeng.services.compass.ICompassCallback;
import appeng.core.sync.AppEngPacket;

public class PacketCompassRequest extends AppEngPacket implements ICompassCallback
{
    final long attunement;
    final int cx;
    final int cz;
    final int cdy;
    private EntityPlayer talkBackTo;
    
    public PacketCompassRequest(final ByteBuf stream) {
        this.attunement = stream.readLong();
        this.cx = stream.readInt();
        this.cz = stream.readInt();
        this.cdy = stream.readInt();
    }
    
    public PacketCompassRequest(final long attunement, final int cx, final int cz, final int cdy) {
        final ByteBuf data = Unpooled.buffer();
        data.writeInt(this.getPacketID());
        data.writeLong(this.attunement = attunement);
        data.writeInt(this.cx = cx);
        data.writeInt(this.cz = cz);
        data.writeInt(this.cdy = cdy);
        this.configureWrite(data);
    }
    
    @Override
    public void calculatedDirection(final boolean hasResult, final boolean spin, final double radians, final double dist) {
        NetworkHandler.instance().sendTo(new PacketCompassResponse(this, hasResult, spin, radians), (EntityPlayerMP)this.talkBackTo);
    }
    
    @Override
    public void serverPacketData(final INetworkInfo manager, final AppEngPacket packet, final EntityPlayer player) {
        this.talkBackTo = player;
        final DimensionalCoord loc = new DimensionalCoord(player.field_70170_p, this.cx << 4, this.cdy << 5, this.cz << 4);
        WorldData.instance().compassData().service().getCompassDirection(loc, 174, this);
    }
}
