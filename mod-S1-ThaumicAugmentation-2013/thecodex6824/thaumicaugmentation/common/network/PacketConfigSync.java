// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.network;

import io.netty.buffer.Unpooled;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketConfigSync implements IMessage
{
    private ByteBuf buffer;
    
    public PacketConfigSync() {
        this.buffer = Unpooled.buffer();
    }
    
    public PacketConfigSync(final ByteBuf buf) {
        this.buffer = Unpooled.copiedBuffer(buf);
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeBytes(this.buffer);
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.buffer.writeBytes(buf);
    }
    
    public ByteBuf getBuffer() {
        return this.buffer;
    }
}
