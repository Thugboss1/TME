// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.network.packet;

import java.io.OutputStream;
import java.io.ByteArrayOutputStream;
import javax.annotation.Nullable;
import java.io.InputStream;
import net.minecraft.nbt.CompressedStreamTools;
import java.io.ByteArrayInputStream;
import net.minecraft.nbt.NBTTagCompound;
import io.netty.buffer.ByteBuf;
import java.io.IOException;
import binnie.core.util.Log;

public class MessageBase
{
    private int id;
    
    public MessageBase(final int id) {
        this.id = id;
    }
    
    public MessageBase(final MessageBinnie message) {
        final ByteBuf data = message.getData();
        try {
            this.readData(data);
        }
        catch (final IOException e) {
            Log.error("Failed to read message data.", e);
        }
        data.release();
    }
    
    public MessageBinnie GetMessage() {
        return new MessageBinnie(this.id, this);
    }
    
    @Nullable
    protected NBTTagCompound readNBTTagCompound(final ByteBuf data) throws IOException {
        final short length = data.readShort();
        if (length < 0) {
            return null;
        }
        final byte[] compressed = new byte[length];
        data.readBytes(compressed);
        return CompressedStreamTools.func_74796_a((InputStream)new ByteArrayInputStream(compressed));
    }
    
    protected void writeNBTTagCompound(@Nullable final NBTTagCompound nbttagcompound, final ByteBuf data) throws IOException {
        if (nbttagcompound == null) {
            data.writeShort(-1);
        }
        else {
            final ByteArrayOutputStream o = new ByteArrayOutputStream();
            CompressedStreamTools.func_74799_a(nbttagcompound, (OutputStream)o);
            o.flush();
            final byte[] compressed = o.toByteArray();
            data.writeShort((int)(short)compressed.length);
            data.writeBytes(compressed);
        }
    }
    
    public void writeData(final ByteBuf data) throws IOException {
    }
    
    public void readData(final ByteBuf data) throws IOException {
    }
}
