// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.packet;

import net.minecraftforge.fml.relauncher.Side;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayer;
import java.util.UUID;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class CreativeMessageHandler implements IMessage
{
    public boolean isLast;
    public UUID uuid;
    public CreativeCorePacket packet;
    public MessageType type;
    public EntityPlayer player;
    public int amount;
    public ByteBuf content;
    
    public CreativeMessageHandler() {
        this.isLast = true;
        this.packet = null;
    }
    
    public CreativeMessageHandler(final CreativeCorePacket packet, final MessageType type, final EntityPlayer player) {
        this.isLast = true;
        this.packet = null;
        this.packet = packet;
        this.type = type;
        this.player = player;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.isLast = buf.readBoolean();
        final int id = buf.readInt();
        final Class PacketClass = CreativeCorePacket.getClass(id);
        this.packet = null;
        try {
            this.packet = PacketClass.getConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
        }
        catch (final Exception e) {
            System.out.println("Invalid packet id=" + id);
        }
        if (this.isLast) {
            if (this.packet != null) {
                this.packet.readBytes(buf);
            }
        }
        else {
            this.amount = buf.readInt();
            this.uuid = UUID.fromString(CreativeCorePacket.readString(buf));
            final int length = buf.readInt();
            this.content = ByteBufAllocator.DEFAULT.directBuffer();
            final byte[] data = new byte[length];
            buf.readBytes(data);
            this.content.writeBytes(data);
        }
    }
    
    public void toBytes(final ByteBuf buf) {
        this.content = ByteBufAllocator.DEFAULT.directBuffer();
        this.packet.writeBytes(this.content);
        int packetSize = 31767;
        if (this.type.getSide().isServer()) {
            packetSize = CreativeCorePacket.maxPacketSize;
        }
        if (packetSize > this.content.writerIndex()) {
            buf.writeBoolean(true);
            buf.writeInt(CreativeCorePacket.getId(this.packet));
            buf.writeBytes(this.content);
        }
        else {
            this.amount = (int)Math.ceil(this.content.writerIndex() / (double)packetSize);
            this.uuid = UUID.randomUUID();
            final int id = CreativeCorePacket.getId(this.packet);
            for (int i = 0; i < this.amount; ++i) {
                final int length = Math.min(packetSize, this.content.writerIndex() - i * packetSize);
                if (i == 0) {
                    buf.writeBoolean(false);
                    buf.writeInt(id);
                    buf.writeInt(this.amount);
                    CreativeCorePacket.writeString(buf, this.uuid.toString());
                    buf.writeInt(length);
                    buf.writeBytes(this.content, 0, length);
                }
                else {
                    final CreativeSplittedMessageHandler splitted = new CreativeSplittedMessageHandler(i == this.amount - 1, id, this.uuid, this.content, i * packetSize, length);
                    splitted.type = this.type;
                    PacketHandler.addQueueMessage(splitted);
                }
            }
        }
    }
    
    public enum MessageType
    {
        ToServer {
            @Override
            public Side getSide() {
                return Side.CLIENT;
            }
        }, 
        ToPlayer {
            @Override
            public Side getSide() {
                return Side.SERVER;
            }
        }, 
        ToAllPlayer {
            @Override
            public Side getSide() {
                return Side.SERVER;
            }
        };
        
        public abstract Side getSide();
    }
}
