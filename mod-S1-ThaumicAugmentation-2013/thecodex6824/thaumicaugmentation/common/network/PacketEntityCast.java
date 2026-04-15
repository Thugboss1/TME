// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.network;

import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketEntityCast implements IMessage
{
    private int id;
    
    public PacketEntityCast() {
    }
    
    public PacketEntityCast(final int entityID) {
        this.id = entityID;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.id = buf.readInt();
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.id);
    }
    
    public int getEntityID() {
        return this.id;
    }
}
