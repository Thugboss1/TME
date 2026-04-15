// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.command;

import net.minecraft.command.CommandException;
import java.util.List;
import net.minecraft.util.text.event.ClickEvent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.command.NumberInvalidException;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.command.CommandNotFoundException;
import net.minecraft.command.CommandBase;
import java.util.Comparator;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;

public class CommandSyntax implements ISubCommand
{
    public static final CommandSyntax INSTANCE;
    
    @Override
    public String getCommandName() {
        return "syntax";
    }
    
    @Override
    public int getPermissionLevel() {
        return -1;
    }
    
    @Override
    public void handleCommand(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        final List<String> commandList = new ArrayList<String>(CommandHandler.getCommandList());
        commandList.sort(String.CASE_INSENSITIVE_ORDER);
        commandList.remove(this.getCommandName());
        for (int i = 0; i < commandList.size(); ++i) {
            final String name = commandList.get(i);
            if (!CommandHandler.canUseCommand(sender, CommandHandler.getCommandPermission(name), name)) {
                commandList.remove(i--);
            }
        }
        final int pageSize = 7;
        final int maxPages = (commandList.size() - 1) / 7;
        int page;
        try {
            page = ((args.length == 1) ? 0 : (CommandBase.func_175764_a(args[1], 1, maxPages + 1) - 1));
        }
        catch (final NumberInvalidException numberinvalidexception) {
            final String commandName = args[1];
            if (!CommandHandler.getCommandExists(commandName)) {
                throw new CommandNotFoundException("chat.cofh.command.notFound", new Object[0]);
            }
            sender.func_145747_a((ITextComponent)new TextComponentTranslation("chat.cofh.command." + commandName + ".syntax", new Object[0]));
            return;
        }
        final int maxIndex = Math.min((page + 1) * 7, commandList.size());
        final ITextComponent chatcomponenttranslation1 = (ITextComponent)new TextComponentTranslation("commands.help.header", new Object[] { page + 1, maxPages + 1 });
        chatcomponenttranslation1.func_150256_b().func_150238_a(TextFormatting.DARK_GREEN);
        sender.func_145747_a(chatcomponenttranslation1);
        for (int j = page * 7; j < maxIndex; ++j) {
            final ITextComponent chatcomponenttranslation2 = (ITextComponent)new TextComponentString("/cofh §e" + commandList.get(j));
            chatcomponenttranslation2.func_150256_b().func_150241_a(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, "/cofh syntax " + commandList.get(j)));
            sender.func_145747_a(chatcomponenttranslation2);
        }
    }
    
    @Override
    public List<String> addTabCompletionOptions(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        if (args.length == 2) {
            return CommandBase.func_175762_a(args, (Collection)CommandHandler.getCommandList());
        }
        return null;
    }
    
    static {
        INSTANCE = new CommandSyntax();
    }
}
