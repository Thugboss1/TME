// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.network;

import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketElytraBoost implements IMessage
{
    protected boolean start;
    
    public PacketElytraBoost() {
    }
    
    public PacketElytraBoost(final boolean starting) {
        this.start = starting;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.start = buf.readBoolean();
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeBoolean(this.start);
    }
    
    public boolean isStarting() {
        return this.start;
    }
}
