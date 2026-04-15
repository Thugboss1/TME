// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.packet;

import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.ByteBuf;
import java.util.UUID;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class CreativeSplittedMessageHandler implements IMessage
{
    public boolean isLast;
    public int packetId;
    public UUID uuid;
    public ByteBuf buffer;
    public int index;
    public int length;
    public CreativeMessageHandler.MessageType type;
    
    public CreativeSplittedMessageHandler() {
    }
    
    public CreativeSplittedMessageHandler(final boolean isLast, final int packetId, final UUID uuid, final ByteBuf buffer, final int index, final int length) {
        this.isLast = isLast;
        this.buffer = buffer;
        this.uuid = uuid;
        this.index = index;
        this.length = length;
        this.packetId = packetId;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.isLast = buf.readBoolean();
        this.packetId = buf.readInt();
        this.uuid = UUID.fromString(CreativeCorePacket.readString(buf));
        this.buffer = ByteBufAllocator.DEFAULT.directBuffer();
        this.length = buf.readInt();
        final byte[] data = new byte[this.length];
        buf.readBytes(data);
        this.buffer.writeBytes(data);
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeBoolean(this.isLast);
        buf.writeInt(this.packetId);
        CreativeCorePacket.writeString(buf, this.uuid.toString());
        buf.writeInt(this.length);
        buf.writeBytes(this.buffer, this.index, this.length);
    }
}
