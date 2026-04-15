// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.network.packets;

import net.minecraft.client.Minecraft;
import thaumicenergistics.container.ContainerBase;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import thaumicenergistics.util.EssentiaFilter;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketEssentiaFilter implements IMessage
{
    public EssentiaFilter essentiaFilter;
    
    public PacketEssentiaFilter() {
        this.essentiaFilter = new EssentiaFilter(0);
    }
    
    public PacketEssentiaFilter(final EssentiaFilter essentiaFilter) {
        this.essentiaFilter = essentiaFilter;
    }
    
    public void toBytes(final ByteBuf buf) {
        ByteBufUtils.writeTag(buf, this.essentiaFilter.serializeNBT());
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.essentiaFilter.deserializeNBT(ByteBufUtils.readTag(buf));
    }
    
    public static class Handler implements IMessageHandler<PacketEssentiaFilter, IMessage>
    {
        public IMessage onMessage(final PacketEssentiaFilter message, final MessageContext ctx) {
            FMLCommonHandler.instance().getWorldThread(ctx.netHandler).func_152344_a(() -> {
                if (Minecraft.func_71410_x().field_71439_g.field_71070_bA instanceof ContainerBase) {
                    final ContainerBase container = (ContainerBase)Minecraft.func_71410_x().field_71439_g.field_71070_bA;
                    if (container.getEssentiaFilter() != null) {
                        container.setEssentiaFilter(message.essentiaFilter);
                    }
                }
                return;
            });
            return null;
        }
    }
}
