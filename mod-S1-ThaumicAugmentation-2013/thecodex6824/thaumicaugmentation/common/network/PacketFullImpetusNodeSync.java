// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.network;

import java.io.OutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import java.io.InputStream;
import net.minecraft.nbt.CompressedStreamTools;
import java.io.ByteArrayInputStream;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketFullImpetusNodeSync implements IMessage
{
    private BlockPos node;
    private NBTTagCompound tag;
    
    public PacketFullImpetusNodeSync() {
    }
    
    public PacketFullImpetusNodeSync(final BlockPos node, final NBTTagCompound toSend) {
        this.node = node.func_185334_h();
        this.tag = toSend;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.node = new BlockPos(buf.readInt(), buf.readInt(), buf.readInt());
        try {
            final byte[] buffer = new byte[buf.readInt()];
            buf.readBytes(buffer);
            final ByteArrayInputStream stream = new ByteArrayInputStream(buffer);
            this.tag = CompressedStreamTools.func_74796_a((InputStream)stream);
        }
        catch (final IOException ex) {
            ThaumicAugmentation.getLogger().warn("Unable to deserialize PacketFullImpetusNodeSync: " + ex.getMessage());
        }
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.node.func_177958_n());
        buf.writeInt(this.node.func_177956_o());
        buf.writeInt(this.node.func_177952_p());
        try {
            final ByteArrayOutputStream stream = new ByteArrayOutputStream();
            CompressedStreamTools.func_74799_a(this.tag, (OutputStream)stream);
            final byte[] data = stream.toByteArray();
            buf.writeInt(data.length);
            buf.writeBytes(data);
        }
        catch (final IOException ex) {
            ThaumicAugmentation.getLogger().warn("Unable to serialize PacketFullImpetusNodeSync: " + ex.getMessage());
        }
    }
    
    public NBTTagCompound getTag() {
        return this.tag;
    }
    
    public BlockPos getNode() {
        return this.node;
    }
}
