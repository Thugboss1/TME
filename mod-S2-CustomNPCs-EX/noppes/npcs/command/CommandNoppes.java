// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.command;

import java.lang.reflect.Method;
import java.util.Collection;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import java.util.Arrays;
import net.minecraft.command.CommandException;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import noppes.npcs.api.CustomNPCsException;
import java.util.HashMap;
import noppes.npcs.api.CommandNoppesBase;
import java.util.Map;
import net.minecraft.command.CommandBase;

public class CommandNoppes extends CommandBase
{
    public Map<String, CommandNoppesBase> map;
    public CmdHelp help;
    
    public CommandNoppes() {
        this.map = new HashMap<String, CommandNoppesBase>();
        this.registerCommand(this.help = new CmdHelp(this));
        this.registerCommand(new CmdScript());
        this.registerCommand(new CmdScene());
        this.registerCommand(new CmdSlay());
        this.registerCommand(new CmdQuest());
        this.registerCommand(new CmdDialog());
        this.registerCommand(new CmdSchematics());
        this.registerCommand(new CmdFaction());
        this.registerCommand(new CmdNPC());
        this.registerCommand(new CmdClone());
        this.registerCommand(new CmdConfig());
        this.registerCommand(new CmdMark());
    }
    
    public void registerCommand(final CommandNoppesBase command) {
        final String name = command.func_71517_b().toLowerCase();
        if (this.map.containsKey(name)) {
            throw new CustomNPCsException("Already a subcommand with the name: " + name, new Object[0]);
        }
        this.map.put(name, command);
    }
    
    public String func_71517_b() {
        return "noppes";
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "Use as /noppes subcommand";
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, String[] args) throws CommandException {
        if (args.length == 0) {
            this.help.func_184881_a(server, sender, args);
            return;
        }
        final CommandNoppesBase command = this.getCommand(args);
        if (command == null) {
            throw new CommandException("Unknown command " + args[0], new Object[0]);
        }
        args = Arrays.copyOfRange(args, 1, args.length);
        if (command.subcommands.isEmpty() || !command.runSubCommands()) {
            if (!sender.func_70003_b(command.func_82362_a(), "commands.noppes." + command.func_71517_b().toLowerCase())) {
                throw new CommandException("You are not allowed to use this command", new Object[0]);
            }
            command.canRun(server, sender, command.getUsage(), args);
            command.func_184881_a(server, sender, args);
        }
        else {
            if (args.length == 0) {
                this.help.func_184881_a(server, sender, new String[] { command.func_71517_b() });
                return;
            }
            command.executeSub(server, sender, args[0], Arrays.copyOfRange(args, 1, args.length));
        }
    }
    
    public List func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, final BlockPos pos) {
        if (args.length == 1) {
            return CommandBase.func_175762_a(args, (Collection)this.map.keySet());
        }
        final CommandNoppesBase command = this.getCommand(args);
        if (command == null) {
            return null;
        }
        if (args.length == 2 && command.runSubCommands()) {
            return CommandBase.func_175762_a(args, (Collection)command.subcommands.keySet());
        }
        String[] useArgs = command.getUsage().split(" ");
        if (command.runSubCommands()) {
            final Method m = command.subcommands.get(args[1].toLowerCase());
            if (m != null) {
                useArgs = m.getAnnotation(CommandNoppesBase.SubCommand.class).usage().split(" ");
            }
        }
        if (args.length <= useArgs.length + 2) {
            final String usage = useArgs[args.length - 3];
            if (usage.equals("<player>") || usage.equals("[player]")) {
                return CommandBase.func_71530_a(args, server.func_71213_z());
            }
        }
        return command.func_184883_a(server, sender, (String[])Arrays.copyOfRange(args, 1, args.length), pos);
    }
    
    public CommandNoppesBase getCommand(final String[] args) {
        if (args.length == 0) {
            return null;
        }
        return this.map.get(args[0].toLowerCase());
    }
    
    public int func_82362_a() {
        return 2;
    }
}
