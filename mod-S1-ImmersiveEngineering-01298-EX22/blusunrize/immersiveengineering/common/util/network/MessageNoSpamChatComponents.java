// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.network;

import blusunrize.immersiveengineering.common.util.ChatUtils;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import net.minecraft.util.text.ITextComponent;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class MessageNoSpamChatComponents implements IMessage
{
    ITextComponent[] chatMessages;
    
    public MessageNoSpamChatComponents(final ITextComponent... chatMessages) {
        this.chatMessages = chatMessages;
    }
    
    public MessageNoSpamChatComponents() {
    }
    
    public void fromBytes(final ByteBuf buf) {
        final int l = buf.readInt();
        this.chatMessages = new ITextComponent[l];
        for (int i = 0; i < l; ++i) {
            this.chatMessages[i] = ITextComponent.Serializer.func_150699_a(ByteBufUtils.readUTF8String(buf));
        }
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.chatMessages.length);
        for (final ITextComponent component : this.chatMessages) {
            ByteBufUtils.writeUTF8String(buf, ITextComponent.Serializer.func_150696_a(component));
        }
    }
    
    public static class Handler implements IMessageHandler<MessageNoSpamChatComponents, IMessage>
    {
        public IMessage onMessage(final MessageNoSpamChatComponents message, final MessageContext ctx) {
            Minecraft.func_71410_x().func_152344_a(() -> ChatUtils.sendClientNoSpamMessages(message.chatMessages));
            return null;
        }
    }
}
