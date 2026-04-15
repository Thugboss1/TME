// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.network;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.awt.datatransfer.ClipboardOwner;
import java.awt.datatransfer.Transferable;
import java.awt.datatransfer.StringSelection;
import java.awt.Toolkit;
import java.awt.Desktop;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import java.nio.charset.StandardCharsets;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PktCopyToClipboard implements IMessage, IMessageHandler<PktCopyToClipboard, IMessage>
{
    private String strToCopy;
    
    public PktCopyToClipboard() {
    }
    
    public PktCopyToClipboard(final String strToCopy) {
        this.strToCopy = strToCopy;
    }
    
    public void fromBytes(final ByteBuf buf) {
        final int length = buf.readInt();
        final byte[] strBytes = new byte[length];
        buf.readBytes(strBytes, 0, length);
        this.strToCopy = new String(strBytes, StandardCharsets.UTF_8);
    }
    
    public void toBytes(final ByteBuf buf) {
        final byte[] str = this.strToCopy.getBytes(StandardCharsets.UTF_8);
        buf.writeInt(str.length);
        buf.writeBytes(str);
    }
    
    public IMessage onMessage(final PktCopyToClipboard message, final MessageContext ctx) {
        this.handleCopy(message.strToCopy);
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    private void handleCopy(final String strToCopy) {
        Minecraft.func_71410_x().func_152344_a(() -> {
            if (Desktop.isDesktopSupported()) {
                Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new StringSelection(strToCopy), null);
            }
        });
    }
}
