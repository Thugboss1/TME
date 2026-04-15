// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.command;

import java.util.Collections;
import net.minecraft.util.math.BlockPos;
import java.util.Map;
import java.util.List;
import net.ilexiconn.llibrary.server.command.argument.CommandArguments;
import net.minecraft.command.CommandException;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentString;
import net.ilexiconn.llibrary.server.command.argument.Argument;
import com.google.common.collect.Lists;
import net.minecraft.command.WrongUsageException;
import net.minecraft.server.MinecraftServer;
import java.util.Iterator;
import net.minecraft.command.ICommandSender;
import net.ilexiconn.llibrary.LLibrary;
import net.ilexiconn.llibrary.server.command.argument.IArgumentParser;
import net.ilexiconn.llibrary.server.util.ListHashMap;
import net.minecraft.command.CommandBase;

public class Command extends CommandBase
{
    private String name;
    private String commandUsage;
    private int permissionLevel;
    private ListHashMap<String, IArgumentParser<?>> requiredArguments;
    private ListHashMap<String, IArgumentParser<?>> optionalArguments;
    private ICommandExecutor executor;
    
    private Command(final String name) {
        this.permissionLevel = 4;
        this.requiredArguments = new ListHashMap<String, IArgumentParser<?>>();
        this.optionalArguments = new ListHashMap<String, IArgumentParser<?>>();
        this.name = name;
    }
    
    public static Command create(final String name) {
        return new Command(name);
    }
    
    public Command setPermissionLevel(final int permissionLevel) {
        this.permissionLevel = permissionLevel;
        return this;
    }
    
    public <T> Command addRequiredArgument(final String argument, final Class<T> type) {
        if (!this.optionalArguments.isEmpty()) {
            LLibrary.LOGGER.error("Please register required arguments before optional ones! Skipping argument {} with type {}.", (Object)argument, (Object)type);
            return this;
        }
        final IArgumentParser<T> argumentParser = CommandHandler.INSTANCE.getParserForType(type);
        if (argumentParser != null) {
            this.requiredArguments.put(argument, argumentParser);
        }
        else {
            LLibrary.LOGGER.error("Unable to find argument parser for type {}. Skipping argument.", (Object)type);
        }
        return this;
    }
    
    public <T> Command addOptionalArgument(final String argument, final Class<T> type) {
        final IArgumentParser<T> argumentParser = CommandHandler.INSTANCE.getParserForType(type);
        if (argumentParser != null) {
            this.optionalArguments.put(argument, argumentParser);
        }
        else {
            LLibrary.LOGGER.error("Unable to find argument parser for type {}. Skipping argument.", (Object)type);
        }
        return this;
    }
    
    Command setExecutor(final ICommandExecutor executor) {
        this.executor = executor;
        return this;
    }
    
    public String func_71517_b() {
        return this.name;
    }
    
    public int func_82362_a() {
        return this.permissionLevel;
    }
    
    public String func_71518_a(final ICommandSender sender) {
        if (this.commandUsage == null) {
            final StringBuilder builder = new StringBuilder();
            builder.append("/");
            builder.append(this.func_71517_b());
            for (final String requiredArgument : this.requiredArguments.keySet()) {
                builder.append(" ");
                builder.append("<");
                builder.append(requiredArgument);
                builder.append(">");
            }
            for (final String optionalArgument : this.optionalArguments.keySet()) {
                builder.append(" ");
                builder.append("[");
                builder.append(optionalArgument);
                builder.append("]");
            }
            return this.commandUsage = builder.toString();
        }
        return this.commandUsage;
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if (args.length < this.requiredArguments.size()) {
            throw new WrongUsageException(this.func_71518_a(sender), new Object[0]);
        }
        if (args.length > this.requiredArguments.size() + this.optionalArguments.size()) {
            throw new WrongUsageException(this.func_71518_a(sender), new Object[0]);
        }
        final List<Argument<?>> arguments = Lists.newArrayList();
        for (int i = 0; i < args.length; ++i) {
            if (i < this.requiredArguments.size()) {
                final Map.Entry<String, IArgumentParser<?>> entry = this.requiredArguments.getEntry(i);
                try {
                    arguments.add(new Argument<Object>(entry.getKey(), entry.getValue().parseArgument(server, sender, args[i])));
                }
                catch (final CommandException e) {
                    sender.func_145747_a(new TextComponentString(e.getLocalizedMessage()).func_150255_a(new Style().func_150238_a(TextFormatting.RED)));
                }
            }
            else {
                final Map.Entry<String, IArgumentParser<?>> entry = this.optionalArguments.getEntry(i - this.requiredArguments.size());
                try {
                    arguments.add(new Argument<Object>(entry.getKey(), entry.getValue().parseArgument(server, sender, args[i])));
                }
                catch (final CommandException e) {
                    sender.func_145747_a(new TextComponentString(e.getLocalizedMessage()).func_150255_a(new Style().func_150238_a(TextFormatting.RED)));
                }
            }
        }
        this.executor.execute(server, sender, new CommandArguments(arguments));
    }
    
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, final BlockPos pos) {
        if (args.length <= this.requiredArguments.size()) {
            return this.requiredArguments.getValue(args.length - 1).getTabCompletion(server, sender, args, pos);
        }
        if (args.length <= this.requiredArguments.size() + this.optionalArguments.size()) {
            return this.optionalArguments.getValue(args.length - this.requiredArguments.size() - 1).getTabCompletion(server, sender, args, pos);
        }
        return Collections.emptyList();
    }
}
