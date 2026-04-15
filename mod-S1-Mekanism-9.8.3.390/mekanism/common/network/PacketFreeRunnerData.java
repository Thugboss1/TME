// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.network;

import java.util.Iterator;
import io.netty.buffer.ByteBuf;
import java.util.UUID;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import mekanism.common.item.ItemFreeRunners;
import net.minecraft.inventory.EntityEquipmentSlot;
import mekanism.common.Mekanism;
import mekanism.common.PacketHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;

public class PacketFreeRunnerData implements IMessageHandler<FreeRunnerDataMessage, IMessage>
{
    public IMessage onMessage(final FreeRunnerDataMessage message, final MessageContext ctx) {
        final EntityPlayer entityPlayer = PacketHandler.getPlayer(ctx);
        PacketHandler.handlePacket(() -> {
            if (message.packetType == FreeRunnerPacket.UPDATE) {
                if (message.value) {
                    Mekanism.freeRunnerOn.add(message.uuid);
                }
                else {
                    Mekanism.freeRunnerOn.remove(message.uuid);
                }
                if (!entityPlayer.field_70170_p.field_72995_K) {
                    Mekanism.packetHandler.sendToDimension((IMessage)new FreeRunnerDataMessage(FreeRunnerPacket.UPDATE, message.uuid, message.value), entityPlayer.field_70170_p.field_73011_w.getDimension());
                }
            }
            else if (message.packetType == FreeRunnerPacket.MODE) {
                final ItemStack stack = entityPlayer.func_184582_a(EntityEquipmentSlot.FEET);
                if (!stack.func_190926_b() && stack.func_77973_b() instanceof ItemFreeRunners) {
                    if (!message.value) {
                        ((ItemFreeRunners)stack.func_77973_b()).incrementMode(stack);
                    }
                    else {
                        ((ItemFreeRunners)stack.func_77973_b()).setMode(stack, ItemFreeRunners.FreeRunnerMode.DISABLED);
                    }
                }
            }
            return;
        }, entityPlayer);
        return null;
    }
    
    public enum FreeRunnerPacket
    {
        UPDATE, 
        FULL, 
        MODE;
    }
    
    public static class FreeRunnerDataMessage implements IMessage
    {
        public FreeRunnerPacket packetType;
        public UUID uuid;
        public boolean value;
        
        public FreeRunnerDataMessage() {
        }
        
        public FreeRunnerDataMessage(final FreeRunnerPacket packetType, final UUID uuid, final boolean value) {
            this.packetType = packetType;
            this.value = value;
            if (packetType == FreeRunnerPacket.UPDATE) {
                this.uuid = uuid;
            }
        }
        
        public void toBytes(final ByteBuf buf) {
            buf.writeInt(this.packetType.ordinal());
            if (this.packetType == FreeRunnerPacket.MODE) {
                buf.writeBoolean(this.value);
            }
            else if (this.packetType == FreeRunnerPacket.UPDATE) {
                PacketHandler.writeUUID(buf, this.uuid);
                buf.writeBoolean(this.value);
            }
            else if (this.packetType == FreeRunnerPacket.FULL) {
                buf.writeInt(Mekanism.freeRunnerOn.size());
                synchronized (Mekanism.freeRunnerOn) {
                    for (final UUID uuidToSend : Mekanism.freeRunnerOn) {
                        PacketHandler.writeUUID(buf, uuidToSend);
                    }
                }
            }
        }
        
        public void fromBytes(final ByteBuf buf) {
            this.packetType = FreeRunnerPacket.values()[buf.readInt()];
            if (this.packetType == FreeRunnerPacket.MODE) {
                this.value = buf.readBoolean();
            }
            else if (this.packetType == FreeRunnerPacket.UPDATE) {
                this.uuid = PacketHandler.readUUID(buf);
                this.value = buf.readBoolean();
            }
            else if (this.packetType == FreeRunnerPacket.FULL) {
                Mekanism.freeRunnerOn.clear();
                for (int amount = buf.readInt(), i = 0; i < amount; ++i) {
                    Mekanism.freeRunnerOn.add(PacketHandler.readUUID(buf));
                }
            }
        }
    }
}
