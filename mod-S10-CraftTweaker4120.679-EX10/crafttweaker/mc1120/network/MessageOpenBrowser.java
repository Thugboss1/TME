// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.network;

import crafttweaker.mc1120.CraftTweaker;
import java.net.URISyntaxException;
import java.io.IOException;
import java.net.URI;
import java.awt.Desktop;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class MessageOpenBrowser implements IMessage, IMessageHandler<MessageOpenBrowser, IMessage>
{
    private String url;
    
    public MessageOpenBrowser() {
    }
    
    public MessageOpenBrowser(final String url) {
        this.url = url;
    }
    
    public String getUrl() {
        return this.url;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.url = ByteBufUtils.readUTF8String(buf);
    }
    
    public void toBytes(final ByteBuf buf) {
        ByteBufUtils.writeUTF8String(buf, this.url);
    }
    
    @SideOnly(Side.CLIENT)
    public IMessage onMessage(final MessageOpenBrowser message, final MessageContext ctx) {
        Minecraft.func_71410_x().func_152344_a(() -> this.handle(message, ctx));
        return null;
    }
    
    private void handle(final MessageOpenBrowser message, final MessageContext ctx) {
        if (Desktop.isDesktopSupported()) {
            final Desktop desktop = Desktop.getDesktop();
            try {
                desktop.browse(new URI(message.getUrl()));
            }
            catch (final IOException | URISyntaxException ex) {}
        }
        else {
            CraftTweaker.LOG.error("Desktop not supported");
        }
    }
}
