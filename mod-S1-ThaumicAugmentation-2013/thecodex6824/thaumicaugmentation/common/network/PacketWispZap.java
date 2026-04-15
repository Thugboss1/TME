// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.network;

import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketWispZap implements IMessage
{
    protected int source;
    protected int target;
    protected int color;
    
    public PacketWispZap() {
    }
    
    public PacketWispZap(final int sourceID, final int targetID, final int zapColor) {
        this.source = sourceID;
        this.target = targetID;
        this.color = zapColor;
    }
    
    public int getSourceID() {
        return this.source;
    }
    
    public int getTargetID() {
        return this.target;
    }
    
    public int getZapColor() {
        return this.color;
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.source);
        buf.writeInt(this.target);
        buf.writeInt(this.color);
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.source = buf.readInt();
        this.target = buf.readInt();
        this.color = buf.readInt();
    }
}
