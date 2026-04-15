// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util;

import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import blusunrize.immersiveengineering.common.util.network.MessageNoSpamChatComponents;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiNewChat;
import net.minecraft.client.Minecraft;
import net.minecraft.util.text.ITextComponent;

public class ChatUtils
{
    private static final int DELETION_ID = 3718126;
    private static int lastAdded;
    
    @SideOnly(Side.CLIENT)
    public static void sendClientNoSpamMessages(final ITextComponent[] messages) {
        final GuiNewChat chat = Minecraft.func_71410_x().field_71456_v.func_146158_b();
        for (int i = 3718126 + messages.length - 1; i <= ChatUtils.lastAdded; ++i) {
            chat.func_146242_c(i);
        }
        for (int i = 0; i < messages.length; ++i) {
            chat.func_146234_a(messages[i], 3718126 + i);
        }
        ChatUtils.lastAdded = 3718126 + messages.length - 1;
    }
    
    public static void sendServerNoSpamMessages(final EntityPlayer player, final ITextComponent... messages) {
        if (messages.length > 0 && player instanceof EntityPlayerMP) {
            ImmersiveEngineering.packetHandler.sendTo((IMessage)new MessageNoSpamChatComponents(messages), (EntityPlayerMP)player);
        }
    }
}
