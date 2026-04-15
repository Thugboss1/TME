// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.command;

import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import java.util.Collection;
import net.minecraft.util.math.BlockPos;
import net.minecraft.command.CommandException;
import net.minecraft.command.CommandNotFoundException;
import net.minecraft.server.MinecraftServer;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.command.ICommand;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.command.ICommandSender;
import java.util.Set;
import java.util.Map;
import net.minecraft.command.CommandBase;

public class CommandHandler extends CommandBase
{
    public static final CommandHandler INSTANCE;
    private static Map<String, ISubCommand> commands;
    private static DummyCommand dummy;
    
    public static void initialize() {
        registerSubCommand(CommandFriend.INSTANCE);
        registerSubCommand(CommandHelp.INSTANCE);
        registerSubCommand(CommandSyntax.INSTANCE);
        registerSubCommand(CommandVersion.INSTANCE);
        registerSubCommand(CommandClearBlock.INSTANCE);
        registerSubCommand(CommandCountBlock.INSTANCE);
        registerSubCommand(CommandEnchant.INSTANCE);
        registerSubCommand(CommandHand.INSTANCE);
        registerSubCommand(CommandKillAll.INSTANCE);
        registerSubCommand(CommandReplaceBlock.INSTANCE);
        registerSubCommand(CommandTPS.INSTANCE);
        registerSubCommand(CommandTPX.INSTANCE);
        registerSubCommand(CommandUnloadChunk.INSTANCE);
        CommandClearBlock.config();
        CommandCountBlock.config();
        CommandEnchant.config();
        CommandHand.config();
        CommandKillAll.config();
        CommandReplaceBlock.config();
        CommandTPS.config();
        CommandTPX.config();
        CommandUnloadChunk.config();
    }
    
    public static boolean registerSubCommand(final ISubCommand subCommand) {
        if (!CommandHandler.commands.containsKey(subCommand.getCommandName())) {
            CommandHandler.commands.put(subCommand.getCommandName(), subCommand);
            return true;
        }
        return false;
    }
    
    public static Set<String> getCommandList() {
        return CommandHandler.commands.keySet();
    }
    
    public static int getCommandPermission(final String command) {
        return getCommandExists(command) ? CommandHandler.commands.get(command).getPermissionLevel() : Integer.MAX_VALUE;
    }
    
    public static boolean getCommandExists(final String command) {
        return CommandHandler.commands.containsKey(command);
    }
    
    public static boolean canUseCommand(final ICommandSender sender, final int permission, final String name) {
        return getCommandExists(name) && (sender.func_70003_b(permission, "cofh " + name) || (sender instanceof EntityPlayerMP && permission <= 0));
    }
    
    public int func_82362_a() {
        return -1;
    }
    
    public static void logAdminCommand(final ICommandSender sender, final ISubCommand command, final String info, final Object... data) {
        CommandHandler.dummy.setFromCommand(command);
        for (int i = 0, e = data.length; i < e; ++i) {
            final Object entry = data[i];
            if (entry instanceof Number) {
                final Number d = (Number)entry;
                final int a = d.intValue();
                final float f = d.floatValue();
                if (a != f) {
                    data[i] = String.format("%.2f", f);
                }
            }
        }
        CommandBase.func_152373_a(sender, (ICommand)CommandHandler.dummy, info, data);
    }
    
    public String func_71517_b() {
        return "cofh";
    }
    
    public List<String> func_71514_a() {
        return new ArrayList<String>();
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "/" + this.func_71517_b() + " help";
    }
    
    public boolean func_184882_a(final MinecraftServer server, final ICommandSender sender) {
        return true;
    }
    
    public void func_184881_a(final MinecraftServer minecraftServer, final ICommandSender sender, String[] arguments) throws CommandException {
        if (arguments.length < 1) {
            arguments = new String[] { "help" };
        }
        final ISubCommand command = CommandHandler.commands.get(arguments[0]);
        if (command == null) {
            throw new CommandNotFoundException("chat.cofh.command.notFound", new Object[0]);
        }
        if (canUseCommand(sender, command.getPermissionLevel(), command.getCommandName())) {
            command.handleCommand(minecraftServer, sender, arguments);
            return;
        }
        throw new CommandException("commands.generic.permission", new Object[0]);
    }
    
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, final BlockPos pos) {
        if (args.length == 1) {
            return func_175762_a(args, (Collection)CommandHandler.commands.keySet());
        }
        if (CommandHandler.commands.containsKey(args[0])) {
            return CommandHandler.commands.get(args[0]).addTabCompletionOptions(server, sender, args);
        }
        return null;
    }
    
    static {
        INSTANCE = new CommandHandler();
        CommandHandler.commands = (Map<String, ISubCommand>)new Object2ObjectOpenHashMap();
        CommandHandler.dummy = new DummyCommand();
    }
    
    private static class DummyCommand extends CommandBase
    {
        private int perm;
        private String name;
        
        private DummyCommand() {
            this.perm = 4;
            this.name = "";
        }
        
        public void setFromCommand(final ISubCommand command) {
            this.name = command.getCommandName();
            this.perm = command.getPermissionLevel();
        }
        
        public String func_71517_b() {
            return "cofh " + this.name;
        }
        
        public int func_82362_a() {
            return this.perm;
        }
        
        public String func_71518_a(final ICommandSender sender) {
            return "";
        }
        
        public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        }
    }
}
