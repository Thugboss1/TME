// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.network;

import java.util.HashSet;
import java.util.Iterator;
import io.netty.buffer.ByteBuf;
import java.util.UUID;
import java.util.Set;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import mekanism.common.item.ItemJetpack;
import net.minecraft.inventory.EntityEquipmentSlot;
import mekanism.common.Mekanism;
import mekanism.common.PacketHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;

public class PacketJetpackData implements IMessageHandler<JetpackDataMessage, IMessage>
{
    public IMessage onMessage(final JetpackDataMessage message, final MessageContext context) {
        final EntityPlayer player = PacketHandler.getPlayer(context);
        PacketHandler.handlePacket(() -> {
            if (message.packetType == JetpackPacket.UPDATE) {
                Mekanism.playerState.setJetpackState(message.uuid, message.value, false);
                if (!player.field_70170_p.field_72995_K) {
                    Mekanism.packetHandler.sendToDimension((IMessage)message, player.field_70170_p.field_73011_w.getDimension());
                }
            }
            else if (message.packetType == JetpackPacket.MODE) {
                final ItemStack stack = player.func_184582_a(EntityEquipmentSlot.CHEST);
                if (!stack.func_190926_b() && stack.func_77973_b() instanceof ItemJetpack) {
                    if (!message.value) {
                        ((ItemJetpack)stack.func_77973_b()).incrementMode(stack);
                    }
                    else {
                        ((ItemJetpack)stack.func_77973_b()).setMode(stack, ItemJetpack.JetpackMode.DISABLED);
                    }
                }
            }
            else if (message.packetType == JetpackPacket.FULL) {
                Mekanism.playerState.setActiveJetpacks(message.activeJetpacks);
            }
            return;
        }, player);
        return null;
    }
    
    public enum JetpackPacket
    {
        UPDATE, 
        FULL, 
        MODE;
    }
    
    public static class JetpackDataMessage implements IMessage
    {
        protected JetpackPacket packetType;
        protected Set<UUID> activeJetpacks;
        protected UUID uuid;
        protected boolean value;
        
        public JetpackDataMessage() {
        }
        
        public JetpackDataMessage(final JetpackPacket type) {
            this.packetType = type;
        }
        
        public static JetpackDataMessage MODE_CHANGE(final boolean change) {
            final JetpackDataMessage m = new JetpackDataMessage(JetpackPacket.MODE);
            m.value = change;
            return m;
        }
        
        public static JetpackDataMessage UPDATE(final UUID uuid, final boolean state) {
            final JetpackDataMessage m = new JetpackDataMessage(JetpackPacket.UPDATE);
            m.uuid = uuid;
            m.value = state;
            return m;
        }
        
        public static JetpackDataMessage FULL(final Set<UUID> activeNames) {
            final JetpackDataMessage m = new JetpackDataMessage(JetpackPacket.FULL);
            m.activeJetpacks = activeNames;
            return m;
        }
        
        public void toBytes(final ByteBuf dataStream) {
            dataStream.writeInt(this.packetType.ordinal());
            if (this.packetType == JetpackPacket.MODE) {
                dataStream.writeBoolean(this.value);
            }
            else if (this.packetType == JetpackPacket.UPDATE) {
                PacketHandler.writeUUID(dataStream, this.uuid);
                dataStream.writeBoolean(this.value);
            }
            else if (this.packetType == JetpackPacket.FULL) {
                dataStream.writeInt(this.activeJetpacks.size());
                for (final UUID uuid : this.activeJetpacks) {
                    PacketHandler.writeUUID(dataStream, uuid);
                }
            }
        }
        
        public void fromBytes(final ByteBuf dataStream) {
            this.packetType = JetpackPacket.values()[dataStream.readInt()];
            if (this.packetType == JetpackPacket.MODE) {
                this.value = dataStream.readBoolean();
            }
            else if (this.packetType == JetpackPacket.UPDATE) {
                this.uuid = PacketHandler.readUUID(dataStream);
                this.value = dataStream.readBoolean();
            }
            else if (this.packetType == JetpackPacket.FULL) {
                this.activeJetpacks = new HashSet<UUID>();
                for (int amount = dataStream.readInt(), i = 0; i < amount; ++i) {
                    this.activeJetpacks.add(PacketHandler.readUUID(dataStream));
                }
            }
        }
    }
}
