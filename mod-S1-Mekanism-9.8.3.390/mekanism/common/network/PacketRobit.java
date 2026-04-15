// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.network;

import io.netty.buffer.ByteBuf;
import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import mekanism.common.util.MekanismUtils;
import mekanism.common.entity.EntityRobit;
import mekanism.common.PacketHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;

public class PacketRobit implements IMessageHandler<RobitMessage, IMessage>
{
    public IMessage onMessage(final RobitMessage message, final MessageContext context) {
        final EntityPlayer player = PacketHandler.getPlayer(context);
        PacketHandler.handlePacket(() -> {
            final EntityRobit robit = (EntityRobit)player.field_70170_p.func_73045_a(message.entityId);
            if (robit != null) {
                switch (message.activeType) {
                    case GUI: {
                        MekanismUtils.openEntityGui(player, (Entity)robit, message.guiID);
                        break;
                    }
                    case FOLLOW: {
                        robit.setFollowing(!robit.getFollowing());
                        break;
                    }
                    case NAME: {
                        robit.func_96094_a(message.name);
                        break;
                    }
                    case GO_HOME: {
                        robit.goHome();
                        break;
                    }
                    case DROP_PICKUP: {
                        robit.setDropPickup(!robit.getDropPickup());
                        break;
                    }
                }
            }
            return;
        }, player);
        return null;
    }
    
    public enum RobitPacketType
    {
        GUI, 
        FOLLOW, 
        NAME, 
        GO_HOME, 
        DROP_PICKUP;
    }
    
    public static class RobitMessage implements IMessage
    {
        public RobitPacketType activeType;
        public int entityId;
        public int guiID;
        public String name;
        
        public RobitMessage() {
        }
        
        public RobitMessage(final RobitPacketType type, final int entityId) {
            this.activeType = type;
            this.entityId = entityId;
        }
        
        public RobitMessage(final int entityId, @Nonnull final String name) {
            this.activeType = RobitPacketType.NAME;
            this.entityId = entityId;
            this.name = name;
        }
        
        public RobitMessage(final int entityId, final int guiID) {
            this.activeType = RobitPacketType.GUI;
            this.entityId = entityId;
            this.guiID = guiID;
        }
        
        public void toBytes(final ByteBuf dataStream) {
            dataStream.writeInt(this.activeType.ordinal());
            dataStream.writeInt(this.entityId);
            if (this.activeType == RobitPacketType.NAME) {
                PacketHandler.writeString(dataStream, this.name);
            }
            else if (this.activeType == RobitPacketType.GUI) {
                dataStream.writeInt(this.guiID);
            }
        }
        
        public void fromBytes(final ByteBuf dataStream) {
            this.activeType = RobitPacketType.values()[dataStream.readInt()];
            this.entityId = dataStream.readInt();
            if (this.activeType == RobitPacketType.NAME) {
                this.name = PacketHandler.readString(dataStream);
            }
            else if (this.activeType == RobitPacketType.GUI) {
                this.guiID = dataStream.readInt();
            }
        }
    }
}
