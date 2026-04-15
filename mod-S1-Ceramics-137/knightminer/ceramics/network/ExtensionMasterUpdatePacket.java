// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.network;

import net.minecraft.tileentity.TileEntity;
import knightminer.ceramics.tileentity.TileBarrelExtension;
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetHandlerPlayClient;
import io.netty.buffer.ByteBuf;
import net.minecraft.util.math.BlockPos;

public class ExtensionMasterUpdatePacket extends PacketBase
{
    private BlockPos pos;
    private BlockPos master;
    
    public ExtensionMasterUpdatePacket() {
    }
    
    public ExtensionMasterUpdatePacket(final BlockPos pos, final BlockPos master) {
        this.pos = pos;
        this.master = master;
    }
    
    public void toBytes(final ByteBuf buf) {
        PacketBase.writePos(this.pos, buf);
        if (this.master != null) {
            buf.writeBoolean(true);
            PacketBase.writePos(this.master, buf);
        }
        else {
            buf.writeBoolean(false);
        }
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.pos = PacketBase.readPos(buf);
        if (buf.readBoolean()) {
            this.master = PacketBase.readPos(buf);
        }
    }
    
    @Override
    public void handleClient(final NetHandlerPlayClient handler) {
        final TileEntity te = Minecraft.func_71410_x().field_71441_e.func_175625_s(this.pos);
        if (te instanceof TileBarrelExtension) {
            ((TileBarrelExtension)te).setMaster(this.master);
        }
    }
}
