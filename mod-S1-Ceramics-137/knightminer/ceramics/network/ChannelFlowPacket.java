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

public class ChannelFlowPacket extends PacketBase
{
    private BlockPos pos;
    private EnumFacing side;
    private boolean flow;
    
    public ChannelFlowPacket() {
    }
    
    public ChannelFlowPacket(final BlockPos pos, final EnumFacing side, final boolean flow) {
        this.pos = pos;
        this.side = side;
        this.flow = flow;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.pos = PacketBase.readPos(buf);
        this.side = EnumFacing.func_82600_a((int)buf.readByte());
        this.flow = buf.readBoolean();
    }
    
    public void toBytes(final ByteBuf buf) {
        PacketBase.writePos(this.pos, buf);
        buf.writeByte(this.side.func_176745_a());
        buf.writeBoolean(this.flow);
    }
    
    @Override
    public void handleClient(final NetHandlerPlayClient handler) {
        final TileEntity te = Minecraft.func_71410_x().field_71441_e.func_175625_s(this.pos);
        if (te instanceof TileChannel) {
            ((TileChannel)te).updateFlow(this.side, this.flow);
        }
    }
}
