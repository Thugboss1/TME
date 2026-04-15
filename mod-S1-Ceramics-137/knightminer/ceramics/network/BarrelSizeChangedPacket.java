// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.network;

import net.minecraft.tileentity.TileEntity;
import knightminer.ceramics.tileentity.TileBarrel;
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetHandlerPlayClient;
import io.netty.buffer.ByteBuf;
import net.minecraft.util.math.BlockPos;

public class BarrelSizeChangedPacket extends PacketBase
{
    private BlockPos pos;
    private int capacity;
    private int height;
    
    public BarrelSizeChangedPacket() {
    }
    
    public BarrelSizeChangedPacket(final BlockPos pos, final int capacity, final int height) {
        this.pos = pos;
        this.capacity = capacity;
        this.height = height;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.pos = PacketBase.readPos(buf);
        this.capacity = buf.readInt();
        this.height = buf.readInt();
    }
    
    public void toBytes(final ByteBuf buf) {
        PacketBase.writePos(this.pos, buf);
        buf.writeInt(this.capacity);
        buf.writeInt(this.height);
    }
    
    @Override
    public void handleClient(final NetHandlerPlayClient handler) {
        final TileEntity te = Minecraft.func_71410_x().field_71441_e.func_175625_s(this.pos);
        if (te instanceof TileBarrel) {
            ((TileBarrel)te).updateSize(this.capacity, this.height);
        }
    }
}
