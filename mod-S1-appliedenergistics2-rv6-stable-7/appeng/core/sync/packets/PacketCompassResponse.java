// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.sync.packets;

import appeng.hooks.CompassManager;
import net.minecraft.entity.player.EntityPlayer;
import appeng.core.sync.network.INetworkInfo;
import io.netty.buffer.Unpooled;
import io.netty.buffer.ByteBuf;
import appeng.hooks.CompassResult;
import appeng.core.sync.AppEngPacket;

public class PacketCompassResponse extends AppEngPacket
{
    private final long attunement;
    private final int cx;
    private final int cz;
    private final int cdy;
    private CompassResult cr;
    
    public PacketCompassResponse(final ByteBuf stream) {
        this.attunement = stream.readLong();
        this.cx = stream.readInt();
        this.cz = stream.readInt();
        this.cdy = stream.readInt();
        this.cr = new CompassResult(stream.readBoolean(), stream.readBoolean(), stream.readDouble());
    }
    
    public PacketCompassResponse(final PacketCompassRequest req, final boolean hasResult, final boolean spin, final double radians) {
        final ByteBuf data = Unpooled.buffer();
        data.writeInt(this.getPacketID());
        data.writeLong(this.attunement = req.attunement);
        data.writeInt(this.cx = req.cx);
        data.writeInt(this.cz = req.cz);
        data.writeInt(this.cdy = req.cdy);
        data.writeBoolean(hasResult);
        data.writeBoolean(spin);
        data.writeDouble(radians);
        this.configureWrite(data);
    }
    
    @Override
    public void clientPacketData(final INetworkInfo network, final AppEngPacket packet, final EntityPlayer player) {
        CompassManager.INSTANCE.postResult(this.attunement, this.cx << 4, this.cdy << 5, this.cz << 4, this.cr);
    }
}
