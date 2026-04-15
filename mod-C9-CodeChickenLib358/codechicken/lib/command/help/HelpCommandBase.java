// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.command.help;

import java.util.Map;
import java.util.Comparator;
import java.util.Collection;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.command.CommandException;
import java.util.Iterator;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.command.ICommand;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import java.util.LinkedList;
import java.util.List;
import net.minecraft.command.CommandBase;

public class HelpCommandBase extends CommandBase
{
    private IHelpCommandHost host;
    private List<IHelpPage> helpPages;
    
    public HelpCommandBase(final IHelpCommandHost host) {
        this.host = host;
        this.helpPages = new LinkedList<IHelpPage>();
    }
    
    public HelpCommandBase addHelpPage(final IHelpPage page) {
        this.helpPages.add(page);
        return this;
    }
    
    public int func_82362_a() {
        return 0;
    }
    
    public String func_71517_b() {
        return "help";
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "Displays help for /" + this.host.getParentName() + " commands.";
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if (args.length < 1) {
            this.displayHelp(server, sender);
        }
        else if (args.length == 1) {
            final String arg = args[0];
            if (this.host.getSubCommandMap().containsKey(arg)) {
                final ICommand subCommand = this.host.getSubCommandMap().get(arg);
                sender.func_145747_a((ITextComponent)new TextComponentString(TextFormatting.GREEN + "Help for: /" + this.host.getParentName() + " " + arg));
                if (subCommand instanceof IBetterHelpCommand) {
                    for (final String line : ((IBetterHelpCommand)subCommand).getHelp()) {
                        sender.func_145747_a((ITextComponent)new TextComponentString(TextFormatting.YELLOW + line));
                    }
                }
                else {
                    sender.func_145747_a((ITextComponent)new TextComponentString(TextFormatting.YELLOW + subCommand.func_71518_a(sender)));
                }
            }
            else {
                for (final IHelpPage page : this.helpPages) {
                    if (page.getName().equals(arg)) {
                        sender.func_145747_a((ITextComponent)new TextComponentString(TextFormatting.GREEN + "Displaying Help Page: " + arg));
                        for (final String line2 : page.getHelp()) {
                            sender.func_145747_a((ITextComponent)new TextComponentString(TextFormatting.BLUE + line2));
                        }
                        return;
                    }
                }
                sender.func_145747_a((ITextComponent)new TextComponentString(TextFormatting.RED + "No Sub Command or Help Page exists for \"" + arg + "\"!"));
            }
        }
        else {
            sender.func_145747_a((ITextComponent)new TextComponentString(TextFormatting.RED + "Too many arguments!"));
        }
    }
    
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos targetPos) {
        if (args.length == 1) {
            final List<String> keys = this.host.getSubCommandMap().values().stream().filter(p -> p.func_184882_a(server, sender)).map((Function<? super ICommand, ?>)ICommand::func_71517_b).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
            keys.addAll(this.helpPages.stream().map((Function<? super Object, ?>)IHelpPage::getName).collect((Collector<? super Object, ?, Collection<? extends String>>)Collectors.toList()));
            keys.sort(null);
            return func_175762_a(args, (Collection)keys);
        }
        return super.func_184883_a(server, sender, args, targetPos);
    }
    
    public void displayHelp(final MinecraftServer server, final ICommandSender sender) {
        sender.func_145747_a((ITextComponent)new TextComponentString(TextFormatting.DARK_GREEN + "Available commands for /" + this.host.getParentName() + ":"));
        sender.func_145747_a((ITextComponent)new TextComponentString(TextFormatting.GOLD + "For more info use \"/" + this.host.getParentName() + " help [command]\""));
        for (final Map.Entry<String, ICommand> entry : this.host.getSubCommandMap().entrySet()) {
            String prefix = "";
            if (!entry.getValue().func_184882_a(server, sender)) {
                prefix = TextFormatting.RED.toString();
            }
            sender.func_145747_a((ITextComponent)new TextComponentString(prefix + "/" + this.host.getParentName() + " " + TextFormatting.YELLOW + entry.getValue().func_71517_b() + TextFormatting.BLUE + " " + getCommandBrief(entry.getValue(), sender)));
        }
        for (final IHelpPage page : this.helpPages) {
            sender.func_145747_a((ITextComponent)new TextComponentString("/" + this.host.getParentName() + TextFormatting.YELLOW + " help " + page.getName() + TextFormatting.BLUE + " " + page.getDesc()));
        }
    }
    
    private static String getCommandBrief(final ICommand command, final ICommandSender sender) {
        if (command instanceof IBetterHelpCommand) {
            return ((IBetterHelpCommand)command).getDesc();
        }
        return command.func_71518_a(sender);
    }
}
