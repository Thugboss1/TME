// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.network.packets;

import net.minecraft.client.Minecraft;
import thaumicenergistics.client.gui.part.GuiArcaneTerminal;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import appeng.api.storage.data.IAEStack;
import java.util.Iterator;
import java.io.IOException;
import io.netty.buffer.ByteBuf;
import thaumicenergistics.util.AEUtil;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.storage.data.IItemList;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketMEItemUpdate implements IMessage
{
    public IItemList<IAEItemStack> list;
    
    public PacketMEItemUpdate() {
        this.list = (IItemList<IAEItemStack>)AEUtil.getStorageChannel(IItemStorageChannel.class).createList();
    }
    
    public void fromBytes(final ByteBuf buf) {
        while (buf.isReadable()) {
            try {
                this.list.add(AEUtil.getStorageChannel(IItemStorageChannel.class).readFromPacket(buf));
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
        }
    }
    
    public void toBytes(final ByteBuf buf) {
        for (final IAEItemStack stack : this.list) {
            try {
                stack.writeToPacket(buf);
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
        }
    }
    
    public void appendStack(final IAEItemStack stack) {
        this.list.add((IAEStack)stack);
    }
    
    public static class Handler implements IMessageHandler<PacketMEItemUpdate, IMessage>
    {
        public IMessage onMessage(final PacketMEItemUpdate message, final MessageContext ctx) {
            FMLCommonHandler.instance().getWorldThread(ctx.netHandler).func_152344_a(() -> {
                if (Minecraft.func_71410_x().field_71462_r instanceof GuiArcaneTerminal) {
                    final GuiArcaneTerminal gui = (GuiArcaneTerminal)Minecraft.func_71410_x().field_71462_r;
                    gui.onMEStorageUpdate(message.list);
                }
                return;
            });
            return null;
        }
    }
}
