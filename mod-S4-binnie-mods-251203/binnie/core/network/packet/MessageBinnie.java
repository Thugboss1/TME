// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.network.packet;

import java.io.IOException;
import binnie.core.util.Log;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public final class MessageBinnie implements IMessage
{
    private int id;
    private ByteBuf data;
    private MessageBase message;
    
    public MessageBinnie() {
    }
    
    public MessageBinnie(final int id, final MessageBase base) {
        this.id = id;
        this.message = base;
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeByte(this.id);
        try {
            this.message.writeData(buf);
        }
        catch (final IOException e) {
            Log.error("Failed to write message data.", e);
        }
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.id = buf.readByte();
        this.data = buf.retain();
    }
    
    public int getId() {
        return this.id;
    }
    
    public ByteBuf getData() {
        return this.data;
    }
}
