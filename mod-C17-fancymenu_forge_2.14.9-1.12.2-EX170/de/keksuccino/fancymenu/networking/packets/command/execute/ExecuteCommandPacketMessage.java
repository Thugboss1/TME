// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.networking.packets.command.execute;

import java.nio.charset.StandardCharsets;
import io.netty.buffer.ByteBuf;
import de.keksuccino.fancymenu.networking.PacketMessageBase;

public class ExecuteCommandPacketMessage extends PacketMessageBase
{
    public int commandStringLength;
    public String command;
    
    public ExecuteCommandPacketMessage() {
        this.commandStringLength = 0;
    }
    
    public void fromBytes(final ByteBuf buf) {
        try {
            this.commandStringLength = buf.readInt();
            this.command = buf.readCharSequence(this.commandStringLength, StandardCharsets.UTF_8).toString();
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public void toBytes(final ByteBuf buf) {
        try {
            final CharSequence c = this.command;
            buf.writeInt(c.length());
            buf.writeCharSequence(c, StandardCharsets.UTF_8);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
}
