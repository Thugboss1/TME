// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketRiftJarInstability implements IMessage
{
    private BlockPos pos;
    private int stab;
    
    public PacketRiftJarInstability() {
    }
    
    public PacketRiftJarInstability(final BlockPos position, final int stability) {
        this.pos = position.func_185334_h();
        this.stab = stability;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.pos = new BlockPos(buf.readInt(), buf.readInt(), buf.readInt());
        this.stab = buf.readInt();
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.pos.func_177958_n());
        buf.writeInt(this.pos.func_177956_o());
        buf.writeInt(this.pos.func_177952_p());
        buf.writeInt(this.stab);
    }
    
    public BlockPos getPosition() {
        return this.pos;
    }
    
    public int getStability() {
        return this.stab;
    }
}
