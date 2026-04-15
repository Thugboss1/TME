// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.network;

import net.minecraft.tileentity.TileEntity;
import knightminer.ceramics.tileentity.TileChannel;
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetHandlerPlayClient;
import io.netty.buffer.ByteBuf;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;

public class ChannelConnectionPacket extends PacketBase
{
    private BlockPos pos;
    private EnumFacing side;
    private boolean connect;
    
    public ChannelConnectionPacket() {
    }
    
    public ChannelConnectionPacket(final BlockPos pos, final EnumFacing side, final boolean connect) {
        this.pos = pos;
        this.side = side;
        this.connect = connect;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.pos = PacketBase.readPos(buf);
        this.side = EnumFacing.func_82600_a((int)buf.readByte());
        this.connect = buf.readBoolean();
    }
    
    public void toBytes(final ByteBuf buf) {
        PacketBase.writePos(this.pos, buf);
        buf.writeByte(this.side.func_176745_a());
        buf.writeBoolean(this.connect);
    }
    
    @Override
    public void handleClient(final NetHandlerPlayClient handler) {
        final TileEntity te = Minecraft.func_71410_x().field_71441_e.func_175625_s(this.pos);
        if (te instanceof TileChannel) {
            ((TileChannel)te).updateConnection(this.side, this.connect);
        }
    }
}
