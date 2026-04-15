// 
// Decompiled by Procyon v0.6.0
// 

package xyz.vsngamer.elevator.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class TeleportRequest implements IMessage
{
    private BlockPos from;
    private BlockPos to;
    
    public TeleportRequest() {
    }
    
    public TeleportRequest(final BlockPos from, final BlockPos to) {
        this.from = from;
        this.to = to;
    }
    
    public BlockPos getFrom() {
        return this.from;
    }
    
    public BlockPos getTo() {
        return this.to;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.from = new BlockPos(buf.readInt(), buf.readInt(), buf.readInt());
        this.to = new BlockPos(buf.readInt(), buf.readInt(), buf.readInt());
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.from.func_177958_n());
        buf.writeInt(this.from.func_177956_o());
        buf.writeInt(this.from.func_177952_p());
        buf.writeInt(this.to.func_177958_n());
        buf.writeInt(this.to.func_177956_o());
        buf.writeInt(this.to.func_177952_p());
    }
}
