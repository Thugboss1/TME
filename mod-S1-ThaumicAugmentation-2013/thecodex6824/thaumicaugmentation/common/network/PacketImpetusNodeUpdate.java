// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.network;

import io.netty.buffer.ByteBuf;
import thecodex6824.thaumicaugmentation.api.util.DimensionalBlockPos;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketImpetusNodeUpdate implements IMessage
{
    private BlockPos node;
    private DimensionalBlockPos dest;
    private boolean output;
    private boolean remove;
    
    public PacketImpetusNodeUpdate() {
    }
    
    public PacketImpetusNodeUpdate(final BlockPos node, final DimensionalBlockPos dest, final boolean output, final boolean remove) {
        this.node = node.func_185334_h();
        this.dest = new DimensionalBlockPos(dest.getPos().func_185334_h(), dest.getDimension());
        this.output = output;
        this.remove = remove;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.node = new BlockPos(buf.readInt(), buf.readInt(), buf.readInt());
        this.dest = new DimensionalBlockPos(buf.readInt(), buf.readInt(), buf.readInt(), buf.readInt());
        this.output = buf.readBoolean();
        this.remove = buf.readBoolean();
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.node.func_177958_n());
        buf.writeInt(this.node.func_177956_o());
        buf.writeInt(this.node.func_177952_p());
        buf.writeInt(this.dest.getPos().func_177958_n());
        buf.writeInt(this.dest.getPos().func_177956_o());
        buf.writeInt(this.dest.getPos().func_177952_p());
        buf.writeInt(this.dest.getDimension());
        buf.writeBoolean(this.output);
        buf.writeBoolean(this.remove);
    }
    
    public BlockPos getNode() {
        return this.node;
    }
    
    public DimensionalBlockPos getDest() {
        return this.dest;
    }
    
    public boolean shouldRemove() {
        return this.remove;
    }
    
    public boolean isOutput() {
        return this.output;
    }
}
