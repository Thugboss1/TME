// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.commands;

import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import crafttweaker.mc1120.network.MessageCopyClipboard;
import crafttweaker.mc1120.CraftTweaker;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.player.EntityPlayer;

public class ClipboardHelper
{
    static final String copyCommandBase = "/ct copy ";
    
    public static void sendMessageWithCopy(final EntityPlayer player, final String holeMessage, final String copyMessage) {
        player.func_145747_a(SpecialMessagesChat.getCopyMessage(holeMessage, copyMessage));
    }
    
    static void copyCommandRun(final ICommandSender sender, final String[] args) {
        final StringBuilder message = new StringBuilder();
        for (int i = 0; i < args.length; ++i) {
            message.append(args[i]);
            if (i != args.length - 1) {
                message.append(" ");
            }
        }
        if (sender.func_174793_f() instanceof EntityPlayer) {
            copyStringPlayer((EntityPlayer)sender.func_174793_f(), message.toString());
            sender.func_145747_a((ITextComponent)new TextComponentString("Copied [§6" + message.toString() + "§r] to the clipboard"));
        }
        else {
            sender.func_145747_a((ITextComponent)new TextComponentString("This command can only be executed as a Player (InGame)"));
        }
    }
    
    static void copyStringPlayer(final EntityPlayer player, final String s) {
        if (player instanceof EntityPlayerMP) {
            CraftTweaker.NETWORK.sendTo((IMessage)new MessageCopyClipboard(s), (EntityPlayerMP)player);
        }
    }
}
