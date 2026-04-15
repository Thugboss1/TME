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
import mekanism.common.item.ItemScubaTank;
import net.minecraft.inventory.EntityEquipmentSlot;
import mekanism.common.Mekanism;
import mekanism.common.PacketHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;

public class PacketScubaTankData implements IMessageHandler<ScubaTankDataMessage, IMessage>
{
    public IMessage onMessage(final ScubaTankDataMessage message, final MessageContext context) {
        final EntityPlayer player = PacketHandler.getPlayer(context);
        PacketHandler.handlePacket(() -> {
            if (message.packetType == ScubaTankPacket.UPDATE) {
                Mekanism.playerState.setGasmaskState(message.uuid, message.value, false);
                if (!player.field_70170_p.field_72995_K) {
                    Mekanism.packetHandler.sendToDimension((IMessage)message, player.field_70170_p.field_73011_w.getDimension());
                }
            }
            else if (message.packetType == ScubaTankPacket.MODE) {
                final ItemStack stack = player.func_184582_a(EntityEquipmentSlot.CHEST);
                if (!stack.func_190926_b() && stack.func_77973_b() instanceof ItemScubaTank) {
                    ((ItemScubaTank)stack.func_77973_b()).toggleFlowing(stack);
                }
            }
            else if (message.packetType == ScubaTankPacket.FULL) {
                Mekanism.playerState.setActiveGasmasks(message.activeGasmasks);
            }
            return;
        }, player);
        return null;
    }
    
    public enum ScubaTankPacket
    {
        UPDATE, 
        FULL, 
        MODE;
    }
    
    public static class ScubaTankDataMessage implements IMessage
    {
        protected ScubaTankPacket packetType;
        protected Set<UUID> activeGasmasks;
        protected UUID uuid;
        protected boolean value;
        
        public ScubaTankDataMessage() {
        }
        
        public ScubaTankDataMessage(final ScubaTankPacket type) {
            this.packetType = type;
        }
        
        public static ScubaTankDataMessage MODE_CHANGE(final boolean change) {
            final ScubaTankDataMessage m = new ScubaTankDataMessage(ScubaTankPacket.MODE);
            m.value = change;
            return m;
        }
        
        public static ScubaTankDataMessage UPDATE(final UUID uuid, final boolean state) {
            final ScubaTankDataMessage m = new ScubaTankDataMessage(ScubaTankPacket.UPDATE);
            m.uuid = uuid;
            m.value = state;
            return m;
        }
        
        public static ScubaTankDataMessage FULL(final Set<UUID> activeNames) {
            final ScubaTankDataMessage m = new ScubaTankDataMessage(ScubaTankPacket.FULL);
            m.activeGasmasks = activeNames;
            return m;
        }
        
        public void toBytes(final ByteBuf dataStream) {
            dataStream.writeInt(this.packetType.ordinal());
            if (this.packetType == ScubaTankPacket.MODE) {
                dataStream.writeBoolean(this.value);
            }
            else if (this.packetType == ScubaTankPacket.UPDATE) {
                PacketHandler.writeUUID(dataStream, this.uuid);
                dataStream.writeBoolean(this.value);
            }
            else if (this.packetType == ScubaTankPacket.FULL) {
                dataStream.writeInt(this.activeGasmasks.size());
                for (final UUID uuid : this.activeGasmasks) {
                    PacketHandler.writeUUID(dataStream, uuid);
                }
            }
        }
        
        public void fromBytes(final ByteBuf dataStream) {
            this.packetType = ScubaTankPacket.values()[dataStream.readInt()];
            if (this.packetType == ScubaTankPacket.MODE) {
                this.value = dataStream.readBoolean();
            }
            else if (this.packetType == ScubaTankPacket.UPDATE) {
                this.uuid = PacketHandler.readUUID(dataStream);
                this.value = dataStream.readBoolean();
            }
            else if (this.packetType == ScubaTankPacket.FULL) {
                this.activeGasmasks = new HashSet<UUID>();
                for (int amount = dataStream.readInt(), i = 0; i < amount; ++i) {
                    this.activeGasmasks.add(PacketHandler.readUUID(dataStream));
                }
            }
        }
    }
}
