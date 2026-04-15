// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.network;

import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketBaubleChange implements IMessage
{
    protected int entity;
    
    public PacketBaubleChange() {
    }
    
    public PacketBaubleChange(final int entityID) {
        this.entity = entityID;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.entity = buf.readInt();
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.entity);
    }
    
    public int getEntityID() {
        return this.entity;
    }
}
