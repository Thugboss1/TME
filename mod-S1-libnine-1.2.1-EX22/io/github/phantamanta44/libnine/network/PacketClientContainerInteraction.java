// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.network;

import javax.annotation.Nullable;
import net.minecraft.inventory.Container;
import io.github.phantamanta44.libnine.util.data.ByteUtils;
import io.github.phantamanta44.libnine.gui.L9Container;
import io.github.phantamanta44.libnine.LibNine;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketClientContainerInteraction implements IMessage
{
    private byte[] data;
    
    public PacketClientContainerInteraction() {
    }
    
    public PacketClientContainerInteraction(final byte[] data) {
        this.data = data;
    }
    
    public void fromBytes(final ByteBuf buf) {
        buf.readBytes(this.data = new byte[buf.readableBytes()]);
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeBytes(this.data);
    }
    
    public static class Handler implements IMessageHandler<PacketClientContainerInteraction, IMessage>
    {
        @Nullable
        public IMessage onMessage(final PacketClientContainerInteraction message, final MessageContext ctx) {
            ctx.getServerHandler().field_147369_b.func_71121_q().func_152344_a(() -> {
                final Container cont = ctx.getServerHandler().field_147369_b.field_71070_bA;
                if (cont == null) {
                    LibNine.LOGGER.warn("No container exists for sync packet from {} ({})", (Object)ctx.getServerHandler().field_147369_b.func_70005_c_(), (Object)ctx.getServerHandler().field_147369_b.func_110124_au());
                    ctx.getServerHandler().field_147369_b.func_71053_j();
                }
                else if (!(cont instanceof L9Container)) {
                    LibNine.LOGGER.warn("Container is not from LibNine for sync packet from {} ({})", (Object)ctx.getServerHandler().field_147369_b.func_70005_c_(), (Object)ctx.getServerHandler().field_147369_b.func_110124_au());
                }
                else {
                    ((L9Container)cont).onClientInteraction(ByteUtils.reader(message.data));
                }
                return;
            });
            return null;
        }
    }
}
