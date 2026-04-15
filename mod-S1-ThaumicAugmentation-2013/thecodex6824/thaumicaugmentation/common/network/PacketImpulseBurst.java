// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketImpulseBurst implements IMessage
{
    protected int id;
    protected Vec3d t;
    protected int num;
    
    public PacketImpulseBurst() {
    }
    
    public PacketImpulseBurst(final int entityID, final Vec3d target, final int burstNum) {
        this.id = entityID;
        this.t = target;
        this.num = burstNum;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.id = buf.readInt();
        this.t = new Vec3d(buf.readDouble(), buf.readDouble(), buf.readDouble());
        this.num = buf.readInt();
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.id);
        buf.writeDouble(this.t.field_72450_a);
        buf.writeDouble(this.t.field_72448_b);
        buf.writeDouble(this.t.field_72449_c);
        buf.writeInt(this.num);
    }
    
    public int getEntityID() {
        return this.id;
    }
    
    public Vec3d getTarget() {
        return this.t;
    }
    
    public int getBurstNum() {
        return this.num;
    }
}
