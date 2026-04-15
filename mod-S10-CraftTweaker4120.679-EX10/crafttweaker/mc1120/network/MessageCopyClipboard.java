// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.network;

import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.ClipboardOwner;
import java.awt.datatransfer.Transferable;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.Desktop;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class MessageCopyClipboard implements IMessage, IMessageHandler<MessageCopyClipboard, IMessage>
{
    private String data;
    
    public MessageCopyClipboard() {
    }
    
    public MessageCopyClipboard(final String data) {
        this.data = data;
    }
    
    public String getData() {
        return this.data;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.data = ByteBufUtils.readUTF8String(buf);
    }
    
    public void toBytes(final ByteBuf buf) {
        ByteBufUtils.writeUTF8String(buf, this.data);
    }
    
    @SideOnly(Side.CLIENT)
    public IMessage onMessage(final MessageCopyClipboard message, final MessageContext ctx) {
        Minecraft.func_71410_x().func_152344_a(() -> this.handle(message, ctx));
        return null;
    }
    
    private void handle(final MessageCopyClipboard message, final MessageContext ctx) {
        if (Desktop.isDesktopSupported()) {
            final StringSelection stringSelection = new StringSelection(message.getData());
            final Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
            clipboard.setContents(stringSelection, null);
        }
    }
}
