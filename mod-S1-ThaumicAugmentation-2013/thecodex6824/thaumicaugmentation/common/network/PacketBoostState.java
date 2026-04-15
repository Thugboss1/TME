// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.network;

import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketBoostState implements IMessage
{
    protected int id;
    protected boolean boost;
    
    public PacketBoostState() {
    }
    
    public PacketBoostState(final int entityID, final boolean boosting) {
        this.id = entityID;
        this.boost = boosting;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.id = buf.readInt();
        this.boost = buf.readBoolean();
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.id);
        buf.writeBoolean(this.boost);
    }
    
    public int getEntityID() {
        return this.id;
    }
    
    public boolean isBoosting() {
        return this.boost;
    }
}
