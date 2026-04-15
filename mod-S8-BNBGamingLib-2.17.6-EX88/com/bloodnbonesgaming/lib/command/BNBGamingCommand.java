// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.lib.command;

import java.util.Arrays;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.server.MinecraftServer;
import java.util.Iterator;
import java.util.Set;
import net.minecraft.client.resources.I18n;
import com.bloodnbonesgaming.lib.BNBGamingLib;
import java.util.Collection;
import java.util.TreeSet;
import net.minecraft.command.ICommandSender;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Map;
import java.util.List;
import net.minecraft.command.ICommand;

public abstract class BNBGamingCommand implements ICommand
{
    protected String name;
    protected final List<String> aliases;
    protected final Map<String, BNBGamingCommand> subCommands;
    protected String usage;
    
    public BNBGamingCommand(final String name) {
        this(name, new ArrayList<String>(), new HashMap<String, BNBGamingCommand>());
    }
    
    public BNBGamingCommand(final String name, final List<String> aliases, final Map<String, BNBGamingCommand> subCommands) {
        this.name = name;
        this.aliases = aliases;
        this.subCommands = subCommands;
    }
    
    public int compareTo(final ICommand obj) {
        if (obj instanceof ICommand) {
            return obj.func_71517_b().compareTo(this.func_71517_b());
        }
        return 0;
    }
    
    public String func_71517_b() {
        return this.name;
    }
    
    public List<String> func_71514_a() {
        return this.aliases;
    }
    
    public String func_71518_a(final ICommandSender sender) {
        if (this.usage == null) {
            final Set<BNBGamingCommand> sub = new TreeSet<BNBGamingCommand>(this.subCommands.values());
            final StringBuilder builder = new StringBuilder(this.func_71517_b()).append(" (");
            BNBGamingLib.libInstance.getLog().info(builder.toString());
            for (final BNBGamingCommand subCommand : sub) {
                builder.append(subCommand.func_71517_b()).append("|");
            }
            BNBGamingLib.libInstance.getLog().info(builder.toString());
            builder.deleteCharAt(builder.length() - 1).append(") ..");
            BNBGamingLib.libInstance.getLog().info(builder.toString());
            this.usage = I18n.func_135052_a("bnbgaminglib.cmd.usage.text", new Object[] { builder.toString() });
        }
        return this.usage;
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) {
        if (args.length == 0) {
            sender.func_145747_a((ITextComponent)new TextComponentString(this.func_71518_a(sender)));
            return;
        }
        final BNBGamingCommand subCommand = this.findSubCommand(args[0].toLowerCase());
        if (subCommand == null) {
            sender.func_145747_a((ITextComponent)new TextComponentString(this.func_71518_a(sender)));
            return;
        }
        subCommand.func_184881_a(server, sender, Arrays.copyOfRange(args, 1, args.length));
    }
    
    public boolean func_82358_a(final String[] args, final int index) {
        if (args.length == 0) {
            return false;
        }
        final BNBGamingCommand subCommand = this.findSubCommand(args[0].toLowerCase());
        return subCommand != null && subCommand.func_82358_a(Arrays.copyOfRange(args, 1, args.length), index - 1);
    }
    
    public BNBGamingCommand findSubCommand(final String name) {
        return this.subCommands.get(name);
    }
    
    public static void putForAllAliases(final BNBGamingCommand command, final Map<String, BNBGamingCommand> subCommandMap) {
        subCommandMap.put(command.func_71517_b(), command);
        for (final String alias : command.func_71514_a()) {
            subCommandMap.put(alias, command);
        }
    }
}
