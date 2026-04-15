// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.network;

import java.util.HashSet;
import java.util.Iterator;
import io.netty.buffer.ByteBuf;
import net.minecraft.util.EnumHand;
import java.util.UUID;
import java.util.Set;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import mekanism.common.item.ItemFlamethrower;
import mekanism.common.Mekanism;
import mekanism.common.PacketHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;

public class PacketFlamethrowerData implements IMessageHandler<FlamethrowerDataMessage, IMessage>
{
    public IMessage onMessage(final FlamethrowerDataMessage message, final MessageContext context) {
        final EntityPlayer player = PacketHandler.getPlayer(context);
        PacketHandler.handlePacket(() -> {
            if (message.packetType == FlamethrowerPacket.UPDATE) {
                Mekanism.playerState.setFlamethrowerState(message.uuid, message.value, false);
                if (!player.field_70170_p.field_72995_K) {
                    Mekanism.packetHandler.sendToDimension((IMessage)message, player.field_70170_p.field_73011_w.getDimension());
                }
            }
            else if (message.packetType == FlamethrowerPacket.MODE) {
                final ItemStack stack = player.func_184586_b(message.currentHand);
                if (!stack.func_190926_b() && stack.func_77973_b() instanceof ItemFlamethrower) {
                    ((ItemFlamethrower)stack.func_77973_b()).incrementMode(stack);
                }
            }
            else if (message.packetType == FlamethrowerPacket.FULL) {
                Mekanism.playerState.setActiveFlamethrowers(message.activeFlamethrowers);
            }
            return;
        }, player);
        return null;
    }
    
    public enum FlamethrowerPacket
    {
        UPDATE, 
        FULL, 
        MODE;
    }
    
    public static class FlamethrowerDataMessage implements IMessage
    {
        public FlamethrowerPacket packetType;
        protected Set<UUID> activeFlamethrowers;
        public EnumHand currentHand;
        public UUID uuid;
        public boolean value;
        
        public FlamethrowerDataMessage() {
        }
        
        public FlamethrowerDataMessage(final FlamethrowerPacket type) {
            this.packetType = type;
        }
        
        public static FlamethrowerDataMessage MODE_CHANGE(final EnumHand hand) {
            final FlamethrowerDataMessage m = new FlamethrowerDataMessage(FlamethrowerPacket.MODE);
            m.currentHand = hand;
            return m;
        }
        
        public static FlamethrowerDataMessage UPDATE(final UUID uuid, final boolean state) {
            final FlamethrowerDataMessage m = new FlamethrowerDataMessage(FlamethrowerPacket.UPDATE);
            m.uuid = uuid;
            m.value = state;
            return m;
        }
        
        public static FlamethrowerDataMessage FULL(final Set<UUID> activeNames) {
            final FlamethrowerDataMessage m = new FlamethrowerDataMessage(FlamethrowerPacket.FULL);
            m.activeFlamethrowers = activeNames;
            return m;
        }
        
        public void toBytes(final ByteBuf dataStream) {
            dataStream.writeInt(this.packetType.ordinal());
            if (this.packetType == FlamethrowerPacket.UPDATE) {
                PacketHandler.writeUUID(dataStream, this.uuid);
                dataStream.writeBoolean(this.value);
            }
            else if (this.packetType == FlamethrowerPacket.MODE) {
                dataStream.writeInt(this.currentHand.ordinal());
            }
            else if (this.packetType == FlamethrowerPacket.FULL) {
                dataStream.writeInt(this.activeFlamethrowers.size());
                for (final UUID uuid : this.activeFlamethrowers) {
                    PacketHandler.writeUUID(dataStream, uuid);
                }
            }
        }
        
        public void fromBytes(final ByteBuf dataStream) {
            this.packetType = FlamethrowerPacket.values()[dataStream.readInt()];
            if (this.packetType == FlamethrowerPacket.UPDATE) {
                this.uuid = PacketHandler.readUUID(dataStream);
                this.value = dataStream.readBoolean();
            }
            else if (this.packetType == FlamethrowerPacket.MODE) {
                this.currentHand = EnumHand.values()[dataStream.readInt()];
            }
            else if (this.packetType == FlamethrowerPacket.FULL) {
                this.activeFlamethrowers = new HashSet<UUID>();
                for (int amount = dataStream.readInt(), i = 0; i < amount; ++i) {
                    this.activeFlamethrowers.add(PacketHandler.readUUID(dataStream));
                }
            }
        }
    }
}
