// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.network.packets;

import net.minecraft.client.Minecraft;
import thaumicenergistics.client.gui.part.GuiEssentiaTerminal;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import java.util.Iterator;
import java.io.IOException;
import appeng.api.storage.data.IAEStack;
import thaumicenergistics.integration.appeng.AEEssentiaStack;
import io.netty.buffer.ByteBuf;
import thaumicenergistics.integration.appeng.EssentiaList;
import thaumicenergistics.api.storage.IAEEssentiaStack;
import appeng.api.storage.data.IItemList;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketMEEssentiaUpdate implements IMessage
{
    public IItemList<IAEEssentiaStack> list;
    
    public PacketMEEssentiaUpdate() {
        this.list = (IItemList<IAEEssentiaStack>)new EssentiaList();
    }
    
    public void fromBytes(final ByteBuf buf) {
        while (buf.isReadable()) {
            this.list.add((IAEStack)AEEssentiaStack.fromPacket(buf));
        }
    }
    
    public void toBytes(final ByteBuf buf) {
        for (final IAEEssentiaStack stack : this.list) {
            try {
                stack.writeToPacket(buf);
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
        }
    }
    
    public void appendStack(final IAEEssentiaStack stack) {
        this.list.add((IAEStack)stack);
    }
    
    public static class Handler implements IMessageHandler<PacketMEEssentiaUpdate, IMessage>
    {
        public IMessage onMessage(final PacketMEEssentiaUpdate message, final MessageContext ctx) {
            FMLCommonHandler.instance().getWorldThread(ctx.netHandler).func_152344_a(() -> {
                if (Minecraft.func_71410_x().field_71462_r instanceof GuiEssentiaTerminal) {
                    final GuiEssentiaTerminal gui = (GuiEssentiaTerminal)Minecraft.func_71410_x().field_71462_r;
                    gui.onMEStorageUpdate(message.list);
                }
                return;
            });
            return null;
        }
    }
}
