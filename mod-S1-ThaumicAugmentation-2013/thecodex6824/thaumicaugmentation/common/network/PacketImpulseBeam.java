// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.network;

import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketImpulseBeam implements IMessage
{
    protected int id;
    protected boolean stop;
    
    public PacketImpulseBeam() {
    }
    
    public PacketImpulseBeam(final int entityID, final boolean stopBeam) {
        this.id = entityID;
        this.stop = stopBeam;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.id = buf.readInt();
        this.stop = buf.readBoolean();
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.id);
        buf.writeBoolean(this.stop);
    }
    
    public int getEntityID() {
        return this.id;
    }
    
    public boolean shouldStopBeam() {
        return this.stop;
    }
}
