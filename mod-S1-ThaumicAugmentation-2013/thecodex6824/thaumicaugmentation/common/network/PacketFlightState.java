// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.network;

import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketFlightState implements IMessage
{
    protected int id;
    protected boolean fly;
    
    public PacketFlightState() {
    }
    
    public PacketFlightState(final int entityID, final boolean flying) {
        this.id = entityID;
        this.fly = flying;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.id = buf.readInt();
        this.fly = buf.readBoolean();
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.id);
        buf.writeBoolean(this.fly);
    }
    
    public int getEntityID() {
        return this.id;
    }
    
    public boolean isFlying() {
        return this.fly;
    }
}
