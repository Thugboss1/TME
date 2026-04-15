// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.util;

import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import WayofTime.bloodmagic.network.BloodMagicPacketHandler;
import net.minecraft.entity.player.EntityPlayerMP;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.client.gui.GuiNewChat;
import net.minecraft.client.Minecraft;
import net.minecraft.util.text.ITextComponent;

public class ChatUtil
{
    private static final int DELETION_ID = 2525277;
    private static int lastAdded;
    
    private static void sendNoSpamMessages(final ITextComponent[] messages) {
        final GuiNewChat chat = Minecraft.func_71410_x().field_71456_v.func_146158_b();
        for (int i = 2525277 + messages.length - 1; i <= ChatUtil.lastAdded; ++i) {
            chat.func_146242_c(i);
        }
        for (int i = 0; i < messages.length; ++i) {
            chat.func_146234_a(messages[i], 2525277 + i);
        }
        ChatUtil.lastAdded = 2525277 + messages.length - 1;
    }
    
    public static ITextComponent wrap(final String s) {
        return (ITextComponent)new TextComponentString(s);
    }
    
    public static ITextComponent[] wrap(final String... s) {
        final ITextComponent[] ret = new ITextComponent[s.length];
        for (int i = 0; i < ret.length; ++i) {
            ret[i] = wrap(s[i]);
        }
        return ret;
    }
    
    public static ITextComponent wrapFormatted(final String s, final Object... args) {
        return (ITextComponent)new TextComponentTranslation(s, args);
    }
    
    public static void sendChat(final EntityPlayer player, final String... lines) {
        sendChat(player, wrap(lines));
    }
    
    public static void sendChatUnloc(final EntityPlayer player, final String... unlocLines) {
        sendChat(player, TextHelper.localizeAll(unlocLines));
    }
    
    public static void sendChat(final EntityPlayer player, final ITextComponent... lines) {
        for (final ITextComponent c : lines) {
            player.func_145747_a(c);
        }
    }
    
    public static void sendNoSpamClientUnloc(final String... unlocLines) {
        sendNoSpamClient(TextHelper.localizeAll(unlocLines));
    }
    
    public static void sendNoSpamClient(final String... lines) {
        sendNoSpamClient(wrap(lines));
    }
    
    public static void sendNoSpamClient(final ITextComponent... lines) {
        sendNoSpamMessages(lines);
    }
    
    public static void sendNoSpamUnloc(final EntityPlayer player, final String... unlocLines) {
        sendNoSpam(player, TextHelper.localizeAll(unlocLines));
    }
    
    public static void sendNoSpam(final EntityPlayer player, final String... lines) {
        sendNoSpam(player, wrap(lines));
    }
    
    public static void sendNoSpam(final EntityPlayer player, final ITextComponent... lines) {
        if (player instanceof EntityPlayerMP) {
            sendNoSpam((EntityPlayerMP)player, lines);
        }
    }
    
    public static void sendNoSpamUnloc(final EntityPlayerMP player, final String... unlocLines) {
        sendNoSpam(player, TextHelper.localizeAll(unlocLines));
    }
    
    public static void sendNoSpam(final EntityPlayerMP player, final String... lines) {
        sendNoSpam(player, wrap(lines));
    }
    
    public static void sendNoSpam(final EntityPlayerMP player, final ITextComponent... lines) {
        if (lines.length > 0) {
            BloodMagicPacketHandler.INSTANCE.sendTo((IMessage)new PacketNoSpamChat(lines), player);
        }
    }
    
    public static class PacketNoSpamChat implements IMessage
    {
        private ITextComponent[] chatLines;
        
        public PacketNoSpamChat() {
            this.chatLines = new ITextComponent[0];
        }
        
        private PacketNoSpamChat(final ITextComponent... lines) {
            this.chatLines = lines;
        }
        
        public void toBytes(final ByteBuf buf) {
            buf.writeInt(this.chatLines.length);
            for (final ITextComponent c : this.chatLines) {
                ByteBufUtils.writeUTF8String(buf, ITextComponent.Serializer.func_150696_a(c));
            }
        }
        
        public void fromBytes(final ByteBuf buf) {
            this.chatLines = new ITextComponent[buf.readInt()];
            for (int i = 0; i < this.chatLines.length; ++i) {
                this.chatLines[i] = ITextComponent.Serializer.func_150699_a(ByteBufUtils.readUTF8String(buf));
            }
        }
        
        public static class Handler implements IMessageHandler<PacketNoSpamChat, IMessage>
        {
            public IMessage onMessage(final PacketNoSpamChat message, final MessageContext ctx) {
                Minecraft.func_71410_x().func_152344_a(() -> sendNoSpamMessages(message.chatLines));
                return null;
            }
        }
    }
}
