// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketFractureLocatorUpdate implements IMessage
{
    private boolean somethingFound;
    private int x;
    private int y;
    private int z;
    
    public PacketFractureLocatorUpdate() {
    }
    
    public PacketFractureLocatorUpdate(final BlockPos pos) {
        this(pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
    }
    
    public PacketFractureLocatorUpdate(final int x, final int y, final int z) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.somethingFound = true;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.somethingFound = buf.readBoolean();
        if (this.somethingFound) {
            this.x = buf.readInt();
            this.y = buf.readInt();
            this.z = buf.readInt();
        }
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeBoolean(this.somethingFound);
        if (this.somethingFound) {
            buf.writeInt(this.x);
            buf.writeInt(this.y);
            buf.writeInt(this.z);
        }
    }
    
    public boolean wasFractureFound() {
        return this.somethingFound;
    }
    
    public int getX() {
        return this.x;
    }
    
    public int getY() {
        return this.y;
    }
    
    public int getZ() {
        return this.z;
    }
}
