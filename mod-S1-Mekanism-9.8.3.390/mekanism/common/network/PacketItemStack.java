// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.network;

import net.minecraft.server.MinecraftServer;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import java.util.List;
import net.minecraft.util.EnumHand;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import mekanism.common.Mekanism;
import mekanism.common.base.IItemNetwork;
import mekanism.common.PacketHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;

public class PacketItemStack implements IMessageHandler<ItemStackMessage, IMessage>
{
    public IMessage onMessage(final ItemStackMessage message, final MessageContext context) {
        final EntityPlayer player = PacketHandler.getPlayer(context);
        if (player == null) {
            return null;
        }
        PacketHandler.handlePacket(() -> {
            final ItemStack stack = player.func_184586_b(message.currentHand);
            if (!stack.func_190926_b() && stack.func_77973_b() instanceof IItemNetwork) {
                final IItemNetwork network = (IItemNetwork)stack.func_77973_b();
                try {
                    network.handlePacketData(stack, message.storedBuffer);
                }
                catch (final Exception e) {
                    Mekanism.logger.error("FIXME: Packet handling error", (Throwable)e);
                }
                message.storedBuffer.release();
            }
            return;
        }, player);
        return null;
    }
    
    public static class ItemStackMessage implements IMessage
    {
        public EnumHand currentHand;
        public List<Object> parameters;
        public ByteBuf storedBuffer;
        
        public ItemStackMessage() {
            this.storedBuffer = null;
        }
        
        public ItemStackMessage(final EnumHand hand, final List<Object> params) {
            this.storedBuffer = null;
            this.currentHand = hand;
            this.parameters = params;
        }
        
        public void toBytes(final ByteBuf dataStream) {
            dataStream.writeInt(this.currentHand.ordinal());
            final MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
            if (server != null) {
                PacketHandler.log("Sending ItemStack packet");
            }
            PacketHandler.encode(this.parameters.toArray(), dataStream);
        }
        
        public void fromBytes(final ByteBuf dataStream) {
            this.currentHand = EnumHand.values()[dataStream.readInt()];
            this.storedBuffer = dataStream.copy();
        }
    }
}
