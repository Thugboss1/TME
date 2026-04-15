// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.util.helpers;

import java.util.Iterator;
import java.util.List;
import cofh.CoFHCore;
import cofh.core.network.PacketBase;
import cofh.core.network.PacketHandler;
import cofh.core.network.PacketIndexedChat;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.Entity;
import net.minecraft.stats.StatBase;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;

public class ChatHelper
{
    public static final int cofhTempChatIndexServer = -661464083;
    public static final int cofhTempChatIndexClient = -1245781222;
    public static final boolean indexChat;
    
    public static ITextComponent getChatComponent(final Object object) {
        if (object instanceof ITextComponent) {
            return (ITextComponent)object;
        }
        if (object instanceof String) {
            return (ITextComponent)new TextComponentString((String)object);
        }
        if (object instanceof ItemStack) {
            return ((ItemStack)object).func_151000_E();
        }
        if (object instanceof StatBase) {
            return ((StatBase)object).func_150951_e();
        }
        if (object instanceof Entity) {
            return ((Entity)object).func_145748_c_();
        }
        if (object instanceof ICommandSender) {
            return ((ICommandSender)object).func_145748_c_();
        }
        return (ITextComponent)new TextComponentString(String.valueOf(object));
    }
    
    public static ITextComponent formChatComponent(final Object... chats) {
        final ITextComponent chat = getChatComponent(chats[0]);
        for (int i = 1, chatsLength = chats.length; i < chatsLength; ++i) {
            chat.func_150257_a(getChatComponent(chats[i]));
        }
        return chat;
    }
    
    public static ITextComponent translate(final String key) {
        return (ITextComponent)new TextComponentTranslation(key, new Object[0]);
    }
    
    public static String toJSON(final ITextComponent chatComponent) {
        return ITextComponent.Serializer.func_150696_a(chatComponent);
    }
    
    public static ITextComponent fromJSON(final String string) {
        return ITextComponent.Serializer.func_186877_b(string);
    }
    
    public static void sendIndexedChatMessageToPlayer(final EntityPlayer player, final ITextComponent message) {
        if (player.field_70170_p == null || player instanceof FakePlayer) {
            return;
        }
        if (ChatHelper.indexChat) {
            if (!player.field_70170_p.field_72995_K) {
                PacketHandler.sendTo(new PacketIndexedChat(message, -661464083), player);
            }
            else {
                CoFHCore.proxy.addIndexedChatMessage(message, -1245781222);
            }
        }
        else {
            player.func_145747_a(message);
        }
    }
    
    public static void sendIndexedChatMessagesToPlayer(final EntityPlayer player, final List<ITextComponent> messages) {
        if (player.field_70170_p == null || player instanceof FakePlayer) {
            return;
        }
        if (ChatHelper.indexChat) {
            for (int i = 0; i < messages.size(); ++i) {
                if (!player.field_70170_p.field_72995_K) {
                    PacketHandler.sendTo(new PacketIndexedChat(messages.get(i), -661464083 + i), player);
                }
                else {
                    CoFHCore.proxy.addIndexedChatMessage(messages.get(i), -1245781222 + i);
                }
            }
        }
        else {
            for (final ITextComponent message : messages) {
                player.func_145747_a(message);
            }
        }
    }
    
    static {
        final String category = "gui.chat";
        CoFHCore.CONFIG_CLIENT.getCategory(category).setComment("The options in this section change core Minecraft behavior and are not limited to CoFH mods.");
        final String comment = "Set to false to disable outdated CoFH info chat messages being removed from chat";
        indexChat = CoFHCore.CONFIG_CLIENT.get(category, "RemoveOutdatedChat", true, comment);
    }
}
