// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.commands;

import java.util.ArrayList;
import java.util.Arrays;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.command.CommandBase;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.command.CommandException;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.WrongUsageException;
import forestry.core.utils.Translator;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.command.ICommandSender;

public class CommandHelpers
{
    public static void sendLocalizedChatMessage(final ICommandSender sender, final String locTag, final Object... args) {
        sender.func_145747_a((ITextComponent)new TextComponentTranslation(locTag, args));
    }
    
    public static void sendLocalizedChatMessage(final ICommandSender sender, final Style chatStyle, final String locTag, final Object... args) {
        final TextComponentTranslation chat = new TextComponentTranslation(locTag, args);
        chat.func_150255_a(chatStyle);
        sender.func_145747_a((ITextComponent)chat);
    }
    
    public static void sendChatMessage(final ICommandSender sender, final String message) {
        sender.func_145747_a((ITextComponent)new TextComponentString(message));
    }
    
    public static void throwWrongUsage(final ICommandSender sender, final IForestryCommand command) throws WrongUsageException {
        throw new WrongUsageException(Translator.translateToLocalFormatted("for.chat.help", command.func_71518_a(sender)), new Object[0]);
    }
    
    public static void processChildCommand(final MinecraftServer server, final ICommandSender sender, final SubCommand child, final String[] args) throws CommandException {
        if (!sender.func_70003_b(child.getPermissionLevel(), child.getFullCommandString())) {
            throw new WrongUsageException(Translator.translateToLocal("for.chat.command.noperms"), new Object[0]);
        }
        final String[] newargs = new String[args.length - 1];
        System.arraycopy(args, 1, newargs, 0, newargs.length);
        child.func_184881_a(server, sender, newargs);
    }
    
    public static void printHelp(final ICommandSender sender, final IForestryCommand command) {
        final String commandString = command.getFullCommandString().replace(" ", ".");
        final Style header = new Style();
        header.func_150238_a(TextFormatting.BLUE);
        sendLocalizedChatMessage(sender, header, "for.chat.command." + commandString + ".format", command.getFullCommandString());
        final Style body = new Style();
        body.func_150238_a(TextFormatting.GRAY);
        final List<String> commandAliases = command.func_71514_a();
        if (!commandAliases.isEmpty()) {
            sendLocalizedChatMessage(sender, body, "for.chat.command.aliases", commandAliases.toString().replace("[", "").replace("]", ""));
        }
        final int permLevel = command.getPermissionLevel();
        if (permLevel > 0) {
            sendLocalizedChatMessage(sender, body, "for.chat.command.permlevel", permLevel);
        }
        sendLocalizedChatMessage(sender, body, "for.chat.command." + commandString + ".help", new Object[0]);
        if (!command.getChildren().isEmpty()) {
            sendLocalizedChatMessage(sender, "for.chat.command.list", new Object[0]);
            for (final SubCommand child : command.getChildren()) {
                sendLocalizedChatMessage(sender, "for.chat.command." + child.getFullCommandString().replace(" ", ".") + ".desc", child.func_71517_b());
            }
        }
    }
    
    public static boolean processStandardCommands(final MinecraftServer server, final ICommandSender sender, final IForestryCommand command, final String[] args) throws CommandException {
        if (args.length >= 1) {
            if (args[0].equals("help")) {
                command.printHelp(sender);
                return true;
            }
            for (final SubCommand child : command.getChildren()) {
                if (matches(args[0], child)) {
                    processChildCommand(server, sender, child, args);
                    return true;
                }
            }
        }
        return false;
    }
    
    public static boolean matches(final String commandName, final IForestryCommand command) {
        if (commandName.equals(command.func_71517_b())) {
            return true;
        }
        for (final String alias : command.func_71514_a()) {
            if (commandName.equals(alias)) {
                return true;
            }
        }
        return false;
    }
    
    public static List<String> getListOfStringsMatchingLastWord(final String[] strings, final String... lastWords) {
        return CommandBase.func_71530_a(strings, lastWords);
    }
    
    public static List<String> addStandardTabCompletionOptions(final MinecraftServer server, final IForestryCommand command, final ICommandSender sender, final String[] incomplete, @Nullable final BlockPos pos) {
        if (incomplete.length > 1) {
            final String commandName = incomplete[0];
            for (final SubCommand child : command.getChildren()) {
                if (matches(commandName, child)) {
                    final String[] incompleteRemaining = Arrays.copyOfRange(incomplete, 1, incomplete.length);
                    return child.func_184883_a(server, sender, incompleteRemaining, pos);
                }
            }
        }
        final List<String> commandNames = new ArrayList<String>();
        for (final SubCommand child : command.getChildren()) {
            commandNames.add(child.func_71517_b());
        }
        commandNames.add("help");
        final String[] commandNamesArr = commandNames.toArray(new String[commandNames.size()]);
        return getListOfStringsMatchingLastWord(incomplete, commandNamesArr);
    }
}
