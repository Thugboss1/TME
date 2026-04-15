// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.network;

import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketFollowingOrb implements IMessage
{
    protected double x;
    protected double y;
    protected double z;
    protected int color;
    protected int entity;
    
    public PacketFollowingOrb() {
    }
    
    public PacketFollowingOrb(final double x, final double y, final double z, final int color, final int entityID) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.color = color;
        this.entity = entityID;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.x = buf.readDouble();
        this.y = buf.readDouble();
        this.z = buf.readDouble();
        this.color = buf.readInt();
        this.entity = buf.readInt();
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeDouble(this.x);
        buf.writeDouble(this.y);
        buf.writeDouble(this.z);
        buf.writeInt(this.color);
        buf.writeInt(this.entity);
    }
    
    public double getX() {
        return this.x;
    }
    
    public double getY() {
        return this.y;
    }
    
    public double getZ() {
        return this.z;
    }
    
    public int getColor() {
        return this.color;
    }
    
    public int getEntityID() {
        return this.entity;
    }
}
