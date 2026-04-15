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
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketAugmentableItemSync implements IMessage
{
    private int id;
    private int index;
    private NBTTagCompound nbt;
    
    public PacketAugmentableItemSync() {
    }
    
    public PacketAugmentableItemSync(final int entityID, final int i, final NBTTagCompound sync) {
        this.id = entityID;
        this.index = i;
        this.nbt = sync;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.id = buf.readInt();
        this.index = buf.readInt();
        try {
            final byte[] buffer = new byte[buf.readInt()];
            buf.readBytes(buffer);
            final ByteArrayInputStream stream = new ByteArrayInputStream(buffer);
            this.nbt = CompressedStreamTools.func_74796_a((InputStream)stream);
        }
        catch (final IOException ex) {
            ThaumicAugmentation.getLogger().warn("Unable to deserialize PacketAugmentableItemSync: " + ex.getMessage());
        }
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.id);
        buf.writeInt(this.index);
        try {
            final ByteArrayOutputStream stream = new ByteArrayOutputStream();
            CompressedStreamTools.func_74799_a(this.nbt, (OutputStream)stream);
            final byte[] data = stream.toByteArray();
            buf.writeInt(data.length);
            buf.writeBytes(data);
        }
        catch (final IOException ex) {
            ThaumicAugmentation.getLogger().warn("Unable to serialize PacketAugmentableItemSync: " + ex.getMessage());
        }
    }
    
    public NBTTagCompound getTagCompound() {
        return this.nbt;
    }
    
    public int getItemIndex() {
        return this.index;
    }
    
    public int getEntityID() {
        return this.id;
    }
}
