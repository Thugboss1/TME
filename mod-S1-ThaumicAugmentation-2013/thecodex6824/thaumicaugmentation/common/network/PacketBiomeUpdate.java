// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.network;

import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketBiomeUpdate implements IMessage
{
    protected int x;
    protected int z;
    protected int biome;
    
    public PacketBiomeUpdate() {
    }
    
    public PacketBiomeUpdate(final int x, final int z, final int newBiome) {
        this.x = x;
        this.z = z;
        this.biome = newBiome;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.x = buf.readInt();
        this.z = buf.readInt();
        this.biome = buf.readInt();
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.x);
        buf.writeInt(this.z);
        buf.writeInt(this.biome);
    }
    
    public int getX() {
        return this.x;
    }
    
    public int getZ() {
        return this.z;
    }
    
    public int getBiome() {
        return this.biome;
    }
}
