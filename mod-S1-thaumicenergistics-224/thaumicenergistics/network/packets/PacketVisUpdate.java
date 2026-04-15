// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.network.packets;

import net.minecraft.client.Minecraft;
import thaumicenergistics.client.gui.part.GuiArcaneTerminal;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketVisUpdate implements IMessage
{
    public float vis;
    public float required;
    public float discount;
    
    public PacketVisUpdate() {
    }
    
    public PacketVisUpdate(final float chunkVis, final float requiredVis, final float discount) {
        this.vis = chunkVis;
        this.required = requiredVis;
        this.discount = discount;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.vis = buf.readFloat();
        this.required = buf.readFloat();
        this.discount = buf.readFloat();
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeFloat(this.vis);
        buf.writeFloat(this.required);
        buf.writeFloat(this.discount);
    }
    
    public static class Handler implements IMessageHandler<PacketVisUpdate, IMessage>
    {
        public IMessage onMessage(final PacketVisUpdate message, final MessageContext ctx) {
            FMLCommonHandler.instance().getWorldThread(ctx.netHandler).func_152344_a(() -> {
                if (Minecraft.func_71410_x().field_71462_r instanceof GuiArcaneTerminal) {
                    final GuiArcaneTerminal gui = (GuiArcaneTerminal)Minecraft.func_71410_x().field_71462_r;
                    gui.setVisInfo(message.vis, message.required, message.discount);
                }
                return;
            });
            return null;
        }
    }
}
