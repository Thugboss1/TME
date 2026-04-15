// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.network;

import java.util.Iterator;
import java.util.List;
import mekanism.common.frequency.Frequency;
import mekanism.common.Mekanism;
import mekanism.common.security.SecurityFrequency;
import java.util.ArrayList;
import mekanism.common.PacketHandler;
import io.netty.buffer.ByteBuf;
import mekanism.common.util.MekanismUtils;
import mekanism.common.security.SecurityData;
import java.util.UUID;
import mekanism.client.MekanismClient;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;

public class PacketSecurityUpdate implements IMessageHandler<SecurityUpdateMessage, IMessage>
{
    public IMessage onMessage(final SecurityUpdateMessage message, final MessageContext context) {
        if (message.packetType == SecurityPacket.UPDATE && message.securityData != null) {
            MekanismClient.clientSecurityMap.put(message.playerUUID, message.securityData);
        }
        return null;
    }
    
    public enum SecurityPacket
    {
        UPDATE, 
        FULL;
    }
    
    public static class SecurityUpdateMessage implements IMessage
    {
        public SecurityPacket packetType;
        public UUID playerUUID;
        public String playerUsername;
        public SecurityData securityData;
        
        public SecurityUpdateMessage() {
        }
        
        public SecurityUpdateMessage(final SecurityPacket type, final UUID uuid, final SecurityData data) {
            this.packetType = type;
            if (this.packetType == SecurityPacket.UPDATE) {
                this.playerUUID = uuid;
                this.playerUsername = MekanismUtils.getLastKnownUsername(uuid);
                this.securityData = data;
            }
        }
        
        public void toBytes(final ByteBuf dataStream) {
            dataStream.writeInt(this.packetType.ordinal());
            if (this.packetType == SecurityPacket.UPDATE) {
                PacketHandler.writeString(dataStream, this.playerUUID.toString());
                PacketHandler.writeString(dataStream, this.playerUsername);
                if (this.securityData != null) {
                    dataStream.writeBoolean(true);
                    this.securityData.write(dataStream);
                }
                else {
                    dataStream.writeBoolean(false);
                }
            }
            else if (this.packetType == SecurityPacket.FULL) {
                final List<SecurityFrequency> frequencies = new ArrayList<SecurityFrequency>();
                for (final Frequency frequency : Mekanism.securityFrequencies.getFrequencies()) {
                    if (frequency instanceof SecurityFrequency) {
                        frequencies.add((SecurityFrequency)frequency);
                    }
                }
                dataStream.writeInt(frequencies.size());
                for (final SecurityFrequency frequency2 : frequencies) {
                    PacketHandler.writeString(dataStream, frequency2.ownerUUID.toString());
                    PacketHandler.writeString(dataStream, MekanismUtils.getLastKnownUsername(frequency2.ownerUUID));
                    new SecurityData(frequency2).write(dataStream);
                }
            }
        }
        
        public void fromBytes(final ByteBuf dataStream) {
            this.packetType = SecurityPacket.values()[dataStream.readInt()];
            if (this.packetType == SecurityPacket.UPDATE) {
                this.playerUUID = UUID.fromString(PacketHandler.readString(dataStream));
                this.playerUsername = PacketHandler.readString(dataStream);
                if (dataStream.readBoolean()) {
                    this.securityData = SecurityData.read(dataStream);
                }
                MekanismClient.clientUUIDMap.put(this.playerUUID, this.playerUsername);
            }
            else if (this.packetType == SecurityPacket.FULL) {
                MekanismClient.clientSecurityMap.clear();
                for (int amount = dataStream.readInt(), i = 0; i < amount; ++i) {
                    final UUID uuid = UUID.fromString(PacketHandler.readString(dataStream));
                    final String username = PacketHandler.readString(dataStream);
                    MekanismClient.clientSecurityMap.put(uuid, SecurityData.read(dataStream));
                    MekanismClient.clientUUIDMap.put(uuid, username);
                }
            }
        }
    }
}
