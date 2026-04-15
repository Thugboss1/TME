// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.command;

import java.util.List;
import net.minecraft.command.CommandException;
import cofh.CoFHCore;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.command.WrongUsageException;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import cofh.core.util.helpers.StringHelper;
import cofh.core.util.RegistrySocial;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;

public class CommandFriend implements ISubCommand
{
    public static final CommandFriend INSTANCE;
    
    public boolean validUsername(final String username) {
        return username.replaceAll("[a-zA-Z0-9_]", "").matches("");
    }
    
    @Override
    public String getCommandName() {
        return "friend";
    }
    
    @Override
    public int getPermissionLevel() {
        return -1;
    }
    
    @Override
    public void handleCommand(final MinecraftServer server, final ICommandSender sender, final String[] arguments) throws CommandException {
        if (arguments.length > 2) {
            final EntityPlayerMP player = CommandBase.func_71521_c(sender);
            if (arguments[1].equalsIgnoreCase("add")) {
                if (this.validUsername(arguments[2])) {
                    if (RegistrySocial.addFriend(player.func_146103_bH(), arguments[2])) {
                        sender.func_145747_a((ITextComponent)new TextComponentString("§e" + arguments[2] + "§2" + " " + StringHelper.localize("chat.cofh.command.friend.0")));
                    }
                    else {
                        sender.func_145747_a((ITextComponent)new TextComponentString("§4" + StringHelper.localize("chat.cofh.command.friend.1") + " " + "§e" + arguments[2] + "§4" + " " + StringHelper.localize("chat.cofh.command.friend.2")));
                    }
                }
                else {
                    sender.func_145747_a((ITextComponent)new TextComponentString("§4" + StringHelper.localize("chat.cofh.command.friend.3")));
                }
            }
            else {
                if (!arguments[1].equalsIgnoreCase("remove")) {
                    sender.func_145747_a((ITextComponent)new TextComponentTranslation("chat.cofh.command.syntaxError", new Object[0]));
                    throw new WrongUsageException("chat.cofh.command." + this.getCommandName() + ".syntax", new Object[0]);
                }
                if (this.validUsername(arguments[2])) {
                    if (RegistrySocial.removeFriend(player.func_146103_bH(), arguments[2])) {
                        sender.func_145747_a((ITextComponent)new TextComponentString("§e" + arguments[2] + "§2" + " " + StringHelper.localize("chat.cofh.command.friend.4")));
                    }
                    else {
                        sender.func_145747_a((ITextComponent)new TextComponentString("§e" + arguments[2] + "§4" + " " + StringHelper.localize("chat.cofh.command.friend.5")));
                    }
                }
                else {
                    sender.func_145747_a((ITextComponent)new TextComponentString("§4" + StringHelper.localize("chat.cofh.command.friend.3")));
                }
            }
        }
        else {
            if (arguments.length <= 1 || (!arguments[1].equalsIgnoreCase("gui") && !arguments[1].equalsIgnoreCase("list"))) {
                sender.func_145747_a((ITextComponent)new TextComponentTranslation("info.cofh.command.syntaxError", new Object[0]));
                throw new WrongUsageException("chat.cofh.command." + this.getCommandName() + ".syntax", new Object[0]);
            }
            if (sender instanceof EntityPlayerMP) {
                final EntityPlayerMP thePlayer = (EntityPlayerMP)sender;
                RegistrySocial.sendFriendsToPlayer(thePlayer);
                thePlayer.openGui((Object)CoFHCore.instance, 2, thePlayer.field_70170_p, (int)thePlayer.field_70165_t, (int)thePlayer.field_70163_u, (int)thePlayer.field_70161_v);
            }
        }
    }
    
    @Override
    public List<String> addTabCompletionOptions(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        if (args.length == 2) {
            return CommandBase.func_71530_a(args, new String[] { "add", "remove", "gui" });
        }
        if (args.length == 3) {
            return CommandBase.func_71530_a(args, server.func_71213_z());
        }
        return null;
    }
    
    static {
        INSTANCE = new CommandFriend();
    }
}
